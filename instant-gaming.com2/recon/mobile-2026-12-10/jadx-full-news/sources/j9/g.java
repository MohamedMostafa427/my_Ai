package j9;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f14197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14198b;

    public g(l writer) {
        kotlin.jvm.internal.k.f(writer, "writer");
        this.f14197a = writer;
        this.f14198b = true;
    }

    public final boolean a() {
        return this.f14198b;
    }

    public void b() {
        this.f14198b = true;
    }

    public void c() {
        this.f14198b = false;
    }

    public void d() {
        this.f14198b = false;
    }

    public final void e(char c10) {
        this.f14197a.a(c10);
    }

    public void f(double d10) {
        this.f14197a.c(String.valueOf(d10));
    }

    public void g(int i10) {
        this.f14197a.writeLong(i10);
    }

    public void h(long j10) {
        this.f14197a.writeLong(j10);
    }

    public final void i(String v10) {
        kotlin.jvm.internal.k.f(v10, "v");
        this.f14197a.c(v10);
    }

    public void j(boolean z10) {
        this.f14197a.c(String.valueOf(z10));
    }

    public void k(String value) {
        kotlin.jvm.internal.k.f(value, "value");
        this.f14197a.b(value);
    }

    protected final void l(boolean z10) {
        this.f14198b = z10;
    }

    public void m() {
    }

    public void n() {
    }
}
