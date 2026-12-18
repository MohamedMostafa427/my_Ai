package androidx.work.impl.utils;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {
    public static final void a(p0.a aVar, androidx.work.m0 info, String tag) {
        kotlin.jvm.internal.j.f(aVar, "<this>");
        kotlin.jvm.internal.j.f(info, "info");
        kotlin.jvm.internal.j.f(tag, "tag");
        try {
            aVar.accept(info);
        } catch (Throwable th) {
            androidx.work.t.e().d(tag, "Exception handler threw an exception", th);
        }
    }
}
