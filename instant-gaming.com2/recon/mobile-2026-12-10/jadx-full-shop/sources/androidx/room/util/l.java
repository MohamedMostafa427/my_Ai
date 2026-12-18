package androidx.room.util;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class l {
    public static final int a(z1.d dVar, String name) {
        kotlin.jvm.internal.j.f(dVar, "<this>");
        kotlin.jvm.internal.j.f(name, "name");
        int iB = j.b(dVar, name);
        if (iB >= 0) {
            return iB;
        }
        int iB2 = j.b(dVar, '`' + name + '`');
        return iB2 >= 0 ? iB2 : b(dVar, name);
    }

    private static final int b(z1.d dVar, String str) {
        return -1;
    }
}
