## docker

```dockerfile
# 删除指定网络
docker network rm <网络名称>

# 创建自定义网络
docker network create some-network


docker run --name my-postgres \
  -e POSTGRES_USER=myuser \
  -e POSTGRES_PASSWORD=12345 \
  -e POSTGRES_DB=mydb \
  -e PGDATA=/var/lib/postgresql/data/pgdata \
  -v /Users/mk/Documents/Docker/Data/PostgreSQL:/var/lib/postgresql/data \
  -p 5432:5432 \
  --network some-network \
  -d postgres:18.0
```





## 多数据库系统完整权限管理SQL指南

### MySQL 示例
```mysql
-- 创建数据库
CREATE DATABASE company_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 创建用户
CREATE USER 'app_user'@'localhost' IDENTIFIED BY 'SecurePass123!';
CREATE USER 'read_user'@'%' IDENTIFIED BY 'ReadOnly456!';
CREATE USER 'admin_user'@'localhost' IDENTIFIED BY 'AdminPass789!';

-- 创建角色
CREATE ROLE 'app_developer', 'app_readonly', 'app_admin';

-- 授予数据库级别权限
GRANT ALL PRIVILEGES ON company_db.* TO 'app_developer';
GRANT SELECT ON company_db.* TO 'app_readonly';
GRANT ALL PRIVILEGES ON company_db.* TO 'app_admin';

-- 创建schema/表
USE company_db;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(50),
    salary DECIMAL(10, 2),
    hire_date DATE
);

CREATE TABLE departments (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    manager_id INT
);

-- 授予schema级别权限
-- MySQL中schema与数据库概念类似，权限已在数据库级别授予

-- 授予表级别权限
GRANT SELECT, INSERT, UPDATE ON company_db.employees TO 'app_developer';
GRANT SELECT ON company_db.departments TO 'app_developer';
GRANT SELECT ON company_db.* TO 'app_readonly';

-- 将角色分配给用户
GRANT 'app_developer' TO 'app_user'@'localhost';
GRANT 'app_readonly' TO 'read_user'@'%';
GRANT 'app_admin' TO 'admin_user'@'localhost';

-- 设置默认角色
SET DEFAULT ROLE 'app_developer' TO 'app_user'@'localhost';
SET DEFAULT ROLE 'app_readonly' TO 'read_user'@'%';
SET DEFAULT ROLE 'app_admin' TO 'admin_user'@'localhost';

-- 刷新权限
FLUSH PRIVILEGES;
```

### PostgreSQL 示例

```postgresql

SELECT datname, datcollate, datctype FROM pg_database WHERE datname = 'template1';

-- 创建数据库
CREATE DATABASE test_db
    ENCODING 'UTF8'
    LC_COLLATE 'en_US.utf8'
    LC_CTYPE 'en_US.utf8';

-- 区域设置
-- LC_CTYPE（这个字符是什么的问题）关注单个字符的身份和属性
-- 影响：数据验证、格式化、正则表达式匹配、大小写转换
-- LC_COLLATE 影响排序

-- 连接至新数据库
\c company_db

-- 创建用户
CREATE USER app_user WITH PASSWORD 'SecurePass123!';
CREATE USER read_user WITH PASSWORD 'ReadOnly456!';
CREATE USER admin_user WITH PASSWORD 'AdminPass789!';

-- 创建角色
CREATE ROLE app_developer;
CREATE ROLE app_readonly;
CREATE ROLE app_admin;

-- 授予数据库连接权限
GRANT CONNECT ON DATABASE company_db TO app_developer;
GRANT CONNECT ON DATABASE company_db TO app_readonly;
GRANT CONNECT ON DATABASE company_db TO app_admin;

-- 创建schema
CREATE SCHEMA company_schema;
GRANT USAGE ON SCHEMA company_schema TO app_developer;
GRANT USAGE ON SCHEMA company_schema TO app_readonly;
GRANT ALL ON SCHEMA company_schema TO app_admin;

-- 创建表
CREATE TABLE company_schema.employees (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(50),
    salary NUMERIC(10, 2),
    hire_date DATE
);

CREATE TABLE company_schema.departments (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    manager_id INTEGER
);

-- 授予表级别权限
GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA company_schema TO app_developer;
GRANT SELECT ON ALL TABLES IN SCHEMA company_schema TO app_readonly;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA company_schema TO app_admin;

-- 授予序列权限（为SERIAL类型所需）
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA company_schema TO app_developer;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA company_schema TO app_admin;

-- 将角色分配给用户
GRANT app_developer TO app_user;
GRANT app_readonly TO read_user;
GRANT app_admin TO admin_user;

-- 设置默认权限（针对未来创建的表）
ALTER DEFAULT PRIVILEGES IN SCHEMA company_schema 
    GRANT SELECT, INSERT, UPDATE, DELETE ON TABLES TO app_developer;
ALTER DEFAULT PRIVILEGES IN SCHEMA company_schema 
    GRANT SELECT ON TABLES TO app_readonly;
ALTER DEFAULT PRIVILEGES IN SCHEMA company_schema 
    GRANT ALL PRIVILEGES ON TABLES TO app_admin;

-- 将schema所有权给某个用户
ALTER SCHEMA "bigD" OWNER TO custom_mrk;

ALTER SCHEMA "bigD" RENAME TO bigd;
```

