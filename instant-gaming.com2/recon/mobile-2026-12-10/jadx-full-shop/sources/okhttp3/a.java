package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f16000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SocketFactory f16001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SSLSocketFactory f16002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HostnameVerifier f16003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CertificatePinner f16004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f16005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Proxy f16006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ProxySelector f16007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final s f16008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f16009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f16010k;

    public a(String uriHost, int i10, p dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, CertificatePinner certificatePinner, b proxyAuthenticator, Proxy proxy, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        kotlin.jvm.internal.j.f(uriHost, "uriHost");
        kotlin.jvm.internal.j.f(dns, "dns");
        kotlin.jvm.internal.j.f(socketFactory, "socketFactory");
        kotlin.jvm.internal.j.f(proxyAuthenticator, "proxyAuthenticator");
        kotlin.jvm.internal.j.f(protocols, "protocols");
        kotlin.jvm.internal.j.f(connectionSpecs, "connectionSpecs");
        kotlin.jvm.internal.j.f(proxySelector, "proxySelector");
        this.f16000a = dns;
        this.f16001b = socketFactory;
        this.f16002c = sSLSocketFactory;
        this.f16003d = hostnameVerifier;
        this.f16004e = certificatePinner;
        this.f16005f = proxyAuthenticator;
        this.f16006g = proxy;
        this.f16007h = proxySelector;
        this.f16008i = new s.a().s(sSLSocketFactory != null ? "https" : "http").h(uriHost).n(i10).c();
        this.f16009j = l9.d.S(protocols);
        this.f16010k = l9.d.S(connectionSpecs);
    }

    public final CertificatePinner a() {
        return this.f16004e;
    }

    public final List b() {
        return this.f16010k;
    }

    public final p c() {
        return this.f16000a;
    }

    public final boolean d(a that) {
        kotlin.jvm.internal.j.f(that, "that");
        return kotlin.jvm.internal.j.a(this.f16000a, that.f16000a) && kotlin.jvm.internal.j.a(this.f16005f, that.f16005f) && kotlin.jvm.internal.j.a(this.f16009j, that.f16009j) && kotlin.jvm.internal.j.a(this.f16010k, that.f16010k) && kotlin.jvm.internal.j.a(this.f16007h, that.f16007h) && kotlin.jvm.internal.j.a(this.f16006g, that.f16006g) && kotlin.jvm.internal.j.a(this.f16002c, that.f16002c) && kotlin.jvm.internal.j.a(this.f16003d, that.f16003d) && kotlin.jvm.internal.j.a(this.f16004e, that.f16004e) && this.f16008i.n() == that.f16008i.n();
    }

    public final HostnameVerifier e() {
        return this.f16003d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.j.a(this.f16008i, aVar.f16008i) && d(aVar);
    }

    public final List f() {
        return this.f16009j;
    }

    public final Proxy g() {
        return this.f16006g;
    }

    public final b h() {
        return this.f16005f;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f16008i.hashCode()) * 31) + this.f16000a.hashCode()) * 31) + this.f16005f.hashCode()) * 31) + this.f16009j.hashCode()) * 31) + this.f16010k.hashCode()) * 31) + this.f16007h.hashCode()) * 31) + Objects.hashCode(this.f16006g)) * 31) + Objects.hashCode(this.f16002c)) * 31) + Objects.hashCode(this.f16003d)) * 31) + Objects.hashCode(this.f16004e);
    }

    public final ProxySelector i() {
        return this.f16007h;
    }

    public final SocketFactory j() {
        return this.f16001b;
    }

    public final SSLSocketFactory k() {
        return this.f16002c;
    }

    public final s l() {
        return this.f16008i;
    }

    public String toString() {
        StringBuilder sb;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f16008i.h());
        sb2.append(':');
        sb2.append(this.f16008i.n());
        sb2.append(", ");
        if (this.f16006g != null) {
            sb = new StringBuilder();
            sb.append("proxy=");
            obj = this.f16006g;
        } else {
            sb = new StringBuilder();
            sb.append("proxySelector=");
            obj = this.f16007h;
        }
        sb.append(obj);
        sb2.append(sb.toString());
        sb2.append('}');
        return sb2.toString();
    }
}
