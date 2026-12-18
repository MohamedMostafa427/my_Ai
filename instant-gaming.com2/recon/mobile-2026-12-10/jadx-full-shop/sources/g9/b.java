package g9;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements f, d {
    @Override // g9.d
    public final void d(f9.d descriptor, int i10, String value) {
        j.f(descriptor, "descriptor");
        j.f(value, "value");
        if (s(descriptor, i10)) {
            r(value);
        }
    }

    @Override // g9.f
    public d g(f9.d dVar, int i10) {
        return f.a.a(this, dVar, i10);
    }

    @Override // g9.d
    public final void h(f9.d descriptor, int i10, int i11) {
        j.f(descriptor, "descriptor");
        if (s(descriptor, i10)) {
            m(i11);
        }
    }

    @Override // g9.f
    public void i() {
        f.a.b(this);
    }

    @Override // g9.d
    public final void k(f9.d descriptor, int i10, long j10) {
        j.f(descriptor, "descriptor");
        if (s(descriptor, i10)) {
            q(j10);
        }
    }

    @Override // g9.f
    public abstract void m(int i10);

    @Override // g9.d
    public void n(f9.d descriptor, int i10, d9.c serializer, Object obj) {
        j.f(descriptor, "descriptor");
        j.f(serializer, "serializer");
        if (s(descriptor, i10)) {
            p(serializer, obj);
        }
    }

    @Override // g9.d
    public void o(f9.d descriptor, int i10, d9.c serializer, Object obj) {
        j.f(descriptor, "descriptor");
        j.f(serializer, "serializer");
        if (s(descriptor, i10)) {
            t(serializer, obj);
        }
    }

    @Override // g9.f
    public abstract void p(d9.c cVar, Object obj);

    @Override // g9.f
    public abstract void q(long j10);

    @Override // g9.f
    public abstract void r(String str);

    public abstract boolean s(f9.d dVar, int i10);

    public void t(d9.c cVar, Object obj) {
        f.a.c(this, cVar, obj);
    }
}
