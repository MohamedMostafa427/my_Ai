package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends kotlin.coroutines.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f15275e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15276c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements kotlin.coroutines.d.c {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public k0(String str) {
        super(f15275e);
        this.f15276c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && kotlin.jvm.internal.j.a(this.f15276c, ((k0) obj).f15276c);
    }

    public int hashCode() {
        return this.f15276c.hashCode();
    }

    public String toString() {
        return "CoroutineName(" + this.f15276c + ')';
    }
}
