package w9;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f18049a;

    public g(w delegate) {
        kotlin.jvm.internal.k.f(delegate, "delegate");
        this.f18049a = delegate;
    }

    public final w a() {
        return this.f18049a;
    }

    @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18049a.close();
    }

    @Override // w9.w
    public x i() {
        return this.f18049a.i();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f18049a + ')';
    }
}
