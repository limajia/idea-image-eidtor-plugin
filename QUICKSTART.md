# Quick Start Guide

## 快速开始

### 1. 构建插件

```bash
# 使用 Gradle 构建
./gradlew buildPlugin

# 或者直接运行在 IDE 沙箱中测试
./gradlew runIde
```

### 2. 安装插件

构建完成后，插件会生成在 `build/distributions/` 目录下。

**在 IntelliJ IDEA 中安装：**
1. 打开 Settings/Preferences
2. 选择 Plugins
3. 点击 ⚙️ (齿轮图标)
4. 选择 "Install Plugin from Disk..."
5. 选择生成的 ZIP 文件

### 3. 使用插件

#### 打开图片编辑器
- 在项目视图中双击任何图片文件（PNG, JPG, GIF 等）
- 或右键点击图片 → "Open Image Editor"
- 或使用快捷键 `Ctrl+Alt+I`

#### 主要功能

**基础编辑：**
- 使用工具栏按钮进行旋转、翻转、缩放
- 点击 "Crop" 后用鼠标框选裁剪区域
- 点击 "Resize" 输入新的尺寸

**滤镜调整：**
- 使用右侧滑块调整亮度、对比度、饱和度
- 点击按钮应用模糊、锐化、灰度等效果

**开发者工具：**
- **颜色拾取器**：点击 "Color Picker"，然后在图片上点击取色
- **图标生成器**：点击 "Generate Icons"，选择平台和输出目录
- **Base64 转换**：点击 "Base64 Export"，复制为纯文本、HTML 或 CSS

## 核心代码说明

### 架构概览

```
插件入口 (plugin.xml)
    ↓
FileEditorProvider (ImageEditorProvider)
    ↓
FileEditor (ImageFileEditor)
    ↓
UI Panel (ImageEditorPanel)
    ├── Toolbar (工具栏)
    ├── Canvas (画布)
    └── Control Panel (控制面板)
```

### 关键类说明

1. **ImageEditorProvider.java**
   - 注册图片文件编辑器
   - 判断文件类型是否支持

2. **ImageFileEditor.java**
   - 实现 FileEditor 接口
   - 管理编辑器生命周期

3. **ImageEditorPanel.java**
   - 主 UI 面板
   - 整合工具栏、画布、控制面板

4. **ImageCanvas.java**
   - 图片显示画布
   - 处理缩放、拖拽、裁剪等交互

5. **ImageProcessor.java**
   - 核心图片处理逻辑
   - 提供旋转、翻转、滤镜等功能

6. **ImageState.java**
   - 图片状态管理
   - 实现撤销/重做功能

### 扩展开发

#### 添加新滤镜

在 `ImageProcessor.java` 中添加方法：

```java
public BufferedImage myCustomFilter(BufferedImage image) {
    // 你的滤镜处理逻辑
    return processedImage;
}
```

在 `ImageEditorPanel.java` 中添加按钮：

```java
addButton(panel, "My Filter", e -> applyMyFilter());

private void applyMyFilter() {
    BufferedImage filtered = processor.myCustomFilter(imageState.getCurrentImage());
    imageState.pushState(filtered);
    modified = true;
    canvas.repaint();
}
```

#### 添加新的开发者工具

1. 在 `ui/` 目录创建新对话框类
2. 在 `ImageEditorPanel.createToolsPanel()` 添加按钮
3. 实现工具逻辑

#### 添加右键菜单功能

1. 在 `actions/` 目录创建新 Action 类
2. 在 `plugin.xml` 中注册 Action
3. 实现 `actionPerformed()` 方法

## 常见问题

### Q: 如何修改支持的图片格式？

修改 `ImageEditorProvider.java` 中的 `SUPPORTED_EXTENSIONS` 数组。

### Q: 如何自定义快捷键？

在 `plugin.xml` 的 `<action>` 标签中修改 `<keyboard-shortcut>` 配置。

### Q: 滤镜效果不明显？

调整 `ImageProcessor.java` 中各滤镜方法的参数值。

### Q: 构建失败？

确保：
- Java 17 或更高版本
- 网络连接正常（下载 Gradle 和依赖）
- IntelliJ IDEA SDK 版本匹配

## 技术细节

### 图片处理流程

1. 加载图片 → `ImageProcessor.loadImage()`
2. 显示在画布 → `ImageCanvas.paintComponent()`
3. 应用编辑 → `ImageProcessor.*()` 方法
4. 更新状态 → `ImageState.pushState()`
5. 刷新显示 → `canvas.repaint()`
6. 保存图片 → `ImageProcessor.saveImage()`

### 撤销/重做机制

使用两个栈：
- `undoStack`: 存储历史状态
- `redoStack`: 存储撤销的状态

每次编辑操作调用 `pushState()`，将新状态压入 undoStack。

### 滤镜实现

大多数滤镜使用 Java 的 `BufferedImageOp` 接口：
- `RescaleOp`: 亮度、对比度
- `ConvolveOp`: 模糊、锐化
- 自定义像素遍历: 饱和度调整

## 下一步

1. 添加更多滤镜效果
2. 实现绘图工具（画笔、文本、形状）
3. 添加图层支持
4. 实现批量处理功能
5. 优化性能（大图片处理）

Happy Coding! 🎨
