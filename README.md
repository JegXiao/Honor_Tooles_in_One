# 荣耀工具箱 | Honor Toolbox

> 导航、熄屏、无线调试、性能模式四合一，一个 App 管完荣耀手机的常用系统开关。

**中文** · [ English](#english)

---

## 兼容性（先看这里）

| 设备 / 系统 | 状态 | 说明 |
|---|---|---|
| 荣耀（MagicOS） | **已实机验证** | 荣耀 HEY3-W00（Android 16 / MagicOS 10.0.0.171）验证通过；导航、无线调试、性能模式通过 Shizuku 完成 |
| 华为（EMUI / HarmonyOS 兼容 Android 应用） | 代码按同一套荣耀路径处理，**未实机验证** | 导航与性能模式需要 Shizuku；取值和行为可能与荣耀不同 |
| HarmonyOS NEXT（纯血鸿蒙） | **不适用** | 不运行 Android APK，本项目无法安装 |
| AOSP / Pixel / Android One | 按 AOSP 机制实现，**未在 Pixel 实机验证** | 导航、无线调试需要 adb 授予 `WRITE_SECURE_SETTINGS`，或使用 Shizuku |
| 小米 / Redmi / 三星 / OPPO / vivo 等 | 导航功能未适配 | 这些 ROM 可能使用私有设置项；熄屏时间、无线调试、性能模式是否可用取决于系统是否保留对应设置项 |
| Android 10 以下 | 导航仅支持到三键 / 二键 | 手势导航从 Android 10（API 29）开始提供 |
| Android 11 以下 | 无线调试不可用 | 无线调试从 Android 11（API 30）开始提供 |
| Android 17 / MagicOS 11 | 熄屏时间没有「永不」 | 系统设置只保留 15 秒～30 分钟；本 App 用 30 分钟作为长档位 |
| 非荣耀 / 华为设备 | 性能模式不可用 | 系统项 `SmartModeStatus` 仅存在于 MagicOS / EMUI，App 会显示「当前设备不支持」 |
| 平板 / 折叠屏 / 桌面模式 | 未适配 | 导航栏形态与设置值可能不同 |
| 多用户 / 平行空间 / 分身应用 | 需分别授权 | 系统设置与 Shizuku 授权按用户隔离 |

> 本项目只在荣耀 HEY3-W00 上做过完整实机验证。其他品牌请先按上表判断，不要默认「装上就能用」。

## 功能特性

- **导航方式**：三键导航 ⇄ 手势导航一键切换；荣耀 / 华为通过 Shizuku 执行 `settings` + `cmd overlay`，AOSP 通过 `WRITE_SECURE_SETTINGS` 写 `navigation_mode`。
- **熄屏时间**：七档预设（15 秒 ~ 30 分钟）；控制中心磁贴在 2 分钟与 30 分钟之间两态切换。Android 17 / MagicOS 11 的系统设置已移除「永不熄屏」，30 分钟是当前系统能稳定保留的最长档位。
- **无线调试**：一键开关 Android 11+ 的系统「无线调试」，无需进入开发者选项。
- **性能模式**：一键切换荣耀 MagicOS / 华为 EMUI 的性能模式与均衡模式。
- **四个控制中心磁贴**：导航方式、熄屏时间、无线调试、性能模式，可分别加入快捷面板。
- **2×2 桌面小组件**：四个格子对应四个功能，点按即切换，实时显示当前状态。
- **透明占位小组件**：初始 1×1、可横竖拉伸，近乎透明但保留极淡双色轮廓；点按无任何反应，适合占住桌面空白区域，或把新 App 挤到后面的页面。
- **统一授权页**：集中管理 Shizuku、ADB、Root 与「修改系统设置」特殊权限。
- **检查更新**：主页底部「检查更新」访问 GitHub Releases，发现新版本后可下载 APK 并调起系统安装器；如果 API 访问不上，可用旁边的「在浏览器中打开」直接打开 Releases latest 页面查看版本。没有后台轮询。
- **无常驻后台服务、无统计、无广告**；只有手动检查更新时才会联网。界面支持深色模式与边到边显示。
- 所有写入都会回读校验，失败时明确提示，不假装成功。

## 快速开始

### 直接安装

1. 打开 [Releases](https://github.com/JegXiao/Honor_Tooles_in_One/releases/latest) 下载最新的 `Honor_Tooles_in_One.apk`。
   稳定直链：<https://github.com/JegXiao/Honor_Tooles_in_One/releases/latest/download/Honor_Tooles_in_One.apk>
2. 安装后打开 App，先进入「授权与帮助」完成 Shizuku 或 ADB 授权。
3. 回到主页，四个功能卡片会实时显示当前系统状态。

> 如果你之前安装的是没有配置专用签名的 debug 包，首次安装 Release 包需要先卸载旧包：debug 与 release 的证书不同，不能覆盖安装。卸载会清除 adb 授权、Shizuku 授权和桌面小组件。
>
> 本项目根目录存在 `keystore.properties`（已被 git 忽略）时，Android Studio 构建的 debug 包也会使用专用 release keystore；之后 debug / release 可以互相覆盖（versionCode 不降）。
>
> 从 v1.0 开始，Release 使用固定证书签名，后续版本只要递增 `versionCode` 即可直接覆盖升级。
>
> **包名变更**：v1.6 起 `applicationId` 为 `me.jegxiao.honortools`。v1.5 及以前的旧包 `me.jegxiao.honortoolbox` 与新包是不同应用，无法覆盖升级；需要单独安装新包。

Release APK 签名证书 SHA-256：

```text
13:13:03:97:63:6C:E8:F6:B5:D2:4C:1A:90:0E:E6:A1:03:A6:F3:77:69:84:CA:D3:FA:DA:40:09:2B:C4:F7:62
```

### 从源码编译

```bash
git clone https://github.com/JegXiao/Honor_Tooles_in_One.git
cd Honor_Tooles_in_One
./gradlew assembleDebug
```

生成的 APK 在 `app/build/outputs/apk/debug/app-debug.apk`。

也可以用 Android Studio：打开项目 → 等待 Gradle Sync → 连接手机 → Run。

### 本地签名（让 Android Studio 也用专用 keystore）

在项目根目录新建 `keystore.properties`（该文件已被 `.gitignore` 忽略，绝不入库）：

```properties
storeFile=C:/path/to/Honor_Tooles_in_One-release.jks
storePassword=你的密码
keyAlias=honortoolbox
keyPassword=你的密码
```

`app/build.gradle.kts` 会读取它：存在时 debug 与 release 都使用同一个专用 keystore；不存在时回退 `RELEASE_*` 环境变量（CI 使用），再没有则 debug 使用系统默认 debug 签名、release 不签名。

> 从旧的默认 debug 签名包首次切到专用签名，仍需卸载一次；之后 debug/release 同签名，可互相覆盖（versionCode 不降）。

编译环境（来自 `app/build.gradle.kts`、`gradle/wrapper/gradle-wrapper.properties` 与实测）：

| 项目 | 版本 |
|---|---|
| Android Gradle Plugin | 9.5.1 |
| Gradle | 9.6.0 |
| compileSdk / targetSdk | 37 |
| minSdk | 24（Android 7.0） |
| JDK | 17 或以上（CI 使用 Temurin 21，本机验证使用 25） |
| Kotlin | AGP 9.5.1 内置 Kotlin 支持（2.3.21） |
| AndroidX AppCompat | 1.8.0 |
| Material Components | 1.14.0 |
| core-ktx | 1.19.1 |
| Shizuku API / Provider | 13.1.5 |

`local.properties` 由 Android Studio 自动生成（`sdk.dir`），已被 `.gitignore` 忽略；项目不需要 API Key。检查更新使用 GitHub 公共 API，未登录限流 60 次/小时。

> debug APK 的签名取决于是否提供 `keystore.properties`：提供时与 Release 相同；未提供时为系统默认 debug 签名，不能覆盖 Release 包。两种状态切换需要卸载一次。

## 授权

四个功能分别依赖不同的系统能力：

| 功能 | 系统项 | 需要的授权 |
|---|---|---|
| 导航方式（荣耀 / 华为） | `Settings.Secure.navigation_mode`、`secure_gesture_navigation` + 导航栏 overlay | **Shizuku** |
| 导航方式（AOSP 类） | `Settings.Secure.navigation_mode` | `WRITE_SECURE_SETTINGS`（ADB）或 Shizuku |
| 熄屏时间 | `Settings.System.SCREEN_OFF_TIMEOUT` | 「修改系统设置」`WRITE_SETTINGS` |
| 无线调试 | `Settings.Global.adb_wifi_enabled` | Shizuku，或 `WRITE_SECURE_SETTINGS`（ADB），或 Root |
| 性能模式（荣耀 / 华为） | `Settings.System.SmartModeStatus` | Shizuku（MagicOS 会拒绝普通 App 直接写入）；或「修改系统设置」+ 允许的 ROM |

授权只需要完成一次；卸载重装后需要重新做。Shizuku 服务重启或手机重启后，可能需要在 Shizuku 中重新确认授权。

### A. Shizuku（推荐）

1. 安装 [Shizuku](https://shizuku.rikka.app/)。
2. 按 Shizuku 内引导启动服务（Android 11+ 可以配合无线调试启动）。
3. 打开本 App →「授权与帮助」→ 点击「授予权限」，在系统弹窗中允许。
4. 状态显示「已授权，可直接一键切换」后即可使用全部功能。

荣耀 / 华为的导航切换**必须**使用 Shizuku：系统设置页是通过 signature 权限直接开关导航栏 overlay 的，普通 App 仅写设置项不会让 SystemUI 切换。

### B. ADB 授权（备用）

不使用 Shizuku 时，可以在电脑上通过 ADB 执行一次下面的命令。第一条授予安全设置权限（导航、无线调试），第二条授予「修改系统设置」特殊权限（熄屏时间、性能模式备用路径）：

```bash
adb shell pm grant me.jegxiao.honortools android.permission.WRITE_SECURE_SETTINGS
adb shell appops set me.jegxiao.honortools android:write_settings allow
```

也可以在「授权与帮助」页面点「复制命令」直接复制这两行。执行完回到 App 点「重新检查」。

说明：

- `WRITE_SECURE_SETTINGS` 是受保护权限，安装界面无法授予，只能通过 adb 或 root。
- 这两条命令赋予 App 修改系统设置的能力，请只在自己的、信任的设备上授权。
- 撤销权限：

  ```bash
  adb shell pm revoke me.jegxiao.honortools android.permission.WRITE_SECURE_SETTINGS
  adb shell appops set me.jegxiao.honortools android:write_settings deny
  ```

- 如果 `pm grant` 报 `Unknown package`，先安装 APK。
- 部分系统要求先打开「USB 调试（安全设置）」或登录账号，本项目未适配这些限制。

### C. Root（可选）

「授权与帮助」页面提供「没有电脑？尝试 Root 一键授权」。点击后 App 会执行：

```bash
pm grant me.jegxiao.honortools android.permission.WRITE_SECURE_SETTINGS
appops set me.jegxiao.honortools android:write_settings allow
```

没有可用的 `su` 时会提示失败，不会卡住界面。无线调试和性能模式的写入路径也会在需要时尝试 Root。

## 使用说明

### 主界面

- **导航方式卡片**：显示当前模式（三键 / 二键 / 手势）和说明；按钮文字会变成「切换为手势导航」或「切换为三键导航」。未授权时按钮变成「前往授权」。
- **熄屏时间卡片**：点按进入选择页，可设置七档预设，或直接授予权限后修改。
- **无线调试开关**：直接切换；需要 Android 11+。
- **性能模式开关**：直接切换；仅荣耀 / 华为设备显示可用状态。
- **授权与帮助**：统一管理 Shizuku、ADB、Root 与「修改系统设置」权限。
- **检查更新**：版本号旁有「检查更新」和「在浏览器中打开」两个按钮；前者检查并下载，后者直接打开 Releases latest 页面查看版本（GitHub API 不可用时使用）。首次安装需允许「安装未知应用」。

### 控制中心磁贴

四个磁贴的名称分别是「导航方式」「熄屏时间」「无线调试」「性能模式」。

1. 下拉控制中心，点按编辑（铅笔）按钮。
2. 在可用开关中找到对应磁贴，拖入常用区域。
3. 长按任意磁贴会回到本 App。

「熄屏时间」磁贴是两态开关：

| 磁贴状态 | 系统值 | 点按后 |
|---|---|---|
| 未激活 | 2 分钟（120000 ms） | 切换到 30 分钟 |
| 激活 | 1800000 ms（30 分钟） | 切回 2 分钟 |

如果当前系统值既不是 2 分钟也不是 30 分钟（例如在系统设置里选了 10 分钟），磁贴显示未激活并展示当前值；第一次点按切到 30 分钟，第二次点按回到 2 分钟。

> 旧版「永不熄屏」使用的 `2147483647` 会被 Android 17 / MagicOS 11 的系统设置重置为 30 秒，因此 v1.4 起改用 30 分钟作为长档位。

### 2×2 快捷小组件

在桌面长按空白处 → 小组件 → 找到「荣耀工具箱」（2×2）→ 拖到桌面。四个格子分别对应导航方式、熄屏时间、无线调试、性能模式：

- 点按导航格：在手势与三键之间切换。
- 点按熄屏格：在 30 分钟与 2 分钟之间切换。
- 点按无线调试格：开启 / 关闭无线调试。
- 点按性能格：在性能与均衡之间切换。
- 未授权时点按会自动打开「授权与帮助」。

### 透明占位小组件

在桌面长按空白处 → 小组件 → 找到「透明占位」→ 拖到桌面。

- 初始 1×1，可横向 / 纵向拉伸到任意网格区域。
- 内部只有约 2% 白色填充，加一圈极淡的黑 / 白双色描边；几乎不遮挡壁纸，又能在浅色和深色壁纸上看见边界。
- 点按不会打开 App、不会跳转、不会弹提示；长按仍可进入桌面的编辑 / 缩放。
- 部分桌面（实测荣耀 MagicOS）会对没有点击事件的组件默认打开所属 App，因此组件显式注册了一个空广播来消费点击。
- 它只占桌面网格，不改变桌面本身的背景；是否能把新安装的 App 挤到后面的页面，取决于桌面如何分配新图标位置。

## 实现说明

### 项目结构

```text
app/src/main/java/
├── me/jegxiao/honortools/
│   ├── MainActivity.kt              # 四功能主页
│   ├── ScreenTimeoutActivity.kt     # 熄屏时间选择页
│   ├── SetupActivity.kt             # 授权与帮助
│   ├── core/
│   │   ├── ShizukuManager.kt        # Shizuku 状态、权限与 shell 执行
│   │   ├── RootShell.kt             # Root 备用通道
│   │   ├── UiUtils.kt               # 边到边与系统栏适配
│   │   ├── TileRefresh.kt           # 刷新四个磁贴
│   │   ├── TileNavigation.kt        # Android 14 磁贴启动 Activity
│   │   ├── UpdateChecker.kt         # GitHub Releases 检查、下载与安装
│   │   └── VersionUtils.kt          # versionName / tag 数字段比较
│   ├── features/
│   │   ├── NavModeManager.kt        # 导航方式读写与 overlay 切换
│   │   ├── ScreenTimeout.kt         # 熄屏时间读写与格式化
│   │   ├── WirelessDebug.kt         # 无线调试开关
│   │   └── PerfMode.kt              # 性能模式
│   ├── tiles/                       # 四个 Quick Settings TileService
│   └── widget/
│       ├── ToolboxWidgetProvider.kt # 2×2 RemoteViews 小组件
│       └── TransparentWidgetProvider.kt # 透明占位小组件（空点击广播）
└── rikka/shizuku/
    └── ShizukuAccess.java           # 调用 Shizuku 的 newProcess（非公开 API）
```

### 各功能的系统实现

**导航方式**

- AOSP：`Settings.Secure.navigation_mode`，`0` = 三键，`1` = 二键，`2` = 手势。
- 荣耀 / 华为：`navigation_mode` 使用 `101`（三键）/ `105`（手势），同时维护 `secure_gesture_navigation`（`0` / `1`）。切换时还会用 Shizuku 执行：

  ```bash
  cmd overlay enable-exclusive --category com.android.internal.systemui.navbar.gestural
  # 或
  cmd overlay disable com.android.internal.systemui.navbar.gestural
  cmd overlay disable com.android.internal.systemui.navbar.threebutton
  ```

  最后通过 `cmd overlay list` 与设置值双重校验是否生效。
- AOSP 设备如果只有 Shizuku、没有 `WRITE_SECURE_SETTINGS`，也会走 shell 写 `navigation_mode`。

**熄屏时间**

- 读写 `Settings.System.SCREEN_OFF_TIMEOUT`。
- 预设：15 秒、30 秒、1 分钟、2 分钟、5 分钟、10 分钟、30 分钟。
- Android 17 / MagicOS 11 的系统设置只保留这七档；写入 `2147483647` 等非列表值后，打开系统设置页会被 `com.android.settings` 重置成 30 秒。v1.4 起用 30 分钟（`1800000 ms`）作为长档位。
- 写入后立即回读，系统若把值改成其他档位会报告失败。

**无线调试**

- 读写 `Settings.Global.adb_wifi_enabled`（Android 11+ 的隐藏设置项）。
- 写入优先级：Shizuku shell → `WRITE_SECURE_SETTINGS` 直接写 → Root。
- Shizuku 授权但调用失败时，会继续尝试其他通道，并如实返回失败原因。

**性能模式**

- 读写 `Settings.System.SmartModeStatus`：`5` = 性能模式，`1` = 均衡模式。
- MagicOS 拒绝普通 App 直接写系统设置，因此优先通过 Shizuku 执行 `settings put system SmartModeStatus <值>`。
- 写入后回读校验；设备没有该设置项时，开关直接显示「当前设备不支持」。

**透明占位小组件**

- 初始 1×1、双向可拉伸；背景 `bg_transparent_widget` 只铺约 2% 白色，外加一圈极淡的黑 / 白双色描边。
- 根布局显式绑定一个指向 `TransparentWidgetProvider` 的空广播 `PendingIntent`（action `me.jegxiao.honortools.widget.TRANSPARENT_NOOP`）；`onReceive` 收到后直接返回，不启动任何界面。这样既满足「点按无反应」，也能阻止 MagicOS 桌面在没有点击事件时默认打开所属 App。
- 长按进入桌面编辑 / 缩放由桌面处理；组件不注册配置 Activity，也不发起网络请求。

**检查更新**

- 手动点击主页底部「检查更新」时，GET `https://api.github.com/repos/JegXiao/Honor_Tooles_in_One/releases/latest`，读取 `tag_name`、`html_url` 和 `assets[].browser_download_url`。
- 如果 API 无法访问，主页常驻的「在浏览器中打开」会直接打开 Releases latest 页面；检查失败对话框也提供「重试」和「在浏览器中打开」两个兜底入口。
- 用 `VersionUtils` 按数字段比较 tag（去掉 `v`）与 `BuildConfig.VERSION_NAME`，不使用字符串直接比较。
- 下载 APK 到 `cacheDir/updates`，用 `PackageManager.getPackageArchiveInfo` 校验包名和 `versionCode`；通过 `FileProvider`（`cache-path`）交给系统安装器。
- 未授予「安装未知应用」时跳转 `ACTION_MANAGE_UNKNOWN_APP_SOURCES`，返回后再提示安装。
- `REQUEST_INSTALL_PACKAGES` 只用于调起系统安装器；现代 Android 不允许静默安装，系统仍会要求确认。
- 没有后台轮询；除用户主动点击检查外，App 不发起网络请求。

### Shizuku 接入方式

- 依赖 `dev.rikka.shizuku:api:13.1.5` 与 `provider:13.1.5`，Manifest 中注册 `rikka.shizuku.ShizukuProvider`。
- Shizuku 13.1.5 没有公开 `newProcess()`，所以 `ShizukuAccess.java` 放在 `rikka.shizuku` 包内，直接调用 `Shizuku.requireService().newProcess(...)`，无需反射。
- 所有 shell 命令带超时（默认 8 秒），超时会销毁子进程并返回错误，不会让界面无限等待。
- 磁贴、主页、小组件共用 `ShizukuManager` 的授权状态；授权结果通过 `Shizuku.OnRequestPermissionResultListener` 回到界面刷新。

### 界面与刷新

- 四个功能的主页卡片、磁贴、小组件都由 `ContentObserver` 监听对应设置项 URI，系统值变化后自动刷新。
- 控制中心磁贴遵循 Android 14 的 `PendingIntent` 启动要求；同时声明 `TOGGLEABLE_TILE`。
- 2×2 小组件使用 `RemoteViews`，四个格子各自绑定 `PendingIntent`，操作在 `goAsync()` 后台线程执行，完成后主动刷新；透明占位组件同样使用 `RemoteViews`，初始 1×1。
- 主题使用 Material 3 DayNight 配色，主界面与两个子页面均处理状态栏 / 导航栏 Insets。

## 安全边界与注意事项

- 本 App 只在用户主动点击「检查更新」时访问 GitHub Releases API；下载的 APK 只写入 `cacheDir/updates`，安装需要用户允许「安装未知应用」，系统安装器仍会要求确认。除此之外没有联网、统计、广告或后台上传逻辑。
- App 申请 `INTERNET` 与 `REQUEST_INSTALL_PACKAGES` 两个权限：前者仅用于检查更新，后者仅用于调起系统安装器；没有后台轮询或静默安装。
- 它确实需要很强的系统权限（Shizuku shell / `WRITE_SECURE_SETTINGS` / `WRITE_SETTINGS`）。请只在自己的设备上安装，并在授权前理解这些权限的影响。
- 关闭「无线调试」会立即断开已经建立的无线 ADB 连接；远程调试时请避免误触。
- 切换导航方式后，SystemUI 会短暂重载，这是正常现象。
- 30 分钟档位比 2 分钟更耗电，但它不是「永不」；按电源键、锁屏、低电量策略仍可能关闭屏幕。
- 厂商 ROM 可能静默拒绝写入或把值限制成其他档位；App 会回读校验并提示失败，不会伪造成功。
- Shizuku 重启、手机重启或卸载重装后，授权可能失效；重新打开「授权与帮助」检查即可。
- Root 按钮只在用户主动点击时执行，不会在后台尝试提权。

## 已知限制

- 导航切换只在荣耀 HEY3-W00 上完整验证；AOSP、华为与其他品牌未实机验证。
- 熄屏时间、无线调试、性能模式依赖厂商是否保留对应系统设置项；缺失时 App 会显示不支持或失败。
- Android 17 / MagicOS 11 的系统设置只支持最长 30 分钟，已经无法通过系统设置实现真正的「永不熄屏」。
- Shizuku 的「应用管理」列表在部分版本 / ROM 上可能不显示本应用；以本 App「授权与帮助」的状态为准，不影响已有授权和功能。
- 检查更新使用 GitHub 公共 API，未登录限流 60 次/小时；失败会显示 HTTP 状态或网络错误，并提供「在浏览器中打开」作为兜底，不会静默失败。
- 自更新依赖相同签名；从旧的默认 debug 签名包切到专用签名仍需卸载一次，之后 debug / release 可互相覆盖。
- v1.6 起 `applicationId` 变更：v1.5 及以前的旧包无法通过应用内更新切换到新包，需要手动安装新包。
- 安装更新需要系统「安装未知应用」授权，系统安装器仍会要求确认；App 不做静默安装。
- 多用户、平行空间、分身应用需要各自安装并授权。
- 没有适配 Android 桌面模式、折叠屏展开态的特殊导航栏形态。
- 本项目的 Release 附件名为固定名称 `Honor_Tooles_in_One.apk`，升级时同名覆盖，README 的 `releases/latest/download` 直链不需要随版本修改。

## 版本与发布

- 版本号单一源头：`app/build.gradle.kts` 的 `versionName`（对外）与 `versionCode`（升级序号）。
- 当前版本：**v1.6**（`versionCode = 7`）。
- v1.6 将 `applicationId` / `namespace` 改为 `me.jegxiao.honortools`；「在浏览器中打开」改为打开 Releases latest 页面查看版本。旧包 `me.jegxiao.honortoolbox`（v1.5 及以前）与新包是不同应用，无法覆盖升级，需要单独安装。
- v1.5 新增主页「检查更新」：GitHub Releases 检查、下载 APK、FileProvider + 系统安装器，并提供「在浏览器中打开」兜底；Android Studio debug 构建在存在 `keystore.properties` 时复用专用 release 签名。
- v1.4 新增透明占位小组件；熄屏时间长档位从「永不」改为 30 分钟（Android 17 / MagicOS 11 的系统设置已移除「永不」，非列表值会被重置成 30 秒）。
- v1.1 修复了 v1.0 Release 包启动闪退：AGP 9 默认的类重打包与 Kotlin 集合类冲突，`app/src/main/keepRules/rules.keep` 已用 `-dontrepackage` 关闭该优化。
- Release tag 必须与 `versionName` 的 `vX.Y` 一致；每次发版 `versionCode` 必须递增，否则无法覆盖安装。
- GitHub Actions 在推送 `v*` tag 时构建签名 Release APK，并校验 tag 与 `versionName`、APK 签名。
- 签名密钥只存在于 GitHub Secrets（`RELEASE_KEYSTORE_BASE64`、`RELEASE_KEYSTORE_PASSWORD`、`RELEASE_KEY_ALIAS`、`RELEASE_KEY_PASSWORD`），仓库内没有任何 keystore 或密码。
- 固定签名后，从 v1.0 开始后续版本保持同一 keystore + alias，并递增 `versionCode`，即可覆盖升级。

---

# English

> Navigation, screen timeout, wireless debugging and performance mode in one Honor toolbox app.

**English** · [中文](#荣耀工具箱--honor-toolbox)

---

## Compatibility (read this first)

| Device / OS | Status | Notes |
|---|---|---|
| HONOR (MagicOS) | **Verified on a real device** | Verified on HONOR HEY3-W00 (Android 16 / MagicOS 10.0.0.171); navigation, wireless debugging and performance mode use Shizuku |
| HUAWEI (EMUI / HarmonyOS with Android app support) | Same code path as HONOR, **not verified on a real device** | Navigation and performance mode need Shizuku; values may differ |
| HarmonyOS NEXT | **Not applicable** | Does not run Android APKs |
| AOSP / Pixel / Android One | Implemented per AOSP, **not verified on a Pixel** | Navigation and wireless debugging need adb `WRITE_SECURE_SETTINGS`, or Shizuku |
| Xiaomi / Redmi / Samsung / OPPO / vivo | Navigation not adapted | These ROMs may use private settings; the other features depend on whether the system settings exist |
| Below Android 10 | No gesture navigation | Gesture navigation is available from Android 10 (API 29) |
| Below Android 11 | Wireless debugging unavailable | Wireless debugging is available from Android 11 (API 30) |
| Android 17 / MagicOS 11 | No "never" screen timeout | System Settings keeps only 15 s–30 min; the app uses 30 minutes as the long option |
| Non-HONOR / non-HUAWEI | Performance mode unavailable | `SmartModeStatus` only exists on MagicOS / EMUI; the switch shows "Not supported" |
| Tablets / foldables / desktop mode | Not adapted | Navigation bar forms and values may differ |
| Multi-user / Parallel Space / app cloning | Separate authorization | System settings and Shizuku grants are per user |

> The project has only been fully verified on HONOR HEY3-W00. Check the table before assuming it will work on another brand.

## Features

- **Navigation mode**: toggle between 3-button and gesture navigation. HONOR / HUAWEI use Shizuku to run `settings` + `cmd overlay`; AOSP writes `navigation_mode` with `WRITE_SECURE_SETTINGS`.
- **Screen timeout**: seven presets (15 s to 30 min); the Quick Settings tile toggles between 2 minutes and 30 minutes. Android 17 / MagicOS 11 has removed "never"; 30 minutes is the longest value the system keeps stable.
- **Wireless debugging**: one-tap toggle for Android 11+ wireless debugging, without opening Developer options.
- **Performance mode**: toggle HONOR MagicOS / HUAWEI EMUI performance and balanced modes.
- **Four Quick Settings tiles**: Navigation, Screen timeout, Wireless debugging, Performance mode.
- **2×2 home screen widget**: four cells, one per feature, with live state.
- **Transparent spacer widget**: starts at 1×1, resizes in both directions, nearly transparent with a very faint dual-tone border; tapping does nothing. Useful for reserving empty home screen space or pushing new apps to later pages.
- **Unified setup page**: manage Shizuku, ADB, Root and the "Modify system settings" special access in one place.
- **Update check**: the "Check for updates" button at the bottom of the home screen queries GitHub Releases, downloads a newer APK and opens the system installer; if the GitHub API is unreachable, the "Open in browser" button next to it opens the Releases latest page so you can inspect the version. No background polling.
- **No always-on background service, no analytics, no ads**; network is used only for a manual update check. Dark mode and edge-to-edge UI.
- Every write is verified by reading the setting back; failures are reported instead of silently pretending success.

## Quick Start

### Install the APK

1. Download the latest `Honor_Tooles_in_One.apk` from [Releases](https://github.com/JegXiao/Honor_Tooles_in_One/releases/latest).
   Stable direct link: <https://github.com/JegXiao/Honor_Tooles_in_One/releases/latest/download/Honor_Tooles_in_One.apk>
2. Open the app and complete Shizuku or ADB authorization in "Setup & help".
3. Return to the home screen; the four cards show the live system state.

> If you previously installed a debug build without the dedicated signing config, uninstall it before installing the Release APK: debug and release certificates differ, so they cannot be installed over each other. Uninstalling clears the adb grant, Shizuku grant and home screen widgets.
>
> When `keystore.properties` exists at the project root (git-ignored), Android Studio debug builds also use the dedicated release keystore, so debug and release APKs can overwrite each other as long as `versionCode` does not decrease.
>
> Starting with v1.0, releases use a fixed certificate, so later versions can be installed over earlier ones as long as `versionCode` increases.
>
> **Package change**: starting with v1.6 the `applicationId` is `me.jegxiao.honortools`. The old package `me.jegxiao.honortoolbox` (v1.5 and earlier) is a separate app and cannot be upgraded in place; install the new package separately.

Release APK certificate SHA-256:

```text
13:13:03:97:63:6C:E8:F6:B5:D2:4C:1A:90:0E:E6:A1:03:A6:F3:77:69:84:CA:D3:FA:DA:40:09:2B:C4:F7:62
```

### Build from source

```bash
git clone https://github.com/JegXiao/Honor_Tooles_in_One.git
cd Honor_Tooles_in_One
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

You can also open the project in Android Studio, wait for Gradle Sync, connect a phone and press Run.

### Local signing (Android Studio uses the dedicated keystore)

Create `keystore.properties` at the project root (git-ignored, never commit it):

```properties
storeFile=C:/path/to/Honor_Tooles_in_One-release.jks
storePassword=your-password
keyAlias=honortoolbox
keyPassword=your-password
```

`app/build.gradle.kts` reads this file: when present, both debug and release use the same dedicated keystore; otherwise it falls back to `RELEASE_*` environment variables (CI), and without either, debug uses the system debug key and release is unsigned.

> Switching from an old default-debug-signed build to the dedicated signature still requires one uninstall. After that, debug and release share the same certificate and can overwrite each other (versionCode must not decrease).

Build requirements (read from `app/build.gradle.kts`, the Gradle wrapper and actual builds):

| Item | Version |
|---|---|
| Android Gradle Plugin | 9.5.1 |
| Gradle | 9.6.0 |
| compileSdk / targetSdk | 37 |
| minSdk | 24 (Android 7.0) |
| JDK | 17 or newer (CI uses Temurin 21; local verification used 25) |
| Kotlin | Built-in Kotlin support in AGP 9.5.1 (2.3.21) |
| AndroidX AppCompat | 1.8.0 |
| Material Components | 1.14.0 |
| core-ktx | 1.19.1 |
| Shizuku API / Provider | 13.1.5 |

`local.properties` is generated by Android Studio (`sdk.dir`) and is git-ignored. The project needs no API key. Update checks use the public GitHub API, which is rate-limited to 60 requests/hour without authentication.

> A debug APK's signature depends on whether `keystore.properties` is present: with it, debug matches release; without it, debug uses the system debug key and cannot be installed over a release APK. Switching between these two states requires an uninstall.

## Authorization

The four features rely on different system capabilities:

| Feature | System setting | Required access |
|---|---|---|
| Navigation (HONOR / HUAWEI) | `Settings.Secure.navigation_mode`, `secure_gesture_navigation` + navigation bar overlays | **Shizuku** |
| Navigation (AOSP-like) | `Settings.Secure.navigation_mode` | `WRITE_SECURE_SETTINGS` (adb) or Shizuku |
| Screen timeout | `Settings.System.SCREEN_OFF_TIMEOUT` | "Modify system settings" `WRITE_SETTINGS` |
| Wireless debugging | `Settings.Global.adb_wifi_enabled` | Shizuku, or `WRITE_SECURE_SETTINGS` (adb), or root |
| Performance mode (HONOR / HUAWEI) | `Settings.System.SmartModeStatus` | Shizuku (MagicOS rejects direct writes from third-party apps); or `WRITE_SETTINGS` on ROMs that allow it |

Authorization is one-time; uninstalling and reinstalling requires it again. After a phone reboot or a Shizuku service restart, you may need to re-confirm the grant in Shizuku.

### A. Shizuku (recommended)

1. Install [Shizuku](https://shizuku.rikka.app/).
2. Start its service following the in-app guide (Android 11+ can use wireless debugging to start it).
3. Open this app → "Setup & help" → "Grant permission" and allow the system dialog.
4. Once the status reads "Granted", all features are available.

Navigation switching on HONOR / HUAWEI **requires** Shizuku: the system Settings app toggles the navigation bar overlay with a signature permission, and a third-party app cannot make SystemUI switch by writing the setting alone.

### B. ADB (fallback)

Without Shizuku, run these commands once from a computer. The first grants secure-settings access (navigation, wireless debugging); the second grants the "Modify system settings" special access (screen timeout and the performance-mode fallback):

```bash
adb shell pm grant me.jegxiao.honortools android.permission.WRITE_SECURE_SETTINGS
adb shell appops set me.jegxiao.honortools android:write_settings allow
```

The "Copy command" button in "Setup & help" copies both lines. Press "Recheck" when done.

- `WRITE_SECURE_SETTINGS` is a protected permission; it cannot be granted from the install UI, only via adb or root.
- These commands give the app the ability to change system settings. Only authorize on your own, trusted device.
- Revoke with:

  ```bash
  adb shell pm revoke me.jegxiao.honortools android.permission.WRITE_SECURE_SETTINGS
  adb shell appops set me.jegxiao.honortools android:write_settings deny
  ```

- If `pm grant` reports `Unknown package`, install the APK first.
- Some systems require "USB debugging (Security settings)" or an account login; these restrictions are not handled by this project.

### C. Root (optional)

"Setup & help" offers "No computer? Try one-tap Root authorization". The app runs:

```bash
pm grant me.jegxiao.honortools android.permission.WRITE_SECURE_SETTINGS
appops set me.jegxiao.honortools android:write_settings allow
```

It reports failure if `su` is unavailable instead of freezing the UI. Wireless debugging and performance mode also try root when needed.

## Usage

### Home screen

- **Navigation card**: shows the current mode (3-button / 2-button / gesture); the button changes to "Switch to gesture navigation" or "Switch to 3-button navigation". Without authorization it becomes "Go to setup".
- **Screen timeout card**: opens the picker with seven presets; 30 minutes is the longest stable value.
- **Wireless debugging switch**: toggles directly; requires Android 11+.
- **Performance mode switch**: toggles directly; only meaningful on HONOR / HUAWEI.
- **Setup & help**: manages Shizuku, ADB, Root and "Modify system settings".
- **Check for updates**: two buttons next to the version — "Check for updates" queries GitHub Releases and downloads a newer APK, while "Open in browser" opens the Releases latest page so you can inspect the version (useful when the GitHub API is unreachable). The first install requires allowing "install unknown apps".

### Quick Settings tiles

The four tiles are "Navigation", "Screen timeout", "Wireless debugging" and "Performance mode".

1. Swipe down to open Quick Settings, tap Edit (pencil).
2. Find a tile and drag it into the active area.
3. Long-press any tile to open this app.

The "Screen timeout" tile is a two-state switch:

| Tile state | System value | After tap |
|---|---|---|
| Inactive | 2 minutes (120000 ms) | 30 minutes |
| Active | 1800000 ms (30 minutes) | 2 minutes |

If the current value is neither 2 minutes nor 30 minutes (for example 10 minutes chosen in system Settings), the tile is inactive and shows the current value; the first tap sets 30 minutes, the second returns to 2 minutes.

> The old "never" value `2147483647` is reset to 30 seconds by Android 17 / MagicOS 11 Settings, so v1.4 uses 30 minutes instead.

### 2×2 quick widget

Long-press an empty area → Widgets → "Honor Toolbox" (2×2) → drag to the home screen. The four cells control navigation, screen timeout, wireless debugging and performance mode:

- Navigation cell: toggles gesture / 3-button.
- Timeout cell: toggles 30 minutes / 2 minutes.
- Wireless debugging cell: on / off.
- Performance cell: performance / balanced.
- Tapping a cell without authorization opens "Setup & help".

### Transparent spacer widget

Long-press an empty area → Widgets → "Transparent spacer" → drag to the home screen.

- Starts at 1×1; resizes horizontally and vertically.
- About 2% white fill plus a very faint black/white border; almost invisible over the wallpaper but still visible on both light and dark backgrounds.
- Tapping does not open the app, navigate, or show anything; long-press still enters the launcher's edit/resize mode.
- Some launchers (HONOR MagicOS observed) open the owning app when a widget has no click event, so the widget registers an explicit no-op broadcast to consume the tap.
- It only occupies grid cells and does not change the launcher background; whether new apps move to later pages depends on the launcher.

## Implementation Notes

### Project layout

```text
app/src/main/java/
├── me/jegxiao/honortools/
│   ├── MainActivity.kt              # Four-feature dashboard
│   ├── ScreenTimeoutActivity.kt     # Screen timeout picker
│   ├── SetupActivity.kt             # Setup & help
│   ├── core/
│   │   ├── ShizukuManager.kt        # Shizuku state, permission and shell execution
│   │   ├── RootShell.kt             # Root fallback
│   │   ├── UiUtils.kt               # Edge-to-edge and system bar handling
│   │   ├── TileRefresh.kt           # Refresh all four tiles
│   │   ├── TileNavigation.kt        # Android 14 tile-to-activity launch
│   │   ├── UpdateChecker.kt         # GitHub Releases check, download and install
│   │   └── VersionUtils.kt          # Numeric versionName/tag comparison
│   ├── features/
│   │   ├── NavModeManager.kt        # Navigation mode + overlay switching
│   │   ├── ScreenTimeout.kt         # Screen timeout read/write/format
│   │   ├── WirelessDebug.kt         # Wireless debugging switch
│   │   └── PerfMode.kt              # Performance mode
│   ├── tiles/                       # Four Quick Settings TileServices
│   └── widget/
│       ├── ToolboxWidgetProvider.kt # 2×2 RemoteViews widget
│       └── TransparentWidgetProvider.kt # Transparent spacer widget (no-op click)
└── rikka/shizuku/
    └── ShizukuAccess.java           # Calls Shizuku newProcess (non-public API)
```

### Per-feature implementation

**Navigation**

- AOSP: `Settings.Secure.navigation_mode`, `0` = 3-button, `1` = 2-button, `2` = gesture.
- HONOR / HUAWEI: `navigation_mode` uses `101` (3-button) / `105` (gesture), with `secure_gesture_navigation` (`0` / `1`). The switch also runs, through Shizuku:

  ```bash
  cmd overlay enable-exclusive --category com.android.internal.systemui.navbar.gestural
  # or
  cmd overlay disable com.android.internal.systemui.navbar.gestural
  cmd overlay disable com.android.internal.systemui.navbar.threebutton
  ```

  The result is verified against both `cmd overlay list` and the settings value.
- AOSP devices with Shizuku but no `WRITE_SECURE_SETTINGS` use the shell to write `navigation_mode`.

**Screen timeout**

- Reads/writes `Settings.System.SCREEN_OFF_TIMEOUT`.
- Presets: 15 s, 30 s, 1 min, 2 min, 5 min, 10 min, 30 min.
- Android 17 / MagicOS 11 Settings keeps only these seven values; writing `2147483647` is reset to 30 seconds by `com.android.settings`. v1.4 uses 30 minutes (`1800000 ms`) as the long option.
- The value is read back immediately; if the ROM clamps it to another preset, the app reports failure.

**Wireless debugging**

- Reads/writes `Settings.Global.adb_wifi_enabled` (hidden setting on Android 11+).
- Write order: Shizuku shell → `WRITE_SECURE_SETTINGS` direct write → root.
- If Shizuku is granted but fails, the app tries the other paths and reports the real failure.

**Performance mode**

- Reads/writes `Settings.System.SmartModeStatus`: `5` = performance, `1` = balanced.
- MagicOS rejects direct system-setting writes from ordinary apps, so the app prefers `settings put system SmartModeStatus <value>` through Shizuku.
- The value is read back; if the setting does not exist, the switch shows "Not supported".

**Transparent spacer widget**

- Starts at 1×1 and resizes in both directions; `bg_transparent_widget` uses about 2% white fill plus a very faint black/white dual-tone border.
- The root layout explicitly binds a no-op broadcast `PendingIntent` (action `me.jegxiao.honortools.widget.TRANSPARENT_NOOP`) to `TransparentWidgetProvider`; `onReceive` returns immediately. This consumes the tap and also prevents MagicOS from opening the owning app when a widget has no click event.
- Long-press editing/resizing is handled by the launcher; the widget declares no configuration activity and makes no network requests.

**Update check**

- A manual tap on "Check for updates" (bottom of the home screen) GETs `https://api.github.com/repos/JegXiao/Honor_Tooles_in_One/releases/latest` and reads `tag_name`, `html_url` and `assets[].browser_download_url`.
- If the API is unreachable, the permanent "Open in browser" button opens the Releases latest page; the failure dialog also offers "Retry" and "Open in browser".
- `VersionUtils` compares numeric segments of the tag (without `v`) against `BuildConfig.VERSION_NAME`; raw string comparison is not used.
- The APK is downloaded to `cacheDir/updates`, its package name and `versionCode` are verified with `PackageManager.getPackageArchiveInfo`, and `FileProvider` (`cache-path`) hands it to the system installer.
- Without the "install unknown apps" grant, the app opens `ACTION_MANAGE_UNKNOWN_APP_SOURCES` and prompts the user to install after returning.
- `REQUEST_INSTALL_PACKAGES` is used only to launch the system installer; modern Android does not allow silent installation and the system still asks for confirmation.
- There is no background polling; the app makes no network request except when the user explicitly checks for updates.

### Shizuku integration

- Depends on `dev.rikka.shizuku:api:13.1.5` and `provider:13.1.5`; the manifest registers `rikka.shizuku.ShizukuProvider`.
- Shizuku 13.1.5 does not expose `newProcess()` publicly, so `ShizukuAccess.java` lives in the `rikka.shizuku` package and calls `Shizuku.requireService().newProcess(...)` directly, without reflection.
- Every shell command has a timeout (8 s by default); on timeout the child process is destroyed and an error is returned.
- Tiles, the home screen and the widget share `ShizukuManager`; permission results refresh the UI through `Shizuku.OnRequestPermissionResultListener`.

### UI and refresh

- The dashboard cards, tiles and widget observe the relevant settings URIs with `ContentObserver`, so external changes also refresh the UI.
- Tiles follow the Android 14 `PendingIntent` requirement and declare `TOGGLEABLE_TILE`.
- The 2×2 widget uses `RemoteViews`; each cell has its own `PendingIntent`. Actions run on a background thread via `goAsync()` and refresh the widget afterwards. The transparent spacer widget also uses `RemoteViews` and starts at 1×1.
- Material 3 DayNight colors; all three screens handle status/navigation bar insets and edge-to-edge display.

## Security Boundaries

- The app accesses the GitHub Releases API **only when the user taps "Check for updates"**; downloaded APKs are written only to `cacheDir/updates`, installation requires the user to allow "install unknown apps", and the system installer still asks for confirmation. There is no other networking, analytics, advertising or upload code.
- The app requests `INTERNET` and `REQUEST_INSTALL_PACKAGES`: the former is only for update checks, the latter only to launch the system installer. There is no background polling or silent installation.
- It does require powerful system permissions (Shizuku shell / `WRITE_SECURE_SETTINGS` / `WRITE_SETTINGS`). Only install it on your own device and understand these permissions before granting them.
- Turning off wireless debugging immediately disconnects any established wireless ADB connection. Avoid accidental taps while debugging remotely.
- Switching the navigation mode makes SystemUI reload briefly; this is expected.
- The 30-minute option uses more battery than 2 minutes, but it is not "never"; the power button, lock screen, low battery and device policies can still turn the screen off.
- Vendor ROMs may silently reject writes or clamp values. The app reads values back and reports failures rather than faking success.
- Shizuku grants can be lost after a Shizuku service restart, a phone reboot or a reinstall; check "Setup & help" again.
- The Root button only runs when the user taps it; the app never attempts privilege escalation in the background.

## Known Limitations

- Navigation switching is fully verified only on HONOR HEY3-W00; AOSP, HUAWEI and other brands are untested.
- Screen timeout, wireless debugging and performance mode depend on the vendor keeping the corresponding system settings. If missing, the app reports unsupported or failure.
- Android 17 / MagicOS 11 supports at most 30 minutes; a true "never" can no longer be set through system settings.
- Shizuku's "App management" list may not show this app on some versions/ROMs; use the app's "Setup & help" status instead. It does not affect existing authorization or functionality.
- Update checks use the public GitHub API, which is limited to 60 requests/hour without authentication; failures show the HTTP status or a network error and offer "Open in browser" as a fallback instead of failing silently.
- Self-update depends on matching signatures; switching from an old default-debug-signed build to the dedicated signature still requires one uninstall. Afterwards debug and release can overwrite each other.
- The `applicationId` changed in v1.6: builds v1.5 and earlier cannot switch to the new package through the in-app updater; install the new package manually.
- Installing an update requires the system "install unknown apps" grant, and the system installer still asks for confirmation; the app never installs silently.
- Multi-user, Parallel Space and app cloning require separate installs and grants.
- Android desktop mode and special navigation bar layouts on unfolded foldables are not adapted.
- The release asset uses the fixed name `Honor_Tooles_in_One.apk`, so upgrades overwrite it by name and the README `releases/latest/download` link never needs updating.

## Version and Releases

- Single version source: `versionName` (public) and `versionCode` (upgrade counter) in `app/build.gradle.kts`.
- Current version: **v1.6** (`versionCode = 7`).
- v1.6 changes the `applicationId` / `namespace` to `me.jegxiao.honortools` and makes "Open in browser" open the Releases latest page so you can inspect the version. The old package `me.jegxiao.honortoolbox` (v1.5 and earlier) is a separate app and cannot be upgraded in place.
- v1.5 adds the "Check for updates" flow: GitHub Releases check, APK download, FileProvider + system installer, plus an "Open in browser" fallback; Android Studio debug builds reuse the dedicated release keystore when `keystore.properties` is present.
- v1.4 adds the transparent spacer widget and changes the long screen-timeout option from "never" to 30 minutes (Android 17 / MagicOS 11 Settings removed "never" and resets non-listed values to 30 seconds).
- v1.1 fixes a startup crash in the v1.0 release build: AGP 9's default class repackaging conflicted with Kotlin collection classes. `app/src/main/keepRules/rules.keep` now disables that optimization with `-dontrepackage`.
- A release tag must match `versionName` as `vX.Y`; `versionCode` must increase every release, otherwise the APK cannot be installed over the previous one.
- GitHub Actions builds the signed release APK when a `v*` tag is pushed, and verifies the tag/version and APK signature.
- Signing material exists only in GitHub Secrets (`RELEASE_KEYSTORE_BASE64`, `RELEASE_KEYSTORE_PASSWORD`, `RELEASE_KEY_ALIAS`, `RELEASE_KEY_PASSWORD`); the repository contains no keystore or password.
- With the fixed certificate, later versions can be installed over v1.0 as long as the same keystore/alias is used and `versionCode` increases.