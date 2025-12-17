# 不使用 Gradle 的插件打包方法

## 📦 5 种替代构建方式

### 方法 1: 使用 Maven 构建 ⭐ 推荐

Maven 是 Gradle 的主要替代方案，同样有 IntelliJ 插件支持。

#### 创建 pom.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.imageEditor</groupId>
    <artifactId>idea-image-editor</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <properties>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <idea.version>2023.1</idea.version>
    </properties>

    <repositories>
        <repository>
            <id>intellij-repository</id>
            <url>https://www.jetbrains.com/intellij-repository/releases</url>
        </repository>
    </repositories>

    <dependencies>
        <!-- IntelliJ SDK -->
        <dependency>
            <groupId>com.jetbrains.intellij.idea</groupId>
            <artifactId>ideaIC</artifactId>
            <version>${idea.version}</version>
            <scope>provided</scope>
        </dependency>

        <!-- Image processing -->
        <dependency>
            <groupId>org.apache.batik</groupId>
            <artifactId>batik-transcoder</artifactId>
            <version>1.17</version>
        </dependency>
        <dependency>
            <groupId>com.twelvemonkeys.imageio</groupId>
            <artifactId>imageio-jpeg</artifactId>
            <version>3.10.1</version>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <!-- 编译插件 -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.11.0</version>
            </plugin>

            <!-- 打包插件 -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-assembly-plugin</artifactId>
                <version>3.6.0</version>
                <configuration>
                    <descriptors>
                        <descriptor>src/main/assembly/plugin-assembly.xml</descriptor>
                    </descriptors>
                </configuration>
                <executions>
                    <execution>
                        <id>make-assembly</id>
                        <phase>package</phase>
                        <goals>
                            <goal>single</goal>
                        </goals>
                    </execution>
                </executions>
            </plugin>
        </plugins>
    </build>
</project>
```

#### 打包命令
```bash
# 编译
mvn compile

# 打包
mvn package

# 输出: target/idea-image-editor-1.0.0.jar
```

---

### 方法 2: 使用 IntelliJ IDEA 自带构建 ⭐⭐ 最简单

直接在 IntelliJ IDEA 中使用 Plugin DevKit。

#### 步骤 1: 配置项目

1. **打开项目**
   ```
   File → Open → 选择项目目录
   ```

2. **添加 Plugin DevKit 支持**
   ```
   File → Project Structure → Project Settings → Modules
   → 右键 → Add → IntelliJ Platform Plugin Module
   ```

3. **配置 SDK**
   ```
   File → Project Structure → Platform Settings → SDKs
   → + → IntelliJ Platform Plugin SDK
   → 选择 IntelliJ IDEA 安装路径
   ```

#### 步骤 2: 构建插件

```
Build → Prepare Plugin Module 'your-module' For Deployment
```

**输出位置**: 项目根目录会生成 `idea-image-editor.jar`

#### 手动打包结构

如果自己打包，结构应该是：
```
idea-image-editor.jar
├── META-INF/
│   └── plugin.xml
├── com/imageEditor/
│   ├── actions/
│   ├── core/
│   ├── editor/
│   ├── ui/
│   └── toolWindow/
└── icons/
    └── imageEditor.png
```

---

### 方法 3: 使用 Ant 构建脚本

创建 `build.xml`：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project name="idea-image-editor" default="build" basedir=".">
    
    <!-- 属性定义 -->
    <property name="src.dir" value="src/main/java"/>
    <property name="resources.dir" value="src/main/resources"/>
    <property name="build.dir" value="build"/>
    <property name="classes.dir" value="${build.dir}/classes"/>
    <property name="jar.file" value="${build.dir}/idea-image-editor.jar"/>
    
    <!-- IntelliJ IDEA 路径 -->
    <property name="idea.home" value="/Applications/IntelliJ IDEA CE.app/Contents"/>
    
    <!-- Classpath -->
    <path id="classpath">
        <fileset dir="${idea.home}/lib">
            <include name="*.jar"/>
        </fileset>
    </path>
    
    <!-- 清理 -->
    <target name="clean">
        <delete dir="${build.dir}"/>
    </target>
    
    <!-- 初始化 -->
    <target name="init">
        <mkdir dir="${classes.dir}"/>
    </target>
    
    <!-- 编译 -->
    <target name="compile" depends="init">
        <javac srcdir="${src.dir}" 
               destdir="${classes.dir}"
               source="17" 
               target="17"
               encoding="UTF-8"
               includeantruntime="false">
            <classpath refid="classpath"/>
        </javac>
    </target>
    
    <!-- 复制资源 -->
    <target name="resources" depends="init">
        <copy todir="${classes.dir}">
            <fileset dir="${resources.dir}"/>
        </copy>
    </target>
    
    <!-- 打包 JAR -->
    <target name="jar" depends="compile,resources">
        <jar destfile="${jar.file}" basedir="${classes.dir}">
            <manifest>
                <attribute name="Created-By" value="Ant Build Script"/>
            </manifest>
        </jar>
    </target>
    
    <!-- 构建 -->
    <target name="build" depends="clean,jar">
        <echo message="Plugin built successfully: ${jar.file}"/>
    </target>
    
</project>
```

