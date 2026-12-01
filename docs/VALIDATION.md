# V6.5 发布验证

验证日期：2026-12-01。基线为仓库提交 `e666ca4fddfbba2e0b8a09b13cf8c4e4dd3bf33d` 的 V6.4，修改前已归档原源码并重新构建、执行原测试。

## APK 和签名

- 包名：`dev.mi14.audiofxauto`，versionName `0.6.5-test`，versionCode `11`（原版为 10）。
- minSdk / targetSdk / compileSdk 均为 36；代码支持在 houji 的 API 36 / 37 上运行。
- 新 APK SHA-256：`4c1307c2b90f02819179c79d397838f18b20801e22afa1da6c9c66585bf574fe`。
- 原 V6.4 APK SHA-256：`044612eb4f92cedc55331697526f21dacb6fcbb69b4f53c47e22dc4472a86513`。
- 新旧 APK 均通过 apksig 的 API 36 和 API 37 签名校验，使用 v3 验证路径；该校验输出 v2=false 不代表 v2 签名不存在。
- 两者证书 SHA-256 一致：`ba8a6a4f7f8ce9a2bab6e8a97c9d8f189d0e9f3fcc3d9c18f26c3864fbb7df80`。包名相同、版本递增，具备覆盖升级条件；没有执行手机安装。
- 使用现有发布密钥在外部签名，私钥和密码不在源码包或仓库中。

## 本次实际检查

| 检查 | 结果 |
| --- | --- |
| V6.4 原源码构建与原测试 | PASS |
| V6.5 编译及签名 | PASS；4 项已有源码警告、1 项已有签名工具弃用警告 |
| 原策略/回归/持久化/双后端测试 | 44 + 20 + 14 + 15 = 93 项断言 PASS |
| 新增兼容性与异常接口测试 | 32 项断言 PASS |
| 锁定 Android 16 框架身份接口签名 | PASS；加载类但不初始化或调用 |
| 页面逻辑、触摸数学 | 33 项、10,160 项断言 PASS |
| APK 签名、包名、版本、ZIP CRC、DEX 校验与 4 字节对齐 | PASS |
| 新版类与 probe 已打包、未捆绑平台类 | PASS |

构建：WSL Ubuntu 24.04 / Python 3.12 / Java 17。完整回归：Windows Python 3.13 / Java 25。首次 Java 17 加载框架测试失败（要求 Java 21+），更换到已有 Java 25 后重跑完整测试通过。测试不模拟 Binder、真实音频、系统 UI 或后台生命周期。

可复查 [实际输出](VALIDATION_OUTPUT_V65.md)、[构建命令](BUILD.md) 和 [Android 17 验收步骤](ANDROID17.md)。旧版发布信息保存在 [V6.4 历史记录](VALIDATION_V64.md)，不能当作新系统已验证。

## 待真机验证

Android 17 手机未连接，未提供新固件框架和 MiSound 文件。核心接口的真实兼容、shell 权限、两套后端写入/读回、波点音乐听感、设备切换与锁屏/熄屏生命周期均未验证。系统页面同步在 Android 17 上仍未启用。不能声称升级已在手机端完整解决。
