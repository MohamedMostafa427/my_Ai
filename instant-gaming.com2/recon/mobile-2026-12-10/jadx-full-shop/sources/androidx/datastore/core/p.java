package androidx.datastore.core;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m8.p f3013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlinx.coroutines.v f3014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v f3015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final kotlin.coroutines.d f3016d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m8.p transform, kotlinx.coroutines.v ack, v vVar, kotlin.coroutines.d callerContext) {
            super(null);
            kotlin.jvm.internal.j.f(transform, "transform");
            kotlin.jvm.internal.j.f(ack, "ack");
            kotlin.jvm.internal.j.f(callerContext, "callerContext");
            this.f3013a = transform;
            this.f3014b = ack;
            this.f3015c = vVar;
            this.f3016d = callerContext;
        }

        public final kotlinx.coroutines.v a() {
            return this.f3014b;
        }

        public final kotlin.coroutines.d b() {
            return this.f3016d;
        }

        public v c() {
            return this.f3015c;
        }

        public final m8.p d() {
            return this.f3013a;
        }
    }

    public /* synthetic */ p(kotlin.jvm.internal.f fVar) {
        this();
    }

    private p() {
    }
}
