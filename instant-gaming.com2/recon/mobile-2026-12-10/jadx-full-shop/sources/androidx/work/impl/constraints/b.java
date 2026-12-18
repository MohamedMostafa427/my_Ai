package androidx.work.impl.constraints;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5610a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.constraints.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0078b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5611a;

        public C0078b(int i10) {
            super(null);
            this.f5611a = i10;
        }

        public final int a() {
            return this.f5611a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0078b) && this.f5611a == ((C0078b) obj).f5611a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f5611a);
        }

        public String toString() {
            return "ConstraintsNotMet(reason=" + this.f5611a + ')';
        }
    }

    public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
        this();
    }

    private b() {
    }
}
