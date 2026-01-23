输出函数 print(输出内容)

print()函数完整的语法格式：
print(value,......,sep='',end='\n',file=None)

sep 表示为分割符 用于定义输出内容与内容之间
例如：
print('a','b')  #结果为a b
print('a','b',sep="--->")  		#结果为a--->b

end 表示结束符 用于定义输出内容结束
例如：
print('a','b')  			#结果为a b换行
print('a','b',end="\t")  			#结果为a b4个空格

file  表示文件 用于I/O操作
例如：
print('a','b')  			#结果为a b换行
aaa=open('abc.txt','w') 		#打开文件 w表示写作
print('a','b',file=aaa)			#结果会将a和b中存储内容写入到abc.txt中
aaa.close()   			#关闭文件


变量与常量的定义

变量命名的规则：
变量名称必须是一个有效的标识符(有效：用英文或中文命令以及特殊符号 '_'开头的为有效 )
变量名称不能使用python中的保留字
应选择有意义的单词作为变量名称

常量的命名规则
常量就是程序运行过程中的值不允许改变的量
全部使用大写字母和下划线命名

在python中没有真正意义上的常量，但是约定俗成的做法是将某些变量名称命名为大写字母表示他们是常量，并且不应该被修改，虽然这些值可以被修改，通常来说程序员都会遵循这种约定，将他们视为常量。

数值类型

整数类型(int)表示数值没有小数部分的数值，包含正整数、负整数以及0
特殊整数有
二进制整数：使用0b或0B开头的由0和1组成的数字 例如：0b01010
八进制整数：使用0o或0O开头的由0到7组成的数字 例如：0o1372
十六进制整数：使用0x或0X开头的由0-9，a-f或A-F组成的数组，例如：0x12acdf

浮点类型(float)表示带有小数点的数值，有整数部分和小数部分组成
特殊浮点数有：
科学计数法e/E 用于表示小数点后位数有多少位 正数则向右移动小数点 负数则向左移动小数点

例如:3.14e0 结果则为3.14
例如:3.14e-1 结果则为0.314
例如:3.14e1 结果则为31.4

注意事项：两个浮点类型的数再进行运算时，有一定的的误差结果后会增加一些不确定的尾数
例如：1.0-0.1-0.1-0.1-0.1-0.1 结果为0.500000001
例如：10.0/3 结果为0.333335

复数类型(complex)与数学中的复数形式完全一致，由实部与虚部组成
在python中实数部分使用.real表示，虚数部分使用.imag表示


字符串类型(str)连续的字符序列，可以表示计算机所能识别的一切字符
字符串的界定符：''单引号 ""双引号 ''' '''三引号""" """双三引号
特殊字符：

转义字符			
\n	换行符
\t	空格水平制表位  (一个水平制表位表示4个字符的位置)
\'	单引号
\"	双引号
\\	反斜杠

常见的字符串操作：
x+y 将字符串x与y连接起来
x*n或n*x 复制n次字符串x
x in s 求x是否在s字符串中结果为True表示存在结果为False表示不存在

字符串又被称为有序的字符序列，对字符串中某个字符的检索又被称为索引
例如：
-10 -9 -8  -7 -6 -5  -4  -3  -2  -1   :反向索引
   H   E   L   L  O  W   O   R   L   D
   0    1   2  3  4   5    6    7   8   9   :正向索引
例如：hello = "Hello Python"  
print(hello[0])  		#结果为h

对字符串中的某个字串或者区间检索称为切片
语法：str[n:m:z] n指的是起始位置m指的是结束位置z指的是步长
例如：print(hello[0:])    # Hello Python
print(hello[-12:])  # Hello Python
print(hello[:12])   # Hello Python
print(hello[::2])   # HloPto
print(hello[2::2])  # loPto


原始字符串
 r 开头的字符串表示原始字符串。原始字符串中的反斜杠 \ 不会被解释为转义字符，而是被视为普通字符。这对于包含很多反斜杠的字符串（例如正则表达式、Windows 文件路径等）非常有用。
例如：rstr = r"C:\Users\Username\Documents\file.txt"
如果不使用 r 前缀
normal_str = "C:\\Users\\Username\\Documents\\file.txt"

# 格式化输出
# 占位符 %s str字符串  %d int整数  %f 浮点数float 默认使用小数时小数点后的位数为6位
# %5s %5d 表示占有5个字符的位置输出 ，%.2f表示保留2位小数输出
# 使用占位符格式化输出方法 ：print('第一个参数位%d'% a) 字符串与参数中间用 % 分割
# 使用多个参数时需要用括号将参数包起来 ：print('第一个参数位%d第二个参数位%d' % (a,b))
#

# 第二种格式化输出方法
# 占位符 {} 里面同样可以延用上一种格式化输出的使用方式
# :5s 表示占有5个字符的位置输出 ，:.3表示保留3位小数输出
# 示例：print('第一个参数位{}'.format(a))
# 使用多个参数时需要用括号将参数包起来 ：print('第一个参数位{}第二个参数位{}'.format(a,b))
# print('%s宽度为,高度为%5.3f'%(width,height)) 正确
# print('{:s}宽度为,高度为{:5.3f}'.format(width,height)) #错误

第三种格式化输出字符串
f 开头的字符串表示格式化字符串，也叫插值字符串。这种字符串可以在字符串内部嵌入表达式，表达式会在运行时计算，并将结果插入到字符串的相应位置。嵌入表达式使用大括号 {} 包围
例如：name = "Alice"
age = 30
fstr = f"My name is {name} and I am {age} years old."
还可以在fstr中进行复杂的表达式计算：
width = 10
height = 5
area = f"The area of the rectangle is {width * height} square units."
fstr还支持格式化指定：
pi = 3.141592653589793
formatted_pi = f"Pi to three decimal places is {pi:.3f}"

原始格式化字符串
原始字符串和格式化字符串可以结合使用，但顺序很重要。要创建一个原始格式化字符串，先写 f，再写 r。
例如：name = "Alice"
frstr = fr"My name is {name}\nNew line will not be escaped."
print(frstr)
# 输出:
# My name is Alice\nNew line will not be escaped.

字节串
b 开头的字符串表示字节串。这种字符串由字节序列组成，而不是 Unicode 字符序列。这在处理二进制数据或需要以特定编码处理数据时非常有用。
例如：bstr = b"hello"
print(bstr)
# 输出: b'hello'
print(type(bstr))
# 输出: <class 'bytes'>

Unicode 字符串
u 开头的字符串表示Unicode 字符串。在 Python 3 中，所有字符串默认都是 Unicode 字符串，所以这个前缀通常不需要明确指定。这个前缀主要用于与 Python 2 的兼容性。
例如：ustr = u'hello'
print(ustr)
# 输出: hello
print(type(ustr))
# 输出: <class 'str'>

布尔类型(bool)用来表示'真'值或'假'值的数值类型
True表示整数1 ，False表示整数0
例如：print(1>2)  		#False
print((1>2) + 10 )		#10
print(bool(1))		#True
print(bool(18))		#True
print(bool(0),bool(0.0))	#False
#总结，所有非0的整数布尔值都为True
print(bool('abc'))  # True
print(bool(''))  # False
print(bool(False))  # False
print(bool(None))  # False
#总结 所有非空字符串的布尔值都为True

数据类型之间的转换
显示转换方式：
int(x) 将x转换为整数类型
float(x)将x转换为浮点数类型
str(x)将x转换为字符串
chr(x)将整数x转换为一个字符
ord(x)将一个字符x转换为对应的整数值
hex(x)将一个整数x转换为十六进制字符串
oct(x)将一个整数x转换为八进制字符串
bin(x)将一个整数x转换为二进制字符串
bool(x)将x转换为布尔类型

例如：x = 10
y = 3
z = x / y  # 在执行除法运算时，将运算结果赋值给z
print(z, type(z))  # 隐式转换，通过运算隐式转换结果的类型

# float类型转成int类型，只保留整数部分
print(int(z))  # 3

# 将int转成float类型
print(float(z))  # 3.0

# 将str转成int类型
print(int('100')+int('200'))

n = input()   #通过input()方法输入进来的值均为str类型数据
int(n)      #转换类型int类型使用 失败因为字符为'abc'字母 只有引号内为数字才可以正确转换 但转换结果默认只为整数
float(n)    #转换类型float类型使用 失败因为字符为'abc'字母  只有引号内为数字才可以正确转换 但转换结果默认只为整数

# chr()转换整数在Unicode表中对应的整数值 ord()转换字符在Unicode表中对应的字符值
print(chr(26519))
print(ord('林'))

# 进制之间的转换
print(10)  # 十进制数字10的表示结果 10
print(bin(10))  # 十进制数字10的表示结果 0b1010
print(oct(10))  # 十进制数字10的表示结果 0o12
print(hex(10))  # 十进制数字10的表示结果 0xa

eval()函数
用于去掉字符串最外侧的引号，平按照Python语句方式执行去掉引号后的数据
eval()函数经常和input()函数一起使用
例如：
s='3.14+3'
print(s,type(s))   #class 'str'

x=eval(s) 
print(x,type(x))  #class 'float'

age=eval(input('请输入您的年龄：'))#将字符串类型转成int类型，相当于int(age)
print(age,type(age))  #class 'int'

height=eval(input('请输入您的年龄：')) 
print(age,type(height))  #class 'float'

hello='北京欢迎你'
print(hello)  		#'北京欢迎你'
print（eval('hello')） 	#'北京欢迎你'
print(eval('北京欢迎你'))  	#报错

# 算数运算符
# +加 -减 *乘 /除  **次方  //整除  %求余
# 关系比较运算符
# >  <  >=  <=  ==  !=
n = int(input('请输入一个数字'))
# False 假  True真
if n >= 60:
    print("及格")
else:
    print("不及格")
# 逻辑运算符
# and  or  not
if n>=0 and n<=150:
    if n>=60:
        print('及格')
    else:
        print('不及格')
else:
    print('数据不正确')

s = input('请输入您的性别')
if s=='男' or s=='女':
    print('是',s,'生')

b = int(input('请输入'))
# 检查 b 是否不等于10
if not(b == 10):
    print(b,'不等于10')

# 位运算
# & | ^ ~ >> <<
# & 按位与运算符  有0即是0
# 5 二进制 0101
# 7 二进制 0111
print(5 & 7)  # 结果为5

# | 按位或运算符  有1即使1
print(5 | 7)  # 结果为7

# ^ 按位异或运算符  相同为0不同为1
print(5 ^ 7)  # 结果为2

# ~ 按位求反运算符  0变1 1变0
print(~5)  # 结果为-6

# 求正数的负数二进制需要按位求反后+1得到
# 例：5 0101
# 按位求反后 1010(十进制中表示-6)
# +1得到 1011(十进制中表示-5)

# 右移运算符  将二进制的位向右移动 移动几位左侧补几位 如果数字为正数左侧补0如果数字为负数左侧补1
print(5 >> 1)  # 结果为2
print(-5 >> 1)  # 结果为-3
# 左移运算符  将二进制的位向左移动 移动几位右侧补几位 无论数字正负都补0
print(5 << 1) # 结果为10

# 复合赋值运算符
# = += -= *= /= **= //= %=
n = 1

n += 1  # 结果为2
n = n + 2  # 结果为4

# 三目运算符  替代一些简易的判断
n = int(input("请输入一个成绩"))

if n >= 60:
    print("及格")
else:
    print("不及格")

print("及格" if n >= 60 else "不及格")


选择结构也称分支结构，是按照条件判断执行不同的代码段
if  表达式:   ------>  语句块2
          |	   Fasle     
          | True
      语句块1

执行流程：如果表达式值为True ,就执行代码语句块1，如果表达式值为False就跳过语句块1，继续执行后面的代码语句块2

注意事项 if语句后所写的语句块必须有缩进才满足语法需要python中非常注重写作格式 
例如：x=input()
if x:   #在python中一切皆对象，每一个对象都有一个布尔值，而非空字符串的布尔值为True,空字符串的布尔值为False
      print('x不是空字符串')	#x不是空字符串
else:
      print:('x是空字符串')	#x是空字符串

if x:   			#报错
print('x不是空字符串')	
else:
print:('x是空字符串')	


模式匹配功能自 Python 3.10 开始引入，通过 match 和 case 关键字实现
下面是 Python 模式匹配的基本用法和一些示例：
score = input("请输入成绩等级：")
match score:
    case 'A':
        print('优秀')
    case 'B':
        print('良好')
    case 'C':
        print('中等')
    case 'D':
        print('及格')
    case 'E':
        print('不及格')
    case _:
        print('什么也不是')
