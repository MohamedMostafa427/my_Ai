package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f16123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16126d;

    public b(List connectionSpecs) {
        k.f(connectionSpecs, "connectionSpecs");
        this.f16123a = connectionSpecs;
    }

    private final boolean c(SSLSocket sSLSocket) {
        int size = this.f16123a.size();
        for (int i10 = this.f16124b; i10 < size; i10++) {
            if (((okhttp3.k) this.f16123a.get(i10)).e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public final okhttp3.k a(SSLSocket sslSocket) throws UnknownServiceException {
        okhttp3.k kVar;
        k.f(sslSocket, "sslSocket");
        int i10 = this.f16124b;
        int size = this.f16123a.size();
        while (true) {
            if (i10 >= size) {
                kVar = null;
                break;
            }
            kVar = (okhttp3.k) this.f16123a.get(i10);
            if (kVar.e(sslSocket)) {
                this.f16124b = i10 + 1;
                break;
            }
            i10++;
        }
        if (kVar != null) {
            this.f16125c = c(sslSocket);
            kVar.c(sslSocket, this.f16126d);
            return kVar;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f16126d);
        sb.append(", modes=");
        sb.append(this.f16123a);
        sb.append(", supported protocols=");
        String[] enabledProtocols = sslSocket.getEnabledProtocols();
        k.c(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        k.e(string, "toString(this)");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    public final boolean b(IOException e10) {
        k.f(e10, "e");
        this.f16126d = true;
        if (!this.f16125c || (e10 instanceof ProtocolException) || (e10 instanceof InterruptedIOException)) {
            return false;
        }
        return (((e10 instanceof SSLHandshakeException) && (e10.getCause() instanceof CertificateException)) || (e10 instanceof SSLPeerUnverifiedException) || !(e10 instanceof SSLException)) ? false : true;
    }
}
