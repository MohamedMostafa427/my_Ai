package u2;

import java.security.MessageDigest;
import p3.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f17607e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f17608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f17609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f17611d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        void a(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    private c(String str, Object obj, b bVar) {
        this.f17610c = k.c(str);
        this.f17608a = obj;
        this.f17609b = (b) k.e(bVar);
    }

    public static c a(String str, Object obj, b bVar) {
        return new c(str, obj, bVar);
    }

    private static b b() {
        return f17607e;
    }

    private byte[] d() {
        if (this.f17611d == null) {
            this.f17611d = this.f17610c.getBytes(u2.b.f17606a);
        }
        return this.f17611d;
    }

    public static c e(String str) {
        return new c(str, null, b());
    }

    public static c f(String str, Object obj) {
        return new c(str, obj, b());
    }

    public Object c() {
        return this.f17608a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f17610c.equals(((c) obj).f17610c);
        }
        return false;
    }

    public void g(Object obj, MessageDigest messageDigest) {
        this.f17609b.a(d(), obj, messageDigest);
    }

    public int hashCode() {
        return this.f17610c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f17610c + "'}";
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements b {
        a() {
        }

        @Override // u2.c.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
