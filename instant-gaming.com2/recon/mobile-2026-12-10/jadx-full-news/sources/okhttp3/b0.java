package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f16003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Proxy f16004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InetSocketAddress f16005c;

    public b0(a address, Proxy proxy, InetSocketAddress socketAddress) {
        kotlin.jvm.internal.k.f(address, "address");
        kotlin.jvm.internal.k.f(proxy, "proxy");
        kotlin.jvm.internal.k.f(socketAddress, "socketAddress");
        this.f16003a = address;
        this.f16004b = proxy;
        this.f16005c = socketAddress;
    }

    public final a a() {
        return this.f16003a;
    }

    public final Proxy b() {
        return this.f16004b;
    }

    public final boolean c() {
        return this.f16003a.k() != null && this.f16004b.type() == Proxy.Type.HTTP;
    }

    public final InetSocketAddress d() {
        return this.f16005c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return kotlin.jvm.internal.k.a(b0Var.f16003a, this.f16003a) && kotlin.jvm.internal.k.a(b0Var.f16004b, this.f16004b) && kotlin.jvm.internal.k.a(b0Var.f16005c, this.f16005c);
    }

    public int hashCode() {
        return ((((527 + this.f16003a.hashCode()) * 31) + this.f16004b.hashCode()) * 31) + this.f16005c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f16005c + '}';
    }
}
