package androidx.window.layout;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5361d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.window.core.b f5362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f5363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p.b f5364c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(androidx.window.core.b bounds) {
            kotlin.jvm.internal.j.f(bounds, "bounds");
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5365b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f5366c = new b("FOLD");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final b f5367d = new b("HINGE");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5368a;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final b a() {
                return b.f5366c;
            }

            public final b b() {
                return b.f5367d;
            }

            private a() {
            }
        }

        private b(String str) {
            this.f5368a = str;
        }

        public String toString() {
            return this.f5368a;
        }
    }

    public q(androidx.window.core.b featureBounds, b type, p.b state) {
        kotlin.jvm.internal.j.f(featureBounds, "featureBounds");
        kotlin.jvm.internal.j.f(type, "type");
        kotlin.jvm.internal.j.f(state, "state");
        this.f5362a = featureBounds;
        this.f5363b = type;
        this.f5364c = state;
        f5361d.a(featureBounds);
    }

    @Override // androidx.window.layout.p
    public boolean a() {
        b bVar = this.f5363b;
        b.a aVar = b.f5365b;
        if (kotlin.jvm.internal.j.a(bVar, aVar.b())) {
            return true;
        }
        return kotlin.jvm.internal.j.a(this.f5363b, aVar.a()) && kotlin.jvm.internal.j.a(c(), p.b.f5359d);
    }

    @Override // androidx.window.layout.p
    public p.a b() {
        return this.f5362a.d() > this.f5362a.a() ? p.a.f5355d : p.a.f5354c;
    }

    public p.b c() {
        return this.f5364c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.j.a(q.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.j.a(this.f5362a, qVar.f5362a) && kotlin.jvm.internal.j.a(this.f5363b, qVar.f5363b) && kotlin.jvm.internal.j.a(c(), qVar.c());
    }

    @Override // androidx.window.layout.k
    public Rect getBounds() {
        return this.f5362a.f();
    }

    public int hashCode() {
        return (((this.f5362a.hashCode() * 31) + this.f5363b.hashCode()) * 31) + c().hashCode();
    }

    public String toString() {
        return ((Object) q.class.getSimpleName()) + " { " + this.f5362a + ", type=" + this.f5363b + ", state=" + c() + " }";
    }
}
