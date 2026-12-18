package n2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.f f15672b;

    public f0(String workSpecId, androidx.work.f progress) {
        kotlin.jvm.internal.k.f(workSpecId, "workSpecId");
        kotlin.jvm.internal.k.f(progress, "progress");
        this.f15671a = workSpecId;
        this.f15672b = progress;
    }

    public final androidx.work.f a() {
        return this.f15672b;
    }

    public final String b() {
        return this.f15671a;
    }
}
