package n2;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15656b;

    public a(String workSpecId, String prerequisiteId) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        kotlin.jvm.internal.j.f(prerequisiteId, "prerequisiteId");
        this.f15655a = workSpecId;
        this.f15656b = prerequisiteId;
    }

    public final String a() {
        return this.f15656b;
    }

    public final String b() {
        return this.f15655a;
    }
}
