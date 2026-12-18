package androidx.room;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class y implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4824c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f4825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4826b;

        public a(boolean z10, String str) {
            this.f4825a = z10;
            this.f4826b = str;
        }
    }

    public y(int i10, String identityHash, String legacyIdentityHash) {
        kotlin.jvm.internal.k.f(identityHash, "identityHash");
        kotlin.jvm.internal.k.f(legacyIdentityHash, "legacyIdentityHash");
        this.f4822a = i10;
        this.f4823b = identityHash;
        this.f4824c = legacyIdentityHash;
    }

    public abstract void a(z1.b bVar);

    public abstract void b(z1.b bVar);

    public final String c() {
        return this.f4823b;
    }

    public final String d() {
        return this.f4824c;
    }

    public final int e() {
        return this.f4822a;
    }

    public abstract void f(z1.b bVar);

    public abstract void g(z1.b bVar);

    public abstract void h(z1.b bVar);

    public abstract void i(z1.b bVar);

    public abstract a j(z1.b bVar);
}
