package kotlin.coroutines.jvm.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.reflect.Method;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f15006a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f15007b = new a(null, null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f15008c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f15009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f15010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f15011c;

        public a(Method method, Method method2, Method method3) {
            this.f15009a = method;
            this.f15010b = method2;
            this.f15011c = method3;
        }
    }

    private g() {
    }

    private final a a(BaseContinuationImpl baseContinuationImpl) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(AppMeasurementSdk.ConditionalUserProperty.NAME, null));
            f15008c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = f15007b;
            f15008c = aVar2;
            return aVar2;
        }
    }

    public final String b(BaseContinuationImpl continuation) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        j.f(continuation, "continuation");
        a aVarA = f15008c;
        if (aVarA == null) {
            aVarA = a(continuation);
        }
        if (aVarA != f15007b && (method = aVarA.f15009a) != null && (objInvoke = method.invoke(continuation.getClass(), null)) != null && (method2 = aVarA.f15010b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = aVarA.f15011c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                return (String) objInvoke3;
            }
        }
        return null;
    }
}
