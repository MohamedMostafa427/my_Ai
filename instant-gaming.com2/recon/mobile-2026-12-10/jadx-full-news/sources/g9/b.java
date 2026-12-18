package g9;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements f, d {
    @Override // g9.d
    public final void d(f9.d descriptor, int i10, String value) {
        k.f(descriptor, "descriptor");
        k.f(value, "value");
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
        k.f(descriptor, "descriptor");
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
        k.f(descriptor, "descriptor");
        if (s(descriptor, i10)) {
            q(j10);
        }
    }

    @Override // g9.f
    public abstract void m(int i10);

    @Override // g9.d
    public void n(f9.d descriptor, int i10, d9.c serializer, Object obj) {
        k.f(descriptor, "descriptor");
        k.f(serializer, "serializer");
        if (s(descriptor, i10)) {
            p(serializer, obj);
        }
    }

    @Override // g9.d
    public void o(f9.d descriptor, int i10, d9.c serializer, Object obj) {
        k.f(descriptor, "descriptor");
        k.f(serializer, "serializer");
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
