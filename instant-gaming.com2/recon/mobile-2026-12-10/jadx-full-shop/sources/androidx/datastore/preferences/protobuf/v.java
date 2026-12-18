package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class v implements q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b0 f3298b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f3299a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements b0 {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.b0
        public a0 a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.b0
        public boolean b(Class cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3300a;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            f3300a = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b0[] f3301a;

        c(b0... b0VarArr) {
            this.f3301a = b0VarArr;
        }

        @Override // androidx.datastore.preferences.protobuf.b0
        public a0 a(Class cls) {
            for (b0 b0Var : this.f3301a) {
                if (b0Var.b(cls)) {
                    return b0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.b0
        public boolean b(Class cls) {
            for (b0 b0Var : this.f3301a) {
                if (b0Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public v() {
        this(c());
    }

    private static boolean b(a0 a0Var) {
        return b.f3300a[a0Var.c().ordinal()] != 1;
    }

    private static b0 c() {
        return new c(p.c(), d());
    }

    private static b0 d() {
        if (l0.f3248d) {
            return f3298b;
        }
        try {
            return (b0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f3298b;
        }
    }

    private static p0 e(Class cls, a0 a0Var) {
        if (f(cls)) {
            return f0.N(cls, a0Var, j0.b(), u.b(), r0.K(), b(a0Var) ? n.b() : null, z.b());
        }
        h0 h0VarA = j0.a();
        l lVarA = null;
        s sVarA = u.a();
        v0 v0VarJ = r0.J();
        if (b(a0Var)) {
            lVarA = n.a();
        }
        return f0.N(cls, a0Var, h0VarA, sVarA, v0VarJ, lVarA, z.a());
    }

    private static boolean f(Class cls) {
        return l0.f3248d || GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public p0 a(Class cls) {
        r0.G(cls);
        a0 a0VarA = this.f3299a.a(cls);
        if (a0VarA.a()) {
            return f(cls) ? g0.l(r0.K(), n.b(), a0VarA.b()) : g0.l(r0.J(), n.a(), a0VarA.b());
        }
        return e(cls, a0VarA);
    }

    private v(b0 b0Var) {
        this.f3299a = (b0) q.b(b0Var, "messageInfoFactory");
    }
}