#### 运行命令
```bash
# 使用 Ant 构建
ant build

# 输出: build/idea-image-editor.jar
```

---

### 方法 4: 使用命令行手动构建 🔧

完全不依赖构建工具，纯手工打包。

#### 创建构建脚本 `build.sh`

```bash
#!/bin/bash

# 配置
PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
SRC_DIR="$PROJECT_DIR/src/main/java"
RESOURCES_DIR="$PROJECT_DIR/src/main/resources"
BUILD_DIR="$PROJECT_DIR/build-manual"
CLASSES_DIR="$BUILD_DIR/classes"
LIB_DIR="$PROJECT_DIR/lib"

# IntelliJ IDEA 路径（需要根据你的安装路径修改）
IDEA_HOME="/Applications/IntelliJ IDEA CE.app/Contents"
IDEA_LIB="$IDEA_HOME/lib/*:$IDEA_HOME/plugins/java/lib/*"

# 清理
echo "🧹 Cleaning..."
rm -rf "$BUILD_DIR"
mkdir -p "$CLASSES_DIR"

# 下载依赖（如果需要）
echo "📦 Downloading dependencies..."
mkdir -p "$LIB_DIR"
# 可以手动下载 JAR 文件到 lib 目录

# 编译
echo "🔨 Compiling..."
javac -source 17 -target 17 \
      -encoding UTF-8 \
      -d "$CLASSES_DIR" \
      -cp "$IDEA_LIB:$LIB_DIR/*" \
      $(find "$SRC_DIR" -name "*.java")

if [ $? -ne 0 ]; then
    echo "❌ Compilation failed!"
    exit 1
fi

# 复制资源文件
echo "📋 Copying resources..."
cp -r "$RESOURCES_DIR"/* "$CLASSES_DIR/"

# 打包 JAR
echo "📦 Creating JAR..."
cd "$CLASSES_DIR"
jar cvf "$BUILD_DIR/idea-image-editor.jar" *

# 创建 ZIP 分发包
echo "📦 Creating distribution ZIP..."
cd "$BUILD_DIR"
mkdir -p idea-image-editor/lib
mv idea-image-editor.jar idea-image-editor/lib/
zip -r idea-image-editor-1.0.0.zip idea-image-editor/

echo "✅ Build successful!"
echo "📍 Output: $BUILD_DIR/idea-image-editor-1.0.0.zip"
```

#### 使用方法
```bash
chmod +x build.sh
./build.sh
```

---

### 方法 5: 使用 Make

创建 `Makefile`：

```makefile
# 变量定义
SRC_DIR := src/main/java
RESOURCES_DIR := src/main/resources
BUILD_DIR := build-make
CLASSES_DIR := $(BUILD_DIR)/classes
JAR_FILE := $(BUILD_DIR)/idea-image-editor.jar

# IntelliJ IDEA 路径
IDEA_HOME := /Applications/IntelliJ\ IDEA\ CE.app/Contents
CLASSPATH := $(IDEA_HOME)/lib/*

# Java 编译器
JAVAC := javac
JAVAC_FLAGS := -source 17 -target 17 -encoding UTF-8
JAR := jar

# 查找所有 Java 源文件
SOURCES := $(shell find $(SRC_DIR) -name "*.java")

# 默认目标
.PHONY: all
all: clean build

# 清理
.PHONY: clean
clean:
	@echo "🧹 Cleaning..."
	rm -rf $(BUILD_DIR)

# 创建目录
$(CLASSES_DIR):
	mkdir -p $(CLASSES_DIR)

# 编译
.PHONY: compile
compile: $(CLASSES_DIR)
	@echo "🔨 Compiling..."
	$(JAVAC) $(JAVAC_FLAGS) -d $(CLASSES_DIR) -cp "$(CLASSPATH)" $(SOURCES)

# 复制资源
.PHONY: resources
resources: compile
	@echo "📋 Copying resources..."
	cp -r $(RESOURCES_DIR)/* $(CLASSES_DIR)/

# 打包
.PHONY: jar
jar: resources
	@echo "📦 Creating JAR..."
	cd $(CLASSES_DIR) && $(JAR) cvf ../idea-image-editor.jar *

# 构建
.PHONY: build
build: jar
	@echo "✅ Build successful!"
	@echo "📍 Output: $(JAR_FILE)"
```

