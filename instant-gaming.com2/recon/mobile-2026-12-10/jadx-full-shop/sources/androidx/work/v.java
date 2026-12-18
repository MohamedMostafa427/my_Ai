package androidx.work;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class v extends j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f6009e = new b(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final v a(Class workerClass) {
            kotlin.jvm.internal.j.f(workerClass, "workerClass");
            return (v) new a(workerClass).a();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a builder) {
        super(builder.d(), builder.g(), builder.e());
        kotlin.jvm.internal.j.f(builder, "builder");
    }

    public static final v e(Class cls) {
        return f6009e.a(cls);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends j0.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class workerClass) {
            super(workerClass);
            kotlin.jvm.internal.j.f(workerClass, "workerClass");
        }

        @Override // androidx.work.j0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public v b() {
            if (c() && g().f15732j.j()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new v(this);
        }

        @Override // androidx.work.j0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a f() {
            return this;
        }
    }
}
