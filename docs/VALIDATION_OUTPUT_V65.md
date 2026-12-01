# V6.5 本地执行输出

2026-12-01。路径以 `<project>` 替代，其余保留本次命令输出。原版先构建及测试，再修改；没有真机执行记录。

首次新测试使用 Java 17，因框架 class version 65 无法加载而失败；改用本机 Java 25 后完整通过。构建仍用 WSL Java 17。首次失败记录保存在本地工作证据目录，不把失败算作通过。

## v64-build

```text
----------
1. WARNING in <project>/src/mi14/audiofx/MiSoundEq.java (at line 16)
	public static final class UnsupportedRead extends Exception {
	                          ^^^^^^^^^^^^^^^
The serializable class UnsupportedRead does not declare a static final serialVersionUID field of type long
----------
----------
2. WARNING in <project>/src/mi14/audiofx/NativeProbe.java (at line 848)
	if (Looper.getMainLooper() == null) Looper.prepareMainLooper();
	                                           ^^^^^^^^^^^^^^^^^
The method prepareMainLooper() from the type Looper is deprecated
----------
----------
3. WARNING in <project>/src/mi14/audiofx/eqpage/PageSyncRunner.java (at line 236)
	stage("MAIN_LOOPER"); if (Looper.getMainLooper() == null) Looper.prepareMainLooper();
	                                                                 ^^^^^^^^^^^^^^^^^
The method prepareMainLooper() from the type Looper is deprecated
----------
4. WARNING in <project>/src/mi14/audiofx/eqpage/PageSyncRunner.java (at line 254)
	stage("AUTOMATION_CONSTRUCTOR"); ui = new UiAutomation(callbacks.getLooper(), connection);
	                                          ^^^^^^^^^^^^
The constructor UiAutomation(Looper, IUiAutomationConnection) is deprecated
----------
4 problems (4 warnings)
UNSIGNED: not installable until signed with your own key. See docs/BUILD.md.
APK: <project>/dist/AudioFxAuto_v64-unsigned.apk
SHA256: 0854fa270b31998e4cd997350ad332c62300012c856d665f067f14249fa4e2ae
```

## v64-tests

```text
----------
1. WARNING in <project>/src/mi14/audiofx/MiSoundEq.java (at line 16)
	public static final class UnsupportedRead extends Exception {
	                          ^^^^^^^^^^^^^^^
The serializable class UnsupportedRead does not declare a static final serialVersionUID field of type long
----------
1 problem (1 warning)
PASS speaker defaults Dolby + immersion + supplied photo
PASS new Bluetooth uses original sound + flat
PASS photo vector exact
PASS photo gain conversion
PASS stock interpolation and mean normalization
PASS flat resets every Dolby band
PASS flat resets every MiSound band
PASS malformed EQ length
PASS reject excessive positive gain
PASS reject excessive negative gain
PASS reject nonstep gain
PASS MAC canonicalization
PASS missing address has default policy
PASS redacted address has default policy
PASS valid key must be canonical
PASS same name different identity has different settings
PASS serialize roundtrip retains device profile
PASS serialize roundtrip retains photo curve
PASS unknown device follows changed default
PASS original sound never on speaker
PASS original sound excludes immersion
PASS original sound excludes nonflat EQ
PASS deleted referenced preset rejected
PASS flat protected
PASS explicit keep accepts no-write mode
PASS empty name rejected
PASS invalid JSON never silently resets configuration
PASS unknown schema rejected
PASS fractional configuration rejected
PASS speaker route
PASS A2DP specific device
PASS LE specific device
PASS same device repeated accepted
PASS multiple different BT outputs defer
PASS speaker + BT mixed output defers
PASS two unknown BT outputs defer
PASS call defers
PASS empty route defers
PASS USB output defers
PASS address list mismatch defers
PASS single unknown device uses default
PASS switching between connected BT devices changes key
PASS preset owns its data
PASS editing draft does not change stored rule
RESULT=44 passed
PASS stock 10-byte getter succeeds where V6 32-byte getter failed
PASS wire gain values match supplied preset
PASS only six changed bands written
PASS independent verification avoids repeating writes
PASS flat zero really read back and not assumed
PASS unsupported getter still allows exact stock setter
PASS write accepted is explicitly unverified, never PASS
PASS unsupported getter is bounded to before and after, not ten repeated failures
PASS native setter error stops remaining bands
PASS permission failure never triggers write fallback
PASS malformed read never treated as flat
PASS invalid native length rejected before write
PASS accepted write with stale native readback fails
PASS EQ error occurs after complete effect commit
PASS EQ error does not convert mode success to mode failure
PASS partial result has distinct exit code
PASS failed route or mode stops every EQ write
PASS unverified EQ has separate non-success exit code
PASS core failure dominates EQ success
PASS verified EQ and intentionally bypassed EQ succeed
REGRESSION_RESULT=20 passed
PASS all profiles verified before stock save
PASS stock save command is integer parameter 5 value 150994944
PASS read-only success performs no write or save
PASS later overwrite is detected without repairing it
PASS matching prior transient curve is saved without band rewrites
PASS last-profile preflight failure prevents every mutation
PASS invalid profile count prevents reads and mutations
PASS invalid enable read is not treated as disabled
PASS rejected native write prevents save and remaining writes
PASS stale readback never saves unverified curve
PASS save rejection fails rather than reporting persistent success
PASS post-save drift remains visible to final/read-only verification
PASS save failure preserves independent successful effect status
PASS known firmware never retries rejected MiSound getter
PERSISTENCE_RESULT=14 passed
PASS both stock parameter paths receive requested warm curve
PASS known unsupported getter never called during dual write
PASS Dolby success does not mask unreadable MiSound
PASS delayed observation still reads Dolby when MiSound cannot be read
PASS independent observation changes neither backend nor saves
PASS Dolby drift dominates MiSound unverified result
PASS detected drift is preserved, not silently repaired
PASS Dolby failure retained while independent MiSound path is attempted
PASS MiSound native rejection never hidden behind successful Dolby
PASS each guarded path stops after its first rejected write
PASS verified aggregate requires both native readbacks
PASS MiSound-only drift is detected independently
PASS new unsupported reader reports unverified without any writes
PASS flat actively resets both warm curves
PASS invalid curve rejected before either backend is touched
STOCK_EQ_RESULT=15 passed
PageSyncTests: 33 checks passed
MATH_FIXTURE_CHECKS=10160 PASS
ANDROID_UI_INJECTION=NOT_TESTED_ON_HOST
```