#### 使用方法
```bash
# 构建
make

# 清理
make clean

# 只编译
make compile
```

---

## 🎯 各方法对比

| 方法 | 难度 | 灵活性 | 推荐度 | 适用场景 |
|------|------|--------|--------|----------|
| Maven | ⭐⭐ | ⭐⭐⭐ | ⭐⭐⭐⭐⭐ | 标准 Java 项目 |
| IDEA DevKit | ⭐ | ⭐⭐ | ⭐⭐⭐⭐ | 快速开发测试 |
| Ant | ⭐⭐⭐ | ⭐⭐⭐⭐ | ⭐⭐⭐ | 自定义构建流程 |
| 手动脚本 | ⭐⭐⭐⭐ | ⭐⭐⭐⭐⭐ | ⭐⭐ | 学习/理解构建过程 |
| Make | ⭐⭐⭐ | ⭐⭐⭐⭐ | ⭐⭐ | Unix/Linux 环境 |

---

## 📝 不同方法的插件结构

### Gradle/Maven 输出（推荐）
```
idea-image-editor-1.0.0.zip
└── idea-image-editor/
    └── lib/
        ├── idea-image-editor-1.0.0.jar
        ├── batik-transcoder-1.17.jar
        └── other-dependencies.jar
```

### 简单 JAR 输出
```
idea-image-editor.jar
├── META-INF/
│   ├── MANIFEST.MF
│   └── plugin.xml
└── com/imageEditor/
    └── [所有类文件]
```

---

## 🚀 实际操作建议

### 推荐方案：Maven

1. **创建 pom.xml** （见上面示例）
2. **运行构建**
   ```bash
   mvn clean package
   ```
3. **安装插件**
   ```
   IDE → Settings → Plugins → Install from Disk
   → 选择 target/idea-image-editor-1.0.0.jar
   ```

### 快速方案：IDEA DevKit

1. 在 IntelliJ IDEA 中打开项目
2. 配置 Plugin SDK
3. Build → Prepare Plugin Module For Deployment

---

## ⚠️ 注意事项

### 1. 依赖管理
手动构建时需要自己管理依赖 JAR 文件：
```bash
# 下载依赖
wget https://repo1.maven.org/maven2/org/apache/batik/batik-transcoder/1.17/batik-transcoder-1.17.jar
```

### 2. plugin.xml 位置
必须在 JAR 包的 `META-INF/plugin.xml`

### 3. 类路径
编译时需要包含 IntelliJ IDEA 的 SDK：
```bash
-cp "/path/to/idea/lib/*"
```

### 4. Java 版本
确保使用 Java 17：
```bash
java -version
javac -version
```

---

## 🎓 学习建议

1. **初学者**: 使用 IntelliJ IDEA DevKit（最简单）
2. **正式项目**: 使用 Maven 或 Gradle（标准化）
3. **学习构建**: 尝试手动脚本（理解原理）
4. **特殊需求**: 使用 Ant/Make（高度定制）

---

## 💡 为什么还是推荐 Gradle/Maven？

虽然有这些替代方案，但 Gradle/Maven 仍然是最佳选择：

✅ **自动依赖管理** - 不需要手动下载 JAR  
✅ **标准化** - 被 JetBrains 官方推荐  
✅ **CI/CD 友好** - 容易集成到自动化流程  
✅ **插件生态** - 有专门的 IntelliJ 插件支持  
✅ **维护性** - 配置清晰，易于维护

---

## 📚 参考资料

- [Maven 构建插件](https://maven.apache.org/guides/introduction/introduction-to-the-lifecycle.html)
- [IntelliJ Plugin DevKit](https://plugins.jetbrains.com/docs/intellij/using-dev-kit.html)
- [Ant 构建工具](https://ant.apache.org/manual/)
- [Make 教程](https://www.gnu.org/software/make/manual/make.html)

---

## 🎉 总结

**是的，完全可以不用 Gradle 构建插件！**

最推荐的替代方案是：
1. **Maven** - 如果你熟悉 Maven
2. **IDEA DevKit** - 如果你只是快速开发测试

其他方式（Ant、Make、手动脚本）适合学习或特殊场景。
