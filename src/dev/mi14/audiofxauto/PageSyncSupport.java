package dev.mi14.audiofxauto;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import mi14.audiofx.PlatformSupport;

/** Check before opening MiSound: opening its EQ activity can itself overwrite native EQ. */
final class PageSyncSupport {
    private PageSyncSupport() {}
    static String unavailableReason(Context context) {
        if (!PlatformSupport.supportsPageFirmware(Build.VERSION.SDK_INT, Build.DEVICE, Build.FINGERPRINT))
            return "此系统版本的 EQ 页面同步尚未适配；可继续使用 App 内的音效和 EQ 自动切换。";
        try {
            PackageInfo info = context.getPackageManager().getPackageInfo("com.miui.misound", 0);
            if (PlatformSupport.supportsPageComponent(info.getLongVersionCode(), info.versionName)) return null;
            return "系统音效组件版本已变化，暂不打开 EQ 页面；App 内的方案仍可使用。";
        } catch (Exception e) {
            return "无法确认系统音效组件版本，暂不打开 EQ 页面。";
        }
    }
}
