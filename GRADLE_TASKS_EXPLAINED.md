# Gradle 任务说明

## ❓ `buildPlugin` 在哪里定义？

**答案**：`buildPlugin` **不是在你的项目中定义的**，而是由 Gradle 插件自动提供的。

## 🔍 任务来源

### 1. 插件引入
在 `build.gradle` 中：
```gradle
plugins {
    id 'java'
    id 'org.jetbrains.intellij' version '1.16.1'  // ← 这个插件！
}
```

### 2. 自动注册任务
当你引入 `org.jetbrains.intellij` 插件时，它会自动注册以下任务：

```
📦 org.jetbrains.intellij 插件提供的任务：

核心构建任务：
  buildPlugin              - 构建插件 ZIP 包（用于分发）
  prepareSandbox          - 准备沙箱环境
  buildSearchableOptions  - 构建搜索选项索引

运行和测试：
  runIde                  - 在沙箱 IDE 中运行插件
  runIdeForUiTests        - 运行 UI 测试
  
发布任务：
  publishPlugin           - 发布到 JetBrains Marketplace
  signPlugin              - 签名插件
  
验证任务：
  verifyPlugin            - 验证插件结构和配置
  listProductsReleases    - 列出可用的 IDE 版本
  
配置任务：
  patchPluginXml          - 修补 plugin.xml 元数据
```

### 3. 插件源码位置

这些任务定义在：
- **仓库**: https://github.com/JetBrains/gradle-intellij-plugin
- **主类**: `org.jetbrains.intellij.IntelliJPlugin`
- **任务实现**: `org.jetbrains.intellij.tasks.*`

## 📋 常用任务详解

### buildPlugin
```bash
./gradlew buildPlugin
```
**功能**：
- 编译 Java 代码
- 复制资源文件
- 处理 plugin.xml
- 打包成 ZIP 文件

**输出位置**：
```
build/distributions/idea-image-editor-1.0.0.zip
```

**等价于手动操作**：
```bash
# 1. 编译代码
./gradlew classes

# 2. 准备插件目录
./gradlew prepareSandbox

# 3. 打包
zip -r plugin.zip build/idea-sandbox/plugins/your-plugin
```

### runIde
```bash
./gradlew runIde
```
**功能**：
- 下载指定版本的 IntelliJ IDEA
- 安装插件到沙箱环境
- 启动 IDE 进行测试

**配置来源**：
```gradle
intellij {
    version = '2023.1'  // IDE 版本
    type = 'IC'         // IDE 类型
}
```

### publishPlugin
```bash
./gradlew publishPlugin
```
**功能**：
- 发布到 JetBrains Marketplace
- 需要配置认证 token

**配置方式**：
```gradle
publishPlugin {
    token = System.getenv("PUBLISH_TOKEN")
}
```

### verifyPlugin
```bash
./gradlew verifyPlugin
```
**功能**：
- 检查 plugin.xml 配置
- 验证插件结构
- 检查依赖兼容性

## 🔧 查看所有任务

### 方法一：命令行查看
```bash
# 查看所有任务
./gradlew tasks

# 查看详细信息
./gradlew tasks --all

# 只查看特定组的任务
./gradlew tasks --group intellij
```

### 方法二：IDE 中查看

**在 IntelliJ IDEA / Android Studio 中**：
1. 打开 Gradle 面板（View → Tool Windows → Gradle）
2. 展开项目
3. 展开 Tasks 目录
4. 查看各个分组：
   - build
   - intellij
   - verification
   - 等等

### 方法三：查看任务详情
```bash
./gradlew help --task buildPlugin
```

## 🎯 任务依赖关系

```
buildPlugin
  ├── classes (编译)
  │   ├── compileJava
  │   └── processResources
  ├── prepareSandbox (准备插件)
  │   └── patchPluginXml (修补 XML)
  └── buildSearchableOptions (可选)
```

## 📖 完整任务列表

### Build 任务（标准 Gradle）
```bash
./gradlew build          # 完整构建
./gradlew clean          # 清理
./gradlew assemble       # 组装
./gradlew jar           # 打包 JAR
```

### IntelliJ 特定任务
```bash
./gradlew buildPlugin                 # 构建插件 ZIP
./gradlew runIde                     # 运行 IDE
./gradlew buildSearchableOptions     # 构建搜索选项
./gradlew patchPluginXml             # 修补 plugin.xml
./gradlew prepareSandbox             # 准备沙箱
./gradlew publishPlugin              # 发布插件
./gradlew verifyPlugin               # 验证插件
./gradlew signPlugin                 # 签名插件
./gradlew listProductsReleases       # 列出 IDE 版本
```

### Verification 任务
```bash
./gradlew check          # 运行检查
./gradlew test           # 运行测试
```

## 🛠️ 自定义任务

你也可以在 `build.gradle` 中定义自己的任务：

```gradle
// 自定义任务
task hello {
    doLast {
        println 'Hello, Plugin Development!'
    }
}

// 依赖其他任务
task buildAndRun {
    dependsOn buildPlugin, runIde
}

// 运行
// ./gradlew hello
// ./gradlew buildAndRun
```

## 📚 参考资料

### 官方文档
- **插件主页**: https://github.com/JetBrains/gradle-intellij-plugin
- **任务文档**: https://plugins.jetbrains.com/docs/intellij/tools-gradle-intellij-plugin.html
- **Gradle 文档**: https://docs.gradle.org/

### 源码位置
```
org.jetbrains.intellij:1.16.1
└── src/main/kotlin/org/jetbrains/intellij/
    ├── IntelliJPlugin.kt           # 插件主类
    └── tasks/
        ├── BuildPluginTask.kt      # buildPlugin 实现
        ├── RunIdeTask.kt           # runIde 实现
        ├── PublishPluginTask.kt    # publishPlugin 实现
        └── ...
```

## 💡 常见问题

### Q: 为什么找不到 buildPlugin 任务？

**可能原因**：
1. Gradle 插件未加载成功
2. build.gradle 语法错误
3. Gradle 缓存问题

**解决方法**：
```bash
# 清理缓存
./gradlew clean

# 重新加载
./gradlew tasks --refresh-dependencies
```

### Q: 如何查看任务具体做了什么？

```bash
# 详细输出
./gradlew buildPlugin --info

# 调试模式
./gradlew buildPlugin --debug

# 显示执行的命令
./gradlew buildPlugin --console=verbose
```

### Q: 任务执行失败怎么办？

```bash
# 使用 --stacktrace 查看详细错误
./gradlew buildPlugin --stacktrace

# 使用 --debug 查看所有信息
./gradlew buildPlugin --debug
```

## 🎉 总结

`buildPlugin` 等任务是由 **`org.jetbrains.intellij` Gradle 插件**自动提供的，不需要你手动定义。只要在 `build.gradle` 中引入这个插件，就可以使用所有相关任务。

**记住这个关键点**：
```gradle
plugins {
    id 'org.jetbrains.intellij' version '1.16.1'  // 提供 buildPlugin 等任务
}
```

这就像引入 `java` 插件会提供 `build`、`test` 等任务一样！
