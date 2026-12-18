package g9;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements e, c {
    @Override // g9.c
    public final String e(f9.d descriptor, int i10) {
        k.f(descriptor, "descriptor");
        return k();
    }

    @Override // g9.c
    public Object f(f9.d descriptor, int i10, d9.a deserializer, Object obj) {
        k.f(descriptor, "descriptor");
        k.f(deserializer, "deserializer");
        return s(deserializer, obj);
    }

    @Override // g9.c
    public int g(f9.d dVar) {
        return c.a.a(this, dVar);
    }

    @Override // g9.e
    public abstract int h();

    @Override // g9.c
    public final Object j(f9.d descriptor, int i10, d9.a deserializer, Object obj) {
        k.f(descriptor, "descriptor");
        k.f(deserializer, "deserializer");
        return (deserializer.getDescriptor().c() || m()) ? s(deserializer, obj) : i();
    }

    @Override // g9.e
    public abstract String k();

    @Override // g9.e
    public abstract long l();

    @Override // g9.c
    public final int n(f9.d descriptor, int i10) {
        k.f(descriptor, "descriptor");
        return h();
    }

    @Override // g9.c
    public boolean o() {
        return c.a.b(this);
    }

    @Override // g9.c
    public final long p(f9.d descriptor, int i10) {
        k.f(descriptor, "descriptor");
        return l();
    }

    @Override // g9.e
    public abstract Object q(d9.a aVar);

    public Object s(d9.a deserializer, Object obj) {
        k.f(deserializer, "deserializer");
        return q(deserializer);
    }
}
