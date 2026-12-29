<p align="center">
  <h1 align="center">🎵 飞牛音乐 TV 版</h1>
  <p align="center"><strong>Feiniu Music TV</strong> — a third-party Feiniu (fnOS) Music client for Android TV</p>
</p>

---

## 简介 / Introduction

**飞牛音乐 TV 版** 是一款面向 Android TV 与安卓电视盒子（适配安卓 9 / API 28）的飞牛私有云（fnOS）音乐第三方客户端，基于开源项目 [回声台](https://github.com/QiaoKes/fn-music-tv)（`QiaoKes/fn-music-tv`）二次开发定制。

**Feiniu Music TV** is a third-party music client for Feiniu Private Cloud (fnOS), designed for Android TV and set-top boxes (Android 9 / API 28 compatible). It is a customized fork of the open-source project [回声台](https://github.com/QiaoKes/fn-music-tv) (`QiaoKes/fn-music-tv`).

> 本项目为第三方客户端，与飞牛官方无关。使用前请确保已部署可访问的飞牛音乐服务，并遵守相关服务条款。
>
> This is a third-party client and is not affiliated with Feiniu. Please ensure you have a reachable Feiniu Music service and comply with its terms of service.

---

## 主要功能 / Features

- **电视端原生体验**：适配 Android TV 启动器、横屏显示与 D-pad 遥控器焦点操作。
  *Native TV experience: Android TV launcher, landscape layout and D-pad focus navigation.*
- **音乐库浏览**：支持歌单、歌手、专辑与全部歌曲浏览，可进入详情页播放完整列表。
  *Library browsing: playlists, artists, albums and all tracks, with full-list playback.*
- **随机漫游**：从音乐库持续发现歌曲，支持上一首、下一首与退出漫游。
  *Roam: continuously discover songs from your library.*
- **完整播放队列**：支持列表循环、随机播放、单曲循环与顺序播放。
  *Full playback queue: repeat, shuffle, single-loop and sequential modes.*
- **沉浸式播放器**：提供 CD 模式与大海报模式，可在设置中切换。
  *Immersive player: CD mode and large poster mode.*
- **歌词同步显示**：LRC 逐行滚动、大屏放大显示，支持在线匹配与飞牛歌词回退。
  *Synchronized lyrics: LRC scrolling with online matching and Feiniu fallback.*
- **灵活连接 NAS**：支持 HTTP / HTTPS / FNID 自动选路、访问码验证、断网恢复与多账号登录历史。
  *Flexible NAS connection: HTTP / HTTPS / FNID, access-code auth, reconnect and multi-account history.*
- **收藏与歌单**：收藏歌曲、管理并播放自建歌单。
  *Favorites & playlists: favorite tracks and manage your own playlists.*
- **本地缓存**：缓存封面与音乐库资料，可设置缓存上限并手动清理。
  *Local cache: cover art and metadata caching with configurable limits.*

---

## 界面预览 / Screenshots

> 📷 截图待补充（替换为实际运行画面）。
> *Screenshots coming soon (replace with real captures).*

---

## 下载安装 / Download & Install

| 项目 / Item | 说明 / Value |
| --- | --- |
| 最新版本 / Version | **v1.0.0** |
| 包名 / Package | `com.fnmusic.tv` |
| 最低系统 / Min SDK | Android 6.0+（minSdk 23），适配安卓 9 |
| 架构 / ABIs | arm64-v8a / armeabi-v7a / x86 / x86_64 |

1. 下载 `飞牛音乐TV-v1.0.0.apk`，通过 U 盘、文件管理器或 ADB 安装到电视盒子：
   *Download the APK and install it via USB drive, file manager or ADB:*
   ```sh
   adb install 飞牛音乐TV-v1.0.0.apk
   ```
2. 打开应用，填写 NAS 地址或 FNID 与飞牛音乐账号密码，登录后即可使用。
   *Open the app, sign in with your NAS address/FNID and Feiniu Music credentials.*

若系统拦截安装，请在设备设置中允许当前文件管理器或安装工具「安装未知应用」。
*If installation is blocked, allow "install unknown apps" for your file manager / installer in system settings.*

### 登录方式 / Sign-in

登录页的「NAS 地址或 FNID」支持以下填写方式：
*The "NAS address or FNID" field accepts the following:*

| 连接方式 / Connection | 填写示例 / Example | HTTPS 开关 / HTTPS |
| --- | --- | --- |
| 局域网 HTTP | `192.168.1.10:5666` | 关闭 / Off |
| HTTPS 域名 | `nas.example.com` | 打开 / On |
| 完整 URL | `http://nas.example.com:5666` 或 `https://nas.example.com` | 自动识别 / Auto |
| FNID | `yourfnid` | 自动探测直连与中继 / Auto |

> 「安全码」是飞牛 NAS 的外网访问码，不是账号密码；未启用访问码时留空即可。
> *The "security code" is the Feiniu NAS external access code, not your account password; leave blank if disabled.*

---

## 遥控器操作 / Remote Control

| 按键 / Key | 操作 / Action |
| --- | --- |
| 方向键 / D-pad | 移动焦点、浏览列表或选择播放控制项 |
| 确认键 / OK | 打开页面、播放歌曲或执行当前操作 |
| 返回键 / Back | 返回上一级；首页连续按两次退出应用 |

播放页控制栏会自动隐藏，按方向键或确认键可再次显示；首页左上角的当前播放入口可快速返回播放器。
*The player controls auto-hide; press any direction/OK key to reveal them again.*

---

## 技术栈 / Tech Stack

- **语言 / Language**：Kotlin
- **UI**：Jetpack Compose for TV（Material 3）
- **播放内核 / Playback**：Media3（ExoPlayer 官方继任）
- **网络 / Network**：OkHttp + kotlinx.serialization
- **本地存储 / Storage**：Room + DataStore
- **构建 / Build**：Gradle 8.14，compileSdk 36

---

## 项目结构 / Project Structure

```text
app/               Android TV 应用、Compose 界面与应用集成
core/model/        音乐库、队列、播放模式等领域模型
core/data/         服务端 API、会话、本地数据库与缓存
core/lyrics/       在线歌词源、候选评分、歌词解析与匹配编排
core/playback/     Media3 播放服务与队列
baselineprofile/   基准配置生成模块
third_party/       内嵌第三方库（歌词 UI、FLAC 解码器等）
keystore/          发布签名密钥
```

---

## 自行构建 / Build from Source

### 环境要求 / Requirements

| 依赖 / Dependency | 版本 / Version |
| --- | --- |
| JDK | 21 |
| Android SDK | Platform 36 + Build Tools 36.0.0 |
| Gradle | 8.14（项目已内置 Wrapper） |

### 构建步骤 / Build Steps

```sh
# 1. 配置本地 SDK 路径
echo "sdk.dir=/path/to/android-sdk" > local.properties

# 2. 构建侧载调试版（无需额外配置）
./gradlew :app:assembleSideloadDebug

# 3. 构建正式发布版（需要签名 + FN Connect 配置，见下）
./gradlew :app:assembleStoreRelease
```

产物位于 `app/build/outputs/apk/<flavor>/<buildType>/`。
*Artifacts are written to `app/build/outputs/apk/<flavor>/<buildType>/`.*

执行本地质量检查：
*Run local quality checks:*

```sh
./gradlew \
  :core:model:test \
  :core:data:testDebugUnitTest \
  :core:playback:testDebugUnitTest \
  :app:testSideloadDebugUnitTest \
  :app:lintSideloadDebug \
  :app:lintStoreDebug
```

### 发布签名 / Release Signing

项目已附带签名密钥 `keystore/release.jks`（别名 `fn-music-tv`，密码 `fnmusic-tv`）。构建脚本默认从 `~/.config/fn-music-tv/` 读取：

```sh
mkdir -p ~/.config/fn-music-tv
cp keystore/release.jks ~/.config/fn-music-tv/release.jks
echo "fnmusic-tv" > ~/.config/fn-music-tv/release.password
```

也可通过 Gradle 属性 `fnMusicReleaseStoreFile` / `fnMusicReleasePassword` 或环境变量 `FN_MUSIC_RELEASE_PASSWORD` 覆盖。
*Override via Gradle properties or the `FN_MUSIC_RELEASE_PASSWORD` env var if needed.*

### FN Connect 配置 / FN Connect Configuration

构建 `storeRelease` 时需要成对注入两个构建期环境变量（用于 FNID 远程连接签名，运行时以 AES-GCM 加密生成到源码）：

```sh
export FN_CONNECT_AUTHX_PREFIX="..."
export FN_CONNECT_API_KEY="..."
./gradlew :app:assembleStoreRelease
```

> 这两个值来自飞牛 FN Connect 的签名密钥（社区逆向协议所得）。**局域网 IP/域名直连不依赖它们**，仅在使用 FNID 远程连接时才需要。
>
> *These values are Feiniu FN Connect signing secrets (from community reverse-engineering). LAN direct connection (IP/domain) does not require them — only FNID remote connection does.*

---

## 兼容性说明 / Compatibility

- 通用侧载包可安装在 Android 6.0 及以上设备，使用横屏触控界面运行。
  *The universal APK runs on Android 6.0+ in landscape touch mode.*
- 不同电视/投影设备对 Android TV feature、音频编码及后台限制的实现可能不同，已在 vidda C3 Pro 与 Google 盒子上通过测试。
  *Behavior may vary by device; tested on vidda C3 Pro and Google TV boxes.*

---

## 常见问题 / FAQ

**Q：局域网连接为什么用 HTTP？**
安卓 9 默认禁明文流量，本项目已放行局域网 HTTP 明文连接，以兼容 NAS 默认的 HTTP 服务。
*Cleartext HTTP is enabled for LAN so it works with the NAS default HTTP service.*

**Q：「安全码」填什么？**
填飞牛 NAS 的外网访问码（非账号密码）；未启用访问码时留空。
*It is the NAS external access code, not your account password; leave blank if disabled.*

---

## 许可 / License

本项目基于 [回声台](https://github.com/QiaoKes/fn-music-tv) 二次开发，遵循 **GPL-3.0** 许可。详见 [LICENSE](LICENSE)。

*This project is a fork of 回声台 and is licensed under **GPL-3.0**. See [LICENSE](LICENSE).*

---

## 致谢 / Acknowledgments

- 上游项目 [QiaoKes/fn-music-tv（回声台）](https://github.com/QiaoKes/fn-music-tv)：提供完整客户端架构与飞牛音乐 API 逆向实现。
- 社区逆向协议文档 [seasonyuu/FnMusic](https://github.com/seasonyuu/FnMusic)：提供飞牛音乐接口参考。
- [Accompanist Lyrics](https://github.com/6xingyv/Accompanist-Lyrics)：同步歌词解析与统一歌词模型。
- [LDDC](https://github.com/chenmozhijin/LDDC)：多歌词源检索与匹配策略参考。
- AndroidX、Compose for TV 与 Media3 等开源项目。
- 飞牛私有云（fnOS）团队。

---

<p align="center">
  <sub>作者 / Author：傲寒 (Aohan) · <a href="https://github.com/282927381">github.com/282927381</a></sub>
</p>
