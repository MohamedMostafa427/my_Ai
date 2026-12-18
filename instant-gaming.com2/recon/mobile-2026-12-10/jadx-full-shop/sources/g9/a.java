package g9;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements e, c {
    @Override // g9.c
    public final String e(f9.d descriptor, int i10) {
        j.f(descriptor, "descriptor");
        return k();
    }

    @Override // g9.c
    public Object f(f9.d descriptor, int i10, d9.a deserializer, Object obj) {
        j.f(descriptor, "descriptor");
        j.f(deserializer, "deserializer");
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
        j.f(descriptor, "descriptor");
        j.f(deserializer, "deserializer");
        return (deserializer.getDescriptor().c() || m()) ? s(deserializer, obj) : i();
    }

    @Override // g9.e
    public abstract String k();

    @Override // g9.e
    public abstract long l();

    @Override // g9.c
    public final int n(f9.d descriptor, int i10) {
        j.f(descriptor, "descriptor");
        return h();
    }

    @Override // g9.c
    public boolean o() {
        return c.a.b(this);
    }

    @Override // g9.c
    public final long p(f9.d descriptor, int i10) {
        j.f(descriptor, "descriptor");
        return l();
    }

    @Override // g9.e
    public abstract Object q(d9.a aVar);

    public Object s(d9.a deserializer, Object obj) {
        j.f(deserializer, "deserializer");
        return q(deserializer);
    }
}
