package androidx.work.impl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f5715b;

    static {
        String strI = androidx.work.t.i("WrkDbPathHelper");
        kotlin.jvm.internal.k.e(strI, "tagWithPrefix(...)");
        f5714a = strI;
        f5715b = new String[]{"-journal", "-shm", "-wal"};
    }
}
