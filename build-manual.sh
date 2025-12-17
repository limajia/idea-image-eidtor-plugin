#!/bin/bash

##############################################################################
# 手动构建脚本 - 不使用 Gradle
##############################################################################

set -e  # 遇到错误立即退出

# 颜色输出
GREEN='\033[0;32m'
BLUE='\033[0;34m'
RED='\033[0;31m'
NC='\033[0m' # No Color

echo -e "${BLUE}========================================${NC}"
echo -e "${BLUE}  IDEA 图片编辑插件 - 手动构建${NC}"
echo -e "${BLUE}========================================${NC}"

# 配置
PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
SRC_DIR="$PROJECT_DIR/src/main/java"
RESOURCES_DIR="$PROJECT_DIR/src/main/resources"
BUILD_DIR="$PROJECT_DIR/build-manual"
CLASSES_DIR="$BUILD_DIR/classes"
DIST_DIR="$BUILD_DIR/dist"
LIB_DIR="$PROJECT_DIR/lib-manual"

# 检查 Java
echo -e "\n${GREEN}🔍 Checking Java version...${NC}"
if ! command -v javac &> /dev/null; then
    echo -e "${RED}❌ javac not found. Please install Java 17 or higher.${NC}"
    exit 1
fi

JAVA_VERSION=$(javac -version 2>&1 | awk '{print $2}' | cut -d'.' -f1)
echo "Java version: $JAVA_VERSION"

if [ "$JAVA_VERSION" -lt 17 ]; then
    echo -e "${RED}❌ Java 17 or higher is required. Current: $JAVA_VERSION${NC}"
    exit 1
fi

# 检查 IntelliJ IDEA 安装路径
echo -e "\n${GREEN}🔍 Looking for IntelliJ IDEA...${NC}"

IDEA_HOME=""
if [ -d "/Applications/IntelliJ IDEA CE.app/Contents" ]; then
    IDEA_HOME="/Applications/IntelliJ IDEA CE.app/Contents"
elif [ -d "/Applications/IntelliJ IDEA.app/Contents" ]; then
    IDEA_HOME="/Applications/IntelliJ IDEA.app/Contents"
elif [ -d "/Applications/Android Studio.app/Contents" ]; then
    IDEA_HOME="/Applications/Android Studio.app/Contents"
elif [ -d "$HOME/Applications/IntelliJ IDEA CE.app/Contents" ]; then
    IDEA_HOME="$HOME/Applications/IntelliJ IDEA CE.app/Contents"
fi

if [ -z "$IDEA_HOME" ]; then
    echo -e "${RED}❌ IntelliJ IDEA not found in standard locations.${NC}"
    echo "Please set IDEA_HOME environment variable:"
    echo "  export IDEA_HOME=\"/path/to/IntelliJ IDEA.app/Contents\""
    exit 1
fi

echo "Found: $IDEA_HOME"

# 构建 classpath
IDEA_CLASSPATH="$IDEA_HOME/lib/*"
if [ -d "$LIB_DIR" ]; then
    IDEA_CLASSPATH="$IDEA_CLASSPATH:$LIB_DIR/*"
fi

# 清理
echo -e "\n${GREEN}🧹 Cleaning build directory...${NC}"
rm -rf "$BUILD_DIR"
mkdir -p "$CLASSES_DIR"
mkdir -p "$DIST_DIR"

# 编译
echo -e "\n${GREEN}🔨 Compiling Java sources...${NC}"
JAVA_FILES=$(find "$SRC_DIR" -name "*.java")
FILE_COUNT=$(echo "$JAVA_FILES" | wc -l | tr -d ' ')
echo "Found $FILE_COUNT Java files"

javac -source 17 -target 17 \
      -encoding UTF-8 \
      -d "$CLASSES_DIR" \
      -cp "$IDEA_CLASSPATH" \
      $JAVA_FILES

if [ $? -ne 0 ]; then
    echo -e "${RED}❌ Compilation failed!${NC}"
    exit 1
fi

echo -e "${GREEN}✅ Compilation successful${NC}"

# 复制资源文件
echo -e "\n${GREEN}📋 Copying resources...${NC}"
if [ -d "$RESOURCES_DIR" ]; then
    cp -r "$RESOURCES_DIR"/* "$CLASSES_DIR/" 2>/dev/null || true
    echo "Resources copied"
else
    echo "No resources directory found"
fi

# 打包 JAR
echo -e "\n${GREEN}📦 Creating JAR file...${NC}"
cd "$CLASSES_DIR"
JAR_FILE="$DIST_DIR/idea-image-editor-1.0.0.jar"
jar cvf "$JAR_FILE" . > /dev/null 2>&1

if [ $? -eq 0 ]; then
    echo -e "${GREEN}✅ JAR created: $JAR_FILE${NC}"
else
    echo -e "${RED}❌ JAR creation failed!${NC}"
    exit 1
fi

# 显示文件信息
JAR_SIZE=$(du -h "$JAR_FILE" | awk '{print $1}')
echo -e "Size: $JAR_SIZE"

# 验证 JAR 内容
echo -e "\n${GREEN}🔍 Verifying JAR contents...${NC}"
if jar tf "$JAR_FILE" | grep -q "META-INF/plugin.xml"; then
    echo -e "${GREEN}✅ plugin.xml found${NC}"
else
    echo -e "${RED}⚠️  Warning: plugin.xml not found in JAR${NC}"
fi

CLASS_COUNT=$(jar tf "$JAR_FILE" | grep "\.class$" | wc -l | tr -d ' ')
echo "Classes: $CLASS_COUNT"

# 创建分发 ZIP（可选）
echo -e "\n${GREEN}📦 Creating distribution ZIP...${NC}"
cd "$DIST_DIR"
mkdir -p idea-image-editor/lib
cp "$JAR_FILE" idea-image-editor/lib/
zip -r idea-image-editor-1.0.0.zip idea-image-editor/ > /dev/null 2>&1

# 完成
echo -e "\n${BLUE}========================================${NC}"
echo -e "${GREEN}✅ Build completed successfully!${NC}"
echo -e "${BLUE}========================================${NC}"
echo ""
echo "Output files:"
echo "  📄 JAR:  $JAR_FILE"
echo "  📦 ZIP:  $DIST_DIR/idea-image-editor-1.0.0.zip"
echo ""
echo "To install:"
echo "  1. Open IntelliJ IDEA / Android Studio"
echo "  2. Settings → Plugins → ⚙️ → Install Plugin from Disk"
echo "  3. Select: $JAR_FILE"
echo ""