## v65-build

```text
----------
1. WARNING in <project>/src/mi14/audiofx/MiSoundEq.java (at line 16)
	public static final class UnsupportedRead extends Exception {
	                          ^^^^^^^^^^^^^^^
The serializable class UnsupportedRead does not declare a static final serialVersionUID field of type long
----------
----------
2. WARNING in <project>/src/mi14/audiofx/NativeProbe.java (at line 833)
	if (Looper.getMainLooper() == null) Looper.prepareMainLooper();
	                                           ^^^^^^^^^^^^^^^^^
The method prepareMainLooper() from the type Looper is deprecated
----------
----------
3. WARNING in <project>/src/mi14/audiofx/eqpage/PageSyncRunner.java (at line 236)
	stage("MAIN_LOOPER"); if (Looper.getMainLooper() == null) Looper.prepareMainLooper();
	                                                                 ^^^^^^^^^^^^^^^^^
The method prepareMainLooper() from the type Looper is deprecated
----------
4. WARNING in <project>/src/mi14/audiofx/eqpage/PageSyncRunner.java (at line 253)
	stage("AUTOMATION_CONSTRUCTOR"); ui = new UiAutomation(callbacks.getLooper(), connection);
	                                          ^^^^^^^^^^^^
The constructor UiAutomation(Looper, IUiAutomationConnection) is deprecated
----------
4 problems (4 warnings)
----------
1. WARNING in <project>/build-tools/SignApk.java (at line 20)
	ApkSigner.SignerConfig signer=new ApkSigner.SignerConfig.Builder("audiofx",key,Collections.singletonList(cert)).build();
	                                  ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
The constructor ApkSigner.SignerConfig.Builder(String, PrivateKey, List<X509Certificate>) is deprecated
----------
1 problem (1 warning)
APK_VERIFIED v2=false v3=true
APK: <project>/dist/AudioFxAuto_v65.apk
SHA256: 4c1307c2b90f02819179c79d397838f18b20801e22afa1da6c9c66585bf574fe
```

## v65-tests

