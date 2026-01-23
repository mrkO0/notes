Langchain



# 1.LangchainSmith



```python
# 创建并进入目录
mkdir ls-observability-quickstart && cd ls-observability-quickstart

# 使用 conda 创建虚拟环境并激活
conda create -n my_ai_env python=3.9 -y
conda activate my_ai_env

# 安装包（conda 或 pip 都可以）
conda install -c conda-forge openai -y
							# 或
pip install -U langsmith openai
# -c conda-forge

# -c 是 --channel 的简写
# conda-forge 是一个社区维护的包仓库
# 很多最新的 AI/数据科学包会先在 conda-forge 上发布
# -y

# 自动回答 "yes" 到所有确认提示
# 包括依赖安装确认、环境变更确认等
# 在脚本中特别有用，避免交互式提示

# 安装最新版本的 LangSmith
conda install -c conda-forge langsmith -y

# langchain
conda install -c conda-forge langchain -y

# langchain-community
conda install -c conda-forge langchain-community -y

# langchain-openai
conda install -c conda-forge langchain-openai -y

# selenium
conda install -c conda-forge selenium -y

```





##  示例：1. Langchain进行agent工具调用，在LangSmith中的信息

![Agent进行工具调用的LangSmith页面](/Users/kq/Library/Application Support/typora-user-images/image-2025101985958271 AM.png)

详细解释每个部分：

## 整体结构分析

### 1. **项目信息**

text

```
# pr-political-interval-60
```



- 这是 LangSmith 中的项目名称
- 通常对应你的应用或实验名称

### 2. **基本信息**

text

```
Name
Input  
Output  
```



- 显示这次跟踪的名称和基本的输入输出信息

### 3. **AgentExecutor 部分**

text

```
AgentExecutor
what is the weather in ... According to the request?  
```



- **AgentExecutor**: 这是 LangChain 中执行 Agent 的主要组件
- 显示用户的问题是："what is the weather in ..."（被截断了）

### 4. **Tag 部分**

text

```
Tag
Where did Harrison w... Based on the project?  
```



- 这可能是另一个测试用例或标签
- 看起来是测试 Harrison 工作地点的查询

## 调用链详细分析（TRACE 部分）

### 主要执行流程：

text

```
TRACE
- [ ] AgentExecutor (总执行器)
  - [x] RunnableSequence 2.15s (主要执行序列，耗时2.15秒)
  - [x] RunnableAssign=age... 0.00s (参数赋值)
  - [x] RunnableParallel<ag... 0.00s (并行处理)
  - [x] RunnableLambda 0.00s (Lambda函数)
  - [x] ChaiPromptTemplate 0.00s (提示模板)
  - [x] deepseek-chat (模型调用)
```



### 工具调用流程：

text

```
Output
- [ ] ToolsAgentOutputParser 0.00s (工具调用输出解析)
  - [x] GetWeather 0.00s (天气工具调用)
  - [x] get_weather 0.00s (实际天气函数执行)
  - [x] RunnableSequence 1.51s (工具调用后的处理序列)
  - [x] RunnableAssign=age... 0.00s
  - [x] RunnableParallel<ag... 0.00s  
  - [x] RunnableLambda 0.00s
  - [x] ChaiPromptTemplate 0.00s
  - [x] deepseek-chat
```



## 关键性能指标

### 时间分析：

- **总耗时**: ~2.15秒
- **模型推理时间**: 主要耗时在 deepseek-chat 调用
- **工具执行时间**: GetWeather 工具执行几乎瞬时（0.00s）

### 工具调用详情：

text

```
GetWeather
- [ ] Feedback Metadata
  - [x] Input: San Francisco
  - [x] Output: It's always sunny in San Francisco!
```



- 工具名称：GetWeather
- 输入参数：San Francisco
- 输出结果：It's always sunny in San Francisco!

## 执行流程总结

1. **用户输入** → "what is the weather in ..."
2. **Agent 决策** → 识别需要调用 GetWeather 工具
3. **工具执行** → get_weather("San Francisco")
4. **结果整合** → 将工具结果整合到最终回答
5. **返回用户** → 生成包含天气信息的回答

## 性能洞察

- ✅ **工具调用高效**: GetWeather 工具执行很快（0.00s）
- ⚠️ **模型推理较慢**: deepseek-chat 调用耗时较长（主要瓶颈）
- ✅ **框架开销低**: LangChain 框架本身开销很小

## 优化建议

1. **模型层面**: 考虑使用更快的模型或优化提示词
2. **缓存策略**: 对常见查询结果进行缓存
3. **异步处理**: 对多个工具调用使用异步执行

---



# Agent

Agents combine language models with tools to create systems that can reason about tasks, decide which tools to use, and iteratively work towards solutions.

一个Agent（普通的，标准的Agent）是单次推理，执行，得到结果。

但并不是说不可以实现迭代，完成更复杂的任务。

## Core Components

### 1. Model(Static model, Dynamic model)

### 2. Tools : 1.Definiting tools 2. Tool error handling 3.Tool use in the ReAct loop ‼️

### 3. System prompt (1. system promot, 2. dynamic system prompt implemented by middleware) 

### 3. Invocation



---

## 1. Structured output

1. `ToolStrategy` uses artificial tool calling to generate structured output. This works with any model that supports tool calling:

```
from pydantic import BaseModel
from langchain.agents import create_agent
from langchain.agents.structured_output import ToolStrategy

class ContactInfo(BaseModel):
    name: str
    email: str
    phone: str

agent = create_agent(
    model="openai:gpt-4o-mini",
    tools=[search_tool],
    response_format=ToolStrategy(ContactInfo)
)

result = agent.invoke({
    "messages": [{"role": "user", "content": "Extract contact info from: John Doe, john@example.com, (555) 123-4567"}]
})

result["structured_response"]
# ContactInfo(name='John Doe', email='john@example.com', phone='(555) 123-4567')
```

LangChain provides strategies for structured output via the  *response_format*  parameter(In this case is ContactInfo).

先尝试使用工具调用完整结果的结构化，如果无法完成再交给llm

2. `ProviderStrategy` uses the model provider’s native structured output generation. This is more reliable but only works with providers that support native structured output (e.g., OpenAI):

无脑交给llm完成结构化输出，前提是llm支持结构化输出。



关于结构化输出的验证，工具驱动、llm驱动两种方式的验证需要自行编写程序完成验证

## 2. Momery



