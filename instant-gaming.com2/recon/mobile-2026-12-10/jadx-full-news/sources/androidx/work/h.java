package androidx.work;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f5536a = new h();

    private h() {
    }

    @Override // androidx.work.n0
    public /* bridge */ /* synthetic */ s a(Context context, String str, WorkerParameters workerParameters) {
        return (s) e(context, str, workerParameters);
    }

    public Void e(Context appContext, String workerClassName, WorkerParameters workerParameters) {
        kotlin.jvm.internal.k.f(appContext, "appContext");
        kotlin.jvm.internal.k.f(workerClassName, "workerClassName");
        kotlin.jvm.internal.k.f(workerParameters, "workerParameters");
        return null;
    }
}
