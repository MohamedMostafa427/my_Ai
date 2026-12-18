package u3;

import java.lang.reflect.Method;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f17619a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17620b = c.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class f17621c;

    private c() {
    }

    public static final void a() {
        d("UnityFacebookSDKPlugin", "CaptureViewHierarchy", "");
    }

    private final Class b() throws ClassNotFoundException {
        Class<?> cls = Class.forName("com.unity3d.player.UnityPlayer");
        j.e(cls, "forName(UNITY_PLAYER_CLASS)");
        return cls;
    }

    public static final void c(String str) {
        d("UnityFacebookSDKPlugin", "OnReceiveMapping", str);
    }

    public static final void d(String str, String str2, String str3) {
        try {
            if (f17621c == null) {
                f17621c = f17619a.b();
            }
            Class cls = f17621c;
            Class cls2 = null;
            if (cls == null) {
                j.u("unityPlayer");
                cls = null;
            }
            Method method = cls.getMethod("UnitySendMessage", String.class, String.class, String.class);
            Class cls3 = f17621c;
            if (cls3 == null) {
                j.u("unityPlayer");
            } else {
                cls2 = cls3;
            }
            method.invoke(cls2, str, str2, str3);
        } catch (Exception unused) {
        }
    }
}
