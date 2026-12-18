package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f16332e = new b(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h[] f16333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final h[] f16334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f16335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f16336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k f16337j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f16338k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f16340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f16341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f16342d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    static {
        h hVar = h.f16075o1;
        h hVar2 = h.f16078p1;
        h hVar3 = h.f16081q1;
        h hVar4 = h.f16033a1;
        h hVar5 = h.f16045e1;
        h hVar6 = h.f16036b1;
        h hVar7 = h.f16048f1;
        h hVar8 = h.f16066l1;
        h hVar9 = h.f16063k1;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9};
        f16333f = hVarArr;
        h[] hVarArr2 = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, h.L0, h.M0, h.f16059j0, h.f16062k0, h.H, h.L, h.f16064l};
        f16334g = hVarArr2;
        a aVarC = new a(true).c((h[]) Arrays.copyOf(hVarArr, hVarArr.length));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        f16335h = aVarC.f(tlsVersion, tlsVersion2).d(true).a();
        f16336i = new a(true).c((h[]) Arrays.copyOf(hVarArr2, hVarArr2.length)).f(tlsVersion, tlsVersion2).d(true).a();
        f16337j = new a(true).c((h[]) Arrays.copyOf(hVarArr2, hVarArr2.length)).f(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).d(true).a();
        f16338k = new a(false).a();
    }

    public k(boolean z10, boolean z11, String[] strArr, String[] strArr2) {
        this.f16339a = z10;
        this.f16340b = z11;
        this.f16341c = strArr;
        this.f16342d = strArr2;
    }

    private final k g(SSLSocket sSLSocket, boolean z10) {
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        if (this.f16341c != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            kotlin.jvm.internal.k.e(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = l9.d.E(enabledCipherSuites, this.f16341c, h.f16034b.c());
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f16342d != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            kotlin.jvm.internal.k.e(enabledProtocols, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = l9.d.E(enabledProtocols, this.f16342d, d8.a.d());
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        kotlin.jvm.internal.k.e(supportedCipherSuites, "supportedCipherSuites");
        int iX = l9.d.x(supportedCipherSuites, "TLS_FALLBACK_SCSV", h.f16034b.c());
        if (z10 && iX != -1) {
            kotlin.jvm.internal.k.e(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[iX];
            kotlin.jvm.internal.k.e(str, "supportedCipherSuites[indexOfFallbackScsv]");
            cipherSuitesIntersection = l9.d.o(cipherSuitesIntersection, str);
        }
        a aVar = new a(this);
        kotlin.jvm.internal.k.e(cipherSuitesIntersection, "cipherSuitesIntersection");
        a aVarB = aVar.b((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        kotlin.jvm.internal.k.e(tlsVersionsIntersection, "tlsVersionsIntersection");
        return aVarB.e((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length)).a();
    }

    public final void c(SSLSocket sslSocket, boolean z10) {
        kotlin.jvm.internal.k.f(sslSocket, "sslSocket");
        k kVarG = g(sslSocket, z10);
        if (kVarG.i() != null) {
            sslSocket.setEnabledProtocols(kVarG.f16342d);
        }
        if (kVarG.d() != null) {
            sslSocket.setEnabledCipherSuites(kVarG.f16341c);
        }
    }

    public final List d() {
        String[] strArr = this.f16341c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(h.f16034b.b(str));
        }
        return kotlin.collections.k.k0(arrayList);
    }

    public final boolean e(SSLSocket socket) {
        kotlin.jvm.internal.k.f(socket, "socket");
        if (!this.f16339a) {
            return false;
        }
        String[] strArr = this.f16342d;
        if (strArr != null && !l9.d.u(strArr, socket.getEnabledProtocols(), d8.a.d())) {
            return false;
        }
        String[] strArr2 = this.f16341c;
        return strArr2 == null || l9.d.u(strArr2, socket.getEnabledCipherSuites(), h.f16034b.c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z10 = this.f16339a;
        k kVar = (k) obj;
        if (z10 != kVar.f16339a) {
            return false;
        }
        return !z10 || (Arrays.equals(this.f16341c, kVar.f16341c) && Arrays.equals(this.f16342d, kVar.f16342d) && this.f16340b == kVar.f16340b);
    }

    public final boolean f() {
        return this.f16339a;
    }

    public final boolean h() {
        return this.f16340b;
    }

    public int hashCode() {
        if (!this.f16339a) {
            return 17;
        }
        String[] strArr = this.f16341c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f16342d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f16340b ? 1 : 0);
    }

    public final List i() {
        String[] strArr = this.f16342d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(TlsVersion.f15977a.a(str));
        }
        return kotlin.collections.k.k0(arrayList);
    }

    public String toString() {
        if (!this.f16339a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f16340b + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f16343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f16344b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String[] f16345c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f16346d;

        public a(boolean z10) {
            this.f16343a = z10;
        }

        public final k a() {
            return new k(this.f16343a, this.f16346d, this.f16344b, this.f16345c);
        }

        public final a b(String... cipherSuites) {
            kotlin.jvm.internal.k.f(cipherSuites, "cipherSuites");
            if (!this.f16343a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f16344b = (String[]) cipherSuites.clone();
            return this;
        }

        public final a c(h... cipherSuites) {
            kotlin.jvm.internal.k.f(cipherSuites, "cipherSuites");
            if (!this.f16343a) {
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
            if (!this.f16343a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            this.f16346d = z10;
            return this;
        }

        public final a e(String... tlsVersions) {
            kotlin.jvm.internal.k.f(tlsVersions, "tlsVersions");
            if (!this.f16343a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f16345c = (String[]) tlsVersions.clone();
            return this;
        }

        public final a f(TlsVersion... tlsVersions) {
            kotlin.jvm.internal.k.f(tlsVersions, "tlsVersions");
            if (!this.f16343a) {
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
            kotlin.jvm.internal.k.f(connectionSpec, "connectionSpec");
            this.f16343a = connectionSpec.f();
            this.f16344b = connectionSpec.f16341c;
            this.f16345c = connectionSpec.f16342d;
            this.f16346d = connectionSpec.h();
        }
    }
}
