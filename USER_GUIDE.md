# Image Editor Pro - 使用指南

## 🎯 如何使用插件

安装插件后，有多种方式打开和使用图片编辑器。

---

## 📖 使用方法

### 方法 1: 直接双击图片文件 ⭐ 最简单

1. 在 Android Studio 的 **Project** 面板中
2. 找到任意图片文件（支持 PNG, JPG, GIF, BMP, WebP, SVG）
3. **双击图片文件**
4. 会自动打开 **Image Editor** 标签页

```
示例：
Project 面板
└── app/
    └── src/
        └── main/
            └── res/
                └── drawable/
                    └── icon.png  ← 双击这里
```

---

### 方法 2: 右键菜单

1. 在 Project 面板中**右键点击**图片文件
2. 选择 **"Open Image Editor"**
3. 打开编辑器

或者使用其他快捷功能：
- **"Convert Image Format"** - 转换格式
- **"Optimize Image"** - 优化图片
- **"Generate App Icons"** - 生成应用图标

---

### 方法 3: 快捷键

1. 选中图片文件
2. 按 `Ctrl+Alt+I` (Windows/Linux) 或 `Cmd+Alt+I` (Mac)
3. 打开图片编辑器

---

### 方法 4: 主菜单

1. 选中图片文件
2. 顶部菜单：**Image Editor → Open Image Editor**
3. 打开编辑器

---

### 方法 5: Tool Window

1. 右侧边栏点击 **"Image Editor"** 工具窗口
2. 查看插件信息和功能介绍

---

## 🖼️ 编辑器界面说明

打开图片后，你会看到三个主要区域：

```
┌─────────────────────────────────────────────────────────────┐
│  [工具栏]                                                    │
│  Save | Zoom In | Zoom Out | Fit | 100% | Rotate | Flip ... │
├────────────────────────────┬────────────────────────────────┤
│                            │  [图片信息]                     │
│                            │  Size: 512×512                  │
│                            │  Format: PNG                    │
│                            │  File Size: 45 KB               │
│      [画布区域]             │  ────────────────────────────  │
│                            │  [滤镜面板]                     │
│   显示和编辑图片            │  Brightness: ━━●━━━━━━         │
│                            │  Contrast:   ━━━●━━━━━         │
│                            │  Saturation: ━━━━●━━━━         │
│                            │  [Blur] [Sharpen] [Grayscale]  │
│                            │  ────────────────────────────  │
│                            │  [开发者工具]                   │
│                            │  [Color Picker]                │
│                            │  [Generate Icons]              │
│                            │  [Base64 Export]               │
│                            │  [Optimize]                    │
└────────────────────────────┴────────────────────────────────┘
```

---

## 🛠️ 功能详解

### 1️⃣ 基础操作

#### 缩放和查看
- **Zoom In** - 放大图片
- **Zoom Out** - 缩小图片
- **Fit** - 适应窗口大小
- **100%** - 显示实际大小
- **鼠标滚轮** - 按住 `Ctrl/Cmd` + 滚轮缩放
- **拖拽** - 直接拖动图片移动

#### 保存
- **Save** 按钮 - 保存修改到原文件
- ⚠️ 保存会覆盖原文件，建议先备份

---

### 2️⃣ 图片变换

#### 旋转
- **Rotate ↻** - 顺时针旋转 90°
- **Rotate ↺** - 逆时针旋转 90°

#### 翻转
- **Flip H** - 水平翻转
- **Flip V** - 垂直翻转

#### 裁剪
1. 点击 **Crop** 按钮
2. 鼠标在图片上**框选**想要的区域
3. 释放鼠标自动裁剪

#### 调整大小
1. 点击 **Resize** 按钮
2. 输入新的宽度和高度
3. 点击 OK

---

### 3️⃣ 滤镜调整

#### 实时滑块调整
- **Brightness（亮度）** - 拖动滑块 -100 到 +100
- **Contrast（对比度）** - 拖动滑块 -100 到 +100
- **Saturation（饱和度）** - 拖动滑块 -100 到 +100

💡 滑动时实时预览，松开后应用效果

#### 一键滤镜
- **Blur** - 模糊效果
- **Sharpen** - 锐化效果
- **Grayscale** - 转为灰度

---

### 4️⃣ 开发者工具

#### 颜色拾取器 🎨
**使用场景**：从设计稿中提取颜色代码

