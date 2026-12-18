package u2;

import java.security.MessageDigest;
import p3.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f17592e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f17593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f17594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f17596d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        void a(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    private c(String str, Object obj, b bVar) {
        this.f17595c = k.c(str);
        this.f17593a = obj;
        this.f17594b = (b) k.e(bVar);
    }

    public static c a(String str, Object obj, b bVar) {
        return new c(str, obj, bVar);
    }

    private static b b() {
        return f17592e;
    }

    private byte[] d() {
        if (this.f17596d == null) {
            this.f17596d = this.f17595c.getBytes(u2.b.f17591a);
        }
        return this.f17596d;
    }

    public static c e(String str) {
        return new c(str, null, b());
    }

    public static c f(String str, Object obj) {
        return new c(str, obj, b());
    }

    public Object c() {
        return this.f17593a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f17595c.equals(((c) obj).f17595c);
        }
        return false;
    }

    public void g(Object obj, MessageDigest messageDigest) {
        this.f17594b.a(d(), obj, messageDigest);
    }

    public int hashCode() {
        return this.f17595c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f17595c + "'}";
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements b {
        a() {
        }

        @Override // u2.c.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
