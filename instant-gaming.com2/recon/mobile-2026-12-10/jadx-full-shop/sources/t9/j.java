package t9;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f17582d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f17583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f17584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f17585c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f17583a = method;
        this.f17584b = method2;
        this.f17585c = method3;
    }

    public final Object a(String closer) {
        kotlin.jvm.internal.j.f(closer, "closer");
        Method method = this.f17583a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = this.f17584b;
                kotlin.jvm.internal.j.c(method2);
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
            Method method = this.f17585c;
            kotlin.jvm.internal.j.c(method);
            method.invoke(obj, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