1. 点击 **"Color Picker"** 按钮
2. 鼠标变成十字光标
3. 在图片上**点击**想要的颜色
4. 弹出对话框显示：
   ```
   Color: #FF5733
   RGB: 255, 87, 51
   ```
5. 复制颜色代码到代码中

**实际例子**：
```xml
<!-- colors.xml -->
<color name="primary">#FF5733</color>
```

---

#### 图标生成器 📱
**使用场景**：一键生成所有尺寸的应用图标

1. 打开你的应用图标源文件（推荐 1024×1024）
2. 点击 **"Generate Icons"** 按钮
3. 选择平台：
   - **Android** - 生成 mdpi, hdpi, xhdpi, xxhdpi, xxxhdpi
   - **iOS** - 生成所有 iOS 图标尺寸
   - **Both** - 同时生成两个平台
4. 选择输出目录（建议选择项目的 `app/src/main/res/`）
5. 点击 **Generate**

**输出结构（Android）**：
```
res/
├── mipmap-mdpi/
│   └── ic_launcher.png (48×48)
├── mipmap-hdpi/
│   └── ic_launcher.png (72×72)
├── mipmap-xhdpi/
│   └── ic_launcher.png (96×96)
├── mipmap-xxhdpi/
│   └── ic_launcher.png (144×144)
└── mipmap-xxxhdpi/
    └── ic_launcher.png (192×192)
```

---

#### Base64 转换器 🔗
**使用场景**：将图片转为 Base64 用于网页或测试

1. 点击 **"Base64 Export"** 按钮
2. 自动生成 Base64 编码
3. 提供三种复制格式：
   - **Copy to Clipboard** - 纯 Base64 字符串
   - **Copy as HTML** - HTML img 标签
     ```html
     <img src="data:image/png;base64,iVBORw0KG..." />
     ```
   - **Copy as CSS** - CSS background-image
     ```css
     background-image: url(data:image/png;base64,iVBORw0KG...);
     ```

---

#### 图片优化 ⚡
**使用场景**：减小图片文件大小

- 点击 **"Optimize"** 按钮
- ⚠️ 目前功能开发中

---

### 5️⃣ 撤销和重做

- **Undo** 按钮 - 撤销上一步操作
- **Redo** 按钮 - 重做上一步操作
- 支持多步撤销/重做

---

### 6️⃣ 右键菜单功能

在 Project 面板中右键点击图片：

#### Convert Image Format（格式转换）
1. 右键点击图片
2. 选择 **"Convert Image Format"**
3. 选择目标格式：PNG, JPEG, GIF, BMP
4. 生成新文件（原文件不变）

**示例**：
```
icon.png  →  转换为 JPEG  →  icon.jpeg
```

#### Generate App Icons（生成图标）
- 直接从右键菜单快速生成图标
- 与编辑器中的功能相同

#### Optimize Image（优化）
- 减小文件大小
- ⚠️ 开发中

---

## 📝 实际使用场景

### 场景 1: 调整应用图标尺寸

```
任务：将 1024×1024 的图标缩小为启动图标

步骤：
1. 双击打开 icon_1024.png
2. 点击 "Resize"
3. 输入 512×512
4. 点击 OK
5. 点击 "Save"
```

---

### 场景 2: 生成 Android 应用图标

```
任务：从设计稿生成所有密度的应用图标

步骤：
1. 准备 1024×1024 源图标
2. 在 Android Studio 中打开
3. 点击 "Generate Icons"
4. 选择 "Android"
5. 输出目录选择：app/src/main/res/
6. 点击 "Generate"
7. 完成！所有密度的图标自动生成
```

---

### 场景 3: 从 UI 设计稿提取颜色

```
任务：获取按钮的精确颜色代码

步骤：
1. 打开 UI 设计稿图片
2. 点击 "Color Picker"
3. 点击按钮颜色位置
4. 复制 HEX 值：#FF5733
5. 粘贴到 colors.xml
```

---

### 场景 4: 优化资源图片

```
任务：将过大的背景图调整合适

步骤：
1. 打开 background.png (3000×2000, 5MB)
2. 点击 "Resize"
3. 输入 1080×720
4. 调整滑块降低 10% 亮度
5. 点击 "Save"
6. 文件变小到 500KB
```

---

### 场景 5: 图片格式转换

```
任务：将 PNG 转为 JPEG 减小大小

步骤：
1. 在 Project 面板右键点击 screenshot.png
2. 选择 "Convert Image Format"
3. 选择 "JPEG"
4. 生成 screenshot.jpeg
5. 删除原 PNG 文件（如需要）
```

