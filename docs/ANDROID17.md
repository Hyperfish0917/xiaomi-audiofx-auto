# Android 17 升级与验收

V6.5（0.6.5-test，versionCode 11）以已交付的 V6.4 为基线，允许小米 14 / houji 在 Android 16、17（API 36、37）上运行。Android 17 的小米私有接口、真实声音和锁屏生命周期仍需真机验收；本版是兼容测试版。

## 本次调整

- 统一界面、后台服务、shell 子进程的系统版本检查；仍要求 Shizuku shell UID 2000，不允许 root 或未知机型/未来系统。
- 启动时先检查使用到的核心身份与厂商接口签名，不创建音效对象、不调用这些方法。缺失时记录 `compatibility.ERROR`，在应用方案前终止。签名匹配只说明接口形状匹配，不证明权限或 DSP 行为。
- 修复双后端 EQ 被旧固件指纹绑定的问题。支持范围内继续同步 Dolby 与 MiSound 参数，不同时开启两套音效。旧固件已确认不可读的 MiSound 接口仍跳过；新固件使用原定长读取，失败有独立状态，不尝试猜缓冲区长度。
- 保留现有规则、预设、存储格式、路由/通话/控制权检查及前台服务。没有配置迁移或默认规则覆盖。
- 系统 EQ **页面同步**仍限已验证的 Android 16 固件及 MiSound 版本。Android 17 点击该按钮只给出说明，界面和服务均在打开系统页之前检查，避免系统页重新应用自己的曲线。App 内 EQ 和后台自动切换不依赖该按钮。

## 系统变更审阅

已检查 [Android 17 对所有应用的行为变化](https://developer.android.com/about/versions/17/behavior-changes-all) 和 [面向 API 37 的行为变化](https://developer.android.com/about/versions/17/behavior-changes-17)。现有代码使用公开 Handler/Looper 调度，不反射 MessageQueue；身份修复修改进程内的实例字段，不修改 static final 字段。

本次保留 compileSdk / targetSdk 36、minSdk 36，扩展的是 Android 17 运行兼容性，没有声称已经完成 targetSdk 37 迁移。所有应用都受影响的系统限制仍适用，尤其后台音频及厂商后台管理需要真机检查。现有 connectedDevice 前台服务及有界 WakeLock 保留，不新增常驻轮询写 EQ。没有 Android 17 小米框架文件，不能宣称其私有接口已逐一核验。

## 覆盖安装

1. 在旧 App 中停止自动切换，记下当前外放、蓝牙设备的方案。不要卸载或清除数据。
2. 安装 `AudioFxAuto_v65.apk`。本次产物与仓库 V6.4 APK 的包名、证书一致，版本号递增。系统若仍拒绝安装，保留错误提示，勿先卸载。
3. 系统升级后重新启动 Shizuku（无线调试 / ADB shell 模式），打开 App，确认 Shizuku、附近设备及通知权限。
4. 检查原有设备规则与自定义 EQ 仍在，再开启自动切换。确认显示当前输出和方案。允许后台运行、自启动，解除该 App 的省电限制。

可选电脑 ADB 安装（先在手机授权该电脑，APK 位于当前目录）：

```sh
adb install -r AudioFxAuto_v65.apk
adb shell am start -n dev.mi14.audiofxauto/.MainActivity
```

预期安装输出 `Success`，关于页显示 V6.5。签名验证通过并不等于实际安装已验证；本地没有代替用户执行手机安装。

## 按顺序验收

1. 用波点音乐 `cn.wenyu.bodian` 持续播放同一段音乐，音量适中且固定。先用外放“杜比 + 沉浸声”。只在本 App 修改预设：平直 → 暖声 → 平直，每次保存并等待约 5 秒，比较听感。暖声为 `[0,25,50,25,0,0,-25,-25,-25,0]`，平直为十段全零。
2. 测试过程中不要打开系统 EQ 页，避免其私有预设覆盖测试参数；也不要以系统滑杆有没有移动作为结果。若误打开，先退出，回 App 点“重新应用当前方案”，再重新比较。
3. 点“只读检查当前状态”，确认不会改写曲线。导出日志检查最新 `probe=AFX_AUTO_V65`、`sdk=37`、`context.identity=PASS`、`compatibility.signatures=MATCH`。这些是调用路径证据，不替代听感。
4. 检查 `apply.eq.backend.dolby`、`apply.eq.backend.misound` 及 `final.eq.backend.*` 的独立结果：`VERIFIED` 为参数读回匹配；`UNVERIFIED` 为无法读回，写入阶段结合每段 status 判断是否已发送；`FAILED` 为该后端失败；`SKIPPED/NOT_RUN` 为有意跳过/未执行。不能把一个后端成功当成全体成功。
5. 保留原规则，连接不同蓝牙设备，确认显示实际输出及各自方案。原声设备不写自定义 EQ；“保持现有 EQ”不写入，“平直”主动归零。先确认亮屏切换，再在锁屏、熄屏状态分别连接/断开、切换蓝牙输出。等待约 5 秒后解锁查看事件与输出，听感仍需用户确认。
6. 验证通话时暂缓、通话结束恢复；停止 Shizuku 后状态应显示不可用，重新启动并恢复自动切换后可继续。不要把无权限或后台服务被结束时的表现当作通过。
7. Android 17 点击“同步到系统均衡器”应提示尚未适配，**不会跳到系统页**。此功能尚未在新固件启用。

## 出错时收集和恢复

先关闭自动切换，停止音乐；需要时在系统音效设置中手动恢复平直 EQ 和熟悉的音效。关闭服务会保留最后参数，不自动回滚。无需卸载，也无需重置设备规则。V6.4 版本号更低且拒绝 Android 17，不能把直接降级当作本次恢复方法。

若有 `compatibility.ERROR`、权限错误或切换无效，提供升级后的 HyperOS 版本及最新 V6.5 对应的错误片段。App“设置 → 导出诊断日志”可导出；日志包含设备名称，分享前自行遮盖。累计日志里的旧 probe 不能代表 V6.5 本次运行。

可选只读命令（电脑 ADB）：

```sh
adb shell getprop ro.build.fingerprint
adb shell getprop ro.build.version.sdk
adb shell getprop ro.product.device
adb shell dumpsys package com.miui.misound
```

前三项预期为新固件指纹、`37`、`houji`；最后一项只需提供 `versionCode`、`versionName`，不要直接发送完整输出。aShell You 中使用相同命令时去掉 `adb shell` 前缀。命令只读取信息，不写设置，不需要恢复操作。

新固件系统页面同步需要该版 MiSound/框架与控件路径证据；不通过猜测点击坐标或取消版本检查来启用。
