package r8;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f17160i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final f f17161j = new f(1, 0);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final f a() {
            return f.f17161j;
        }

        private a() {
        }
    }

    public f(int i10, int i11) {
        super(i10, i11, 1);
    }

    @Override // r8.d
    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (isEmpty() && ((f) obj).isEmpty()) {
            return true;
        }
        f fVar = (f) obj;
        return c() == fVar.c() && f() == fVar.f();
    }

    @Override // r8.d
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (c() * 31) + f();
    }

    @Override // r8.d
    public boolean isEmpty() {
        return c() > f();
    }

    public Integer j() {
        return Integer.valueOf(f());
    }

    public Integer l() {
        return Integer.valueOf(c());
    }

    @Override // r8.d
    public String toString() {
        return c() + ".." + f();
    }
}
