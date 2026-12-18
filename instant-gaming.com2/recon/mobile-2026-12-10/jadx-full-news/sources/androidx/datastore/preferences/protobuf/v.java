package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class v implements q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b0 f3303b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f3304a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3305a;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            f3305a = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b0[] f3306a;

        c(b0... b0VarArr) {
            this.f3306a = b0VarArr;
        }

        @Override // androidx.datastore.preferences.protobuf.b0
        public a0 a(Class cls) {
            for (b0 b0Var : this.f3306a) {
                if (b0Var.b(cls)) {
                    return b0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.b0
        public boolean b(Class cls) {
            for (b0 b0Var : this.f3306a) {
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
        return b.f3305a[a0Var.c().ordinal()] != 1;
    }

    private static b0 c() {
        return new c(p.c(), d());
    }

    private static b0 d() {
        if (l0.f3253d) {
            return f3303b;
        }
        try {
            return (b0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f3303b;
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
        return l0.f3253d || GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public p0 a(Class cls) {
        r0.G(cls);
        a0 a0VarA = this.f3304a.a(cls);
        if (a0VarA.a()) {
            return f(cls) ? g0.l(r0.K(), n.b(), a0VarA.b()) : g0.l(r0.J(), n.a(), a0VarA.b());
        }
        return e(cls, a0VarA);
    }

    private v(b0 b0Var) {
        this.f3304a = (b0) q.b(b0Var, "messageInfoFactory");
    }
}