通过用户的输入以及case后的值来判定是否相等，如匹配相等则执行对应的代码块如果都未匹配成功则与 '_'下划线通配符匹配并执行相应代码块
在模式匹配中case后方所跟入的代码内容可以是其他类型数据例如：列表、元组、字典以及类实例，也可以是一句表达式
例如：x = eval(input())
match x:
    case x if x > 0:
        print(x, '大于0')
    case x if x < 0:
        print(x,'小于0')
    case 0:
        print(x)

注意事项 match语句后所写的语句块必须有缩进才满足语法需要python中非常注重写作格式
 
score = input("请输入成绩等级：")
match score:
case 'A':			#报错
        print('优秀')
    case 'B':
        print('良好')
    case 'C':
        print('中等')
    case 'D':
        print('及格')
    case 'E':
        print('不及格')
    case _:
        print('什么也不是')


循环结构
在Python中循环结构分为两类，一类是遍历循环结构for，一类是无限循环结构while
遍历循环for的语句结构：
for 循环变量 in 遍历对象: 
语句块1

例如：
for i in 'hello':
      print(i)		#结果为 hello

#range()函数，Python中内置函数，产生一个[n,m]的整数序列，包含n,但不包含m
for i in range(1,11):
      print(i)		#结果为1,2,3,4,5,6,7,8,9,10 


for...else...结构：  for循环再以非正常的情况下中断则执行else语句中的语句块2
for 循环变量 in 遍历对象:
      语句块1
else:
      语句块2
 
例如：s=0
for i in range(1,11):
      s+=i
else:
      print('1-10之间的累加和为:',s)

无限循环while的语句结构：
while 表达式：
      语句块
例如：
answer = input("今天上课嘛？y/n")
while answer == 'y':
    print('上课')
    answer = input('今天上课吗？y/n')

# 1-100之间的累加和
s = 0  # 存储累加和
i = 1  # 初始化变量
while i <= 100:  # 条件判断
    s += i  # 语句块
    i += 1  # 改变循环变量
print('1-100之间的累加和', s)

while....else...结构：
while 表达式：
      语句块1
else:
      语句块2
例如： 
while i <= 100:  # 条件判断
    s += i  # 语句块
    i += 1  # 改变循环变量
else:
      print('1-100之间的累加和', s)


while示例模拟用户登录
# 初始化循环变量
i = 0
while i < 3:  # 条件判断
    # 语句块
    user_name = input("Enter your name: ")
    pwd = input("Enter your password: ")
    # 登录操作 判断用户的输入
    if user_name == 'abc' and pwd == '123':
        print('系统登录')
        # 判断成功后执行对应代码块 更改循环变量使得退出循环
        i = 10
    else:
        if i < 2:
            print('用户或密码不正确,您还有', 2 - i, '次机会')
        i += 1;  # 改变循环变量

# 单分支判断
if (i == 3): #当用户名和密码输入三次不正确是，执行对应代码块
    print("三次均错误")



程序跳转语句break用于跳出循环结构，通常与if一起搭配使用

语法结构
while 表达式1:
      语句块
      if 表达式2:
          break

例如：
s = 0  # 储存累加和
i = 1  # 初始化变量
while i <= 11:  # 条件判断
    # 语句块
    s += i;
    if s > 20:
        print('累加和大于20的当前数是', i)
        break
    # 改变变量
    i += 1

改写whilewhile示例模拟用户登录
# 初始化循环变量
i = 0
while i < 3:  # 条件判断
    # 语句块
    user_name = input("Enter your name: ")
    pwd = input("Enter your password: ")
    # 登录操作 判断用户的输入
    if user_name == 'abc' and pwd == '123':
        print('系统登录')
        # 判断成功后执行对应代码块 break使得退出循环
        break 
    else:
        if i < 2:
            print('用户或密码不正确,您还有', 2 - i, '次机会')
        i += 1;  # 改变循环变量

else: # while... else
    print('三次均输入错误！')

for 循环的break使用方式示例：
for i in 'hello':
    if i == 'e':
        break
    print(i)

for i in range(0,3):
    # 语句块
    user_name = input("Enter your name: ")
    pwd = input("Enter your password: ")
    # 登录操作 判断用户的输入
    if user_name == 'abc' and pwd == '123':
        print(f"Welcome back,{user_name}!")
        break
    else:
        if i < 2:
            print('用户或密码不正确,您还有', 2 - i, '次机会')
else:
    print("三次输入错误！！！")
 



程序跳转语句continue用于跳过本次循环继续执行后续代码，通常与if一起搭配使用

语法结构
while 表达式1:
      语句块
      if 表达式2:
          continue
while循环示例：
s = 0
i = 1  # 初始化变量
while i <= 100:  # 条件判断
    # 语句块
    if i % 2 == 1:  # 奇数
        i += 1
        continue  # 不再执行这次循环的后续代码
    # 累加求和
    s += i
    # 更改变量
    i += 1
print('1-100之间的偶数和为：',s)

for循环示例：
s = 0
for i in range(101):
    if i % 2 == 1:
        continue
    s += i
print('1-100之间的偶数和是：',s)   

空语句pass
pass是python中的保留字
在语法结构上只起到占位作用，为了使语法结构完整不报错
一般可用于if、for、while、函数的定义、类的定义中
示例：
if True：
    pass
while True:
     pass
for i in range(10):
      pass


序列和索引的概念

序列是一个用于存储多个值的连续空间，每个值都对应一个整数的变化，称为索引
索引在python中有两种表现形式：1、正向递增索引 2、反向递减索引

# 正向递增
s = 'hello world'
for i in range(0, len(s)):
    print(i, s[i], end='\t\t')

# 反向索引
s = 'hello world'
for i in range(-10, 0):
    print(i, s[i], end='\t\t')

切片操作
序列[start: end: step]

start 起始 默认为0 
end 结束  默认为序列长度-1
step 步长  默认为1

print(s[0:5:2])  # 索引从0开始，到5结束（不包含5）步长为2
print(s[:5:1])  # 省略开始位置，start默认从0开始
print(s[:5:])  # 省略开始位置start,省略步长step
print(s[0::1])  # 省略结束位置,默认到序列的最后一个元素
print(s[5::])
print(s[5:])  # 11行代码与12行代码功能相同，省略了结束，省略了步长
print(s[0:5:2])  # 更改步长为2
print(s[::2])  # 省略开始位置,省略结束位置，只写步长
print(s[::-1])  # 步长为负数
print(s[-1:-11:-1])  # 与上一句结果相同

序列的常见操作
x in s 		如果x是s的元素，结果为True，否则结果为False
x not in s 		如果x不是s的元素，结果为True，否则结果为False
len(s)		序列s中元素的个数（即序列的长度）
max(s)		序列s中元素的最大值
min(s)		序列s中元素的最小值
s.index(x)		序列s中第一次出现元素x的位置
s.conut(x)		序列s中出现x的总次数

示例：
s = 'hello'
s2 = 'world'

print(s + s2)  # 序列的相加操作

print(s * 10)  # 序列的相乘操作

s = 'helloworld'
print('e在helloworld中存在嘛？', ('e' in s))  # in的使用

print('e在helloworld中不存在嘛？', ('e' not in s))  # in的使用

# 内置函数的使用
print('len():', len(s))  #求字符串长度
print('max():', max(s))
print('min():', min(s))

# 序列对象的方法，使用序列名称加.调用
print('s.index()', s.index('o')) #o在s中第一次出现的索引位置为4
print('s.index()', s.index('v')) #报错，因为找不到v
print('s.count()', s.count('o'))#统计o在字符串s中出现的次数

列表
是指一系列的按特定顺序排列的元素组成
是python 中内置的可变序列
在python中使用[]定义列表，元素与元素之间使用英文的逗号分割
列表中的元素可以是任意的数据类型

列表的创建方式分为两种：
1、使用[]直接创建列表
语法结构为： 列表名 = [value,value,value,value]

2、使用内置函数list()创建列表
语法结构为：列表名 = list(序列)

列表的删除：
语法结构为：del 列表名

示例：
# 直接使用[] 创建列表
lst = ['hello', 'world', 98, 100.5]
print(lst)

# 可以使用内置函数list
lst2 = list('helloworld')
lst3 = list(range(1, 10, 2))
print(lst2)
print(lst3)

# 列表是序列中的一种，对于序列的操作符，运算符，函数等均可以使用
print(lst + lst2 + lst3)
print(lst * 3)
print(len(lst))
print(max(lst))
print(min(lst))

print(lst.count('o'))
print(lst.index('o'))

# 列表的删除操作
lst4 = [1, 2, 3]
print(lst4)
del lst  # 删除
print(lst)  # 报错，已删除

enumerate函数的使用语法结构
示例：
# 使用遍历for循环遍历列表元素
lst = ['hello', 'world', 98, 100.5]
for i in lst:
    print(i)
# 使用for循环，range()函数，len()函数，根据索引进行遍历
for i in range(0,len(lst)):
    print(i,'-->',lst[i])

# 第三种遍历方式，enumearte()函数
for index,item in enumerate(lst):  #index和item是自定义的名称可以改变
    print(index,'-->',item) #index 是序号,不是索引

# 手动修改序号的起始值
for index,item in enumerate(lst,start=1): #start 起始位置可省略
    print(index,'-->',item)

列表的相关操作方法

lst.append(x)		在列表lst最后增加一个元素
lst.insert(index,x)		在列表中第index位置增加一个元素
lst.clear()			清除列表lst中所有元素
lst.pop(index)		将列表lst中第index位置的元素取出，并从列表中将其删除
lst.remove(x)		将列表中出现的第一个元素x删除
lst.reverse(x)		将列表lst中的元素反转
lst.copy()			拷贝列表中的所有元素，生成一个新的列表
示例：
lst = ['hello', 'world', 'python']
print('原列表', lst, id(lst))
# id()表示查看列表在电脑中存储的地址

# 增加元素的操作
lst.append('sql')
print('增加元素之和', lst, id(lst))

# 使用insert(index,x)在指定的index位置上插入元素x
lst.insert(1, 100)
print(lst, id(lst))

# 列表元素的删除操作
lst.remove(100)
print(lst, id(lst))

# 使用pop(index)根据索引元素取出，然后再删除
print(lst.pop(1))
print(lst, id(lst))

# 清除列表中所有的元素clear()
# lst.clear()
# print(lst, id(lst))

# 列表的反向
lst.reverse()
print(lst, id(lst))

# 列表的拷贝，将产生一个新的列表对象
new_lst = lst.copy()
print(lst, id(lst))
print(new_lst, id(new_lst))

# 根据索引进行修改元素
lst[1] = 'mysql'
print(lst, id(lst))




列表排序的两种方式

列表对象的sort方法：
lst.sort(key=None,reverse=False)
key表示排序规则，reverse表示排序方式默认为升序

示例：
lst = [4, 56, 3, 78, 40, 56, 89]
print('原列表', lst)

# 排序,默认是升序
lst.sort()  # 排序是在原列表的基础上进行的，不会产生新的列表对象
print('升序', lst)

# 降序
lst.sort(reverse=True)
print(lst)

lst2 = ['banana', 'apple', 'Cat', 'Orange']
print('原列表', lst2)
# 升序,先拍大写,后排小写
lst2.sort()  # 按照Ascll码进行排序所以分大小写
print('升序：', lst2)

# 降序,先排小写，后排大写
lst2.sort(reverse=True)
print('降序', lst2)

# 忽略大小写进行比较
lst2.sort(key=str.lower) #都设置为小写进行比较
print(lst2)

内置函数sorted
sorted(iterable,key=None,reverse=False) iterable表示要排序的对象
示例：
lst = [4, 56, 3, 78, 40, 56, 89]
print('原列表', lst)

# 排序
asc_lst = sorted(lst)
print('升序', asc_lst)
print('原列表', lst)

# 降序
desc_lst = sorted(lst, reverse=True)
print('降序', desc_lst)
print('原列表', lst)

lst2 = ['banana', 'apple', 'Cat', 'Orange']
print('原列表', lst2)

# 忽略大小写进行排序
new_lst2 = sorted(lst2, key=str.lower)
print('原列表', lst2)
print('排序后的列表', new_lst2)



列表生成式
语法结构：
lst=[expression for item in range]

lst=[expression for item in range if condition]

示例：
import random

lst = [item for item in range(1, 11)]
print(lst)

lst = [item * item for item in range(1, 11)]
print(lst)

lst = [random.randint(1, 100) for _ in range(10)]
print(lst)

# 从列表中选择符合条件的元素组成新的列表
lst = [i for i in range(100) if i % 2 == 0]
print(lst)

二维列表
示例：
# 创建二维列表
lst = [
    ['城市', '环比', '同比'],
    ['北京', 102, 103],
    ['上海', 104, 504],
    ['深圳', 100, 39]
]
print(lst)

二维列表的遍历

for row in 二维列表:
       for item in row:
	pass

示例：
# 遍历二维列表使用双层for循环
for row in lst:  # 行
    for item in row:  # 列
        print(item, end='\t')
    print()  # 换行
    
