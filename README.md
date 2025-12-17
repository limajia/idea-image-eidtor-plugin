# Image Editor Pro - IntelliJ IDEA Plugin

A professional image editing plugin for IntelliJ IDEA and other JetBrains IDEs, designed specifically for developers.

## Features

### 🖼️ Image Viewer
- Support for multiple formats: PNG, JPG, GIF, BMP, WebP, SVG
- Zoom in/out with mouse wheel or toolbar buttons
- Pan by dragging
- Fit to window
- Detailed image information display

### ✂️ Basic Editing
- **Crop**: Select area to crop with mouse
- **Rotate**: Rotate 90° clockwise/counterclockwise
- **Flip**: Horizontal and vertical flip
- **Resize**: Custom dimensions with aspect ratio option

### 🎨 Filters & Adjustments
- **Brightness**: Adjust from -100 to +100
- **Contrast**: Adjust from -100 to +100
- **Saturation**: Adjust from -100 to +100
- **Blur**: Apply blur effect
- **Sharpen**: Sharpen image
- **Grayscale**: Convert to black and white

### 🛠️ Developer Tools
- **Color Picker**: Pick colors from image and get HEX/RGB values
- **Icon Generator**: Generate Android and iOS app icons in all required sizes
- **Base64 Converter**: Export image as Base64 (plain, HTML, CSS)
- **Image Optimization**: Reduce file size (coming soon)

### 💾 Format Conversion
- Convert between PNG, JPG, GIF, BMP
- Right-click context menu integration
- Batch processing support

### ⌨️ Keyboard Shortcuts
- `Ctrl+Alt+I` (Windows/Linux) or `Cmd+Alt+I` (Mac): Open Image Editor
- `Ctrl+Wheel`: Zoom in/out

## Installation

### From Source
1. Clone this repository
2. Open in IntelliJ IDEA
3. Run gradle task: `./gradlew buildPlugin`
4. Install from disk: Settings → Plugins → ⚙️ → Install Plugin from Disk
5. Select the generated ZIP from `build/distributions/`

### From Marketplace (Coming Soon)
Search for "Image Editor Pro" in JetBrains Marketplace

## Usage

### Opening Images
1. Double-click any supported image file in Project view
2. Use "Image Editor" tab that appears
3. Or right-click image → "Open Image Editor"

### Editing Workflow
1. Use toolbar buttons for quick actions (rotate, flip, zoom)
2. Use control panel on the right for filters and developer tools
3. Adjust sliders for brightness/contrast/saturation
4. Click "Save" to apply changes

### Generating App Icons
1. Open your app icon source image (recommended: 1024×1024 PNG)
2. Click "Generate Icons" in Developer Tools panel
3. Select platform (Android/iOS/Both)
4. Choose output directory
5. Click "Generate"

Icons will be generated in platform-specific sizes:
- **Android**: mdpi, hdpi, xhdpi, xxhdpi, xxxhdpi
- **iOS**: All required sizes from 20pt to 1024pt

## Build Requirements

- Java 17 or higher
- Gradle 7.x or higher
- IntelliJ IDEA 2023.1 or higher

## Development

```bash
# Build plugin
./gradlew buildPlugin

# Run in IDE sandbox
./gradlew runIde

# Run tests
./gradlew test
```

## Project Structure

```
src/main/java/com/imageEditor/
├── actions/          # Action handlers (menu items, shortcuts)
├── core/            # Core image processing logic
├── editor/          # File editor implementation
├── toolWindow/      # Tool window factory
└── ui/              # UI components (panels, dialogs, canvas)
```

## Technology Stack

- **IntelliJ Platform SDK**: Plugin framework
- **Java AWT/Swing**: UI components
- **Java 2D API**: Image processing
- **ImageIO**: Image loading/saving
- **Apache Batik**: SVG support (planned)

## Roadmap

- [ ] More filters (sepia, vignette, etc.)
- [ ] Drawing tools (brush, shapes, text)
- [ ] Layer support
- [ ] Batch processing UI
- [ ] Image optimization
- [ ] Sprite sheet tools
- [ ] Animation preview for GIFs
- [ ] SVG editing support
- [ ] Undo/Redo with visual history
- [ ] Preset filters and effects

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Author

Developed with ❤️ for the developer community

## Support

For issues, questions, or suggestions, please open an issue on GitHub.

---

**Note**: This plugin is designed to provide quick image editing capabilities within your IDE. For advanced image editing, consider using dedicated software like Photoshop or GIMP.
