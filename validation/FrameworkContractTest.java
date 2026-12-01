import mi14.audiofx.RuntimeApi;

/** Check our identity preflight against the pinned Android 16 framework, without initializing it. */
public final class FrameworkContractTest {
    public static void main(String[] args) throws Exception {
        new RuntimeApi(FrameworkContractTest.class.getClassLoader()).identity();
        System.out.println("PINNED_ANDROID_16_IDENTITY_SIGNATURES=PASS");
        System.out.println("VENDOR_ANDROID_17_FRAMEWORK=NOT_AVAILABLE_ON_HOST");
    }
}
