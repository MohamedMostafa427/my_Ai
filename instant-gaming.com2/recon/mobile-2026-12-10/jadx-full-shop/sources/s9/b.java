package s9;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.k;
import t9.l;
import t9.m;
import t9.n;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f17341f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f17342g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f17343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t9.j f17344e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final j a() {
            if (b()) {
                return new b();
            }
            return null;
        }

        public final boolean b() {
            return b.f17342g;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: s9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0246b implements v9.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X509TrustManager f17345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f17346b;

        public C0246b(X509TrustManager trustManager, Method findByIssuerAndSignatureMethod) {
            kotlin.jvm.internal.j.f(trustManager, "trustManager");
            kotlin.jvm.internal.j.f(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            this.f17345a = trustManager;
            this.f17346b = findByIssuerAndSignatureMethod;
        }

        @Override // v9.e
        public X509Certificate a(X509Certificate cert) {
            kotlin.jvm.internal.j.f(cert, "cert");
            try {
                Object objInvoke = this.f17346b.invoke(this.f17345a, cert);
                kotlin.jvm.internal.j.d(objInvoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
                return ((TrustAnchor) objInvoke).getTrustedCert();
            } catch (IllegalAccessException e10) {
                throw new AssertionError("unable to get issues and signature", e10);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0246b)) {
                return false;
            }
            C0246b c0246b = (C0246b) obj;
            return kotlin.jvm.internal.j.a(this.f17345a, c0246b.f17345a) && kotlin.jvm.internal.j.a(this.f17346b, c0246b.f17346b);
        }

        public int hashCode() {
            return (this.f17345a.hashCode() * 31) + this.f17346b.hashCode();
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f17345a + ", findByIssuerAndSignatureMethod=" + this.f17346b + ')';
        }
    }

    static {
        boolean z10 = false;
        if (j.f17368a.h() && Build.VERSION.SDK_INT < 30) {
            z10 = true;
        }
        f17342g = z10;
    }

    public b() {
        List listQ = k.q(n.a.b(n.f17590j, null, 1, null), new l(t9.h.f17572f.d()), new l(t9.k.f17586a.a()), new l(t9.i.f17580a.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((m) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.f17343d = arrayList;
        this.f17344e = t9.j.f17582d.a();
    }

    @Override // s9.j
    public v9.c c(X509TrustManager trustManager) {
        kotlin.jvm.internal.j.f(trustManager, "trustManager");
        t9.d dVarA = t9.d.f17565d.a(trustManager);
        return dVarA != null ? dVarA : super.c(trustManager);
    }

    @Override // s9.j
    public v9.e d(X509TrustManager trustManager) {
        kotlin.jvm.internal.j.f(trustManager, "trustManager");
        try {
            Method method = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            method.setAccessible(true);
            kotlin.jvm.internal.j.e(method, "method");
            return new C0246b(trustManager, method);
        } catch (NoSuchMethodException unused) {
            return super.d(trustManager);
        }
    }

    @Override // s9.j
    public void e(SSLSocket sslSocket, String str, List protocols) {
        Object next;
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        kotlin.jvm.internal.j.f(protocols, "protocols");
        Iterator it = this.f17343d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((m) next).b(sslSocket));
        m mVar = (m) next;
        if (mVar != null) {
            mVar.d(sslSocket, str, protocols);
        }
    }

    @Override // s9.j
    public void f(Socket socket, InetSocketAddress address, int i10) throws IOException {
        kotlin.jvm.internal.j.f(socket, "socket");
        kotlin.jvm.internal.j.f(address, "address");
        socket.connect(address, i10);
    }

    @Override // s9.j
    public String g(SSLSocket sslSocket) {
        Object next;
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        Iterator it = this.f17343d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((m) next).b(sslSocket));
        m mVar = (m) next;
        if (mVar != null) {
            return mVar.c(sslSocket);
        }
        return null;
    }

    @Override // s9.j
    public Object h(String closer) {
        kotlin.jvm.internal.j.f(closer, "closer");
        return this.f17344e.a(closer);
    }

    @Override // s9.j
    public boolean i(String hostname) {
        kotlin.jvm.internal.j.f(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // s9.j
    public void l(String message, Object obj) {
        kotlin.jvm.internal.j.f(message, "message");
        if (this.f17344e.b(obj)) {
            return;
        }
        j.k(this, message, 5, null, 4, null);
    }
}
