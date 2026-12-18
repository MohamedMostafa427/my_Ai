package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f15984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SocketFactory f15985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SSLSocketFactory f15986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HostnameVerifier f15987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CertificatePinner f15988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f15989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Proxy f15990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ProxySelector f15991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final s f15992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f15993j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f15994k;

    public a(String uriHost, int i10, p dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, CertificatePinner certificatePinner, b proxyAuthenticator, Proxy proxy, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        kotlin.jvm.internal.k.f(uriHost, "uriHost");
        kotlin.jvm.internal.k.f(dns, "dns");
        kotlin.jvm.internal.k.f(socketFactory, "socketFactory");
        kotlin.jvm.internal.k.f(proxyAuthenticator, "proxyAuthenticator");
        kotlin.jvm.internal.k.f(protocols, "protocols");
        kotlin.jvm.internal.k.f(connectionSpecs, "connectionSpecs");
        kotlin.jvm.internal.k.f(proxySelector, "proxySelector");
        this.f15984a = dns;
        this.f15985b = socketFactory;
        this.f15986c = sSLSocketFactory;
        this.f15987d = hostnameVerifier;
        this.f15988e = certificatePinner;
        this.f15989f = proxyAuthenticator;
        this.f15990g = proxy;
        this.f15991h = proxySelector;
        this.f15992i = new s.a().r(sSLSocketFactory != null ? "https" : "http").g(uriHost).m(i10).b();
        this.f15993j = l9.d.S(protocols);
        this.f15994k = l9.d.S(connectionSpecs);
    }

    public final CertificatePinner a() {
        return this.f15988e;
    }

    public final List b() {
        return this.f15994k;
    }

    public final p c() {
        return this.f15984a;
    }

    public final boolean d(a that) {
        kotlin.jvm.internal.k.f(that, "that");
        return kotlin.jvm.internal.k.a(this.f15984a, that.f15984a) && kotlin.jvm.internal.k.a(this.f15989f, that.f15989f) && kotlin.jvm.internal.k.a(this.f15993j, that.f15993j) && kotlin.jvm.internal.k.a(this.f15994k, that.f15994k) && kotlin.jvm.internal.k.a(this.f15991h, that.f15991h) && kotlin.jvm.internal.k.a(this.f15990g, that.f15990g) && kotlin.jvm.internal.k.a(this.f15986c, that.f15986c) && kotlin.jvm.internal.k.a(this.f15987d, that.f15987d) && kotlin.jvm.internal.k.a(this.f15988e, that.f15988e) && this.f15992i.m() == that.f15992i.m();
    }

    public final HostnameVerifier e() {
        return this.f15987d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.k.a(this.f15992i, aVar.f15992i) && d(aVar);
    }

    public final List f() {
        return this.f15993j;
    }

    public final Proxy g() {
        return this.f15990g;
    }

    public final b h() {
        return this.f15989f;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f15992i.hashCode()) * 31) + this.f15984a.hashCode()) * 31) + this.f15989f.hashCode()) * 31) + this.f15993j.hashCode()) * 31) + this.f15994k.hashCode()) * 31) + this.f15991h.hashCode()) * 31) + Objects.hashCode(this.f15990g)) * 31) + Objects.hashCode(this.f15986c)) * 31) + Objects.hashCode(this.f15987d)) * 31) + Objects.hashCode(this.f15988e);
    }

    public final ProxySelector i() {
        return this.f15991h;
    }

    public final SocketFactory j() {
        return this.f15985b;
    }

    public final SSLSocketFactory k() {
        return this.f15986c;
    }

    public final s l() {
        return this.f15992i;
    }

    public String toString() {
        StringBuilder sb;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f15992i.h());
        sb2.append(':');
        sb2.append(this.f15992i.m());
        sb2.append(", ");
        if (this.f15990g != null) {
            sb = new StringBuilder();
            sb.append("proxy=");
            obj = this.f15990g;
        } else {
            sb = new StringBuilder();
            sb.append("proxySelector=");
            obj = this.f15991h;
        }
        sb.append(obj);
        sb2.append(sb.toString());
        sb2.append('}');
        return sb2.toString();
    }
}
