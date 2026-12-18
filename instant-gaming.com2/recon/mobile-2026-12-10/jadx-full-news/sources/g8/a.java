package g8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.collections.e;
import kotlin.jvm.internal.k;
import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: g8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class C0172a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0172a f13522a = new C0172a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f13523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f13524c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            k.c(methods);
            int length = methods.length;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i10];
                if (k.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    k.e(parameterTypes, "getParameterTypes(...)");
                    if (k.a(e.O(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i10++;
            }
            f13523b = method2;
            for (Method method3 : methods) {
                if (k.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f13524c = method;
        }

        private C0172a() {
        }
    }

    public void a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        k.f(cause, "cause");
        k.f(exception, "exception");
        Method method = C0172a.f13523b;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    public Random b() {
        return new p8.b();
    }
}
