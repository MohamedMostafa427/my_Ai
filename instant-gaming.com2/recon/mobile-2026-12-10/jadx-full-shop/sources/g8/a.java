package g8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.collections.e;
import kotlin.jvm.internal.j;
import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: g8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0173a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0173a f13539a = new C0173a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f13540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f13541c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            j.c(methods);
            int length = methods.length;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i10];
                if (j.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    j.e(parameterTypes, "getParameterTypes(...)");
                    if (j.a(e.O(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i10++;
            }
            f13540b = method2;
            for (Method method3 : methods) {
                if (j.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f13541c = method;
        }

        private C0173a() {
        }
    }

    public void a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        j.f(cause, "cause");
        j.f(exception, "exception");
        Method method = C0173a.f13540b;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    public Random b() {
        return new p8.b();
    }
}
