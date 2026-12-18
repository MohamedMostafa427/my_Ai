package j9;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f14190a;

    static {
        Object objB;
        try {
            Result.a aVar = Result.f14927a;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            kotlin.jvm.internal.k.e(property, "getProperty(...)");
            objB = Result.b(kotlin.text.f.q(property));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f14927a;
            objB = Result.b(kotlin.d.a(th));
        }
        if (Result.f(objB)) {
            objB = null;
        }
        Integer num = (Integer) objB;
        f14190a = num != null ? num.intValue() : 2097152;
    }
}