# 列表生成式生成一个4行5列的二维列表
lst2 = [[j for j in range(5)] for i in range(4)]
print(lst)


元组是python中内置的不可变序列
在python中使用()定义元组，元素与元素之间使用英文的逗号分隔
元组中只有一个元素的时候，逗号也不能省略

元组的创建方式两种
使用()直接创建元组
语法结构：
元组名 = (element1,element2,element3,.....)
示例：
# 使用小括号创建元组
t = ('hello', [10, 20, 30], 'python', 'world')
print(t)

# 虽然使用小括号但是未写,逗号 python则认为这是个元素不是一个元组
t = (100)
print(t,type(t))
# 这是用一个元素定义元组的方式，不可省略，逗号
t = (100,)
print(t,type(t))

使用内置函数tuple()从元组
语法格式：
元组名 = tuple(序列)
示例：
# 使用内置函数tuple()创建元组
t = tuple('helloworld')
print(t)

t = tuple([10, 20, 30, 40])
print(t)

操作序列的基本方式对于元组
print('10在元组中是否存在：', (10 in t)) 
print('10在元组中是否不存在：', (10 not in t))
print('最大值：',max(t))
print('最小值',min(t))
print('len():',len(t))
print('t.index():',t.index(10))
print('t.index():',t.index(11)) # 报错
print('t.count()',t.count(10))

删除元组
示例：
del t #删除元组
print(t) #报错
del 元组名

元组的遍历
示例：
t = ('python', 'hello', 'world')
# 根据索引访问元组
print(t[0])
t2 = t[0:3:2]
print(t2)

# 元组的遍历
for item in t:
    print(item)

for i in range(len(t)):
    print(i, t[i])

# 使用enumerate()
for index,item in enumerate(t):
    print(index,'---->',item)

for index,item in enumerate(t,start=11): # 序号从11开始
    print(index,'--->',item)

元组也有列表生成式
示例：
# 使用元组列表生成式可以生成一个列表但不可以直接输出，因为生成的是一个生成器对象需要转换才可以输出
t = (i for i in range(1,4))
print(t)
# t = tuple(t) # 将元组的生成器对象转换为元素显示
# print(t)

# 遍历
# for item in t:
#      print(item)

# __next__()方法 取出生成器对象中的元素
print(t.__next__())
print(t.__next__())
print(t.__next__())

print(tuple(t)) # 取出后对象中的内容既清空了

元组和列表的区别
	元组				列表
	不可变序列			可变序列
无法实现添加、删除、修改元素等操作		append()、insert()、remove()、pop()等方法实现添加和删除列表元素
支持切片访问元素，不支持修改操作		支持切片访问和修改列表中的元素
访问和处理速度快				访问和处理速度慢
可以作为字典的键				不能作为字典的键


字典类型
字典类型是根据一个信息查找另一个信息的方式
构成了"键值对"这种特殊的数据类型, 它表示索引
用的键和对应的值构成的成对关系

字典的创建方式：
第一种使用{}直接创建字典
d={key1:value,key2:value2........}
示例：
d = {10: 'cat', 20: 'dog', 30: 'pet'}
print(d)
d = {10: 'cat', 20: 'dog', 30: 'pet', 20: 'zoo'}
print(d)  # key相同时，value值进行了覆盖


第二种使用内置函数dict()创建字典
语法结构为：
dict(key1=value,key2=value2.....)
1)通过映射函数创建字典
zip(lst1,lst2)
lst1   10     20    30    40
lst2   cat    bar   zoo  pat
结果如：(10,cat)....(40,pat)
示例：
# zip函数
lst1 = [10, 20, 30, 40]
lst2 = ['cat', 'dog', 'pet', 'zoo', 'cat']
zipobj = zip(lst1, lst2)
print(zipobj)  # 打印出生成器对象
# print(list(zipobj))  # [(10,'cat'),(20,'dog'),(30,'pet'),(40,'zoo')]
d = dict(zipobj)
print(d)  # {10: 'cat', 20: 'dog', 30: 'pet', 40: 'zoo'}

# 使用参数常见字典
d = dict(cat=10, dog=20)  # 左侧cat是key,右侧的是value
print(d)

t = (10, 20, 30)
print({t: 10})  # t是key,10是value,元组是可以作为字典中的key

lst = [10, 20, 30]
print({lst: 10})  # 报错 列表无法作为字典的键使用

# 字典属于序列
print('max:', max(d))
print('min', min(d))
print('len', len(d))

# 字典的删除
del d
print(d)

注意字典中的key是无序的，Python3.5及其之前的版本字典的key
在输出时是无序的，但是从Python3.6版本之后Python解释器进行
了处理，所以才会看到输出的顺序与添加的顺序"一致" 

字典元素的取值：
d[key]或d.get(key)
示例：
d = {'hello': 10, 'world': 20, 'python': 30}
#访问字典中的元素
# (1)使用d[key]
print(d['hello'])
# (2)d.get(key)
print(d['hello'])

#二者之间有区别，如果key不存在d[key]报错,get(key)可以指定默认值
# print(d['Java']) #报错
print(d.get('Java')) #None
print(d.get('Java','不存在'))


字典元素的遍历：
1遍历出key与value的元组
for element in d.items():
	pass
示例：
# 字典的遍历
for item in d.items():
    print(item, type(item))  # key=value组成一个元素 ,类型为元组


2分别遍历出key和value
for key,value in d.items():
示例：
# 使用for循环遍历是，分别获取key,value
for key, value in d.items():
    print(key, value)


字典的相关操作方法
d.keys() 		获取所有key数据
d.values()		获取所有的value数据
d.pop(key,default)	key存在获取相应的value,同时删除key-value对，否则获取默认值
d.popitem()	随机从字典中取出一个key-value对，结果为元组类型，同时将该key-value从字典中删除
d.clear()		清空字典中所有的key-value对
示例：
d = {1001: '李梅', 1002: '王华', 1003: '张锋'}
print(d)

# 向字典中添加元素
d[1004] = '张丽丽'
print(d)

# 获取字典中所有的key
keys = d.keys()
print(keys)
print(list(keys))
print(tuple(keys))

# 获取字典中所有的values()
values = d.values()
print(values)
print(list(values))
print(tuple(values))

# 如果将字典中的数据转成key-value的形式，以元组的方式进行展示
lst = list(d.items())
print(lst)

d = dict(lst)
print(d)

# 使用pop函数
print(d.pop(1001))
print(d)

print(d.pop(1008, '不存在'))

# 随机删除
print(d.popitem())
print(d)

# 清空字典中所有的元素
d.clear()
print(d)
# Python中一切皆对象，每个对象都有一个布尔值
print(bool(d))  # 空字典的布尔值为False

字典生成式
d ={key:value for item in range}
示例：
import random

d = {item: random.randint(1, 100) for item in range(4)}
print(d)
d = {item: random.randint(1, 100) for item in range(8) if item % 2 == 0}
print(d)

d={key:value for key,value in zip(lst1,lst2)}
示例：

# 创建两个列表
lst = [1001, 1002, 1003]
lst2 = ['陈梅梅', '王一一', '李丽丽']
d = {item: index for item, index in zip(lst, lst2)}
print(d)




集合类型
python中的集合和数学中的集合的概念一致
Python中的集合是一个无序的不重复元素序列
集合中只能存储不可变数据类型
在Python中定义集合也使用{}
与列表、字典一样都属于Python中的可变数据类型

集合的创建方式有两种
1.使用{}直接创建集合
语法结构：
s = {element1,element2.....}
示例： 
# {}直接创建集合
s = {10, 20, 30, 40}
print(s, type(s))
# 集合只能存储不可变数据类型
# s = {[10, 20], [30, 40]}  # 报错 列表是可变数据类型不能用于集合的创建

2.使用内置函数set()创建集合
语法结构：
s=set(可迭代对象)
示例：
# 使用set()创建集合
s = set()  # 空集合的布尔值是False
print(s)
s = {}  # 创建的是字典
print(s, type(s))

s = set('helloworld')
print(s)

s2 = set([10, 20, 30])
print(s2,type(s2))

s3 = set(range(1, 10))
print(s3,type(s3))

# 集合属于序列中的一种
print('max():', max(s3))
print('min():', min(s3))
print('len():', len(s3))

print('9在集合中存在吗？', 9 in s3)
print('9在集合中不存在吗？', 9 not in s3)

删除集合
示例：
del 集合名
del s, s2, s3
print(s)


集合类型的操作符

交集：A&B
并集：A|B
差集：A-B
补集：A^B

示例：
A = {10, 20, 30, 40, 50}
B = {30, 50, 88, 76, 20}
# 交集
print(A & B) #{50, 20, 30}

# 并集
print(A | B)#{40, 10, 76, 50, 20, 88, 30}

# 差集
print(A - B)#{40, 10}

# 补集
print(A ^ B)#{10, 88, 40, 76}

集合的相关操作方法
s.add(x)			如果x不在集合s中，则将x添加到集合s中间
s.ramove(x)		如果x在集合中，将其删除，如果不在集合中，程序报错
s.clear()			清除集合中所有元素
s.pop()			随机将集合中的一个元素取出，并在集合中删除此元素

示例：
# 向集合中添加元素
A.add(100)
print(A)
A.add(101)
print(A)
A.add(102)
print(A)
# 删除元素
A.remove(100)
print(A)
# 清空元素中所有元素
A.clear()
print(A)
# 取出一个随机的元素并删除
l = A.pop()
l1 = A.pop()
l2 = A.pop()
l3 = A.pop()
print(l)
print(l1)
print(l2)
print(l3)
print(A)

# 集合的遍历操作
for i in A:
    print(i)

# 使用enumerate()函数
for index, item in enumerate(A):
    print(index, item)

# 集合生成式
s = {i for i in range(10)}
print(s)

s = {i for i in range(1, 10) if i % 2 == 0}
print(s)

列表、元组、字典、集合的区别：

数据类型		序列类型		元素是否可重复	是否有序		定义符号
列表list		可变序列		可重复		有序		[]
元组tuple		不可变序列	可重复		有序		()
字典dict		可变序列		Key不可重复	无序		{key:value}
				Value可重复	
集合set		可变序列		不可重复		无序		{}

Python3.11新特性
1、结构模式匹配：
语法结构：
match data:
      case {}:
          pass
      case []:
          pass
      case ():
          pass
      case _:
          pass
示例：
data = eval(input('请输入要匹配的数据：'))
match data:
    case {'name': tom}:
        print('字典')
    case [10, 20, 30]:
        print('列表')
    case (10, 20, 30):
        print('元组')
    case _:
        print('其他数据类型')

2、字典合并运算符
示例：
d1 = {'a': 10, 'b': 20}
d2 = {'c': 30, 'd': 40, 'e': 50}
d12 = d1 | d2  # 合并字典
print(d12)

3、同步迭代
示例：
fruits = {'apple', 'orange', 'pear', 'grape'}  # 用{}集合来定义数据内容是无序的，
                                                	# 可以换成列表成为有序的
counts = [10, 3, 4, 5]
print(type(zip(counts, fruits)))
for f, c in zip(fruits, counts):
    match f, c:
        case 'apple', 10:
            print('Apple')
        case 'orange', 3:
            print('Orange')
        case 'pear', 4:
            print('Pear')
        case 'grape', 5:
            print('Grape')


实战练习：模拟京东购物流程
从键盘录入5个商品信息(1001手机)添加到商品列表中，展示商品信息提示用户选择商品，用户选中的商品添加到购物车中(购物车中的商品要逆序)，用户选中的商品不存在需要有相应提示当用户输入“q”时循环结束，显示购物车中的商品。
示例：
# 创建一个空列表，用于存储入库的商品信息
lst = []
for i in range(5):
    goods = input('请输入商品的编号和商品的名称进行商品入库，每次只能输入一件商品：')
    lst.append(goods)

# 输出所有商品的信息
for item in lst:
    print(item)

# 创建一个空列表，用于存储购物车中的商品
cart = []
while True:
    flag = False  # 代表没有商品的情况
    num = input('请输入要购买的商品编号：')

    # 遍历商品列表，查询一下要购买的商品是否存在
    for item in lst:
        if num == item[0:4]:  # 切片操作，从商品中切出序号
            flag = True  # 表示商品已找到
            cart.append(item)  # 添加到购物车中
            print('商品已成功添加到购物车中')
            break  # 退出循环

    if not flag and num != 'q':  # not flag 等价于 flag == False
        print('商品不存在')

    if num == 'q':
        break  # 退出while循环

print('您购物车选择的商品有：')

for item in cart:
    print(item)

