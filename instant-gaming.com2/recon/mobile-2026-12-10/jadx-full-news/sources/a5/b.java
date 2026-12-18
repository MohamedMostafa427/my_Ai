package a5;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f290b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f291a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f292a = null;

        a() {
        }

        public b a() {
            return new b(this.f292a);
        }

        public a b(d dVar) {
            this.f292a = dVar;
            return this;
        }
    }

    b(d dVar) {
        this.f291a = dVar;
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return this.f291a;
    }
}
