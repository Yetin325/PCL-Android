# Plain Craft Launcher 2 · Android Edition

基于 [Plain Craft Launcher 2](https://github.com/Meloong-Git/PCL) 经典蓝白双栏视觉风格打造的 **Minecraft: Java Edition 安卓启动器**，底层运行环境基于开源项目 [Fold Craft Launcher (FCL 1.3.5.0)](https://github.com/FCL-Team/FoldCraftLauncher) / HMCLCore / PojavLauncher / Boat 构建。

## 界面预览

| PCL2 安卓端主界面 | Minecraft 实机启动运行 |
| :---: | :---: |
| ![PCL2 Android Home](docs/images/pcl-android-home.png) | ![Minecraft Running](docs/images/pcl-android-minecraft-running.png) |

## 安卓端核心特性（`android/`）

- **PCL2 经典蓝白双栏与卡片 UI**：顶部渐变蓝色导航栏（PCL 六边形标志 + 矢量字标 + 胶囊页签）、左侧半透明白色启动栏（账户、版本卡片、启动游戏主按钮）、右侧 PCL 卡片主页与交互式 3D 皮肤模型。
- **独立包名与目录**：包名 `com.pcl.launcher`（Debug 版 `com.pcl.launcher.debug`），独立目录 `/sdcard/PCL/.minecraft`，可与原版 FCL 共存。
- **开箱即用的国内体验**：默认简体中文界面（支持在设置中自由切换语言）、默认优先使用 BMCLAPI 镜像源并自动回退 Mojang 官方源、移除上游广告与覆盖更新弹窗。
- **完整 Java 版运行支持**：内置 JRE 8 / 17 / 21 / 25、LWJGL 3.3.3 & 3.4.1、JNA、GL4ES / Zink / Vulkan 渲染后端与触控按键布局。

## 本地构建指南

需要 JDK 17、Android SDK（API 35）及 NDK `27.0.12077973`：

```bash
cd android
# 1. 创建 local.properties 指定 Android SDK 路径（可选 arch=arm64）
# sdk.dir=/path/to/Android/Sdk

# 2. 编译主流手机 arm64-v8a Release 包（若未放置 pcl-release.jks 将自动回退使用内置 debug-key.jks）
./gradlew :FCL:assembleRelease -Darch=arm64

# 3. 编译 PC 安卓模拟器 x86_64 调试包
./gradlew :FCL:assembleFordebug -Darch=x86_64
```

构建产物位于 `android/FCL/build/outputs/apk/`。

## 开源协议与致谢

- 安卓端底层运行库基于 **Fold Craft Launcher (FCL)**、HMCLCore、PojavLauncher 与 Boat，遵循 **GPL-v3** 开源协议分发。
- 本仓库同时保留上游 **Plain Craft Launcher 2** 的桌面端源码。

---

## 原版 Plain Craft Launcher (Windows)

[![Stars](https://img.shields.io/github/stars/Meloong-Git/PCL?style=flat&logo=data:image/svg%2bxml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZlcnNpb249IjEiIHdpZHRoPSIxNiIgaGVpZ2h0PSIxNiI+PHBhdGggZD0iTTggLjI1YS43NS43NSAwIDAgMSAuNjczLjQxOGwxLjg4MiAzLjgxNSA0LjIxLjYxMmEuNzUuNzUgMCAwIDEgLjQxNiAxLjI3OWwtMy4wNDYgMi45Ny43MTkgNC4xOTJhLjc1MS43NTEgMCAwIDEtMS4wODguNzkxTDggMTIuMzQ3bC0zLjc2NiAxLjk4YS43NS43NSAwIDAgMS0xLjA4OC0uNzlsLjcyLTQuMTk0TC44MTggNi4zNzRhLjc1Ljc1IDAgMCAxIC40MTYtMS4yOGw0LjIxLS42MTFMNy4zMjcuNjY4QS43NS43NSAwIDAgMSA4IC4yNVoiIGZpbGw9IiNlYWM1NGYiLz48L3N2Zz4=&logoSize=auto&label=Stars&labelColor=444444&color=eac54f)](https://github.com/Meloong-Git/PCL/)
[![Issues](https://img.shields.io/github/issues/Meloong-Git/PCL?style=flat&label=Issues&labelColor=444444&color=1F883D)](https://github.com/Meloong-Git/PCL/issues)
[![哔哩哔哩](https://img.shields.io/badge/动态-BiliBili-00A4DB?style=flat&labelColor=444444&logoSize=auto)](https://space.bilibili.com/11343203/dynamic)
[![爱发电](https://img.shields.io/badge/赞助-爱发电-946ce6?style=flat&labelColor=444444&logoSize=auto)](https://meloong.com/afd/a/LTCat)

包含 PCL 的大部分源代码，包括 UI 库、动画模块、下载模块、Minecraft 启动模块等。

### 相关资源
- [PCL 下载](https://meloong.com/pcl)：下载可免费使用的正式版 PCL！
- [PCL 功能投票](https://github.com/Meloong-Git/PCL/discussions/2)：来参加投票吧，开发者会优先处理票数较高的项目！
- [帮助文档库](https://github.com/LTCatt/PCL2Help)：PCL 内置帮助文档的存储库
