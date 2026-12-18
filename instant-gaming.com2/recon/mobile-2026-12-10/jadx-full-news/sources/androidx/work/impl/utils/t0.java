package androidx.work.impl.utils;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {
    public static final void a(p0.a aVar, androidx.work.m0 info, String tag) {
        kotlin.jvm.internal.k.f(aVar, "<this>");
        kotlin.jvm.internal.k.f(info, "info");
        kotlin.jvm.internal.k.f(tag, "tag");
        try {
            aVar.accept(info);
        } catch (Throwable th) {
            androidx.work.t.e().d(tag, "Exception handler threw an exception", th);
        }
    }
}
