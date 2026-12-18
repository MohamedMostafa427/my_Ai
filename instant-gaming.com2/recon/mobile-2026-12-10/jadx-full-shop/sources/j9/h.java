package j9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i9.a f14216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l writer, i9.a json) {
        super(writer);
        kotlin.jvm.internal.j.f(writer, "writer");
        kotlin.jvm.internal.j.f(json, "json");
        this.f14216c = json;
    }

    @Override // j9.g
    public void b() {
        l(true);
        this.f14217d++;
    }

    @Override // j9.g
    public void c() {
        l(false);
        i("\n");
        int i10 = this.f14217d;
        for (int i11 = 0; i11 < i10; i11++) {
            i(this.f14216c.c().n());
        }
    }

    @Override // j9.g
    public void d() {
        if (a()) {
            l(false);
        } else {
            c();
        }
    }

    @Override // j9.g
    public void m() {
        e(' ');
    }

    @Override // j9.g
    public void n() {
        this.f14217d--;
    }
}
