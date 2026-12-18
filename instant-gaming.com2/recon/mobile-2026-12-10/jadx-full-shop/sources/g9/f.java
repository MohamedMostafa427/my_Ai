package g9;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public interface f {
    d a(f9.d dVar);

    void c();

    void e(double d10);

    void f(boolean z10);

    d g(f9.d dVar, int i10);

    void i();

    void m(int i10);

    void p(d9.c cVar, Object obj);

    void q(long j10);

    void r(String str);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public static d a(f fVar, f9.d descriptor, int i10) {
            j.f(descriptor, "descriptor");
            return fVar.a(descriptor);
        }

        public static void c(f fVar, d9.c serializer, Object obj) {
            j.f(serializer, "serializer");
            if (serializer.getDescriptor().c()) {
                fVar.p(serializer, obj);
            } else if (obj == null) {
                fVar.c();
            } else {
                fVar.i();
                fVar.p(serializer, obj);
            }
        }

        public static void b(f fVar) {
        }
    }
}