实战练习模拟12306火车票订票流程
假设北京到天津有以下4个车次可供选择，用户选择所要购买的车次，进行购票进站。
示例：
# 创建字典用于存储车票信息，使用车次key,使用其他信息作为value
dict_ticket = {
    'G1569': ['北京南-天津', '18:06', '18:39', '00:33'],
    'G1567': ['北京南-天津', '18:15', '18:49', '00:34'],
    'G8917': ['北京南-天津', '18:20', '19:19', '00:59'],
    'G203': ['北京南-天津', '18:35', '19:09', '00:34']
}
print('车次       出发站-到达站     出发时间    到达时间    历时时长')

# 遍历字典中的元素
for key in dict_ticket.keys():
    print(key, end='   ')  # 结束符为空格不换行
    # 根据key获取出来的值是一个列表
    for item in dict_ticket.get(key):  # 根据key获取值
        print(item, end='\t\t ')
    print()  # 循环结束换行

# 输入用户的购票车次
train_no = input('请输入购买的车次')
# 根据key获取值
info = dict_ticket.get(train_no, '车次不存在')  # info是一个列表类型

# 判断车次是否存在
if info != '车次不存在':
    person = input('请输入乘车人，如果是多位乘车人使用逗号分割：')
    # 获取车次的出发站-到达站，还有出发时间
    print('您已购买了' + train_no + ' ' + info[0] + ' ' + info[1] + '开 请' + person + '尽快换取纸质车票。【铁路客服】')
else:
    print('对不起，您选择的车次不存在')



字符串中的常用方法：
字符串是不可变数据类型
str.lower()		将str字符串全部转成小写字母，结果为一个新的字符串
str.upper()		将str字符串全部转成大写字母，结果为一个新的字符串
str.split(sep=None)		把str按照指定的分隔符sep进行分割，结果为列表类型
str.count(sub)		结果为sub这个字符串在str中出现的次数
str.find(sub)		查询sub这个字符串在str中是否存在，如果不存在结果为-1，如果存在结果为sub首次的索引
str.index(sub)		功能与find()相同，区别在于要查询的字串sub不存在时，程序报错
str.startswith(s)		查询字符串str是否以字串s开头
str.endswith(s)		查询字符串str是否以字串s结尾
str.replace(old,news)	使用news替换字符串s中所有的old字符串，结果是一个新的字符串
str.center(width,fillchar)	字符串str在指定的宽度范围之内居中，可以使用fillchar进行填充
str.join(iter)		在iter中的每个元素的后面都增加一个新的字符串str
str.strip(chars)		从字符串中去掉左侧和右侧chars中列出的字符串
str.lstrip(chars)		从字符串中去掉左侧chars中列出的字符串
str.rstrip(chars)		从字符串中去掉右侧chars中列出的字符串

示例：
s = 'HelloWorlod'

# 大小写的转换
new_s1 = s.lower()
print(s, new_s1)

new_s2 = s.upper()
print(s, new_s2)

# 字符串的分割
e_mail = 'lin@qq.com'
lst = e_mail.split('@')
print('邮箱名:', lst[0], '邮箱服务器域名', lst[1])

# count()计数
print(s.count('o'))  # o在字符串s种出现了几次

# 检索
print(s.find('o'))  # o在字符串s中首次出现的位置
print(s.find('p'))  # -1 没有找到
print(s.rfind('o'))  # 在字符串s中最后一次出现的位置

print(s.index('o'))  # 找寻o字符串在那个位置
print(s.index('p'))  # 报错

# 判断前缀和后缀
print(s.startswith('H'))  # True
print(s.startswith('p'))  # False

print('demo.py'.endswith('py'))  # True
print('demo.txt'.endswith('.txt'))  # txt



s = 'HelloWorlod'
# 字符串的替换
new_str = s.replace('Hello', '你好', 1)  # 最后一个参数是替换次数，默认是全部替换
print(new_str)

# 字符串在指定的宽度范围内居中
print(s.center(20))
print(s.center(20, "*"))

# 去掉字符串左右的空格
s = '      Hello World     '
print(s.strip())
print(s.lstrip())  # 去除字符串左侧的空格
print(s.rstrip())  # 去除字符串右侧的空格

# 去掉指定的字符
s3 = 'dl-Helloworld'
print(s3.strip('ld'))  # 与顺序无关
print(s3.lstrip('ld'))
print(s3.rstrip('dl'))



赋值和表达式
1. 基础赋值
name = 'tom'

2. 序列赋值
a, b = 1, 2     
a, b = (1, 2)
a, b = (1, 2, )
以上3个都是元组赋值，之后的结果中a是1，b是2
元组赋值a, b = 1, 2中，1和2实际上被组成了一个元组
基于元组的不可变性，使得下面的语句是合法的
a, b = b, a   # 含义是交换a和b的值

a, b = [1, 2]
[a, b, c] = (1, 2, 3)   # 注意a，b和c是三个变量可以单独使用
(a, b, c) = 'ABC'       # a的结果是A
(a, b, c) = 'AAAABBBBC' # 直接产生错误，值太多
((a, b), c) = ('SP', 'AM')  # a是S，b是P，c是AM

a, b, c, d = 'SPAM'

3. 扩展序列解包
我们可以在变量名的前面添加一个星号进行通用的匹配。
a, *b = 'SPAM'          # a是S，b是['P', 'A', 'M']
*a, b = 'SPAM'          # a是['S', 'P', 'A']， b = 'M'
a, *b, c = 'SPAM'
扩展序列解包总是会返回一个列表，
a, *b, c = 'SPM'        # b是['P']
a, *b, c = 'SP'         # b是[]

扩展序列解包中是不允许出现多个*的，会直接产生错误
a, *b, c, *d = 'ABCD'   # 直接报错

seq = [1, 2, 3, 4]
*a = seq   # 单独的一个*没有放在元组中会产生错误
*a, = seq  # 但是a在一个元组中，结果就是正确的，a就是[1, 2, 3, 4]


4. 多目标赋值
多目标赋值对于不可变的类型一般没有问题，所以如下的不可变类型没什么问题
a = b = 0
b = b + 1
a, b    # 结果是(0, 1)

但是对于可变类型，就可能出现和其它语言不一致的结果
a = b = []
b.append(42)
a, b    # 结果是([42], [42])

以上内容如果需要a和b彻底分开，只能用传统的赋值方式
a = []
b = []
b.append(42)


5. 复合赋值
绝大多数的运算符都可以产生复合赋值运算
x += y
x >>= y
x = []
x += 'SPAM'
x的结果是['S', 'P', 'A', 'M']，结果不是['SPAM']




Python中的异常处理

Python中常见的异常类型
异常类型
ZeroDivisionError			当除数为0时，引发的异常
IndexError			当索引超出范围所引发的异常
KeyError				字典取值时key不存在的异常
NameError			使用一个没有声明的变量时发生的异常
SyntaxError			Python中的语法错误
ValueError			传入的值错误	
AttributeError			属性或方法不存在的异常
TypeError				类型不合适引发的异常
IndentationError			不正确的缩进引发的异常

示例：
# ZeroDivisionError
# print(10 / 0)

# IndexError
# lst = [10, 20, 30, 40]
# print(lst[4])

# KeyError
# d = {'name': 'lin', 'age': 30}
# print(d['gender'])

# NameError
# print(hello)

# SyntaxError
# print('hello)

# ValueError
# print(int('a'))

# AttributeError
# i = 10
# print(i.name)

# TypeError
# print('hello' + 123)

# IndentationError
#     print('hello')


try...except的语法结构为:
try:
        可能会抛出异常的代码
except 异常的类型：
       异常处理的代码(报错后执行的代码)
示例：
try:
    num1 = int(input("Enter a number: "))
    num2 = int(input("Enter another number: "))
    result = num1 / num2
    print('结果为:', result)
except ZeroDivisionError:
    print('除数为0')



try....except....except的语法结构为:
try:
        可能会抛出异常的代码
except 异常的类型 A：
       异常处理的代码(报错后执行的代码)
except 异常的类型 B：
       异常处理的代码(报错后执行的代码)
示例：
try:
    num1 = int(input("Enter a number: "))
    num2 = int(input("Enter another number: "))
    result = num1 / num2
    print('结果为:', result)
except ZeroDivisionError:
    print('除数为0')
except ValueError:
    print('不能将字符串转为整数')
except BaseException:
    print('未知异常')


try...except...else的语法结构为:
try:
      可能会抛出异常的代码
except 异常类型:
      异常处理代码(报错后执行的代码)
else:
没有抛异常要执行的代码
示例：
try:
    num1 = int(input("Enter a number: "))
    num2 = int(input("Enter another number: "))
    result = num1 / num2

except ZeroDivisionError:
    print('除数为0')
except ValueError:
    print('不能将字符串转为整数')
except BaseException:
    print('未知异常')
else:
        print('结果为:', result)



try...except...else的语法结构为:
try:
      可能会抛出异常的代码
except 异常类型:
      异常处理代码(报错后执行的代码)
else:
没右抛异常要执行的代码
finally:
无论是否产生异常都要执行的代码
示例：

try:
    num1 = int(input("Enter a number: "))
    num2 = int(input("Enter another number: "))
    result = num1 / num2

except ZeroDivisionError:
    print('除数为0')
except ValueError:
    print('不能将字符串转为整数')
except BaseException:
    print('未知异常')
else:
    print('结果为:', result)
finally:
    print('程序执行结束！！！')

raise 抛出一个异常，从而提醒程序出现异常，程序能够正确的处理这些异常情况
raise 关键字的语法结构为：
raise[Exception 类型(异常描述信息)]
示例：
try:
    gender = input("Enter your gender: ")
    if gender != '男' and gender != '女':
        raise Exception("Invalid gender")
    else:
        print("性别为: " + gender)
except Exception as e:
    print(e)


函数的定义及调用
函数是将一段实现功能的完整代码，使用函数名称进行封装，通过函数名称进行调用以此达到一次编写，多次调用的目的

内置函数：		自定义函数：			函数调用：
输出函数print()		def 函数名称(参数列表)：		函数名(参数列表)
输入函数input()		      函数体
列表定义函数list()		      [return返回值列表]

示例：
def get_sum(num):  # num形式参数
    s = 0
    for i in range(1, num + 1):
        s = s + i
    print(f'1到{num}之间的累加和为：{s}')


# 函数的调用
get_sum(10)  # 1-10之间的累加和     10是实际参数值
get_sum(100)  # 1-100之间的累加和     100是实际参数值
get_sum(1000)  # 1-1000之间的累加和     1000是实际参数值



函数的参数传递

位置参数			关键字参数		默认值参数
是指调用时的参数个数	是在函数调用时，使用	是在函数定义时，直接
和顺序必须与定义的参	“形参名称=值”的方	对形式参数进行赋值
数个数和顺序相同		式进行传参，传递参数	在调用时如果该参数不
			顺序可以与定义时参数	传值，将使用默认值，
			的顺序不同		如果该参数传值，则使
						用传递的值
示例：
def happy_birthday(name, age):
    print('祝' + name + '生日快乐', end='')
    print(str(age) + '生日快乐')


# 调用
# happy_birthday('lin') #TypeError: happy_birthday() missing 1 required positional argument: 'age'

# happy_birthday(18, 'lin')  # TypeError: can only concatenate str (not "int") to str
# 正确调用方式
happy_birthday('lin', 18)

# 关键字传参
happy_birthday(age=18, name='小明')

# happy_birthday(age=18, name1='小明')  # TypeError: happy_birthday() got an unexpected keyword argument 'name1'

happy_birthday('小明', age=18)  # 正常执行，位置参数，也可以使用关键字传参

# happy_birthday(name='小明',18) #SyntaxError: positional argument follows keyword argument
# 位置传参在前，关键字传参在后



def happy_birthday(name='小明', age=18):
    print('祝' + name + '生日快乐', end='')
    print(str(age) + '生日快乐')

# 调用
happy_birthday()  # 不用传参
happy_birthday('小花')  # 位置传参
happy_birthday(age=19)  # 关键字传参，name采用默认值

# happy_birthday(19)  # 19会被赋值给哪个变量讷，如果是用位置传参的方式，19被传给了name

def fun(a,b=20):#a作为位置，参数b默认值参数
    pass

# def fun2(a=20,b): #报错了，语法错误，当位置参数和关键字参数同事存在时位置参数在后会被报错
#     pass

# 当位置参数和关键字参数同事存在的时候，应该遵循位置参数在前，默认参数在后

函数的参数传递
可变参数又分为个数可变的位置参数和个数可变的关键字参数两种，其中个数可变的位置参数是在参数前加一颗星(*para),para形式参数的名称，函数调用时可接受任意个数的实际参数，并放到一个元组中。个数可变的关键字参数是在参数前加两颗星(**para),在函数调用时可接受任意多个“参数=值”形式的参数，并放到一个字典里

示例：
def fun(*para):
    print(type(para))
    for i in para:
        print(i)