```text
----------
1. WARNING in <project>\src\mi14\audiofx\MiSoundEq.java (at line 16)
	public static final class UnsupportedRead extends Exception {
	                          ^^^^^^^^^^^^^^^
The serializable class UnsupportedRead does not declare a static final serialVersionUID field of type long
----------
1 problem (1 warning)
PASS speaker defaults Dolby + immersion + supplied photo
PASS new Bluetooth uses original sound + flat
PASS photo vector exact
PASS photo gain conversion
PASS stock interpolation and mean normalization
PASS flat resets every Dolby band
PASS flat resets every MiSound band
PASS malformed EQ length
PASS reject excessive positive gain
PASS reject excessive negative gain
PASS reject nonstep gain
PASS MAC canonicalization
PASS missing address has default policy
PASS redacted address has default policy
PASS valid key must be canonical
PASS same name different identity has different settings
PASS serialize roundtrip retains device profile
PASS serialize roundtrip retains photo curve
PASS unknown device follows changed default
PASS original sound never on speaker
PASS original sound excludes immersion
PASS original sound excludes nonflat EQ
PASS deleted referenced preset rejected
PASS flat protected
PASS explicit keep accepts no-write mode
PASS empty name rejected
PASS invalid JSON never silently resets configuration
PASS unknown schema rejected
PASS fractional configuration rejected
PASS speaker route
PASS A2DP specific device
PASS LE specific device
PASS same device repeated accepted
PASS multiple different BT outputs defer
PASS speaker + BT mixed output defers
PASS two unknown BT outputs defer
PASS call defers
PASS empty route defers
PASS USB output defers
PASS address list mismatch defers
PASS single unknown device uses default
PASS switching between connected BT devices changes key
PASS preset owns its data
PASS editing draft does not change stored rule
RESULT=44 passed
PASS stock 10-byte getter succeeds where V6 32-byte getter failed
PASS wire gain values match supplied preset
PASS only six changed bands written
PASS independent verification avoids repeating writes
PASS flat zero really read back and not assumed
PASS unsupported getter still allows exact stock setter
PASS write accepted is explicitly unverified, never PASS
PASS unsupported getter is bounded to before and after, not ten repeated failures
PASS native setter error stops remaining bands
PASS permission failure never triggers write fallback
PASS malformed read never treated as flat
PASS invalid native length rejected before write
PASS accepted write with stale native readback fails
PASS EQ error occurs after complete effect commit
PASS EQ error does not convert mode success to mode failure
PASS partial result has distinct exit code
PASS failed route or mode stops every EQ write
PASS unverified EQ has separate non-success exit code
PASS core failure dominates EQ success
PASS verified EQ and intentionally bypassed EQ succeed
REGRESSION_RESULT=20 passed
PASS all profiles verified before stock save
PASS stock save command is integer parameter 5 value 150994944
PASS read-only success performs no write or save
PASS later overwrite is detected without repairing it
PASS matching prior transient curve is saved without band rewrites
PASS last-profile preflight failure prevents every mutation
PASS invalid profile count prevents reads and mutations
PASS invalid enable read is not treated as disabled
PASS rejected native write prevents save and remaining writes
PASS stale readback never saves unverified curve
PASS save rejection fails rather than reporting persistent success
PASS post-save drift remains visible to final/read-only verification
PASS save failure preserves independent successful effect status
PASS known firmware never retries rejected MiSound getter
PERSISTENCE_RESULT=14 passed
PASS both stock parameter paths receive requested warm curve
PASS known unsupported getter never called during dual write
PASS Dolby success does not mask unreadable MiSound
PASS delayed observation still reads Dolby when MiSound cannot be read
PASS independent observation changes neither backend nor saves
PASS Dolby drift dominates MiSound unverified result
PASS detected drift is preserved, not silently repaired
PASS Dolby failure retained while independent MiSound path is attempted
PASS MiSound native rejection never hidden behind successful Dolby
PASS each guarded path stops after its first rejected write
PASS verified aggregate requires both native readbacks
PASS MiSound-only drift is detected independently
PASS new unsupported reader reports unverified without any writes
PASS flat actively resets both warm curves
PASS invalid curve rejected before either backend is touched
STOCK_EQ_RESULT=15 passed
PASS Android 16 houji admitted
PASS Android 17 houji admitted
PASS Android 15 rejected
PASS unvalidated future Android rejected
PASS other model rejected
PASS missing model rejected
PASS root Shizuku rejected
PASS application UID rejected
PASS unsupported shell platform rejected
PASS known rejected getter stays disabled
PASS Android 17 getter exception not inferred from old firmware
PASS unknown getter is not claimed unsupported
PASS old page still allowed
PASS new Android 17 page not opened speculatively
PASS SDK checked independently of fingerprint
PASS unknown Android 16 page remains blocked
PASS page model checked
PASS exact old MiSound allowed
PASS new component code blocked
PASS new component name blocked
PASS inherited signature check does not initialize or invoke classes
PASS missing class diagnosed
PASS missing method diagnosed
PASS return type change diagnosed
PASS static method change diagnosed
PASS parameter change diagnosed
PASS missing field diagnosed
PASS static final mutation rejected
PASS failed signature checks remain side effect free
PASS new firmware warm curve reaches BOTH EQ backends
PASS new firmware unreadable MiSound keeps independent status
PASS new firmware verification never retries writes
COMPATIBILITY_RESULT=32 passed
ANDROID_17_DEVICE_RUNTIME=NOT_TESTED_ON_HOST
PINNED_ANDROID_16_IDENTITY_SIGNATURES=PASS
VENDOR_ANDROID_17_FRAMEWORK=NOT_AVAILABLE_ON_HOST
PageSyncTests: 33 checks passed
MATH_FIXTURE_CHECKS=10160 PASS
ANDROID_UI_INJECTION=NOT_TESTED_ON_HOST
```

