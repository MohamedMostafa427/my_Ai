package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f16348e = new b(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h[] f16349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final h[] f16350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f16351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f16352i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k f16353j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f16354k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f16356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f16357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f16358d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    static {
        h hVar = h.f16091o1;
        h hVar2 = h.f16094p1;
        h hVar3 = h.f16097q1;
        h hVar4 = h.f16049a1;
        h hVar5 = h.f16061e1;
        h hVar6 = h.f16052b1;
        h hVar7 = h.f16064f1;
        h hVar8 = h.f16082l1;
        h hVar9 = h.f16079k1;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9};
        f16349f = hVarArr;
        h[] hVarArr2 = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, h.L0, h.M0, h.f16075j0, h.f16078k0, h.H, h.L, h.f16080l};
        f16350g = hVarArr2;
        a aVarC = new a(true).c((h[]) Arrays.copyOf(hVarArr, hVarArr.length));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        f16351h = aVarC.f(tlsVersion, tlsVersion2).d(true).a();
        f16352i = new a(true).c((h[]) Arrays.copyOf(hVarArr2, hVarArr2.length)).f(tlsVersion, tlsVersion2).d(true).a();
        f16353j = new a(true).c((h[]) Arrays.copyOf(hVarArr2, hVarArr2.length)).f(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).d(true).a();
        f16354k = new a(false).a();
    }

    public k(boolean z10, boolean z11, String[] strArr, String[] strArr2) {
        this.f16355a = z10;
        this.f16356b = z11;
        this.f16357c = strArr;
        this.f16358d = strArr2;
    }

    private final k g(SSLSocket sSLSocket, boolean z10) {
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        if (this.f16357c != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            kotlin.jvm.internal.j.e(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = l9.d.E(enabledCipherSuites, this.f16357c, h.f16050b.c());
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f16358d != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            kotlin.jvm.internal.j.e(enabledProtocols, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = l9.d.E(enabledProtocols, this.f16358d, d8.a.d());
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        kotlin.jvm.internal.j.e(supportedCipherSuites, "supportedCipherSuites");
        int iX = l9.d.x(supportedCipherSuites, "TLS_FALLBACK_SCSV", h.f16050b.c());
        if (z10 && iX != -1) {
            kotlin.jvm.internal.j.e(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[iX];
            kotlin.jvm.internal.j.e(str, "supportedCipherSuites[indexOfFallbackScsv]");
            cipherSuitesIntersection = l9.d.o(cipherSuitesIntersection, str);
        }
        a aVar = new a(this);
        kotlin.jvm.internal.j.e(cipherSuitesIntersection, "cipherSuitesIntersection");
        a aVarB = aVar.b((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        kotlin.jvm.internal.j.e(tlsVersionsIntersection, "tlsVersionsIntersection");
        return aVarB.e((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length)).a();
    }

    public final void c(SSLSocket sslSocket, boolean z10) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        k kVarG = g(sslSocket, z10);
        if (kVarG.i() != null) {
            sslSocket.setEnabledProtocols(kVarG.f16358d);
        }
        if (kVarG.d() != null) {
            sslSocket.setEnabledCipherSuites(kVarG.f16357c);
        }
    }

    public final List d() {
        String[] strArr = this.f16357c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(h.f16050b.b(str));
        }
        return kotlin.collections.k.k0(arrayList);
    }

    public final boolean e(SSLSocket socket) {
        kotlin.jvm.internal.j.f(socket, "socket");
        if (!this.f16355a) {
            return false;
        }
        String[] strArr = this.f16358d;
        if (strArr != null && !l9.d.u(strArr, socket.getEnabledProtocols(), d8.a.d())) {
            return false;
        }
        String[] strArr2 = this.f16357c;
        return strArr2 == null || l9.d.u(strArr2, socket.getEnabledCipherSuites(), h.f16050b.c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z10 = this.f16355a;
        k kVar = (k) obj;
        if (z10 != kVar.f16355a) {
            return false;
        }
        return !z10 || (Arrays.equals(this.f16357c, kVar.f16357c) && Arrays.equals(this.f16358d, kVar.f16358d) && this.f16356b == kVar.f16356b);
    }

    public final boolean f() {
        return this.f16355a;
    }

    public final boolean h() {
        return this.f16356b;
    }

    public int hashCode() {
        if (!this.f16355a) {
            return 17;
        }
        String[] strArr = this.f16357c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f16358d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f16356b ? 1 : 0);
    }

    public final List i() {
        String[] strArr = this.f16358d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(TlsVersion.f15993a.a(str));
        }
        return kotlin.collections.k.k0(arrayList);
    }

    public String toString() {
        if (!this.f16355a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f16356b + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f16359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f16360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String[] f16361c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f16362d;

        public a(boolean z10) {
            this.f16359a = z10;
        }

        public final k a() {
            return new k(this.f16359a, this.f16362d, this.f16360b, this.f16361c);
        }

        public final a b(String... cipherSuites) {
            kotlin.jvm.internal.j.f(cipherSuites, "cipherSuites");
            if (!this.f16359a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f16360b = (String[]) cipherSuites.clone();
            return this;
        }

        public final a c(h... cipherSuites) {
            kotlin.jvm.internal.j.f(cipherSuites, "cipherSuites");
            if (!this.f16359a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (h hVar : cipherSuites) {
                arrayList.add(hVar.c());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return b((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public final a d(boolean z10) {
            if (!this.f16359a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            this.f16362d = z10;
            return this;
        }

        public final a e(String... tlsVersions) {
            kotlin.jvm.internal.j.f(tlsVersions, "tlsVersions");
            if (!this.f16359a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f16361c = (String[]) tlsVersions.clone();
            return this;
        }

        public final a f(TlsVersion... tlsVersions) {
            kotlin.jvm.internal.j.f(tlsVersions, "tlsVersions");
            if (!this.f16359a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(tlsVersions.length);
            for (TlsVersion tlsVersion : tlsVersions) {
                arrayList.add(tlsVersion.b());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return e((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public a(k connectionSpec) {
            kotlin.jvm.internal.j.f(connectionSpec, "connectionSpec");
            this.f16359a = connectionSpec.f();
            this.f16360b = connectionSpec.f16357c;
            this.f16361c = connectionSpec.f16358d;
            this.f16362d = connectionSpec.h();
        }
    }
}