# 调用
fun(10, 20, 30, 40)
fun(10)
fun([11, 22, 33, 44])  # 实际上传递的是一个参数，
# 在调用时，参数前加一颗星可将列表进行解包
fun(*[11, 22, 33, 44])


# 个数可变的关键字参数
def fun2(**kwpara):
    print(type(kwpara))
    for key, value in kwpara.items():
        print(key, '----', value)


# 调用
fun2(name='小明', age=18, height=170)  # 关键字参数

d = {'name': '小明', 'age': 18, 'height': 170}
fun2(d)
# TypeError: fun2() takes 0 positional arguments but 1 was given
fun2(**d)



def comprehensive_func(a, b, *args, **kwargs):
    print(f"固定参数: a={a}, b={b}")
    print(f"可变位置参数: {args}")
    print(f"可变关键字参数: {kwargs}")

comprehensive_func(1, 2, 3, 4, 5, name='Alice', age=25)

# *para：接收多个值，打包成元组
# **kwpara：接收多个键值对，打包成字典


函数的返回值
如果函数的运行结果需要在其他函数中使用，那么这个函数就应该被定义为带返回值的函数
函数的运行结果使用return关键字进行返回
return可以出现在函数中的任意一个位置，用于结束函数。
返回值可以是一个值，或多个值，结果返回值是多个，结果是一个原则类型
示例：
# 函数的返回值
def calc(a, b):
    print(a + b)


calc(10, 20)
print(calc(10, 20))  # None


def calc(a, b):
    s = a + b
    return s  # 将s返回给函数的调去处理


print('-' * 10)
get_s = calc(1, 2)  # 存储到变量中

print(get_s)

get_s2 = calc(calc(1, 2), 3)  # 1+2+3 先执行里面的（1，2）结果为3在执行（3，3）
print(get_s2)


# 返回值可以是多个

def get_sum(num):
    s = 0  # 累加和
    odd_sum = 0  # 奇数和
    even_sum = 0  # 偶数和
    for i in range(1, num + 1):
        if i % 2 != 0:  # 奇数
            odd_sum += i
        else:
            even_sum += i
        s += i
    return s, odd_sum, even_sum  # 三个数


result = get_sum(10)
print(type(result))

# 解包赋值
a, b, c = get_sum(10)  # 返回三个值，元组类型

print(a)
print(b)
print(c)



变量的作用域
是指变量起作用的范围，根据范围作用的大小可分为局部变量和全局变量

局部变量
定义：在函数定义出的参数和函数内部定义的变量
作用范围：仅在函数内部，函数执行结束，局部变量的生命周期结束
示例：
def calc(a, b):
    s = a + b
    return s


result = calc(1, 2)
print(result)
# print(a,b,s) # a,b是函数的参数,参数是局部变量,s是函数中定义的变量，局部变量


全局变量
定义：在函数外定义的变量或函数内部使用global关键字修饰的变量
作用范围：整个程序，程序运行结束全局变量的生命周期才结束
示例：
a = 100  # 全局变量


def calc(x, y):
    return a + x + y


print(a)
print(calc(10, 20))
print('-' * 20)


def calc2(x, y):
    a = 200  # 局部变量，局部变量的名称和全局变量的名称相同
    return a + x + y  # 这时的a是局部变量，当全局变量和局部变量名称重复是局部变量的优先级更高


print(calc2(10, 20))  # 230
print(a)  # 100


def calc3(x, y):
    global s  # s是在函数中定义的变量，但是使用了global关键字声明，这个变量s变成了全局变量
    s = 300  # 声明与赋值必须分成两步
    return s + x + y


print(calc3(10, 20))  # 330
print(s)  # 300


匿名函数lambda
是指没有名字的函数，这种函数只能使用一次，一般是在函数的函数体只有一句代码且只有一个返回值使用，可以使用匿名函数来简化
语法结构：
result = lambda 参数列表：表达式
示例：
def calc(a, b):
    return a + b


print(calc(10, 20))

# 匿名函数
s = lambda x, y: x + y  # s表示就是一个匿名函数
print(type(s))
print(s(10, 20))

# 列表的正常取值操作
lst = [10, 20, 30, 40, 50]
for i in range(0, len(lst)):
    print(lst[i])
print()

for i in range(0, len(lst)):
    result = lambda x: x[i]  # 根据索引取值，result类型是function,x是形式参数
    print(result(lst))  # lst是实际参数

#
student_scores = [
    {'name': '陈梅梅', 'score': 98},
    {'name': '王天一', 'score': 95},
    {'name': '张天乐', 'score': 100},
    {'name': '白雪儿', 'score': 65},
]

# 对列表进行排序，排序的规则是字典值的成绩
student_scores.sort(key=lambda x: x['score'], reverse=True)  # 降序
print(student_scores)

递归函数
在一个函数函数体内调用该函数本身，该函数就是递归函数
一个完整的递归操作由两部分组成，一部分是递归调用，一部分是递归终止条件，
一般可使用if-else结构来判断递归的调用和递归的终止

示例：
def fac(n):  # n 的阶乘 N！=N*(N-1)!.....1!=1
    if n == 1:
        return 1
    else:
        return n * fac(n - 1)  # 自己调用自己

import os

def find_file(filename, folder):
    # 遍历文件夹中的所有内容
    for item in os.listdir(folder):
        path = os.path.join(folder, item)  # 构建完整路径
        if os.path.isdir(path):  # 如果是文件夹，递归调用
            result = find_file(filename, path)
            if result:  # 如果在子文件夹中找到了
                return result
        elif item == filename:  # 如果找到了目标文件
            return path  # 返回文件路径
    return None  # 如果没有找到，返回None


print(find_file("def.txt", r"C:\Users\hp\PycharmProjects"))

print(fac(5))

常用的内置函数：
bool(obj)			获取指定对象obj的布尔值
str(obj)			将指定对象obj转成字符串类型
int(x)			将x转成int类型
float(x)			将x转成float类型
list(sequence)		将序列转成列表类型
tuple(sequence)		将序列转成元组类型
set(sequence)		将序列转成集合类型

示例：
print('非空字符串的布尔值', bool("Hello"))  # True
print('空字符串的布尔值', bool(''))
print('空列表的布尔值', bool([]))
print('空列表的布尔值', bool(list()))
print('空元组的布尔值', bool(()))
print('空元组的布尔值', bool(tuple()))
print('空集合的布尔值', bool(set()))
print('空字典的布尔值', bool({}))
print('空字典的布尔值', bool(dict()))

print('非0数值的布尔值', bool(123))
print('整数0的布尔值', bool(0))
print('浮点数0.0的布尔值', bool(0.0))

# 将其他类型转成字符串类型
lst = [10, 20, 30]
print(type(lst), lst)

s = str(lst)
print(type(s), s)

# float 类型和str类型转成int类型

# print(int(98.7)+int('90')) #ValueError: invalid literal for int() with base 10: '98,7'
# 注意事项
# print(int('a')) #ValueError: invalid literal for int() with base 10: '98,7'

print(float(90) + float('3.14'))

s = 'Hello'
print(list(s))

常用的数学函数
abs(x)			获取x的绝对值
divmod(x,y)		获取x和y的商和余数
max(sequence)		获取sequence的最大值
min(sequence)		获取sequence的最小值
sum(iter)			对可迭代对象进行求和运算
pow(x,y)			获取x的y次幂
round(x,d)		对x进行保留d位小数，结果四舍五入
示例：
print('绝对值', abs(100), abs(-100), abs(0))
print('商和余数', divmod(13, 4))
print('最大值', max('hello'))
print('最小值', max([10, 4, 56, 78, 4]))
print('最小值', min('hello'))
print('最小值', min([10, 4, 56, 78, 4]))

print('求和', sum([10, 4, 56, 78, 4]))
print('x的y次幂', pow(2, 3))

# 四舍五入
print(round(3.1415926))  # round函数只有一个参数是，保留整数
print(round(3.9415926))  # 4
print(round(3.1415926, 2))  # 2表示保留小数点后位数
print(round(314.16926, -1))  # 314.0,-1位,个位进行四舍五入
print(round(314.15926, -2))  # 300.0,-2十位进行四舍五入

常见的迭代器函数
sorted(iter)		对可迭代对象进行排序
reversed(sequence)		反转序列生成新的迭代器对象
zip(iter1,iter2)		将iter1和iter2打包4成元组并返回一个可迭代的zip对象
enumerate(iter)		根据iter对象创建一个enumerate对象
all(iter)			判断可迭代对象iter中任何一个对象是False则为False &&
any(iter)			判断可迭代对象iter中任何一个对象是True则为True
next(iter)			获取迭代器下一个元素
filter(function,iter)		通过指定条件过滤序列并返回一个迭代器对象
map(function,iter)		通过函数function对可迭代对象iter的操作返回一个迭代器对象

filter函数和map函数看似一样，但实际对数据的处理不一样filter方法会过滤数据导致生成的迭代器对象与原始可迭代对象数量不一致，map则会产生与原始可迭代对象数量一致的对象

示例：
# 排序
lst = [54, 56, 77, 4, 567, 34]
asc_lst = sorted(lst)
desc_lst = sorted(lst, reverse=True)
print('原列表', lst)
print('升序', asc_lst)
print('降序', desc_lst)

# reversed 反向
new_lst = reversed(lst)
print(type(new_lst))  # <class 'list_reverseiterator'>
print(list(new_lst))

# zip
x = ['a', 'b', 'c', 'd']
y = [10, 20, 30, 40, 50]
zipobj = zip(x, y)
print(type(zipobj))
# print(list(zipobj))

# enumerate
enum = enumerate(y, start=1)
print(type(enum))
print(tuple(enum))

# all
lst2 = [10, 20, '', 30]
print(all(lst2))  # False, 空字符中的布尔值False
print(all(lst))  # True

# any
print(any(lst))  # True

# next
print(next(zipobj))  # ('a',10)
print(next(zipobj))
print(next(zipobj))


# filter
def fun(num):
    return num % 2 == 0


obj = filter(fun, range(10))  # 将range(10),0-9的整数都执行一次fun操作
print(list(obj))


def upper(x):
    return x.upper()


new_lst = ['hello', 'world', 'python']
obj2 = map(upper, new_lst)
print(list(obj2))




文件
文件的概述
存储在计算机的存储设备中的一组数据序列就是文件
不同类型的文件通过后缀名进行区分
文本文件：由于编码格式的不同，所占磁盘空间的字节数不同
二进制文件：没有统一的编码，文件直接由0或1组成，需要使用指定的软件才能打开

python操作文件的步骤
1、打开文件
open(filename,mode,encoding)
2、操作文件
变量名.read()
变量名.write(s)
3、关闭文件
变量名.close()


open(文件名, 模式)
open是一个内置函数，这个内置函数会返回一个引用，这个引用就指向了文件这个对象。

模式：
r	只读，即只能从文件中读取（从文件中输入）
rb	以只读模式打开二进制文件，如图片文件
w	覆盖写模式，文件不存在创建，文件存在则内容覆盖
wb	覆盖写模式写入二进制数据，文件不存在则创建，文件存在则覆盖
a	追加写模式，文件不存在创建，文件存在，则追加文件内容
+	与w/r/a等一同使用，在原功能的基础上增加同时读写功能

myfile = open('myfile.txt', 'w')
myfile.write('hello text file\n')   
myfile.write('中\n')                 
myfile.close()                       # 关闭文件

文件的基本操作
file.read(size)	从文件中读取size个字符或字节，如果没有给定参数，则读取文件中的全部内容
file.readline(size)	读取文件中的一行数据，如果给定参数，则为读取这一行中的四则个字符或字节
file.readlines()	从文件中读取所有内容，结果为列表类型
file.write(s)	将字符串s写入文件
file.writelines(lst)	将内容全部为字符串的列表lst写入文件
file.seek(offset)	改变当前文件操作指针的位置，英文占一个字节，中文gbk编码占两个字节，utf-8编码占3个字节

示例:
open('myfile.txt')    # 结果是<_io.TextIOWrapper name='myfile.txt' mode='r' encoding='UTF-8'> ， 此处r是默认值，
myfile = open('myfile.txt')  # 当open的内容存入一个变量后，这一行是没有输出结果的
myfile.readline()     # readline读取一行


def file_write(s):
    file=open("test.txt","a",encoding="utf-8")
    file.write(s)
    file.write("\n")
    file.close()

def file_read(file,lst):
    f=open(file,"a",encoding="utf-8")
    f.writelines(lst)
    f.close()


file_write("abcTest")
file_write("defTest")
lst=['姓名\t','年龄\t','成绩\n','张三\t','30\t','98']
file_read('c.txt',lst)  