## v65-signature

```text
APK=AudioFxAuto_v64.apk SHA256=044612eb4f92cedc55331697526f21dacb6fcbb69b4f53c47e22dc4472a86513
API=36 VERIFIED=true v2=false v3=true CERT_SHA256=ba8a6a4f7f8ce9a2bab6e8a97c9d8f189d0e9f3fcc3d9c18f26c3864fbb7df80
API=37 VERIFIED=true v2=false v3=true CERT_SHA256=ba8a6a4f7f8ce9a2bab6e8a97c9d8f189d0e9f3fcc3d9c18f26c3864fbb7df80
APK=AudioFxAuto_v65.apk SHA256=4c1307c2b90f02819179c79d397838f18b20801e22afa1da6c9c66585bf574fe
API=36 VERIFIED=true v2=false v3=true CERT_SHA256=ba8a6a4f7f8ce9a2bab6e8a97c9d8f189d0e9f3fcc3d9c18f26c3864fbb7df80
API=37 VERIFIED=true v2=false v3=true CERT_SHA256=ba8a6a4f7f8ce9a2bab6e8a97c9d8f189d0e9f3fcc3d9c18f26c3864fbb7df80
SAME_SIGNING_CERTIFICATE=PASS
```

## v65-badging

```text
package: name='dev.mi14.audiofxauto' versionCode='11' versionName='0.6.5-test' platformBuildVersionName='16' platformBuildVersionCode='36' compileSdkVersion='36' compileSdkVersionCodename='16'
minSdkVersion:'36'
targetSdkVersion:'36'
uses-permission: name='android.permission.BLUETOOTH_CONNECT'
uses-permission: name='android.permission.POST_NOTIFICATIONS'
uses-permission: name='android.permission.FOREGROUND_SERVICE'
uses-permission: name='android.permission.FOREGROUND_SERVICE_CONNECTED_DEVICE'
uses-permission: name='android.permission.WAKE_LOCK'
uses-permission: name='android.permission.MODIFY_AUDIO_SETTINGS'
uses-permission: name='android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS'
uses-permission: name='moe.shizuku.manager.permission.API_V23'
application-label:'音效自动切换'
application-icon-160:'res/drawable/ic_audio.xml'
application: label='音效自动切换' icon='res/drawable/ic_audio.xml'
launchable-activity: name='dev.mi14.audiofxauto.MainActivity'  label='' icon=''
feature-group: label=''
  uses-feature: name='android.hardware.faketouch'
  uses-implied-feature: name='android.hardware.faketouch' reason='default feature for all apps'
main
other-services
supports-screens: 'small' 'normal' 'large' 'xlarge'
supports-any-density: 'true'
locales: '--_--'
densities: '160'
```

## v65-structure

```text
APK_STRUCTURE=PASS; ZIP_CRC=PASS; DEX_HASHES=PASS; ALIGNMENT_4=PASS
UPGRADE_CLASSES=PASS; PLATFORM_CLASSES_NOT_BUNDLED=PASS; PROBE_V65=PASS
APK_SHA256=4c1307c2b90f02819179c79d397838f18b20801e22afa1da6c9c66585bf574fe
```
