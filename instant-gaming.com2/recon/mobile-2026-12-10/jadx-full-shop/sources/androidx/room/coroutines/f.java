package androidx.room.coroutines;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final b a(z1.c driver, String fileName, int i10, int i11) {
        j.f(driver, "driver");
        j.f(fileName, "fileName");
        return new ConnectionPoolImpl(driver, fileName, i10, i11);
    }

    public static final b b(z1.c driver, String fileName) {
        j.f(driver, "driver");
        j.f(fileName, "fileName");
        return new ConnectionPoolImpl(driver, fileName);
    }
}
