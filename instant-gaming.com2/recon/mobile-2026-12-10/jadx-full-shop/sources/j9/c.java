package j9;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f14207a;

    static {
        Object objB;
        try {
            Result.a aVar = Result.f14944a;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            kotlin.jvm.internal.j.e(property, "getProperty(...)");
            objB = Result.b(kotlin.text.f.q(property));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f14944a;
            objB = Result.b(kotlin.d.a(th));
        }
        if (Result.f(objB)) {
            objB = null;
        }
        Integer num = (Integer) objB;
        f14207a = num != null ? num.intValue() : 2097152;
    }
}
