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
import kotlin.jvm.internal.j;
import okhttp3.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f16139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16142d;

    public b(List connectionSpecs) {
        j.f(connectionSpecs, "connectionSpecs");
        this.f16139a = connectionSpecs;
    }

    private final boolean c(SSLSocket sSLSocket) {
        int size = this.f16139a.size();
        for (int i10 = this.f16140b; i10 < size; i10++) {
            if (((k) this.f16139a.get(i10)).e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public final k a(SSLSocket sslSocket) throws UnknownServiceException {
        k kVar;
        j.f(sslSocket, "sslSocket");
        int i10 = this.f16140b;
        int size = this.f16139a.size();
        while (true) {
            if (i10 >= size) {
                kVar = null;
                break;
            }
            kVar = (k) this.f16139a.get(i10);
            if (kVar.e(sslSocket)) {
                this.f16140b = i10 + 1;
                break;
            }
            i10++;
        }
        if (kVar != null) {
            this.f16141c = c(sslSocket);
            kVar.c(sslSocket, this.f16142d);
            return kVar;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f16142d);
        sb.append(", modes=");
        sb.append(this.f16139a);
        sb.append(", supported protocols=");
        String[] enabledProtocols = sslSocket.getEnabledProtocols();
        j.c(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        j.e(string, "toString(this)");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    public final boolean b(IOException e10) {
        j.f(e10, "e");
        this.f16142d = true;
        if (!this.f16141c || (e10 instanceof ProtocolException) || (e10 instanceof InterruptedIOException)) {
            return false;
        }
        return (((e10 instanceof SSLHandshakeException) && (e10.getCause() instanceof CertificateException)) || (e10 instanceof SSLPeerUnverifiedException) || !(e10 instanceof SSLException)) ? false : true;
    }
}
