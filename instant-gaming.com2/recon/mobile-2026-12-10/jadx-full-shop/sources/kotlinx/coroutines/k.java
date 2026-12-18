package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public interface k extends g2 {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m8.l f15274a;

        public a(m8.l lVar) {
            this.f15274a = lVar;
        }

        @Override // kotlinx.coroutines.k
        public void a(Throwable th) {
            this.f15274a.invoke(th);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + n0.a(this.f15274a) + '@' + n0.b(this) + ']';
        }
    }

    void a(Throwable th);
}
