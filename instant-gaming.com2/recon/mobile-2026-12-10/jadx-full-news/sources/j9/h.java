package j9;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i9.a f14199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l writer, i9.a json) {
        super(writer);
        kotlin.jvm.internal.k.f(writer, "writer");
        kotlin.jvm.internal.k.f(json, "json");
        this.f14199c = json;
    }

    @Override // j9.g
    public void b() {
        l(true);
        this.f14200d++;
    }

    @Override // j9.g
    public void c() {
        l(false);
        i("\n");
        int i10 = this.f14200d;
        for (int i11 = 0; i11 < i10; i11++) {
            i(this.f14199c.c().n());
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
        this.f14200d--;
    }
}
