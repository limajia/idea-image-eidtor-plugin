# Android Studio 使用指南

## ✅ Android Studio 完全兼容

这个插件项目可以在 **Android Studio** 中完美运行，因为 Android Studio 基于 IntelliJ IDEA 平台。

## 📋 兼容性说明

### 为什么可以在 Android Studio 中使用？

- Android Studio 是基于 IntelliJ IDEA 构建的
- 使用相同的 IntelliJ Platform SDK
- 共享相同的插件架构
- 本插件使用的都是 IntelliJ Platform 核心 API

### 支持的 IDE

✅ **IntelliJ IDEA Community** (IC)  
✅ **IntelliJ IDEA Ultimate** (IU)  
✅ **Android Studio** (AI)  
✅ **PyCharm** (PC)  
✅ **WebStorm** (WS)  
✅ **PhpStorm** (PS)  
✅ **所有基于 IntelliJ 平台的 IDE**

## 🚀 在 Android Studio 中使用

### 方法一：打开项目直接运行（推荐）

```bash
# 1. 在 Android Studio 中打开项目
File → Open → 选择项目目录

# 2. 等待 Gradle 同步完成

# 3. 运行插件
./gradlew runIde

# 或使用 Gradle 面板
Gradle → Tasks → intellij → runIde
```

### 方法二：针对 Android Studio 构建

如果你想专门为 Android Studio 构建插件，修改 `build.gradle`：

```gradle
intellij {
    version = '2023.1.1.26'  // Android Studio 版本
    type = 'AI'              // AI = Android Studio
    plugins = []
    updateSinceUntilBuild = false
}
```

然后运行：
```bash
./gradlew buildPlugin
```

### 方法三：直接安装到 Android Studio

```bash
# 1. 构建插件
./gradlew buildPlugin

# 2. 在 Android Studio 中安装
Android Studio → Preferences/Settings 
→ Plugins 
→ ⚙️ (齿轮图标) 
→ Install Plugin from Disk
→ 选择 build/distributions/idea-image-editor-1.0.0.zip
```

## 🔧 配置选项

### 同时支持多个 IDE

在 `build.gradle` 中，`type` 参数决定目标 IDE：

| type | IDE |
|------|-----|
| `IC` | IntelliJ IDEA Community Edition |
| `IU` | IntelliJ IDEA Ultimate Edition |
| `AI` | Android Studio |
| `PC` | PyCharm Community |
| `PY` | PyCharm Professional |
| `WS` | WebStorm |
| `PS` | PhpStorm |

**默认使用 `IC`（推荐）**，因为它兼容所有基于 IntelliJ 平台的 IDE。

### 指定 Android Studio 版本

```gradle
intellij {
    // Android Studio Electric Eel
    version = '2022.1.1'
    type = 'AI'
    
    // 或使用本地安装的 Android Studio
    // localPath = '/Applications/Android Studio.app'
}
```

## 📱 Android Studio 特有功能

在 Android Studio 中使用本插件的额外优势：

1. **图标生成器特别有用**
   - 直接在 Android 项目中生成所有尺寸的应用图标
   - 自动创建 mipmap 目录结构

2. **资源管理**
   - 方便编辑 res/drawable 中的图片资源
   - 快速查看和编辑项目中的图片

3. **开发者工具**
   - 颜色拾取器可以快速获取设计稿颜色
   - 直接复制到 colors.xml

## 🎯 推荐使用场景

### Android 开发者

```bash
# 场景1: 生成应用图标
1. 准备 1024×1024 图标源文件
2. 在 Android Studio 中打开图片
3. 点击 "Generate Icons"
4. 选择 Android 平台
5. 输出到 app/src/main/res/
6. 自动生成所有密度的图标

# 场景2: 提取设计稿颜色
1. 打开 UI 设计稿
2. 使用颜色拾取器
3. 复制 HEX 值到 colors.xml

# 场景3: 优化资源图片
1. 打开 drawable 中的图片
2. 调整大小、压缩
3. 直接保存替换
```

## 🐛 常见问题

### Q: 在 Android Studio 中运行 `runIde` 会怎样？

A: 会启动一个新的 IntelliJ IDEA 实例（而非 Android Studio），这是正常的。插件会在这个测试实例中运行。

### Q: 插件能在 Android Studio 中直接使用吗？

A: 是的！构建后安装到 Android Studio，就可以直接使用所有功能。

### Q: 是否需要修改代码？

A: 不需要！当前代码完全兼容 Android Studio。

### Q: Gradle 同步失败怎么办？

A: 确保：
- Java 17 或更高版本
- Gradle 7.x 或更高
- 网络连接正常
- Android Studio 版本在 2022.1 以上

### Q: 如何确认插件在 Android Studio 中工作？

```bash
# 测试步骤
1. 在 Android Studio 中安装插件
2. 打开任意 Android 项目
3. 在 res/drawable 中打开一个图片
4. 应该看到 "Image Editor" 标签页
5. 测试编辑功能
```

## 🔄 开发工作流

### 在 Android Studio 中开发插件

```bash
# 1. 用 Android Studio 打开插件项目
# 2. 修改代码
# 3. 测试
./gradlew runIde

# 4. 构建
./gradlew buildPlugin

# 5. 安装到 Android Studio
# Settings → Plugins → Install from Disk
```

## 📦 发布建议

如果要发布到 JetBrains Marketplace：

```gradle
intellij {
    version = '2023.1'
    type = 'IC'  // 使用 IC 保证最大兼容性
    updateSinceUntilBuild = false
}

patchPluginXml {
    // 声明支持的 IDE 和版本
    sinceBuild = '231'
    untilBuild = '241.*'
}
```

这样插件就能在所有 JetBrains IDE 中使用，包括 Android Studio！

## 💡 最佳实践

1. **开发时使用 `type = 'IC'`**  
   确保最大兼容性

2. **测试时同时测试多个 IDE**  
   至少测试 IntelliJ IDEA 和 Android Studio

3. **使用通用 API**  
   避免使用特定 IDE 的 API

4. **本地安装测试**  
   在实际 Android Studio 中安装测试

## 🎉 总结

**本插件完全支持 Android Studio！**

- ✅ 可以在 Android Studio 中打开项目
- ✅ 可以在 Android Studio 中开发和调试
- ✅ 可以构建并安装到 Android Studio
- ✅ 所有功能在 Android Studio 中正常工作
- ✅ 特别适合 Android 开发者使用

现在就可以在 Android Studio 中使用这个图片编辑插件了！🚀
