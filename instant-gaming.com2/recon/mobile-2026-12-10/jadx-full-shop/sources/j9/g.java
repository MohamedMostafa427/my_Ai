package j9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f14214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14215b;

    public g(l writer) {
        kotlin.jvm.internal.j.f(writer, "writer");
        this.f14214a = writer;
        this.f14215b = true;
    }

    public final boolean a() {
        return this.f14215b;
    }

    public void b() {
        this.f14215b = true;
    }

    public void c() {
        this.f14215b = false;
    }

    public void d() {
        this.f14215b = false;
    }

    public final void e(char c10) {
        this.f14214a.a(c10);
    }

    public void f(double d10) {
        this.f14214a.c(String.valueOf(d10));
    }

    public void g(int i10) {
        this.f14214a.writeLong(i10);
    }

    public void h(long j10) {
        this.f14214a.writeLong(j10);
    }

    public final void i(String v10) {
        kotlin.jvm.internal.j.f(v10, "v");
        this.f14214a.c(v10);
    }

    public void j(boolean z10) {
        this.f14214a.c(String.valueOf(z10));
    }

    public void k(String value) {
        kotlin.jvm.internal.j.f(value, "value");
        this.f14214a.b(value);
    }

    protected final void l(boolean z10) {
        this.f14215b = z10;
    }

    public void m() {
    }

    public void n() {
    }
}
