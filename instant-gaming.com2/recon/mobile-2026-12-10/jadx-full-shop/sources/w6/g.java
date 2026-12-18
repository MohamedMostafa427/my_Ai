package w6;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f17962b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f17963c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f17964a = new AtomicReference();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b implements z6.b {
        private b() {
        }

        @Override // z6.b
        public z6.b.a a(z6.c cVar, String str, String str2) {
            return f.f17960a;
        }
    }

    public static g b() {
        return f17962b;
    }

    public z6.b a() {
        z6.b bVar = (z6.b) this.f17964a.get();
        return bVar == null ? f17963c : bVar;
    }
}
