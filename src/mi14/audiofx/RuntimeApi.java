package mi14.audiofx;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/** Signature checks only: no class initialization, constructors, Binder calls or parameter writes. */
public final class RuntimeApi {
    private final ClassLoader loader;
    public RuntimeApi(ClassLoader loader) { this.loader = loader; }
    public Class<?> type(String name) throws ClassNotFoundException {
        if ("void".equals(name)) return void.class;
        if ("int".equals(name)) return int.class;
        if ("boolean".equals(name)) return boolean.class;
        return Class.forName(name, false, loader);
    }
    public void method(String owner, String name, String returns, boolean isStatic, String... args)
            throws ReflectiveOperationException {
        Class<?>[] parameters = new Class<?>[args.length];
        for (int i = 0; i < args.length; i++) parameters[i] = type(args[i]);
        Method method = null;
        for (Class<?> c = type(owner); c != null; c = c.getSuperclass()) {
            try { method = c.getDeclaredMethod(name, parameters); break; }
            catch (NoSuchMethodException absent) { /* inherited vendor methods */ }
        }
        if (method == null) throw new NoSuchMethodException(owner + "." + name);
        if (method.getReturnType() != type(returns) || Modifier.isStatic(method.getModifiers()) != isStatic)
            throw new NoSuchMethodException(owner + "." + name + ": incompatible signature");
    }
    public void field(String owner, String name, boolean mutableInstance) throws ReflectiveOperationException {
        for (Class<?> c = type(owner); c != null; c = c.getSuperclass()) {
            try {
                Field field = c.getDeclaredField(name);
                if (mutableInstance && (Modifier.isStatic(field.getModifiers()) || Modifier.isFinal(field.getModifiers())))
                    throw new IllegalAccessException(owner + "." + name + ": expected mutable instance field");
                return;
            } catch (NoSuchFieldException absent) { /* inherited vendor fields */ }
        }
        throw new NoSuchFieldException(owner + "." + name);
    }

    public void identity() throws ReflectiveOperationException {
        method("android.app.ActivityThread", "systemMain", "android.app.ActivityThread", true);
        method("android.app.ContextImpl", "createAppContext", "android.app.ContextImpl", true,
            "android.app.ActivityThread", "android.app.LoadedApk");
        field("android.app.ContextImpl", "mPackageInfo", false);
        field("android.app.ActivityThread", "mInitialApplication", true);
        field("android.content.ContentResolver", "mPackageName", false);
        method("android.app.IActivityManager", "getContentProviderExternal", "android.app.ContentProviderHolder", false,
            "java.lang.String", "int", "android.os.IBinder", "java.lang.String");
        method("android.app.IActivityManager", "removeContentProviderExternalAsUser", "void", false,
            "java.lang.String", "android.os.IBinder", "int");
        method("android.app.IActivityManager", "broadcastIntentWithFeature", "int", false,
            "android.app.IApplicationThread", "java.lang.String", "android.content.Intent", "java.lang.String",
            "android.content.IIntentReceiver", "int", "java.lang.String", "android.os.Bundle",
            "[Ljava.lang.String;", "[Ljava.lang.String;", "[Ljava.lang.String;", "int", "android.os.Bundle",
            "boolean", "boolean", "int");
    }

    public void effects() throws ReflectiveOperationException {
        String center = "android.media.audiofx.AudioEffectCenter";
        String presenter = "android.media.audiofx.presenter.QcomEffectPresenter";
        String utils = "android.media.audiofx.EffectUtils";
        String dolby = "com.dolby.dax.DolbyAudioEffect";
        String mi = "android.media.audiofx.MiSound";
        method(center, "getInstance", center, true, "android.content.Context");
        field(center, "mPresenter", false);
        for (String name : new String[]{"mDolbyAudio", "mMiSound", "mSpatializer", "mIsDolbySupported", "mIsMisoundSupported"})
            field(presenter, name, false);
        for (String name : new String[]{"isSupportDolby", "isSupportSpatialAudio", "isSupportSurround", "isNoneAvailable"})
            method(presenter, name, "boolean", false);
        method(presenter, "getDolbyAudioInstanceSafely", dolby, false);
        method(presenter, "getMiSoundInstanceSafely", mi, false);
        method(utils, "isSupportDolby", "boolean", true);
        method(utils, "isHeadSetOn", "boolean", true, "android.content.Context");
        method(utils, "isBluetoothSetOn", "boolean", true);
        method(dolby, "getDsOn", "boolean", false);
        method(dolby, "getNumOfProfiles", "int", false);
        method(mi, "setNoSpatialFlag", "void", false, "boolean");
        method("android.media.Spatializer", "setEnabled", "void", false, "boolean");
    }
}
