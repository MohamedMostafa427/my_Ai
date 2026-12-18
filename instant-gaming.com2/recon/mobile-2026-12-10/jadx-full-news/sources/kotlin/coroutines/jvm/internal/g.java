package kotlin.coroutines.jvm.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.reflect.Method;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f14989a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f14990b = new a(null, null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f14991c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f14992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f14993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f14994c;

        public a(Method method, Method method2, Method method3) {
            this.f14992a = method;
            this.f14993b = method2;
            this.f14994c = method3;
        }
    }

    private g() {
    }

    private final a a(BaseContinuationImpl baseContinuationImpl) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(AppMeasurementSdk.ConditionalUserProperty.NAME, null));
            f14991c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = f14990b;
            f14991c = aVar2;
            return aVar2;
        }
    }

    public final String b(BaseContinuationImpl continuation) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        k.f(continuation, "continuation");
        a aVarA = f14991c;
        if (aVarA == null) {
            aVarA = a(continuation);
        }
        if (aVarA != f14990b && (method = aVarA.f14992a) != null && (objInvoke = method.invoke(continuation.getClass(), null)) != null && (method2 = aVarA.f14993b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = aVarA.f14994c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                return (String) objInvoke3;
            }
        }
        return null;
    }
}
