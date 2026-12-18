package androidx.room.util;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class d implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4792a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4793c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4794e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f4795h;

    public d(int i10, int i11, String from, String to) {
        kotlin.jvm.internal.k.f(from, "from");
        kotlin.jvm.internal.k.f(to, "to");
        this.f4792a = i10;
        this.f4793c = i11;
        this.f4794e = from;
        this.f4795h = to;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(d other) {
        kotlin.jvm.internal.k.f(other, "other");
        int i10 = this.f4792a - other.f4792a;
        return i10 == 0 ? this.f4793c - other.f4793c : i10;
    }

    public final String b() {
        return this.f4794e;
    }

    public final int c() {
        return this.f4792a;
    }

    public final String d() {
        return this.f4795h;
    }
}
