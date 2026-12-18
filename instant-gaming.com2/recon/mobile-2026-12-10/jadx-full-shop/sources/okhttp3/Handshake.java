package okhttp3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class Handshake {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f15980e = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TlsVersion f15981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f15982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f15983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z7.f f15984d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final List b(Certificate[] certificateArr) {
            return certificateArr != null ? l9.d.w(Arrays.copyOf(certificateArr, certificateArr.length)) : kotlin.collections.k.l();
        }

        public final Handshake a(SSLSession sSLSession) throws IOException {
            final List listL;
            kotlin.jvm.internal.j.f(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            if (kotlin.jvm.internal.j.a(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : kotlin.jvm.internal.j.a(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            h hVarB = h.f16050b.b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if (kotlin.jvm.internal.j.a("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            TlsVersion tlsVersionA = TlsVersion.f15993a.a(protocol);
            try {
                listL = b(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listL = kotlin.collections.k.l();
            }
            return new Handshake(tlsVersionA, hVarB, b(sSLSession.getLocalCertificates()), new m8.a() { // from class: okhttp3.Handshake$Companion$handshake$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // m8.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final List invoke() {
                    return listL;
                }
            });
        }

        private Companion() {
        }
    }

    public Handshake(TlsVersion tlsVersion, h cipherSuite, List localCertificates, final m8.a peerCertificatesFn) {
        kotlin.jvm.internal.j.f(tlsVersion, "tlsVersion");
        kotlin.jvm.internal.j.f(cipherSuite, "cipherSuite");
        kotlin.jvm.internal.j.f(localCertificates, "localCertificates");
        kotlin.jvm.internal.j.f(peerCertificatesFn, "peerCertificatesFn");
        this.f15981a = tlsVersion;
        this.f15982b = cipherSuite;
        this.f15983c = localCertificates;
        this.f15984d = kotlin.a.b(new m8.a() { // from class: okhttp3.Handshake$peerCertificates$2
            {
                super(0);
            }

            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List invoke() {
                try {
                    return (List) peerCertificatesFn.invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return kotlin.collections.k.l();
                }
            }
        });
    }

    private final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        kotlin.jvm.internal.j.e(type, "type");
        return type;
    }

    public final h a() {
        return this.f15982b;
    }

    public final List c() {
        return this.f15983c;
    }

    public final List d() {
        return (List) this.f15984d.getValue();
    }

    public final TlsVersion e() {
        return this.f15981a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Handshake)) {
            return false;
        }
        Handshake handshake = (Handshake) obj;
        return handshake.f15981a == this.f15981a && kotlin.jvm.internal.j.a(handshake.f15982b, this.f15982b) && kotlin.jvm.internal.j.a(handshake.d(), d()) && kotlin.jvm.internal.j.a(handshake.f15983c, this.f15983c);
    }

    public int hashCode() {
        return ((((((527 + this.f15981a.hashCode()) * 31) + this.f15982b.hashCode()) * 31) + d().hashCode()) * 31) + this.f15983c.hashCode();
    }

    public String toString() {
        List listD = d();
        ArrayList arrayList = new ArrayList(kotlin.collections.k.w(listD, 10));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(b((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{tlsVersion=");
        sb.append(this.f15981a);
        sb.append(" cipherSuite=");
        sb.append(this.f15982b);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List list = this.f15983c;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.k.w(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(b((Certificate) it2.next()));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
