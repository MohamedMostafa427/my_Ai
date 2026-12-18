package androidx.work.impl;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f5710b;

    static {
        String strI = androidx.work.t.i("WrkDbPathHelper");
        kotlin.jvm.internal.j.e(strI, "tagWithPrefix(...)");
        f5709a = strI;
        f5710b = new String[]{"-journal", "-shm", "-wal"};
    }
}
