import mi14.audiofx.*;
import java.util.Arrays;

/** Exercises production policy plus side-effect-free reflection against incompatible fixtures. */
public final class CompatibilityTests {
    private static int checks, initialized;
    private static void check(String label, boolean ok) {
        if (!ok) throw new AssertionError(label);
        checks++; System.out.println("PASS " + label);
    }
    interface Action { void run() throws Exception; }
    private static boolean rejects(Action action) {
        try { action.run(); return false; } catch (ReflectiveOperationException | SecurityException e) { return true; }
        catch (Exception e) { throw new AssertionError(e); }
    }
    static class Parent {
        static { initialized++; }
        public static final Object FIXED = new Object();
        public Object mutable;
        public boolean ready() { throw new AssertionError("must not invoke"); }
        public static int staticMethod(String value) { throw new AssertionError("must not invoke"); }
    }
    static final class Child extends Parent {
        static { initialized++; }
        Child() { throw new AssertionError("must not construct"); }
    }
    public static void main(String[] args) throws Exception {
        check("Android 16 houji admitted", PlatformSupport.supportsRuntime(36,"houji"));
        check("Android 17 houji admitted", PlatformSupport.supportsRuntime(37,"houji"));
        check("Android 15 rejected", !PlatformSupport.supportsRuntime(35,"houji"));
        check("unvalidated future Android rejected", !PlatformSupport.supportsRuntime(38,"houji"));
        check("other model rejected", !PlatformSupport.supportsRuntime(37,"other"));
        check("missing model rejected", !PlatformSupport.supportsRuntime(37,null));
        PlatformSupport.requireShell(2000,37,"houji");
        check("root Shizuku rejected", rejects(()->PlatformSupport.requireShell(0,37,"houji")));
        check("application UID rejected", rejects(()->PlatformSupport.requireShell(10000,37,"houji")));
        check("unsupported shell platform rejected", rejects(()->PlatformSupport.requireShell(2000,38,"houji")));
        String old=PlatformSupport.VERIFIED_FINGERPRINT;
        String next="Xiaomi/houji/houji:17/test/test:user/release-keys";
        check("known rejected getter stays disabled", !PlatformSupport.miSoundReadSupported(old));
        check("Android 17 getter exception not inferred from old firmware", PlatformSupport.miSoundReadSupported(next));
        check("unknown getter is not claimed unsupported", PlatformSupport.miSoundReadSupported(null));
        check("old page still allowed", PlatformSupport.supportsPageFirmware(36,"houji",old));
        check("new Android 17 page not opened speculatively", !PlatformSupport.supportsPageFirmware(37,"houji",next));
        check("SDK checked independently of fingerprint", !PlatformSupport.supportsPageFirmware(37,"houji",old));
        check("unknown Android 16 page remains blocked", !PlatformSupport.supportsPageFirmware(36,"houji",next));
        check("page model checked", !PlatformSupport.supportsPageFirmware(36,"other",old));
        check("exact old MiSound allowed", PlatformSupport.supportsPageComponent(260507L,"15-3.2-3-20260507"));
        check("new component code blocked", !PlatformSupport.supportsPageComponent(260508L,"15-3.2-3-20260507"));
        check("new component name blocked", !PlatformSupport.supportsPageComponent(260507L,"changed"));
        RuntimeApi api=new RuntimeApi(CompatibilityTests.class.getClassLoader());
        String child="CompatibilityTests$Child";
        api.method(child,"ready","boolean",false);
        api.method(child,"staticMethod","int",true,"java.lang.String");
        api.field(child,"mutable",true);
        check("inherited signature check does not initialize or invoke classes", initialized==0);
        check("missing class diagnosed", rejects(()->api.type("no.such.AudioEffect")));
        check("missing method diagnosed", rejects(()->api.method(child,"absent","void",false)));
        check("return type change diagnosed", rejects(()->api.method(child,"ready","int",false)));
        check("static method change diagnosed", rejects(()->api.method(child,"ready","boolean",true)));
        check("parameter change diagnosed", rejects(()->api.method(child,"ready","boolean",false,"int")));
        check("missing field diagnosed", rejects(()->api.field(child,"absent",false)));
        check("static final mutation rejected", rejects(()->api.field(child,"FIXED",true)));
        check("failed signature checks remain side effect free", initialized==0);

        StockEqTests.Dolby d=new StockEqTests.Dolby(); StockEqTests.Mi m=new StockEqTests.Mi();
        StockEq.Result result=StockEq.apply(d,m,EqMath.WARM,PlatformSupport.miSoundReadSupported(next));
        check("new firmware warm curve reaches BOTH EQ backends", Arrays.equals(d.curve,EqMath.dolby(EqMath.WARM))
            && Arrays.equals(m.curve,EqMath.miSound(EqMath.WARM)) && result.status()==ApplyStages.EqStatus.VERIFIED);
        m.unsupported=true;
        int writes=m.writes, saves=d.saves;
        result=StockEq.observe(d,m,EqMath.WARM,PlatformSupport.miSoundReadSupported(next),"android17");
        check("new firmware unreadable MiSound keeps independent status", result.dolby.status==ApplyStages.EqStatus.VERIFIED
            && result.miSound.status==ApplyStages.EqStatus.UNVERIFIED && result.status()==ApplyStages.EqStatus.UNVERIFIED);
        check("new firmware verification never retries writes", m.writes==writes && d.saves==saves);
        System.out.println("COMPATIBILITY_RESULT="+checks+" passed");
        System.out.println("ANDROID_17_DEVICE_RUNTIME=NOT_TESTED_ON_HOST");
    }
}
