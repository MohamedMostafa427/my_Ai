package t9;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f17567d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f17568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f17569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f17570c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final j a() throws NoSuchMethodException {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod("get", null);
                method2 = cls.getMethod("open", String.class);
                method = cls.getMethod("warnIfOpen", null);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new j(method3, method2, method);
        }

        private a() {
        }
    }

    public j(Method method, Method method2, Method method3) {
        this.f17568a = method;
        this.f17569b = method2;
        this.f17570c = method3;
    }

    public final Object a(String closer) {
        kotlin.jvm.internal.k.f(closer, "closer");
        Method method = this.f17568a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = this.f17569b;
                kotlin.jvm.internal.k.c(method2);
                method2.invoke(objInvoke, closer);
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final boolean b(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Method method = this.f17570c;
            kotlin.jvm.internal.k.c(method);
            method.invoke(obj, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
