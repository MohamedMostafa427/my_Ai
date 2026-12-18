package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends kotlin.coroutines.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f15259e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15260c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements kotlin.coroutines.d.c {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public k0(String str) {
        super(f15259e);
        this.f15260c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && kotlin.jvm.internal.k.a(this.f15260c, ((k0) obj).f15260c);
    }

    public int hashCode() {
        return this.f15260c.hashCode();
    }

    public String toString() {
        return "CoroutineName(" + this.f15260c + ')';
    }
}
