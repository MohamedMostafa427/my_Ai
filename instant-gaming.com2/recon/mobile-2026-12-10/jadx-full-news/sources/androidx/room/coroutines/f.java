package androidx.room.coroutines;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final b a(z1.c driver, String fileName, int i10, int i11) {
        k.f(driver, "driver");
        k.f(fileName, "fileName");
        return new ConnectionPoolImpl(driver, fileName, i10, i11);
    }

    public static final b b(z1.c driver, String fileName) {
        k.f(driver, "driver");
        k.f(fileName, "fileName");
        return new ConnectionPoolImpl(driver, fileName);
    }
}