def my_read(filename):
    file=open(filename,'w+',encoding='utf-8')
    file.write('你好啊') #写入完成，文件指针在最后
    #seek 修改文件指针位置
    file.seek(0)
    #读取
    s=file.read()   # 读取全部
    s=file.read(2)  # 你好 2指的是2个字符
    s=file.readline()   # 读取一行数据
    s=file.readline(2)  # 读取一行中的2个字符
    s=file.readlines()  # 读取全部，一行为列表中的一个元素，s是列表类型

    # 读取“好啊”
    file.seek(3) # 3个字符，一个中文占3个字符，utf-8
    s=file.read() # 读取全部
    
    print(type(s),s)



def copy (src,new_path):
    # 文件的复制就是边读边写
    # 打开文件
    file1 = open(src,'rb')
    # 打开目标文件
    file2 = open(new_path,'wb')
    # 开始复制
    s =file1.read() # 读取源文件所有
    file2.write(s) # 向目标文件写入所有

    #关闭
    file2.close()
    file1.close() #先打开的文件后关，后打开的先关

src='./test.png'
new_path='./copy_test.png'
copy(src,new_path)
print('文件复制完毕')




with叫做上下文管理器,在处理文件时，无论是否产生异常，都能保证with语句执行完毕后
关闭已经打开的文件，这个过程是自动的，无需手动操作
语法结构：
with open(....) as file:
	pass
示例：
with open('/Users/peter/myfile.txt') as myfile:
    for line in myfile:
        print(line)


def write_fun():
    with open('abc.txt', 'w',encoding='utf-8') as file:
        file.write('aaabbbccc')


def read_fun():
    with open('abc.txt', 'r',encoding='utf-8') as file:
        print(file.read())

# 复制文件
def copy(src_file, target_file):
    with open(src_file, 'r', encoding='utf-8') as file1:
        with open(target_file, 'w', encoding='utf-8') as file2:
            file2.write(file1.read())


write_fun()
read_fun()
copy('abc.txt', 'copy_abc.txt')




编程思想 面向过程与面向对象

面向过程主要体现在功能上的封装  典型代表由 C语言
面向对象主要体现在属性与行为上的封装 典型代表位 Python Java

面向过程与面向对象的异同点
	面向过程					面向对象
区别：事物比较简单，可以用线性思维去解决	事物比较复杂，使用简单的线性思维无法解决
共同点：面向过程和面向对象都是解决实际问题的一种思维方式
二者相辅相成，并不是对立的
解决复杂问题，通过面向对象方式便于我们从宏观上把握事物之间复杂的关系，方便我们分析整个系统，具体到微观操作仍然使用面向过程方式处理


类与对象
类是怎么来的？
是由N多个对象抽取出"类似"的属性和行为从而归纳总结出来的一种类别


在Python中一切皆对象

字符串对象 --->'hello','world'
整数对象---->10,200,985

自定义数据类型的语法结构为：
class 类名():
       pass
示例：
# 编写一个Person
class Person():
    pass


# 编写一个Car类
class Car():
    pass


创建对象的语法格式为:
对象名 = 类名()
示例：
#创建一个Person类型的对象
person = Person() #person 就是Person类型的对象
car = Car()	#car 就是Car类型的对象

print(type(person))
print(type(car))


类的组成
类属性   --->   直接定义在类中，方法外的变量
实例属性   --->   定义在__init__方法中，使用self打点的变量
实例方法   --->   定义在类中的函数，而且自带参数self
静态方法   --->   使用装饰器@staticmethod修饰的方法
类方法   --->   使用装饰器@classmethod修饰的方法
示例：

class Student:
    # 类属性,定义在类中，方法外的变量
    school = '北京????教育'

    # 初始方法方法
    def __init__(self, xm, age):  # xm,age是方法的参数,局部变量xm,age的作用域是整个__init__方法
        self.name = xm  # =左侧是实例属性，xm是局部变量，将局部变量的值赋值给实例属性self.name
        self.age = age  # 实例的名称和局部变量的名称可以相同

    # 定义在类中的函数称为方法，自带一个参数self
    def show(self):
        print(f'我叫{self.name}, 今年{self.age}岁了')

    # 静态方法
    @staticmethod
    def sm():
        # print(self.name)
        # self.show()
        print('这是一个静态方法，不能调用实例属性，也不能调用实例方法')

    @classmethod
    def cm(cls):  # cls --> class的简写
        # print(self.name)
        # self.show()
        print('这是一个类方法，不能调用实例属性，也不能调用实例方法')


# 创建类的对象
stu = Student('lzx', 30)  # 为什么传了两个参数，因为__init__方法中有两个形参，self是自带的参数，无需手动输入
# 实例属性，使用对象名进行打点调用
print(stu.name, stu.age)
# 类属性，直接使用类名，打点调用
print(Student.school)

# 实例方法，使用对象名称进行调用
stu.show()

# 类方法 @classmethod进行修饰的方法，直接使用类名打点调用
Student.cm()

# 静态方法@staticmethod进行修饰的方法，直接使用类名打点调用
Student.sm()

#使用学生类模板创建多个对象

class Student:
    # 类属性,定义在类中，方法外的变量
    school = '北京????教育'

    # 初始方法方法
    def __init__(self, xm, age):  # xm,age是方法的参数,局部变量xm,age的作用域是整个__init__方法
        self.name = xm  # =左侧是实例属性，xm是局部变量，将局部变量的值赋值给实例属性self.name
        self.age = age  # 实例的名称和局部变量的名称可以相同

    # 定义在类中的函数称为方法，自带一个参数self
    def show(self):
        print(f'我叫{self.name}, 今年{self.age}岁了')


# 根据图纸可以创建出多个对象
stu = Student('小明', 18)
stu2 = Student('小红', 20)
stu3 = Student('小黑', 28)
stu4 = Student('小花', 30)

print(stu)
print(stu2)
print(stu3)
print(stu4)

Student.school = '青鸟教育'

# 将学生对象存储到列表中	
lst = [stu, stu2, stu3, stu4]  # 列表中的元素是Student类型的对象
for item in lst:
    item.show()


动态绑定属性和方法
可以为某个对象绑定独有的方法或属性
class Student:
    # 类属性,定义在类中，方法外的变量
    school = '北京????教育'

    # 初始方法方法
    def __init__(self, xm, age):  # xm,age是方法的参数,局部变量xm,age的作用域是整个__init__方法
        self.name = xm  # =左侧是实例属性，xm是局部变量，将局部变量的值赋值给实例属性self.name
        self.age = age  # 实例的名称和局部变量的名称可以相同

    # 定义在类中的函数称为方法，自带一个参数self
    def show(self):
        print(f'我叫{self.name}, 今年{self.age}岁了')


# 创建两个Student类型的对象

stu = Student('xm', 18)
stud1 = Student('xh', 28)
print(stu.name, stu.age)
print(stud1.name, stud1.age)

# 为stu2动态绑定一个实例属性
stud1.gender = '男'
print(stud1.gender, stud1.age, stud1.name)
# print(stu.gender)  #AttributeError: 'Student' object has no attribute 'gender'
# 动态绑定方法


def introduce():
    print('我是一个普通方法，我被动态绑定成stud1对象的方法')


stud1.fun = introduce  # 函数的一个赋值
# fun就是stud1对象的方法
stud1.fun()  # 调用



面向对象的三大特征
封装   隐藏内部细节，对外提供操作方式
继承 是在函数调用时，使用“形参名称=值”的方式进行传参，传递参数顺序可以与定义时参数的顺序不同
多态 是在函数定义时，直接对形式参数进行赋值，在调用时如果该参数不传值，将使用	默认值如果该参数传值，
则使用传递的值


权限的控制：使用过对属性或方法添加单下划线、双下划线以及首尾双下划线来实现

单下划线开头：以但下划线开头的属性或方法表示protected受保护的成员，这类成员被视为仅供内部使用，允许类本身和子类进行访问，但实际上它可以被外部代码访问

双下划线开头：表示private私有的成员，这类成员只允许定义该属性或方法的类本身进行访问

首尾双下划线： 一般表示特殊方法
示例：
class Student():  # 括号可以省略
    # 首尾双下划线
    def __init__(self, name, age, gender):
        self._name = name  # self.name受保护的，只能本类或者子类调用访问
        self.__age = age  # self.age表示私有的，只有本类调用
        self.gender = gender  # self.gender普通的实例属性，类的内部外部及子类都可以访问

    def _fun1(self):  # 受保护的
        print('子类及本身可以访问')

    def __fun2(self):  # 私有的
        print('只有定义的类可以访问')

    def show(self):  # 普通的实例方法
        self._fun1()  # 类本身访问受保护的方法
        self.__fun2()  # 类本身访问私有方法
        print(self._name)  # 受保护的实例属性
        print(self.__age)  # 私有的实例属性


# 创建一个学生类的对象
stu = Student('xm', 18, '男')

# 类的外部
print(stu._name)
# print(stu.__age) #AttributeError: 'Student' object has no attribute '__age'. Did you mean: '_name'?

# 调用受保护的实例方法
stu._fun1() #子类及本身可以访问

#私有方法
# stu.__fun2() #AttributeError: 'Student' object has no attribute '__fun2'. Did you mean: '_fun1'?

#私有的实例属性和方法是否不能访问？
print(stu._Student__age) # 为什么可以访问？
stu._Student__fun2()

#但是以上这种访问私有属性或方法形式不推荐使用

#内置函数dir可以展示这个对象的所有属性和方法私有方法和私有函数显示为类名加双下划线开头
print(dir(stu))

私有属性的访问及修改的方式推荐使用访问器和修改器
示例：
class Student:
    def __init__(self, name, gender):
        self.name = name
        self.__gender = gender  # self.__gender 是私有的实例属性

    # 使用@property 修改方法，将方法转成属性使用
    @property
    def gender(self):
        return self.__gender

    # 将我们的gender这个属性设置为可写属性
    @gender.setter
    def gender(self, value):
        if value == '男' or value == '女':
            self.__gender = value
        else:
            print('性别有误，已将性别默认调整为男')
            self.__gender = '男'


stu = Student("xm", "男")
print(stu.name, '性别为', stu.gender)  # stu.gender就会去执行stu.gender()
# 尝试修改属性值
# stu.gender = '男'  # AttributeError: property 'gender' of 'Student' object has no setter
stu.gender = '其它'
print(stu.name,'的性别为：',stu.gender)


继承
在Python中一个子类可以继承N多个父类
一个父类也可以拥有N多个子类
如果一个类没有继承任何类，那么这个类默认继承的是object类

继承的语法结构 ：
class 类名(父类1,父类2....父类N):
         pass
示例：
class Person:  # 默认继承了object
    def __init__(self, name, age):
        self.name = name
        self.age = age

    def show(self):
        print(f'大家好，我叫：{self.name},我今年{self.age}岁')


# Student继承Person类
class Student(Person):
    # 编写初始化方法
    def __init__(self, name, age, studNo):
        super().__init__(name, age)  # 调用父类的初始化方法
        self.studNo = studNo


# Doctor继承Person类
class Doctor(Person):
    # 编写初始化方法
    def __init__(self, name, age, department):
        super().__init__(name, age)
        self.department = department


# 创建第一个子类对象
stu = Student('小明', 18, 1)
stu.show()

doc = Doctor('张三', 28, '骨科')
doc.show()


#多父类结构
class FatherA():
    def __init__(self, name):
        self.name = name

    def showA(self):
        print('父类A中的方法')


class FatherB():
    def __init__(self, age):
        self.age = age

    def showB(self):
        print('父类B中的方法')


# 多继承
class Son(FatherA, FatherB):
    def __init__(self, name, age, gender):
        # 需要调用两个父类的初始化方法
        FatherA.__init__(self, name)
        FatherB.__init__(self, age)
        self.gender = gender

    def show(self):
        print(f'我是子类对象，名字为{self.name}，年龄为{self.age},性别为{self.gender}')


son = Son('小明', 18, '男')  # 调用子类中的__init__方法执行
son.showA()
son.showB()


#方法重写
#子类继承了父类就拥有了父类中公有成员和受保护的成员
#父类的方法并不能完全适合子类的需求这个时候子类就可以重写父类的方法
#子类在重新定义父类的方法时，要求方法的名称必须与父类方法的名称相同，在子类重写后的方法中可以通过super().xxx()调用父类中的方法
示例：
class Person:  # 默认继承object
    def __init__(self, name, age):
        self.name = name
        self.age = age

    def show(self):
        print(f'大家好,我叫：{self.name},我今年{self.age}岁')


# Student继承Person类
class Student(Person):
    # 编写初始化方法
    def __init__(self, name, age, stuno):
        super().__init__(name, age)
        self.stuno = stuno

    def show(self):
        super().show()  # 调用父类中的show方法
        print(f'我来自XXX大学,我的学号为:{self.stuno}')


# Doctor继承Person类
class Doctor(Person):
    # 编写初始化方法
    def __init__(self, name, age, department):
        super().__init__(name, age)
        self.department = department

    def show(self):
        #super().show()  # 调用父类中的show方法
        print(f'大家好,我叫{self.name},我今年{self.age}岁,我的工作是{self.department}医生')


