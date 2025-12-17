# 构建方法快速参考

## 🚀 5 种构建方式对比

| 方法 | 命令 | 输出位置 | 难度 |
|------|------|----------|------|
| **Gradle** | `./gradlew buildPlugin` | `build/distributions/` | ⭐⭐ |
| **Maven** | `mvn package` | `target/` | ⭐⭐ |
| **手动脚本** | `./build-manual.sh` | `build-manual/dist/` | ⭐ |
| **IDEA DevKit** | Build → Prepare Plugin | 项目根目录 | ⭐ |
| **Ant** | `ant build` | `build/` | ⭐⭐⭐ |

---

## 📦 方法 1: Gradle（推荐）

```bash
# 构建插件
./gradlew buildPlugin

# 输出
build/distributions/idea-image-editor-1.0.0.zip
```

**优点**: 自动依赖管理、官方推荐  
**缺点**: 需要网络下载依赖

---

## 📦 方法 2: Maven

```bash
# 安装 Maven（如果没有）
brew install maven  # macOS
# 或
sudo apt install maven  # Linux

# 构建
mvn clean package

# 输出
target/idea-image-editor-1.0.0.jar
```

**优点**: Java 标准构建工具  
**缺点**: 配置略复杂

---

## 📦 方法 3: 手动脚本（最简单）

```bash
# 一键构建
./build-manual.sh

# 输出
build-manual/dist/idea-image-editor-1.0.0.jar
build-manual/dist/idea-image-editor-1.0.0.zip
```

**优点**: 
- ✅ 不需要 Gradle/Maven
- ✅ 不需要网络
- ✅ 最快速度

**要求**:
- Java 17+
- IntelliJ IDEA 或 Android Studio 已安装

---

## 📦 方法 4: IntelliJ IDEA DevKit

### 步骤

1. **打开项目**
   ```
   File → Open → 选择项目目录
   ```

2. **配置 SDK**
   ```
   File → Project Structure → SDKs
   → + → IntelliJ Platform Plugin SDK
   → 选择 IDEA 安装路径
   ```

3. **构建插件**
   ```
   Build → Prepare Plugin Module For Deployment
   ```

4. **输出**: 项目根目录 `idea-image-editor.jar`

**优点**: 最简单、IDE 集成  
**缺点**: 需要手动配置 SDK

---

## 📦 方法 5: Ant

创建 `build.xml`（见 ALTERNATIVE_BUILD_METHODS.md）

```bash
# 构建
ant build

# 输出
build/idea-image-editor.jar
```

---

## 🎯 推荐方案

### 场景 1: 正式开发
➡️ **使用 Gradle**（当前已配置）
```bash
./gradlew buildPlugin
```

### 场景 2: 快速测试
➡️ **使用手动脚本**
```bash
./build-manual.sh
```

### 场景 3: 不想用 Gradle
➡️ **使用 Maven**
```bash
mvn package
```

### 场景 4: 学习构建过程
➡️ **使用 IDEA DevKit**（可视化）

---

## 📋 安装插件

所有方法构建后，安装方式相同：

```
1. 打开 IntelliJ IDEA / Android Studio
2. Settings/Preferences → Plugins
3. 点击 ⚙️ (齿轮图标)
4. Install Plugin from Disk...
5. 选择构建的 JAR/ZIP 文件
6. 重启 IDE
```

---

## 🐛 故障排除

### Gradle 构建失败？
```bash
# 清理缓存
./gradlew clean

# 强制刷新
./gradlew buildPlugin --refresh-dependencies
```

### 手动构建找不到 IDEA？
```bash
# 设置 IDEA 路径
export IDEA_HOME="/path/to/IntelliJ IDEA.app/Contents"
./build-manual.sh
```

### Maven 下载依赖慢？
```bash
# 使用国内镜像（修改 ~/.m2/settings.xml）
<mirror>
  <id>aliyun</id>
  <url>https://maven.aliyun.com/repository/public</url>
  <mirrorOf>central</mirrorOf>
</mirror>
```

---

## 💡 最佳实践

1. **开发阶段**: 使用 `./gradlew runIde` 快速测试
2. **打包发布**: 使用 `./gradlew buildPlugin` 生成正式版本
3. **应急方案**: 使用 `./build-manual.sh` 不依赖网络构建

---

## 📚 相关文档

- `ALTERNATIVE_BUILD_METHODS.md` - 详细构建方法说明
- `GRADLE_TASKS_EXPLAINED.md` - Gradle 任务详解
- `ANDROID_STUDIO_GUIDE.md` - Android Studio 使用指南
- `QUICKSTART.md` - 快速开始指南

