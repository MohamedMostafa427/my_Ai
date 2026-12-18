package n2;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.f f15688b;

    public f0(String workSpecId, androidx.work.f progress) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        kotlin.jvm.internal.j.f(progress, "progress");
        this.f15687a = workSpecId;
        this.f15688b = progress;
    }

    public final androidx.work.f a() {
        return this.f15688b;
    }

    public final String b() {
        return this.f15687a;
    }
}