# 创建第一个子类对象
stu = Student('小明', 18, '1002')
stu.show()

doctor = Doctor('小花', 28, '骨科')
doctor.show()



多态指的是"多种形态"，即便不知道一个变量所引用的对象到底是
什么类型，仍然通过这个变量调用对象的方法
在程序运行过程中根据变量所引用对象的数据类型，动态决定调用
那个对象中的方法
Python语言的中的多态，根本不关心对象的数据类型，也不关心类之间
是否存在继承关系，之关系对象的行为(方法)。只要不同的类
中有同名的方法，即可实现多态

示例：
class Person:
    def eat(self):
        print('人吃五谷杂粮')


class Cat:
    def eat(self):
        print('猫，吃猫粮')


class Dog:
    def eat(self):
        print('狗，吃骨头')


# 这三个类中都有一个同名的方法，eat
# 编写函数
def fun(obj):  # obj是函数的形式参数，在定义出知道这个形参的数据类型嘛？
    obj.eat()   # 通过变量obj(对象)调用eat方法

#创建三个类的对象
per = Person()
cat = Cat()
dog = Dog()


#调用fun函数
fun(per) #Python中的多态，不关心对象的数据类型，只关心对象是否具有同名方法
fun(cat)
fun(dog)






object类
所有类直接或间接的父类
所有类都拥有object类的属性和方法
object类中特殊的方法	功能描述
_new_()			由系统调用，用于创建对象
_init_()			创建对象时手动调用，用于初始化对象属性值
_str_()			对象的描述，返回值是str类型，默认输出对象的内存地址

示例：
class Person:
    def __init__(self, name, age):
        self.name = name
        self.age = age

    def show(self):
        print(f'大家好，我叫{self.name},我今年{self.age}岁')
    #方法重写
    def __str__(self):
        return f'大家好，这是str方法，我叫{self.name},我今年{self.age}岁'


# 创建Person类的对象
per = Person('流川枫', 20)  # 创建对象的时候会自动调用__init__()方法
print(per)  # 还是内存地址吗？不是，__str__方法中的内容 直接输出对象名，实际上是调用__str__方法
print(per.__str__())  # 手动调用也可以


特殊方法
运算符		特殊方法			功能
+		__add__()			执行加法运算
_		__sub__()			执行减法运算
<,<=,==		__lt__(),__le__(),__eq__()	执行比较运算
>,>=,!=		__gt__(),__ge__(),__ne__()	执行比较运算
*,/		__mul__(),__truediv__()	执行乘法运算
%,//		__mod__(),__floordiv__()	执行取余运算
**		__pow__()			执行幂运算
示例：
a = 10
b = 20
print(dir(a))  # Python中一切皆对象
print(a + b)  # 执行加法运算
print(a.__add__(b))
print(a.__sub__(b))  # 执行减法运算
print(f'{a}<{b}嘛？', a.__lt__(b))
print(f'{a}<={b}嘛？', a.__lt__(b))
print('-' * 40)
print(f'{a}>{b}吗？', a.__gt__(b))
print(f'{a}>={b}吗？', a.__ge__(b))
print(f'{a}!={b}吗？', a.__ne__(b))
print('-' * 40)
print(a.__mul__(b))  # 乘法
print(a.__truediv__(b))  # 除法
print(a.__mod__(b))  # 取余
print(a.__floordiv__(b))  # 整除
print(a.__pow__(2))

特殊属性			功能描述
obj.__dict__		对象的属性字典
obj.__class__		对象所属的类
class.__bases__		类的父类元组
class.__base__		类的父类
class.__mro__		类的层次结构
class.__subclass__()		类的子类列表
示例：
class A:
    pass


class B:
    pass


class C(A, B):
    def __init__(self, name, age):
        self.name = name
        self.age = age


# 创建类的对象
a = A()
b = B()
# 创建C类对象
c = C('小明', 20)
print('对象a的属性字典：', a.__dict__)  # 对象的属性字典
print('对象b的属性字典：', b.__dict__)
print('对象c的属性字典：', c.__dict__)

print('对象a所属的类：', a.__class__)
print('对象b所属的类：', b.__class__)
print('对象c所属的类：', c.__class__)

print('A类的父类元组', A.__bases__)
print('B类的父类元组', B.__bases__)
print('C类的父类元组', C.__bases__)

print('A类的父类', A.__base__)
print('B类的父类', B.__base__)
print('C类的父类', C.__base__)  # A类，如果继承了N多个父类，结果只显示第一个父类

print('A类的层次结构', A.__mro__)
print('B类的层次结构', B.__mro__)
print('C类的层次结构', C.__mro__) # C类继承了A类，B类，间接继承了object类

print('A类的子类列表', A.__subclasses__()) #A类的子类有C类
print('B类的子类列表', B.__subclasses__())
print('C类的子类列表', C.__subclasses__()) # [] 列表


类的深拷贝与浅拷贝
变量的赋值 ：只是形成两个变量，实际还指向同一个对象

浅拷贝： 拷贝时，对象包含的子对象内容不拷贝，因此，
源对象与拷贝对象会引用同一个子对象

深拷贝：使用copy模块的deepcopy函数，递归拷贝对象
中所包含的子对象，源对象和拷贝对象所有子对象也不相同
示例：
class CPU():
    pass


class Disk():
    pass


class Computer():
    def __init__(self, cpu, disk):
        self.cpu = cpu
        self.disk = disk


cpu = CPU()  # 创建一个CPU对象
disk = Disk()  # 创建一个硬盘对象

# 创建一个计算机对象
computer = Computer(cpu, disk)
# 变量(对象)的赋值
computer1 = computer
print(computer, '子对象的内存地址：', computer.cpu, computer.disk)
print(computer1, '子对象的内存地址：', computer1.cpu, computer1.disk)

# 类对象的浅拷贝
import copy
computer2 = copy.copy(computer) #computer2是新产生的对象，compter的子对象，cpu,disk不变
print(computer, '子对象的内存地址：', computer.cpu, computer.disk)
print(computer2, '子对象的内存地址：', computer2.cpu, computer2.disk)

#类对象的深拷贝
computer3 = copy.deepcopy(computer) #computer3是新产生的对象，compter的子对象cpu,disk也会重新创建
print(computer, '子对象的内存地址：', computer.cpu, computer.disk)
print(computer3, '子对象的内存地址：', computer3.cpu, computer3.disk)




模块的简介
在Python中一个后缀名为.py的Python文件就是一个模块
模块中可以定义函数、类等
模块也可以避免函数、类、变量等名称相冲突的问题
模块不仅提高了代码的可维护性，同时还提高了代码的可重用性
再给模块命名的时候要求全部使用小写字母，多个单词之间使用
下划线进行分割
如果自定义模块名称与系统内置模块名称相同，那么再导入时会
优先导入自定义模块

自定义模块
name = '小明'

def info():
    print(f'大家好,我叫{name}')

模块的导入

模块编写完成就可以被其他模块进行调用并使用被调用模块中的功能
import导入方式的语法结构:
import 模块名称 [as 别名]
示例：
#文件aaa.py
name = '小明'

def info():
    print(f'大家好,我叫{name}')

# import ...
import aaa

print(aaa.name)
aaa.info()

import aaa as a

print(a.name)
a.info()

# 同时导入多个模块
import math, time, random, sys


