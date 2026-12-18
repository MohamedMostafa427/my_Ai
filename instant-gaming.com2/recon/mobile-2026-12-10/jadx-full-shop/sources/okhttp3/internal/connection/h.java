package okhttp3.internal.connection;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import okhttp3.b0;
import okhttp3.q;
import okhttp3.s;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f16202i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.a f16203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f16204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final okhttp3.e f16205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f16206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f16207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f16209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f16210h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a(InetSocketAddress inetSocketAddress) {
            j.f(inetSocketAddress, "<this>");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                j.e(hostName, "hostName");
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            j.e(hostAddress, "address.hostAddress");
            return hostAddress;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f16211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16212b;

        public b(List routes) {
            j.f(routes, "routes");
            this.f16211a = routes;
        }

        public final List a() {
            return this.f16211a;
        }

        public final boolean b() {
            return this.f16212b < this.f16211a.size();
        }

        public final b0 c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List list = this.f16211a;
            int i10 = this.f16212b;
            this.f16212b = i10 + 1;
            return (b0) list.get(i10);
        }
    }

    public h(okhttp3.a address, g routeDatabase, okhttp3.e call, q eventListener) {
        j.f(address, "address");
        j.f(routeDatabase, "routeDatabase");
        j.f(call, "call");
        j.f(eventListener, "eventListener");
        this.f16203a = address;
        this.f16204b = routeDatabase;
        this.f16205c = call;
        this.f16206d = eventListener;
        this.f16207e = k.l();
        this.f16209g = k.l();
        this.f16210h = new ArrayList();
        f(address.l(), address.g());
    }

    private final boolean b() {
        return this.f16208f < this.f16207e.size();
    }

    private final Proxy d() throws SocketException, UnknownHostException {
        if (b()) {
            List list = this.f16207e;
            int i10 = this.f16208f;
            this.f16208f = i10 + 1;
            Proxy proxy = (Proxy) list.get(i10);
            e(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f16203a.l().h() + "; exhausted proxy configurations: " + this.f16207e);
    }

    private final void e(Proxy proxy) throws SocketException, UnknownHostException {
        String strH;
        int iN;
        List listA;
        ArrayList arrayList = new ArrayList();
        this.f16209g = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strH = this.f16203a.l().h();
            iN = this.f16203a.l().n();
        } else {
            SocketAddress proxyAddress = proxy.address();
            if (!(proxyAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + proxyAddress.getClass()).toString());
            }
            a aVar = f16202i;
            j.e(proxyAddress, "proxyAddress");
            InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyAddress;
            strH = aVar.a(inetSocketAddress);
            iN = inetSocketAddress.getPort();
        }
        if (1 > iN || iN >= 65536) {
            throw new SocketException("No route to " + strH + ':' + iN + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strH, iN));
            return;
        }
        if (l9.d.i(strH)) {
            listA = k.e(InetAddress.getByName(strH));
        } else {
            this.f16206d.m(this.f16205c, strH);
            listA = this.f16203a.c().a(strH);
            if (listA.isEmpty()) {
                throw new UnknownHostException(this.f16203a.c() + " returned no addresses for " + strH);
            }
            this.f16206d.l(this.f16205c, strH, listA);
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress((InetAddress) it.next(), iN));
        }
    }

    private final void f(s sVar, Proxy proxy) {
        this.f16206d.o(this.f16205c, sVar);
        List listG = g(proxy, sVar, this);
        this.f16207e = listG;
        this.f16208f = 0;
        this.f16206d.n(this.f16205c, sVar, listG);
    }

    private static final List g(Proxy proxy, s sVar, h hVar) {
        if (proxy != null) {
            return k.e(proxy);
        }
        URI uriS = sVar.s();
        if (uriS.getHost() == null) {
            return l9.d.w(Proxy.NO_PROXY);
        }
        List<Proxy> proxiesOrNull = hVar.f16203a.i().select(uriS);
        if (proxiesOrNull == null || proxiesOrNull.isEmpty()) {
            return l9.d.w(Proxy.NO_PROXY);
        }
        j.e(proxiesOrNull, "proxiesOrNull");
        return l9.d.S(proxiesOrNull);
    }

    public final boolean a() {
        return b() || !this.f16210h.isEmpty();
    }

    public final b c() {
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (b()) {
            Proxy proxyD = d();
            Iterator it = this.f16209g.iterator();
            while (it.hasNext()) {
                b0 b0Var = new b0(this.f16203a, proxyD, (InetSocketAddress) it.next());
                if (this.f16204b.c(b0Var)) {
                    this.f16210h.add(b0Var);
                } else {
                    arrayList.add(b0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            k.z(arrayList, this.f16210h);
            this.f16210h.clear();
        }
        return new b(arrayList);
    }
}
