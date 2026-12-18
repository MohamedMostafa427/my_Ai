package androidx.room.util;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class d implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4787a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4788c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4789e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f4790h;

    public d(int i10, int i11, String from, String to) {
        kotlin.jvm.internal.j.f(from, "from");
        kotlin.jvm.internal.j.f(to, "to");
        this.f4787a = i10;
        this.f4788c = i11;
        this.f4789e = from;
        this.f4790h = to;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(d other) {
        kotlin.jvm.internal.j.f(other, "other");
        int i10 = this.f4787a - other.f4787a;
        return i10 == 0 ? this.f4788c - other.f4788c : i10;
    }

    public final String b() {
        return this.f4789e;
    }

    public final int c() {
        return this.f4787a;
    }

    public final String d() {
        return this.f4790h;
    }
}
