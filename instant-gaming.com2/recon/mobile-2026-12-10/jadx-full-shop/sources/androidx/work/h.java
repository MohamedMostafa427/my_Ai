package androidx.work;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f5531a = new h();

    private h() {
    }

    @Override // androidx.work.n0
    public /* bridge */ /* synthetic */ s a(Context context, String str, WorkerParameters workerParameters) {
        return (s) e(context, str, workerParameters);
    }

    public Void e(Context appContext, String workerClassName, WorkerParameters workerParameters) {
        kotlin.jvm.internal.j.f(appContext, "appContext");
        kotlin.jvm.internal.j.f(workerClassName, "workerClassName");
        kotlin.jvm.internal.j.f(workerParameters, "workerParameters");
        return null;
    }
}