---

## ⚠️ 注意事项

### 1. 保存会覆盖原文件
- 点击 Save 会直接覆盖原文件
- **建议先备份重要文件**
- 或者使用 Git 版本控制

### 2. 大图片性能
- 非常大的图片（>10MB）可能响应较慢
- 建议先缩小尺寸再编辑

### 3. 格式支持
- ✅ 完全支持：PNG, JPG, GIF, BMP
- ⚠️ 部分支持：WebP, SVG（查看功能）

### 4. 撤销限制
- 撤销历史存储在内存中
- 关闭文件后撤销历史清空

---

## 🔧 快捷键汇总

| 操作 | Windows/Linux | Mac |
|------|---------------|-----|
| 打开编辑器 | `Ctrl+Alt+I` | `Cmd+Alt+I` |
| 缩放（鼠标） | `Ctrl+滚轮` | `Cmd+滚轮` |
| 保存 | （点击按钮） | （点击按钮） |

---

## ❓ 常见问题

### Q: 为什么双击图片没有打开编辑器？

**A**: 可能的原因：
1. 插件未正确安装 - 重启 Android Studio
2. 文件格式不支持 - 检查是否为图片文件
3. 默认编辑器设置 - 右键 "Open With" → "Image Editor"

### Q: 修改后的图片没有保存？

**A**: 必须点击 **Save** 按钮才会保存，否则修改会丢失。

### Q: 能批量处理图片吗？

**A**: 当前版本只能单个编辑，批量功能在开发计划中。

### Q: 滤镜效果看不见？

**A**: 
1. 确保滑块已移动（不在 0 位置）
2. 松开鼠标后效果才应用
3. 尝试调整更大的数值（±50 以上）

### Q: 生成的图标在哪里？

**A**: 在你选择的输出目录下：
- Android: `输出目录/android/mipmap-*/`
- iOS: `输出目录/ios/Icon-*.png`

---

## 💡 使用技巧

### 技巧 1: 快速调整多个资源图片
```
1. 在 Project 面板选中多个图片
2. 逐个双击编辑
3. 使用相同的调整参数
4. 保持界面不关闭，连续处理
```

### 技巧 2: 精确裁剪
```
1. 先 Zoom In 放大图片
2. 然后进行裁剪
3. 可以更精确选择区域
```

### 技巧 3: 对比原图
```
1. 调整滤镜时不要松手
2. 拖动滑块到 0 查看原图
3. 拖回去查看效果
4. 找到最佳数值后松手应用
```

### 技巧 4: 快速生成多套图标
```
1. 准备标准 1024×1024 源图
2. 一次性选择 "Both" 平台
3. 同时生成 Android 和 iOS 图标
4. 节省大量时间
```

---

## 🎓 完整工作流示例

### 实际项目：制作 App 启动图标

```
场景：设计师给了一个 2048×2048 的图标，需要适配 Android

步骤：
1. 【导入】将图标文件拖入项目
   app/src/main/res/drawable/icon_original.png

2. 【打开】双击 icon_original.png
   → 图片编辑器打开

3. 【预览】检查图标效果
   → 使用 Zoom In/Out 查看细节

4. 【调整】优化图标
   → Brightness +10（提亮一点）
   → Sharpen（增强边缘）

5. 【生成图标】
   → 点击 "Generate Icons"
   → 选择 "Android"
   → 输出到：app/src/main/res/
   → 点击 "Generate"

6. 【验证】检查生成的文件
   res/
   ├── mipmap-mdpi/ic_launcher.png
   ├── mipmap-hdpi/ic_launcher.png
   ├── mipmap-xhdpi/ic_launcher.png
   ├── mipmap-xxhdpi/ic_launcher.png
   └── mipmap-xxxhdpi/ic_launcher.png

7. 【配置】更新 AndroidManifest.xml
   android:icon="@mipmap/ic_launcher"

8. 【测试】运行应用查看效果

完成！🎉
```

---

## 🚀 下一步

现在你已经了解如何使用插件了！

**开始使用**：
1. 在项目中找一个图片文件
2. 双击打开
3. 尝试各种功能
4. 制作你的应用图标

**获取帮助**：
- README.md - 插件功能概览
- QUICKSTART.md - 快速开始
- PROJECT_SUMMARY.md - 项目详情

**反馈问题**：
如果遇到问题或有建议，欢迎反馈！

---

## 🎉 祝你使用愉快！

现在去试试编辑你的第一张图片吧！ 🖼️✨
