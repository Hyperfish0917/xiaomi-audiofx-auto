package mi14.audiofx;

/** Runtime admission and evidence-specific exceptions are deliberately separate. */
public final class PlatformSupport {
    public static final String VERIFIED_FINGERPRINT =
        "Xiaomi/houji/houji:16/BP2A.250605.031.A3/OS3.0.307.0.WNCCNXM:user/release-keys";
    private PlatformSupport() {}

    public static boolean supportsRuntime(int sdk, String device) {
        return (sdk == 36 || sdk == 37) && "houji".equals(device);
    }

    public static void requireShell(int uid, int sdk, String device) {
        if (uid != 2000 || !supportsRuntime(sdk, device))
            throw new SecurityException("Require shell UID 2000, houji and Android 16/17 (API 36/37)");
    }

    public static boolean miSoundReadSupported(String fingerprint) {
        // Only this firmware has a confirmed rejected 10-byte getter. Unknown is not unsupported.
        return !VERIFIED_FINGERPRINT.equals(fingerprint);
    }

    public static boolean supportsPageFirmware(int sdk, String device, String fingerprint) {
        return sdk == 36 && "houji".equals(device) && VERIFIED_FINGERPRINT.equals(fingerprint);
    }

    public static boolean supportsPageComponent(long versionCode, String versionName) {
        return versionCode == 260507L && "15-3.2-3-20260507".equals(versionName);
    }
}