### Oracle 示例

```oracle
-- 首先以SYSDBA身份连接
-- CONNECT sys/password AS SYSDBA

-- 创建表空间
CREATE TABLESPACE company_ts
    DATAFILE 'company_ts.dbf'
    SIZE 100M
    AUTOEXTEND ON;

-- 创建临时表空间
CREATE TEMPORARY TABLESPACE company_temp_ts
    TEMPFILE 'company_temp_ts.dbf'
    SIZE 50M
    AUTOEXTEND ON;

-- 创建用户
CREATE USER app_user IDENTIFIED BY "SecurePass123!"
    DEFAULT TABLESPACE company_ts
    TEMPORARY TABLESPACE company_temp_ts
    QUOTA UNLIMITED ON company_ts;

CREATE USER read_user IDENTIFIED BY "ReadOnly456!"
    DEFAULT TABLESPACE company_ts
    TEMPORARY TABLESPACE company_temp_ts
    QUOTA 10M ON company_ts;

CREATE USER admin_user IDENTIFIED BY "AdminPass789!"
    DEFAULT TABLESPACE company_ts
    TEMPORARY TABLESPACE company_temp_ts
    QUOTA UNLIMITED ON company_ts;

-- 创建角色
CREATE ROLE app_developer;
CREATE ROLE app_readonly;
CREATE ROLE app_admin;

-- 授予基本权限
GRANT CREATE SESSION TO app_developer;
GRANT CREATE SESSION TO app_readonly;
GRANT CREATE SESSION TO app_admin;

-- 创建表
CREATE TABLE employees (
    id NUMBER PRIMARY KEY,
    name VARCHAR2(100) NOT NULL,
    department VARCHAR2(50),
    salary NUMBER(10, 2),
    hire_date DATE
);

CREATE TABLE departments (
    id NUMBER PRIMARY KEY,
    name VARCHAR2(50) NOT NULL,
    manager_id NUMBER
);

-- 创建序列
CREATE SEQUENCE employees_seq START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE departments_seq START WITH 1 INCREMENT BY 1;

-- 授予对象权限
GRANT SELECT, INSERT, UPDATE, DELETE ON employees TO app_developer;
GRANT SELECT ON employees TO app_readonly;
GRANT ALL ON employees TO app_admin;

GRANT SELECT, INSERT, UPDATE, DELETE ON departments TO app_developer;
GRANT SELECT ON departments TO app_readonly;
GRANT ALL ON departments TO app_admin;

GRANT SELECT, ALTER ON employees_seq TO app_developer;
GRANT ALL ON employees_seq TO app_admin;

GRANT SELECT, ALTER ON departments_seq TO app_developer;
GRANT ALL ON departments_seq TO app_admin;

-- 将角色分配给用户
GRANT app_developer TO app_user;
GRANT app_readonly TO read_user;
GRANT app_admin TO admin_user;

-- 创建同义词以便用户访问
CREATE PUBLIC SYNONYM employees FOR app_user.employees;
CREATE PUBLIC SYNONYM departments FOR app_user.departments;
CREATE PUBLIC SYNONYM employees_seq FOR app_user.employees_seq;
CREATE PUBLIC SYNONYM departments_seq FOR app_user.departments_seq;
```


