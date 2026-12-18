package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f16019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Proxy f16020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InetSocketAddress f16021c;

    public b0(a address, Proxy proxy, InetSocketAddress socketAddress) {
        kotlin.jvm.internal.j.f(address, "address");
        kotlin.jvm.internal.j.f(proxy, "proxy");
        kotlin.jvm.internal.j.f(socketAddress, "socketAddress");
        this.f16019a = address;
        this.f16020b = proxy;
        this.f16021c = socketAddress;
    }

    public final a a() {
        return this.f16019a;
    }

    public final Proxy b() {
        return this.f16020b;
    }

    public final boolean c() {
        return this.f16019a.k() != null && this.f16020b.type() == Proxy.Type.HTTP;
    }

    public final InetSocketAddress d() {
        return this.f16021c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return kotlin.jvm.internal.j.a(b0Var.f16019a, this.f16019a) && kotlin.jvm.internal.j.a(b0Var.f16020b, this.f16020b) && kotlin.jvm.internal.j.a(b0Var.f16021c, this.f16021c);
    }

    public int hashCode() {
        return ((((527 + this.f16019a.hashCode()) * 31) + this.f16020b.hashCode()) * 31) + this.f16021c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f16021c + '}';
    }
}
