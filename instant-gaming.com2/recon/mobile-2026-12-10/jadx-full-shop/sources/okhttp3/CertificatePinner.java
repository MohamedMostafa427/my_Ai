package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class CertificatePinner {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f15975c = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CertificatePinner f15976d = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f15977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v9.c f15978b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f15979a = new ArrayList();

        /* JADX WARN: Multi-variable type inference failed */
        public final CertificatePinner a() {
            return new CertificatePinner(kotlin.collections.k.o0(this.f15979a), null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a(Certificate certificate) {
            kotlin.jvm.internal.j.f(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
            }
            return "sha256/" + b((X509Certificate) certificate).a();
        }

        public final ByteString b(X509Certificate x509Certificate) {
            kotlin.jvm.internal.j.f(x509Certificate, "<this>");
            ByteString.a aVar = ByteString.f16535e;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            kotlin.jvm.internal.j.e(encoded, "publicKey.encoded");
            return ByteString.a.e(aVar, encoded, 0, 0, 3, null).s();
        }

        private b() {
        }
    }

    public CertificatePinner(Set pins, v9.c cVar) {
        kotlin.jvm.internal.j.f(pins, "pins");
        this.f15977a = pins;
        this.f15978b = cVar;
    }

    public final void a(final String hostname, final List peerCertificates) {
        kotlin.jvm.internal.j.f(hostname, "hostname");
        kotlin.jvm.internal.j.f(peerCertificates, "peerCertificates");
        b(hostname, new m8.a() { // from class: okhttp3.CertificatePinner$check$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List invoke() {
                List<Certificate> listA;
                v9.c cVarD = this.this$0.d();
                if (cVarD == null || (listA = cVarD.a(peerCertificates, hostname)) == null) {
                    listA = peerCertificates;
                }
                ArrayList arrayList = new ArrayList(kotlin.collections.k.w(listA, 10));
                for (Certificate certificate : listA) {
                    kotlin.jvm.internal.j.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            }
        });
    }

    public final void b(String hostname, m8.a cleanedPeerCertificatesFn) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.j.f(hostname, "hostname");
        kotlin.jvm.internal.j.f(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        List listC = c(hostname);
        if (listC.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) cleanedPeerCertificatesFn.invoke();
        for (X509Certificate x509Certificate : list) {
            Iterator it = listC.iterator();
            if (it.hasNext()) {
                android.support.v4.media.a.a(it.next());
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(f15975c.a(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(hostname);
        sb.append(":");
        Iterator it2 = listC.iterator();
        while (it2.hasNext()) {
            android.support.v4.media.a.a(it2.next());
            sb.append("\n    ");
            sb.append((Object) null);
        }
        String string = sb.toString();
        kotlin.jvm.internal.j.e(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public final List c(String hostname) {
        kotlin.jvm.internal.j.f(hostname, "hostname");
        Set set = this.f15977a;
        List listL = kotlin.collections.k.l();
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            return listL;
        }
        android.support.v4.media.a.a(it.next());
        throw null;
    }

    public final v9.c d() {
        return this.f15978b;
    }

    public final CertificatePinner e(v9.c certificateChainCleaner) {
        kotlin.jvm.internal.j.f(certificateChainCleaner, "certificateChainCleaner");
        return kotlin.jvm.internal.j.a(this.f15978b, certificateChainCleaner) ? this : new CertificatePinner(this.f15977a, certificateChainCleaner);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CertificatePinner)) {
            return false;
        }
        CertificatePinner certificatePinner = (CertificatePinner) obj;
        return kotlin.jvm.internal.j.a(certificatePinner.f15977a, this.f15977a) && kotlin.jvm.internal.j.a(certificatePinner.f15978b, this.f15978b);
    }

    public int hashCode() {
        int iHashCode = (1517 + this.f15977a.hashCode()) * 41;
        v9.c cVar = this.f15978b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public /* synthetic */ CertificatePinner(Set set, v9.c cVar, int i10, kotlin.jvm.internal.f fVar) {
        this(set, (i10 & 2) != 0 ? null : cVar);
    }
}
