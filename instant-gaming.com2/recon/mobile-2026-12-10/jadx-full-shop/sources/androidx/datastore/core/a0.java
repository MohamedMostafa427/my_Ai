package androidx.datastore.core;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements kotlin.coroutines.d.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f3002e = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f3003h = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f3004a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DataStoreImpl f3005c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: androidx.datastore.core.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0036a implements kotlin.coroutines.d.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0036a f3006a = new C0036a();

            private C0036a() {
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public a0(a0 a0Var, DataStoreImpl instance) {
        kotlin.jvm.internal.j.f(instance, "instance");
        this.f3004a = a0Var;
        this.f3005c = instance;
    }

    @Override // kotlin.coroutines.d.b, kotlin.coroutines.d
    public kotlin.coroutines.d.b a(kotlin.coroutines.d.c cVar) {
        return kotlin.coroutines.d.b.a.b(this, cVar);
    }

    public final void c(g candidate) {
        kotlin.jvm.internal.j.f(candidate, "candidate");
        if (this.f3005c == candidate) {
            throw new IllegalStateException(f3003h.toString());
        }
        a0 a0Var = this.f3004a;
        if (a0Var != null) {
            a0Var.c(candidate);
        }
    }

    @Override // kotlin.coroutines.d
    public kotlin.coroutines.d f(kotlin.coroutines.d dVar) {
        return kotlin.coroutines.d.b.a.d(this, dVar);
    }

    @Override // kotlin.coroutines.d.b
    public kotlin.coroutines.d.c getKey() {
        return a.C0036a.f3006a;
    }

    @Override // kotlin.coroutines.d
    public Object j0(Object obj, m8.p pVar) {
        return kotlin.coroutines.d.b.a.a(this, obj, pVar);
    }

    @Override // kotlin.coroutines.d
    public kotlin.coroutines.d y(kotlin.coroutines.d.c cVar) {
        return kotlin.coroutines.d.b.a.c(this, cVar);
    }
}
