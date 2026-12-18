package androidx.room;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4819c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f4820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4821b;

        public a(boolean z10, String str) {
            this.f4820a = z10;
            this.f4821b = str;
        }
    }

    public y(int i10, String identityHash, String legacyIdentityHash) {
        kotlin.jvm.internal.j.f(identityHash, "identityHash");
        kotlin.jvm.internal.j.f(legacyIdentityHash, "legacyIdentityHash");
        this.f4817a = i10;
        this.f4818b = identityHash;
        this.f4819c = legacyIdentityHash;
    }

    public abstract void a(z1.b bVar);

    public abstract void b(z1.b bVar);

    public final String c() {
        return this.f4818b;
    }

    public final String d() {
        return this.f4819c;
    }

    public final int e() {
        return this.f4817a;
    }

    public abstract void f(z1.b bVar);

    public abstract void g(z1.b bVar);

    public abstract void h(z1.b bVar);

    public abstract void i(z1.b bVar);

    public abstract a j(z1.b bVar);
}
