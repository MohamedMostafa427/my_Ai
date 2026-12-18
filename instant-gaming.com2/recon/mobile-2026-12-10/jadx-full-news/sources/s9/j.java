package s9;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.k;
import okhttp3.Protocol;
import okhttp3.w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile j f17353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f17354c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final j d() {
            t9.e.f17553a.b();
            j jVarA = s9.a.f17322e.a();
            if (jVarA != null) {
                return jVarA;
            }
            j jVarA2 = b.f17325f.a();
            k.c(jVarA2);
            return jVarA2;
        }

        private final j e() {
            i iVarA;
            c cVarA;
            d dVarB;
            if (j() && (dVarB = d.f17334e.b()) != null) {
                return dVarB;
            }
            if (i() && (cVarA = c.f17331e.a()) != null) {
                return cVarA;
            }
            if (k() && (iVarA = i.f17349e.a()) != null) {
                return iVarA;
            }
            h hVarA = h.f17347d.a();
            if (hVarA != null) {
                return hVarA;
            }
            j jVarA = e.f17338i.a();
            return jVarA != null ? jVarA : new j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final j f() {
            return h() ? d() : e();
        }

        private final boolean i() {
            return k.a("BC", Security.getProviders()[0].getName());
        }

        private final boolean j() {
            return k.a("Conscrypt", Security.getProviders()[0].getName());
        }

        private final boolean k() {
            return k.a("OpenJSSE", Security.getProviders()[0].getName());
        }

        public final List b(List protocols) {
            k.f(protocols, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : protocols) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.k.w(arrayList, 10));
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                arrayList2.add(((Protocol) obj2).toString());
            }
            return arrayList2;
        }

        public final byte[] c(List protocols) {
            k.f(protocols, "protocols");
            w9.c cVar = new w9.c();
            for (String str : b(protocols)) {
                cVar.writeByte(str.length());
                cVar.S(str);
            }
            return cVar.z();
        }

        public final j g() {
            return j.f17353b;
        }

        public final boolean h() {
            return k.a("Dalvik", System.getProperty("java.vm.name"));
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f17352a = aVar;
        f17353b = aVar.f();
        f17354c = Logger.getLogger(w.class.getName());
    }

    public static /* synthetic */ void k(j jVar, String str, int i10, Throwable th, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i11 & 2) != 0) {
            i10 = 4;
        }
        if ((i11 & 4) != 0) {
            th = null;
        }
        jVar.j(str, i10, th);
    }

    public void b(SSLSocket sslSocket) {
        k.f(sslSocket, "sslSocket");
    }

    public v9.c c(X509TrustManager trustManager) {
        k.f(trustManager, "trustManager");
        return new v9.a(d(trustManager));
    }

    public v9.e d(X509TrustManager trustManager) {
        k.f(trustManager, "trustManager");
        X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        k.e(acceptedIssuers, "trustManager.acceptedIssuers");
        return new v9.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void e(SSLSocket sslSocket, String str, List protocols) {
        k.f(sslSocket, "sslSocket");
        k.f(protocols, "protocols");
    }

    public void f(Socket socket, InetSocketAddress address, int i10) throws IOException {
        k.f(socket, "socket");
        k.f(address, "address");
        socket.connect(address, i10);
    }

    public String g(SSLSocket sslSocket) {
        k.f(sslSocket, "sslSocket");
        return null;
    }

    public Object h(String closer) {
        k.f(closer, "closer");
        if (f17354c.isLoggable(Level.FINE)) {
            return new Throwable(closer);
        }
        return null;
    }

    public boolean i(String hostname) {
        k.f(hostname, "hostname");
        return true;
    }

    public void j(String message, int i10, Throwable th) {
        k.f(message, "message");
        f17354c.log(i10 == 5 ? Level.WARNING : Level.INFO, message, th);
    }

    public void l(String message, Object obj) {
        k.f(message, "message");
        if (obj == null) {
            message = message + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        j(message, 5, (Throwable) obj);
    }

    public SSLContext m() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        k.e(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory n(X509TrustManager trustManager) {
        k.f(trustManager, "trustManager");
        try {
            SSLContext sSLContextM = m();
            sSLContextM.init(null, new TrustManager[]{trustManager}, null);
            SSLSocketFactory socketFactory = sSLContextM.getSocketFactory();
            k.e(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e10) {
            throw new AssertionError("No System TLS: " + e10, e10);
        }
    }

    public X509TrustManager o() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        k.c(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                k.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String string = Arrays.toString(trustManagers);
        k.e(string, "toString(this)");
        sb.append(string);
        throw new IllegalStateException(sb.toString().toString());
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        k.e(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
