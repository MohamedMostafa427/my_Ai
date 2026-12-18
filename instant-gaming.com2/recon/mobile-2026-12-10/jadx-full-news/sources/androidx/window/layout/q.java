package androidx.window.layout;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class q implements p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5366d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.window.core.b f5367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f5368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p.b f5369c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(androidx.window.core.b bounds) {
            kotlin.jvm.internal.k.f(bounds, "bounds");
            if (bounds.d() == 0 && bounds.a() == 0) {
                throw new IllegalArgumentException("Bounds must be non zero");
            }
            if (bounds.b() != 0 && bounds.c() != 0) {
                throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
            }
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5370b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f5371c = new b("FOLD");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final b f5372d = new b("HINGE");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5373a;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final b a() {
                return b.f5371c;
            }

            public final b b() {
                return b.f5372d;
            }

            private a() {
            }
        }

        private b(String str) {
            this.f5373a = str;
        }

        public String toString() {
            return this.f5373a;
        }
    }

    public q(androidx.window.core.b featureBounds, b type, p.b state) {
        kotlin.jvm.internal.k.f(featureBounds, "featureBounds");
        kotlin.jvm.internal.k.f(type, "type");
        kotlin.jvm.internal.k.f(state, "state");
        this.f5367a = featureBounds;
        this.f5368b = type;
        this.f5369c = state;
        f5366d.a(featureBounds);
    }

    @Override // androidx.window.layout.p
    public boolean a() {
        b bVar = this.f5368b;
        b.a aVar = b.f5370b;
        if (kotlin.jvm.internal.k.a(bVar, aVar.b())) {
            return true;
        }
        return kotlin.jvm.internal.k.a(this.f5368b, aVar.a()) && kotlin.jvm.internal.k.a(c(), p.b.f5364d);
    }

    @Override // androidx.window.layout.p
    public p.a b() {
        return this.f5367a.d() > this.f5367a.a() ? p.a.f5360d : p.a.f5359c;
    }

    public p.b c() {
        return this.f5369c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.k.a(q.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.k.a(this.f5367a, qVar.f5367a) && kotlin.jvm.internal.k.a(this.f5368b, qVar.f5368b) && kotlin.jvm.internal.k.a(c(), qVar.c());
    }

    @Override // androidx.window.layout.k
    public Rect getBounds() {
        return this.f5367a.f();
    }

    public int hashCode() {
        return (((this.f5367a.hashCode() * 31) + this.f5368b.hashCode()) * 31) + c().hashCode();
    }

    public String toString() {
        return ((Object) q.class.getSimpleName()) + " { " + this.f5367a + ", type=" + this.f5368b + ", state=" + c() + " }";
    }
}
