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
import kotlin.collections.k;
import okhttp3.Protocol;
import okhttp3.w;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile j f17369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f17370c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final j d() {
            t9.e.f17568a.b();
            j jVarA = s9.a.f17338e.a();
            if (jVarA != null) {
                return jVarA;
            }
            j jVarA2 = b.f17341f.a();
            kotlin.jvm.internal.j.c(jVarA2);
            return jVarA2;
        }

        private final j e() {
            i iVarA;
            c cVarA;
            d dVarB;
            if (j() && (dVarB = d.f17350e.b()) != null) {
                return dVarB;
            }
            if (i() && (cVarA = c.f17347e.a()) != null) {
                return cVarA;
            }
            if (k() && (iVarA = i.f17365e.a()) != null) {
                return iVarA;
            }
            h hVarA = h.f17363d.a();
            if (hVarA != null) {
                return hVarA;
            }
            j jVarA = e.f17354i.a();
            return jVarA != null ? jVarA : new j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final j f() {
            return h() ? d() : e();
        }

        private final boolean i() {
            return kotlin.jvm.internal.j.a("BC", Security.getProviders()[0].getName());
        }

        private final boolean j() {
            return kotlin.jvm.internal.j.a("Conscrypt", Security.getProviders()[0].getName());
        }

        private final boolean k() {
            return kotlin.jvm.internal.j.a("OpenJSSE", Security.getProviders()[0].getName());
        }

        public final List b(List protocols) {
            kotlin.jvm.internal.j.f(protocols, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : protocols) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(k.w(arrayList, 10));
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
            kotlin.jvm.internal.j.f(protocols, "protocols");
            w9.c cVar = new w9.c();
            for (String str : b(protocols)) {
                cVar.writeByte(str.length());
                cVar.S(str);
            }
            return cVar.z();
        }

        public final j g() {
            return j.f17369b;
        }

        public final boolean h() {
            return kotlin.jvm.internal.j.a("Dalvik", System.getProperty("java.vm.name"));
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f17368a = aVar;
        f17369b = aVar.f();
        f17370c = Logger.getLogger(w.class.getName());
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
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
    }

    public v9.c c(X509TrustManager trustManager) {
        kotlin.jvm.internal.j.f(trustManager, "trustManager");
        return new v9.a(d(trustManager));
    }

    public v9.e d(X509TrustManager trustManager) {
        kotlin.jvm.internal.j.f(trustManager, "trustManager");
        X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        kotlin.jvm.internal.j.e(acceptedIssuers, "trustManager.acceptedIssuers");
        return new v9.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void e(SSLSocket sslSocket, String str, List protocols) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        kotlin.jvm.internal.j.f(protocols, "protocols");
    }

    public void f(Socket socket, InetSocketAddress address, int i10) throws IOException {
        kotlin.jvm.internal.j.f(socket, "socket");
        kotlin.jvm.internal.j.f(address, "address");
        socket.connect(address, i10);
    }

    public String g(SSLSocket sslSocket) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        return null;
    }

    public Object h(String closer) {
        kotlin.jvm.internal.j.f(closer, "closer");
        if (f17370c.isLoggable(Level.FINE)) {
            return new Throwable(closer);
        }
        return null;
    }

    public boolean i(String hostname) {
        kotlin.jvm.internal.j.f(hostname, "hostname");
        return true;
    }

    public void j(String message, int i10, Throwable th) {
        kotlin.jvm.internal.j.f(message, "message");
        f17370c.log(i10 == 5 ? Level.WARNING : Level.INFO, message, th);
    }

    public void l(String message, Object obj) {
        kotlin.jvm.internal.j.f(message, "message");
        if (obj == null) {
            message = message + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        j(message, 5, (Throwable) obj);
    }

    public SSLContext m() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        kotlin.jvm.internal.j.e(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory n(X509TrustManager trustManager) {
        kotlin.jvm.internal.j.f(trustManager, "trustManager");
        try {
            SSLContext sSLContextM = m();
            sSLContextM.init(null, new TrustManager[]{trustManager}, null);
            SSLSocketFactory socketFactory = sSLContextM.getSocketFactory();
            kotlin.jvm.internal.j.e(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e10) {
            throw new AssertionError("No System TLS: " + e10, e10);
        }
    }

    public X509TrustManager o() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        kotlin.jvm.internal.j.c(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                kotlin.jvm.internal.j.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String string = Arrays.toString(trustManagers);
        kotlin.jvm.internal.j.e(string, "toString(this)");
        sb.append(string);
        throw new IllegalStateException(sb.toString().toString());
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        kotlin.jvm.internal.j.e(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
