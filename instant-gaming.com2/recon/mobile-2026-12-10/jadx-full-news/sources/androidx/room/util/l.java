package androidx.room.util;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class l {
    public static final int a(z1.d dVar, String name) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        kotlin.jvm.internal.k.f(name, "name");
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
