package androidx.work;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WorkerParameters f5896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Throwable f5897c;

    public m0(String workerClassName, WorkerParameters workerParameters, Throwable throwable) {
        kotlin.jvm.internal.k.f(workerClassName, "workerClassName");
        kotlin.jvm.internal.k.f(workerParameters, "workerParameters");
        kotlin.jvm.internal.k.f(throwable, "throwable");
        this.f5895a = workerClassName;
        this.f5896b = workerParameters;
        this.f5897c = throwable;
    }
}
