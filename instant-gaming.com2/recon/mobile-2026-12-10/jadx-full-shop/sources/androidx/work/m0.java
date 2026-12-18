package androidx.work;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WorkerParameters f5891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Throwable f5892c;

    public m0(String workerClassName, WorkerParameters workerParameters, Throwable throwable) {
        kotlin.jvm.internal.j.f(workerClassName, "workerClassName");
        kotlin.jvm.internal.j.f(workerParameters, "workerParameters");
        kotlin.jvm.internal.j.f(throwable, "throwable");
        this.f5890a = workerClassName;
        this.f5891b = workerParameters;
        this.f5892c = throwable;
    }
}
