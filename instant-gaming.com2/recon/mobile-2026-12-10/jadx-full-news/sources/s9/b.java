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
import kotlin.jvm.internal.k;
import t9.l;
import t9.m;
import t9.n;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f17325f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f17326g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f17327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t9.j f17328e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
            return b.f17326g;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: s9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0245b implements v9.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X509TrustManager f17329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f17330b;

        public C0245b(X509TrustManager trustManager, Method findByIssuerAndSignatureMethod) {
            k.f(trustManager, "trustManager");
            k.f(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            this.f17329a = trustManager;
            this.f17330b = findByIssuerAndSignatureMethod;
        }

        @Override // v9.e
        public X509Certificate a(X509Certificate cert) {
            k.f(cert, "cert");
            try {
                Object objInvoke = this.f17330b.invoke(this.f17329a, cert);
                k.d(objInvoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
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
            if (!(obj instanceof C0245b)) {
                return false;
            }
            C0245b c0245b = (C0245b) obj;
            return k.a(this.f17329a, c0245b.f17329a) && k.a(this.f17330b, c0245b.f17330b);
        }

        public int hashCode() {
            return (this.f17329a.hashCode() * 31) + this.f17330b.hashCode();
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f17329a + ", findByIssuerAndSignatureMethod=" + this.f17330b + ')';
        }
    }

    static {
        boolean z10 = false;
        if (j.f17352a.h() && Build.VERSION.SDK_INT < 30) {
            z10 = true;
        }
        f17326g = z10;
    }

    public b() {
        List listQ = kotlin.collections.k.q(n.a.b(n.f17575j, null, 1, null), new l(t9.h.f17557f.d()), new l(t9.k.f17571a.a()), new l(t9.i.f17565a.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((m) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.f17327d = arrayList;
        this.f17328e = t9.j.f17567d.a();
    }

    @Override // s9.j
    public v9.c c(X509TrustManager trustManager) {
        k.f(trustManager, "trustManager");
        t9.d dVarA = t9.d.f17550d.a(trustManager);
        return dVarA != null ? dVarA : super.c(trustManager);
    }

    @Override // s9.j
    public v9.e d(X509TrustManager trustManager) {
        k.f(trustManager, "trustManager");
        try {
            Method method = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            method.setAccessible(true);
            k.e(method, "method");
            return new C0245b(trustManager, method);
        } catch (NoSuchMethodException unused) {
            return super.d(trustManager);
        }
    }

    @Override // s9.j
    public void e(SSLSocket sslSocket, String str, List protocols) {
        Object next;
        k.f(sslSocket, "sslSocket");
        k.f(protocols, "protocols");
        Iterator it = this.f17327d.iterator();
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
        k.f(socket, "socket");
        k.f(address, "address");
        socket.connect(address, i10);
    }

    @Override // s9.j
    public String g(SSLSocket sslSocket) {
        Object next;
        k.f(sslSocket, "sslSocket");
        Iterator it = this.f17327d.iterator();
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
        k.f(closer, "closer");
        return this.f17328e.a(closer);
    }

    @Override // s9.j
    public boolean i(String hostname) {
        k.f(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // s9.j
    public void l(String message, Object obj) {
        k.f(message, "message");
        if (this.f17328e.b(obj)) {
            return;
        }
        j.k(this, message, 5, null, 4, null);
    }
}