1. 最小权限原则：只授予完成工作所必需的最小权限
2. 密码安全：使用强密码并定期更换
3. 角色管理：通过角色分配权限，而不是直接分配给用户
4. 定期审计：定期审查用户权限和访问模式
5. 备份策略：确保有适当的数据库备份和恢复策略



## 验证权限是否正确设置的简单查询：

### MySQL 验证

```mysql
-- 查看用户权限
SHOW GRANTS FOR 'app_user'@'localhost';
SHOW GRANTS FOR 'read_user'@'%';

-- 查看角色权限
SHOW GRANTS FOR 'app_developer';
```

### PostgreSQL 验证

```postgresql
-- 查看角色权限
\du

-- 查看表权限
\z company_schema.employees
```

### Oracle 验证

```oracle
-- 查看用户权限
SELECT * FROM DBA_SYS_PRIVS WHERE GRANTEE = 'APP_USER';
SELECT * FROM DBA_TAB_PRIVS WHERE GRANTEE = 'APP_USER';

-- 查看角色权限
SELECT * FROM DBA_SYS_PRIVS WHERE GRANTEE = 'APP_DEVELOPER';
```



# 触发器相关
## 查询
```postgresql
-- postgres
SELECT *
FROM
    information_schema.triggers
ORDER BY
    trigger_schema,
    event_object_table;
```
```oracle
-- oracle
SELECT *
FROM
    USER_TRIGGERS
ORDER BY
    TABLE_NAME, TRIGGER_NAME;
```
```mysql
# mysql
SELECT *
FROM
    information_schema.TRIGGERS
WHERE
    TRIGGER_SCHEMA = DATABASE() -- 只查看当前数据库
ORDER BY
    EVENT_OBJECT_TABLE, TRIGGER_NAME;
```

## 查看触发器添加SQL源代码
```postgresql
-- postgres
SELECT
    format('ALTER TABLE %I.%I DISABLE TRIGGER %I;',
           trigger_schema,
           event_object_table,
           trigger_name) AS disable_sql
FROM
    information_schema.triggers
WHERE
    event_object_table = 'your_table_name';
```
```oracle
-- oracle
SELECT *
FROM
    USER_SOURCE s
WHERE
    s.NAME = 'YOUR_TRIGGER_NAME'  -- 替换为触发器名
    AND s.TYPE = 'TRIGGER'
ORDER BY
    s.LINE;
    
    
SELECT * FROM USER_TRIGGER;
```


## 启用/禁用
```postgresql
-- postgres
-- 禁用单个触发器
ALTER TABLE table_name DISABLE TRIGGER trigger_name;

-- 禁用某表所有触发器
ALTER TABLE table_name DISABLE TRIGGER ALL;

-- 禁用当前数据库中所有用户表上的所有触发器(系统触发器除外)
ALTER TABLE ALL IN SCHEMA public DISABLE TRIGGER ALL;

-- 多个schema
ALTER TABLE ALL IN SCHEMA public, sales, hr DISABLE TRIGGER ALL;

```
```plsql
-- oracle
-- 禁用单个触发器
ALTER TRIGGER schema_name.trigger_name DISABLE;

-- 启用
ALTER TRIGGER schema_name.trigger_name ENABLE;

-- 禁用某表所有触发器
ALTER TABLE schema_name.table_name DISABLE ALL TRIGGERS;
```
MySQL触发器，禁用 = 删除； 启用 = 重建



### 删除

~~~plsql
-- oracle

DROP TRIGGER [schema_name].trigger_name;
~~~

~~~postgresql
-- PostgreSQL

DROP TRIGGER trigger_name ON table_name;

DROP TRIGGER IF EXISTS trigger_name ON table_name;

DROP TRIGGER trigger_name ON table_name CASCADE;

-- CASCADE 自动删除 依赖于该触发器的对象
-- RESTRICT 默认行为，如果有任何对象依赖于该触发器，则拒绝删除
~~~



~~~mysql
-- MySQL

DROP TRIGGER trigger_name ON table_name;

DROP TRIGGER IF EXISTS trigger_name ON table_name;
~~~





## SQL执行计划

几乎70-80%的sql性能问题都是由于索引缺失、失效引起。

