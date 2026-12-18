package n2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15640b;

    public a(String workSpecId, String prerequisiteId) {
        kotlin.jvm.internal.k.f(workSpecId, "workSpecId");
        kotlin.jvm.internal.k.f(prerequisiteId, "prerequisiteId");
        this.f15639a = workSpecId;
        this.f15640b = prerequisiteId;
    }

    public final String a() {
        return this.f15640b;
    }

    public final String b() {
        return this.f15639a;
    }
}
