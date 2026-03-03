## 动手实现 `MiniTomcat` 详细说明

### 第一小问 Java 目录结构见下

```
MiniTomcatV1/
├── MiniTomcatV1.java  
│	# V1 启动入口：监听 8080、接收连接、把连接交给 handler 处理
├── handler/
│   └── MiniCalHandler.java  
│		# 处理单个连接：读取请求 → 解析成 MiniRequest → 计算结果 → 生成 MiniResponse → 写回响应 → 关闭连接
└── http/
    ├── MiniRequestV1.java
    │	# 极简版 Request：封装请求信息，供 MiniCalHandler 读取
    └── MiniResponseV1.java
    │	# 极简版 Response：封装输出流与响应写出方法

```

### 第二小问 Java 目录结构见下

```
MiniTomcatV2/
├── MiniTomcatV2.java
│	# V2 启动入口：监听 8080、接收连接、交给 MiniRequestHandler；同时负责容器初始化
├── handler/
│   └── MiniRequestHandler.java
│	│	# V2 核心分发器：识别静态资源 vs servlet，完成路由与异常码处理
├── http/
│   ├── MiniRequestV2.java
│	│	# 同 V1：封装请求信息
│   └── MiniResponseV2.java
│		# 同 V1：封装响应。V2 需要扩展“状态码/错误页”能力。
└── servlet/
    ├── MiniServlet.java
    │	# 自定义接口类（仿照 Servlet 接口）：定义最小 servlet 
    ├── MiniHttpServlet.java
    │	# 自定义抽象类（仿照 HttpServlet 类）：提供默认 Service 方法实现
    └── MiniCalServlet.java
    │	# 示例业务 servlet：读取参数并返回计算结果

```

### 示例 XML 见下

```XML
<web-app>
  <servlet>
    <servlet-name>CalServlet</servlet-name>
    <servlet-class>xxx.MiniCalServlet</servlet-class>
  </servlet>
  <servlet-mapping>
    <servlet-name>CalServlet</servlet-name>
    <url-pattern>/cal</url-pattern>
  </servlet-mapping>
</web-app>
```

#### 其余内容参见给出的代码

