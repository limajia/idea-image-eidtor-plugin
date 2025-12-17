# 版本兼容性说明

## ✅ 问题已解决

### 🐛 之前的错误

```
Plugin 'Image Editor Pro' (version '1.0.0') is not compatible with the current version of the IDE,
because it requires build 241.* or older but the current build is AI-252.25557.131
```

### 📋 你的环境

- **IDE**: Android Studio Ladybug (2024.2.1)
- **Build**: AI-252.25557.131
- **需要**: 支持 252+ 版本

### 🔧 已修复

现在插件配置为：
```xml
<idea-version since-build="231" />
```

**含义**:
- ✅ 支持 IntelliJ IDEA 2023.1+ (build 231)
- ✅ 支持 Android Studio Flamingo+ (build 231)
- ✅ **支持所有未来版本**（无上限）

---

## 🎯 支持的 IDE 版本

### IntelliJ IDEA

| 版本 | Build | 支持 |
|------|-------|------|
| 2023.1+ | 231+ | ✅ |
| 2023.2+ | 232+ | ✅ |
| 2023.3+ | 233+ | ✅ |
| 2024.1+ | 241+ | ✅ |
| 2024.2+ | 242+ | ✅ |
| 2024.3+ | 243+ | ✅ |
| 未来版本 | Any | ✅ |

### Android Studio

| 版本 | Build | 支持 |
|------|-------|------|
| Flamingo (2022.2.1) | 231+ | ✅ |
| Giraffe (2022.3.1) | 232+ | ✅ |
| Hedgehog (2023.1.1) | 233+ | ✅ |
| Iguana (2023.2.1) | 241+ | ✅ |
| Jellyfish (2023.3.1) | 242+ | ✅ |
| **Ladybug (2024.2.1)** | **252** | ✅ |
| 未来版本 | Any | ✅ |

---

## 🔧 配置说明

### build.gradle 配置

```gradle
intellij {
    version = '2023.1'
    type = 'IC'
    updateSinceUntilBuild = false  // 不限制版本上限
}

patchPluginXml {
    sinceBuild = '231'  // 最低支持版本
    // 不设置 untilBuild，支持所有未来版本
}
```

### 如果需要限制版本

如果你想限制最高版本（不推荐）：

```gradle
patchPluginXml {
    sinceBuild = '231'
    untilBuild = '253.*'  // 限制到 2024.3.*
}
```

---

## 📦 重新构建（如果需要）

如果你修改了版本配置，重新构建：

```bash
# 清理并重新构建
./gradlew clean buildPlugin

# 输出位置
build/distributions/idea-image-editor-1.0.0.zip
```

---

## 🚀 安装步骤

1. **卸载旧版本**（如果已安装）
   ```
   Settings → Plugins → Image Editor Pro → Uninstall
   重启 IDE
   ```

2. **安装新版本**
   ```
   Settings → Plugins → ⚙️ → Install Plugin from Disk
   选择: build/distributions/idea-image-editor-1.0.0.zip
   重启 IDE
   ```

3. **验证安装**
   ```
   1. 打开任意图片文件
   2. 应该看到 "Image Editor" 标签页
   3. 测试编辑功能
   ```

---

## 🎯 版本号说明

### Build 号解析

IntelliJ/Android Studio 的 build 号格式：

```
ABC.DEFGH.IJK

ABC - 主版本号
  231 = 2023.1
  232 = 2023.2
  241 = 2024.1
  242 = 2024.2
  252 = 2024.5.2 (Android Studio Ladybug)

DEFGH - 次版本号
IJK - 补丁版本号
```

### 示例

```
AI-252.25557.131
│  │   │      │
│  │   │      └── 补丁号: 131
│  │   └────────── 次版本: 25557
│  └────────────── 主版本: 252 (2024.5.2)
└───────────────── IDE 类型: AI (Android Studio)
```

---

## ⚠️ 注意事项

### 1. 最低版本要求

插件要求 **build 231+** (IntelliJ IDEA 2023.1 / Android Studio Flamingo)

如果你的 IDE 更旧，需要升级 IDE 或修改配置：

```gradle
patchPluginXml {
    sinceBuild = '221'  // 降低到 2022.1
}
```

### 2. API 兼容性

虽然插件支持所有未来版本，但如果 JetBrains 修改了 API，可能需要更新插件代码。

### 3. 测试建议

在发布前，建议在以下版本测试：
- ✅ 最低版本 (2023.1)
- ✅ 当前版本
- ✅ 最新稳定版

---

## 🔍 检查插件兼容性

### 方法 1: 查看 plugin.xml

```bash
unzip -p build/distributions/idea-image-editor-1.0.0.zip \
  "idea-image-editor/lib/instrumented-idea-image-editor-1.0.0.jar" \
  | jar xf - META-INF/plugin.xml -O \
  | grep "idea-version"
```

### 方法 2: 在 IDE 中查看

```
Settings → Plugins → Installed
→ Image Editor Pro → 详情
→ 查看 "Compatible with" 字段
```

---

## 📚 参考资料

- [IntelliJ Platform SDK - Plugin Compatibility](https://plugins.jetbrains.com/docs/intellij/build-number-ranges.html)
- [Android Studio Release Notes](https://developer.android.com/studio/releases)
- [JetBrains Marketplace](https://plugins.jetbrains.com/)

---

## 🎉 总结

**当前配置**:
- ✅ 支持 IntelliJ IDEA 2023.1+
- ✅ 支持 Android Studio Flamingo+
- ✅ 支持你的 Android Studio Ladybug (252)
- ✅ 支持所有未来版本

**文件位置**: `build/distributions/idea-image-editor-1.0.0.zip`

**现在可以正常安装使用了！** 🚀

