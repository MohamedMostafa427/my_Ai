package androidx.work.impl.constraints;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5615a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.constraints.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0078b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5616a;

        public C0078b(int i10) {
            super(null);
            this.f5616a = i10;
        }

        public final int a() {
            return this.f5616a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0078b) && this.f5616a == ((C0078b) obj).f5616a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f5616a);
        }

        public String toString() {
            return "ConstraintsNotMet(reason=" + this.f5616a + ')';
        }
    }

    public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
        this();
    }

    private b() {
    }
}