from ... import导入方式的语法结构:
from 模块名称 import 变量/函数/类/*

#文件aaa.py
name = '小明'

def info():
    print(f'大家好,我叫{name}')

#文件ooo.py
name = '小美'
age = 18
def info():
    print(f'大家好,我叫{name},年龄{age}')

# from ... import
from aaa import name  # 导入一个具体变量的名称

print(name)

from aaa import info  # 导入一个具体函数的名称

info()

# 通配符
from aaa import *

print(name)
info()

from aaa import *
from ooo import *
#导入模块中具有同名的变量喝函数，后导入的会将之前的内容覆盖
info()

#如果不行覆盖，则可以使用import
import aaa
import ooo
# 使用模块中的函数或变量是，模块名打点调用
aaa.info()
ooo.info()

Python中的包
包：含有__init__.py文件的文件夹(目录)
可以避免模块名称相冲突的问题

#文件my_baidu.py
def info():
    print('info方法被调用了')


name = '小明'

示例：
import baidu.my_baidu as a  # 包名.模块名 baidu是包名my_baidu是模块名
a.info()

from baidu import my_baidu as b #from 包名import 模块 as别名
b.info()

from baidu.my_baidu import info #from 包名.模块名 import 函数/变量等
info()

from baidu.my_baidu import *  # from 包名.模块名 import *
print(name)
info()


主程序运行
if__name__ == '__main__':
	pass

示例：
#文件 module_a.py
# print('welcome to my module')
# name = '小明'
# print(name)
if __name__ == '__main__':
    print('welcome to my module')
    name = '小明'
    print(name)
#文件 module_b.py
import module_a

Python种的常用内置模块
在安装Python解释器时与解释器一起安装进来的 模块被称为系统内置模块
特被称为标准模块或者标准库

os模块		与操作系统和文件相关操作的模块
re模块		用于Python的字符串种执行正则表达式的模块
random模块	用于产生随机数的模块
json模块		用于对高维数据进行编码和解码的模块
time模块		与时间相关的模块
datetime模块	与日期时间相关的模块，可以方便显示日期并运算

#random模块

random()		产生一个(0.0,1.0)之间的随机小数
randint(a,b)	生成一个[a,b]之间的整数
randrange(m,n,k)	生成一个[m,n]之间步长为k的随机整数
uniform(a,b)	生成一个[a,b]之间的随机小数
choice(seq)	从序列中随机选择一个元素
shuffle(seq)	将序列seq中元素随机排列返回打乱后的序列
示例：
import random

print(random.random())
print(random.randint(1,10))
for i in range(10):
    print(random.randrange(1, 10, 2))  # 随机选取1-10之间间隔为2的值
print(random.uniform(1, 100))

lst = [i for i in range(1, 11)]
print(random.choice(lst))  # 随机选取一个值

random.shuffle(lst)  # 随机数排序
print(lst)


# os模块:
1. 文件和目录操作
os.getcwd()：获取当前工作目录的路径。
os.chdir(path)：改变当前工作目录到指定路径。
os.listdir(path='.')：	列出指定目录中的所有文件和子目录的名称。
os.mkdir(path)：在指定路径创建一个新目录。
os.makedirs(path)：递归创建多级目录。
os.remove(path)：删除指定文件。
os.rmdir(path)：删除指定目录（目录需为空）。
os.removedirs(path)：递归删除多级空目录。
os.rename(src, dst)：重命名文件或目录。
os.path.exists(path)：检查指定路径是否存在。
os.path.isdir(path)：判断指定路径是否为目录。
os.path.isfile(path)：判断指定路径是否为文件。
2. 文件路径操作
os.path.join(path, *paths)：将多个路径组合成一个完整路径。
os.path.split(path)：将路径分割成目录和文件名。
os.path.splitext(path)：分离文件名和扩展名。
os.path.basename(path)：获取文件的名称。
os.path.dirname(path)：获取文件所在的目录。
3. 环境变量操作
os.environ：获取所有环境变量。
os.getenv(key, default=None)：获取指定环境变量的值，如果不存在返回默认值。
os.putenv(key, value)：设置环境变量（部分操作系统可能不支持）。
4. 文件和目录的权限与属性
os.chmod(path, mode)：更改文件的权限。
os.chown(path, uid, gid)：更改文件的所有者和组（仅限Unix系统）。

示例：
import os

# 1. 文件和目录操作

# 获取当前工作目录
print("当前工作目录:", os.getcwd())

# 改变当前工作目录
os.chdir("/tmp")  # 改成你实际存在的目录路径
print("改变后的工作目录:", os.getcwd())

# 列出指定目录中的所有文件和子目录
print("当前目录内容:", os.listdir("."))

# 创建一个新目录
os.mkdir("test_dir")
print("创建目录: test_dir")

# 递归创建多级目录
os.makedirs("test_dir/sub_dir")
print("创建多级目录: test_dir/sub_dir")

# 重命名文件或目录
with open("example.txt", "w") as f:
    f.write("Hello, World!")  # 创建文件以便重命名
os.rename("example.txt", "renamed_example.txt")
print("重命名文件: example.txt -> renamed_example.txt")

# 删除文件
os.remove("renamed_example.txt")
print("删除文件: renamed_example.txt")

# 删除目录（需为空）
os.rmdir("test_dir/sub_dir")
print("删除目录: test_dir/sub_dir")

# 递归删除多级空目录
os.removedirs("test_dir")
print("递归删除多级目录: test_dir")

# 检查指定路径是否存在
print("路径是否存在:", os.path.exists("/tmp"))

# 判断指定路径是否为目录或文件
print("是否为目录:", os.path.isdir("/tmp"))
print("是否为文件:", os.path.isfile("/tmp/some_file"))  # 替换为实际文件名


# 2. 文件路径操作

# 路径组合
path = os.path.join("/tmp", "test_dir", "file.txt")
print("组合后的路径:", path)

# 分离路径中的目录和文件名
print("目录和文件名分离:", os.path.split(path))

# 获取文件名和扩展名
print("文件名和扩展名分离:", os.path.splitext("file.txt"))

# 获取文件名
print("文件名:", os.path.basename(path))

# 获取目录名
print("目录名:", os.path.dirname(path))


# 3. 环境变量操作

# 获取所有环境变量
print("所有环境变量:", os.environ)

# 获取指定环境变量
print("PATH 环境变量:", os.getenv("PATH"))

# 设置环境变量
os.putenv("MY_VAR", "123")
print("新设置的环境变量:", os.getenv("MY_VAR"))


# 4. 文件和目录的权限与属性

# 更改文件的权限
with open("temp_file.txt", "w") as f:
    f.write("Temporary file for chmod")  # 创建文件
os.chmod("temp_file.txt", 0o644)
print("更改文件权限: temp_file.txt")

# 更改文件的所有者和组 (仅在Unix系统上可用)
# os.chown("temp_file.txt", 1000, 1000)  # 需替换为实际用户和组 ID



#time模块
time()		获取当前时间戳
localtime(sec)	获取指定时间戳对应的本地时间的struct_time对象
ctime()		获取当前时间戳对应的易读字符串
strftime()		格式化时间，结果为字符串
strptime()		提取字符串的时间，结果为struct_time对象
sleep(sec)		休眠sec秒

格式化字符串	日期/时间		取值范围
%Y		年份		0001~9999
%m		月份		01~12
%B		月名		January~December
%d		日期		01~31
%A		星期		Monday~Sunday
%H		小时(24小时)	00~23		
%I		小时(12小时)	01~12
%M		分钟		00~59
%S		秒		00~59

示例：
import time

now = time.time()
print(now)

obj = time.localtime()  # struct_time对象
print(obj)

obj2 = time.localtime(60)  # 60秒 1970年1月1日 8时1分0秒
print(obj2)
print(type(obj2))
print('年份', obj2.tm_year)
print('月份', obj2.tm_mon)
print('日期', obj2.tm_mday)
print('时：', obj2.tm_hour)
print('分：', obj2.tm_min)
print('秒：', obj2.tm_sec)
print('星期', obj2.tm_wday)  # [0,6],3表示是星期四，2表示星期三
print('今年的第多少天', obj2.tm_yday)
print(time.ctime())  # 时间戳对应的易读字符串 Wed Oct 25 12:13:19 2023

# 日期时间格式化
print(time.strftime('%Y-%m-%d %H:%M:%S', time.localtime()))
print(time.strftime('%H:%M:%S', time.localtime()))
print('%B月份的名称:', time.strftime('%B', time.localtime()))
print('%A星期的名称:', time.strftime('%A', time.localtime()))

# 字符串转成struct_time
print(time.strptime('2008-08-08', '%Y-%m-%d'))
time.sleep(20)  # 秒
print('helloworld')



#datetime模块
datime.datetime		表示日期时间的类
datime.timedelta		表示时间间隔的类
datetime.date		表示日期的类
datime.time		表示时间的类
datetime.tzinfo		时区相关的类

示例：
from datetime import datetime

dt = datetime.now()
print('当前系统时间为:', dt)

# datetime是一个类，可以手动创建这个类的对象
dt2 = datetime(2028, 8, 8, 20, 0)
print('年:', dt2.year, '月:', dt2.month, '日', dt2.day)
print('时', dt2.hour, '分', dt2.minute, '秒', dt2.second)

# 比较两个datetime类型对象的大小
labor_day = datetime(2028, 5, 1, 0, 0, 0)

national_day = datetime(2028, 10, 1, 0, 0, 0)

print(f'{labor_day}比{national_day}早嘛?{labor_day < national_day}')  # True

# datetime类型与字符串进行转换
nowdt = datetime.now()
nowdt_str = nowdt.strftime('%Y/%m/%d %H:%M:%S')
print('nowdt的数据类型:', type(nowdt), 'nowdt所表示的数据是什么？', nowdt)
print('nowdt_str的数据类型:', type(nowdt_str), 'nowdt_str所表示的数据是什么？', nowdt_str)

# 字符串类型转成datetime类型
str_datetime = '2028年8月8日 20点8分'
dt3 = datetime.strptime(str_datetime, '%Y年%m月%d日 %H点%M分')
print('str_datetime的数据类型:',type(str_datetime),'str_datetime所表示的数据',str_datetime)




import json

# JSON 字符串
json_string = '{"name": "Alice", "age": 25, "city": "New York"}'

# 解析为 Python 对象
python_obj = json.loads(json_string)
print(python_obj)  # {'name': 'Alice', 'age': 25, 'city': 'New York'}
print(type(python_obj))  # <class 'dict'>


import json

# Python 对象
python_obj = {"name": "Bob", "age": 30, "city": "Los Angeles"}

# 转换为 JSON 字符串
json_string = json.dumps(python_obj)
print(json_string)  # {"name": "Bob", "age": 30, "city": "Los Angeles"}
print(type(json_string))  # <class 'str'>


import json

# Python 对象
data = {"name": "Charlie", "age": 28, "city": "Chicago"}

# 将数据写入文件
with open("data.json", "w") as file:
    json.dump(data, file)
print("数据已写入文件 data.json")


import json

# 从文件中读取数据
with open("data.json", "r") as file:
    data_from_file = json.load(file)

print(data_from_file)  # {'name': 'Charlie', 'age': 28, 'city': 'Chicago'}
print(type(data_from_file))  # <class 'dict'>

import json

# Python 对象
python_obj = {"name": "David", "age": 22, "city": "San Francisco"}

# 转换为格式化的 JSON 字符串
json_string = json.dumps(python_obj, indent=4)
print(json_string)

import json

# Python 对象，包含非 ASCII 字符
python_obj = {"name": "张三", "age": 20}

# 默认情况下，非 ASCII 字符会被转换为 Unicode 序列
json_string_default = json.dumps(python_obj)
print(json_string_default)  # {"name": "\u5f20\u4e09", "age": 20}

# 通过 ensure_ascii=False 保留原始字符
json_string_no_ascii = json.dumps(python_obj, ensure_ascii=False)
print(json_string_no_ascii)  # {"name": "张三", "age": 20}


import json

# Python 对象
python_obj = {"age": 40, "name": "Eve", "city": "Seattle"}

# 转换为按键排序的 JSON 字符串
json_string = json.dumps(python_obj, sort_keys=True)
print(json_string)  # {"age": 40, "city": "Seattle", "name": "Eve"}





常用的第三方模块库
被称为requests库，是用于处理HTTP(Hypertext Transfer Protoco超文本传输协议)
请求的第三方库，该库在爬虫程序中应用非常广泛
使用requests库中的get()函数可以打开一个网络请求，并获取一个Response响应对象，
响应结果中的字符串数据可以通过响应对象的text属性获取，响应结果中除了有字符串数据也有二进制，
响应结果中的二进制数据可以通过响应对象的content属性获取
示例：
import requests
import re

url = 'http://www.weather.com.cn/weather1d/101010100.shtml#search'  # 爬虫打开的浏览器上的网页
resp = requests.get(url)  # 打开浏览器并打开网址
resp.encoding = 'utf-8'  # 调整编码格式

# with open('logo.png', 'wb') as f:
#     f.write(resp.content)
# print(resp.text)  # resp响应对象，对象名.属性名  resp.text

city = re.findall('<span class="name">([\u4e00-\u9fa5]*)</span>',resp.text)
weather = re.findall('<span class="weather">([\u4e00-\u9fa5]*)</span>',resp.text)
wd = re.findall('<span class="wd">(.*)</span>',resp.text)
zs = re.findall('<span class="zs">([\u4e00-\u9fa5]*)</span>',resp.text)


lst = []
for a,b,c,d, in zip(city, weather, wd, zs):
    lst.append([a,b,c,d])
print(lst)
for item in lst:
    print(item)


# 爬取百度图标
import requests
url = 'https://www.baidu.com/img/PCtm_d9c8750bed0b3c7d089fa7d55720d6cf.png'
resp = requests.get(url)

# 保存到本地
with open('logo.png', 'wb') as f:
    f.write(resp.content)




常用的第三方模块
openpyxl模块是用于处理Microsoft Ecxcel文件的第三方库
可以对Excel文件中的数据进行写入和读取

函数名称				功能描述
load_wordbook(filename)		打开已存在的表格，结果为工作簿对象
workbook.sheetnames		工作簿对象的sheetnames属性，用于
				获取所有工作表的名称,结果为列表类型
sheet.append(lst)			向工作表中添加一行数据，新数据接在
				工作表已有数据的后面
workbook.save(excelname)		保存工作簿对象
Workbook()			创建新的工作簿对象

示例：
// weather.py文件
import requests
import re


def get_html():
    url = 'http://www.weather.com.cn/weather1d/101010100.shtml#search'  # 爬虫打开的浏览器上的网页
    resp = requests.get(url)  # 打开浏览器并打开网址
    resp.encoding = 'utf-8'  # 调整编码格式
    return resp.text

    # with open('logo.png', 'wb') as f:
    #     f.write(resp.content)
    # print(resp.text)  # resp响应对象，对象名.属性名  resp.text

def parse_html(html_str):
    city = re.findall('<span class="name">([\u4e00-\u9fa5]*)</span>', html_str)
    weather = re.findall('<span class="weather">([\u4e00-\u9fa5]*)</span>', html_str)
    wd = re.findall('<span class="wd">(.*)</span>', html_str)
    zs = re.findall('<span class="zs">([\u4e00-\u9fa5]*)</span>', html_str)

    lst = []
    for a, b, c, d, in zip(city, weather, wd, zs):
        lst.append([a, b, c, d])
    return lst


// 写入天气数据到文件.py文件
import weather
import openpyxl

html = weather.get_html()  # 发请求，得响应结果
lst = weather.parse_html(html)  # 解析数据
# 创建一个新的Excel工作簿
workbook = openpyxl.Workbook()  # 创始对象
# 在Excel文件中创建工作表
sheet = workbook.create_sheet('景区天气')
# 向工作表中添加数据
for item in lst:
    sheet.append(item) #一次添加一行
workbook.save('景区天气.xlsx')

//输出表格的内容.py
import openpyxl

# 打开工作簿
workbook = openpyxl.load_workbook('景区天气.xlsx')
# 选择要操作的工作表
sheet = workbook['景区天气']
# 表格数据是二维列表，先遍历的是行，后遍历是列
lst = []  # 存储是行数据
for row in sheet.rows:
    sublst = []  # 存储单元格数据
    for cell in row:  # cell单元格
        sublst.append(cell.value)
    lst.append(sublst)
for item in lst:
    print(item)


常用的第三方模块
Numpy
是Python数据分析方向和其他库的依赖库，用于处理数组
、矩阵等数据

Pandas是基于Numpy的模块扩展的一个非常重要的数据
分析模块，使用Pandas读取Excel数据更加的方便

Matplotlib是用于数据可视化的模块，使用Matplotlib.pyplot可
以非常方便的绘制饼图、柱形图、折线图等

示例：
import numpy as np
import matplotlib.pyplot as plt  # pip install matplotlib
# 读取图片
n1 = plt.imread('google.jpg')
print(type(n1),n1) # 数组，三维数组，最高维度表示的是图像的高，次高维度表示的是图像的宽，最低维[R,G,B]颜色
plt.imshow(n1)

# 编写一个灰度的公式
n2 = np.array([0,299,0.587,0.114]) # 创建数组
# 将数组n1(RGB)颜色值与数组n2(灰度公式固定值),进行点乘运算
x=np.dot(n1,n2)
#传入数组，显示灰度
plt.imshow(x,cmap='gray')
#显示图像
plt.show()


示例：
import pandas as pd
import matplotlib.pyplot as plt  # pip install matplotlib

# 读取Excel文件
df = pd.read_excel('JD手机销售数据.xlsx')
# print(df)
# 解决中文乱码
plt.rcParams['font.sans-serif'] = ['SimHei']
# 设置画布的大小
plt.figure(figsize=(10, 6))
labels = df['商品名称']
y = df['北京出库销量']
# print(labels)
# print(y)

# 绘制饼图
plt.pie(y, labels=labels, autopct='%1.1f%%')#, startangle=90

# 设置x,y轴刻度
plt.axis('equal')
plt.title('2028年1月北京各手机品牌出库量占比图')
# 显示出来
plt.show()

