package s9;

import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class h extends j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f17347d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f17348e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final h a() {
            if (b()) {
                return new h();
            }
            return null;
        }

        public final boolean b() {
            return h.f17348e;
        }

        private a() {
        }
    }

    static {
        String property = System.getProperty("java.specification.version");
        Integer numQ = property != null ? kotlin.text.f.q(property) : null;
        boolean z10 = false;
        if (numQ == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", null);
                z10 = true;
            } catch (NoSuchMethodException unused) {
            }
        } else if (numQ.intValue() >= 9) {
            z10 = true;
        }
        f17348e = z10;
    }

    @Override // s9.j
    public void e(SSLSocket sslSocket, String str, List protocols) {
        k.f(sslSocket, "sslSocket");
        k.f(protocols, "protocols");
        SSLParameters sSLParameters = sslSocket.getSSLParameters();
        sSLParameters.setApplicationProtocols((String[]) j.f17352a.b(protocols).toArray(new String[0]));
        sslSocket.setSSLParameters(sSLParameters);
    }

    @Override // s9.j
    public String g(SSLSocket sslSocket) {
        k.f(sslSocket, "sslSocket");
        try {
            String applicationProtocol = sslSocket.getApplicationProtocol();
            if (applicationProtocol == null ? true : k.a(applicationProtocol, "")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
