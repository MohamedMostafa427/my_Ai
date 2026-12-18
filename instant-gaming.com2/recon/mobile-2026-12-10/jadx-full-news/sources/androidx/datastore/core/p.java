package androidx.datastore.core;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m8.p f3018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlinx.coroutines.v f3019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v f3020c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final kotlin.coroutines.d f3021d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m8.p transform, kotlinx.coroutines.v ack, v vVar, kotlin.coroutines.d callerContext) {
            super(null);
            kotlin.jvm.internal.k.f(transform, "transform");
            kotlin.jvm.internal.k.f(ack, "ack");
            kotlin.jvm.internal.k.f(callerContext, "callerContext");
            this.f3018a = transform;
            this.f3019b = ack;
            this.f3020c = vVar;
            this.f3021d = callerContext;
        }

        public final kotlinx.coroutines.v a() {
            return this.f3019b;
        }

        public final kotlin.coroutines.d b() {
            return this.f3021d;
        }

        public v c() {
            return this.f3020c;
        }

        public final m8.p d() {
            return this.f3018a;
        }
    }

    public /* synthetic */ p(kotlin.jvm.internal.f fVar) {
        this();
    }

    private p() {
    }
}
