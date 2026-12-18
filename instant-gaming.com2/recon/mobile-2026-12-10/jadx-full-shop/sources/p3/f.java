package p3;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile Object f16592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f16593b;

        a(b bVar) {
            this.f16593b = bVar;
        }

        @Override // p3.f.b
        public Object get() {
            if (this.f16592a == null) {
                synchronized (this) {
                    try {
                        if (this.f16592a == null) {
                            this.f16592a = k.e(this.f16593b.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f16592a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        Object get();
    }

    public static b a(b bVar) {
        return new a(bVar);
    }
}
