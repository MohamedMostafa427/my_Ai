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
import kotlin.jvm.internal.k;
import okhttp3.b0;
import okhttp3.q;
import okhttp3.s;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f16186i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.a f16187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f16188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final okhttp3.e f16189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f16190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f16191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f16193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f16194h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a(InetSocketAddress inetSocketAddress) {
            k.f(inetSocketAddress, "<this>");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                k.e(hostName, "hostName");
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            k.e(hostAddress, "address.hostAddress");
            return hostAddress;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f16195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16196b;

        public b(List routes) {
            k.f(routes, "routes");
            this.f16195a = routes;
        }

        public final List a() {
            return this.f16195a;
        }

        public final boolean b() {
            return this.f16196b < this.f16195a.size();
        }

        public final b0 c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List list = this.f16195a;
            int i10 = this.f16196b;
            this.f16196b = i10 + 1;
            return (b0) list.get(i10);
        }
    }

    public h(okhttp3.a address, g routeDatabase, okhttp3.e call, q eventListener) {
        k.f(address, "address");
        k.f(routeDatabase, "routeDatabase");
        k.f(call, "call");
        k.f(eventListener, "eventListener");
        this.f16187a = address;
        this.f16188b = routeDatabase;
        this.f16189c = call;
        this.f16190d = eventListener;
        this.f16191e = kotlin.collections.k.l();
        this.f16193g = kotlin.collections.k.l();
        this.f16194h = new ArrayList();
        f(address.l(), address.g());
    }

    private final boolean b() {
        return this.f16192f < this.f16191e.size();
    }

    private final Proxy d() throws SocketException, UnknownHostException {
        if (b()) {
            List list = this.f16191e;
            int i10 = this.f16192f;
            this.f16192f = i10 + 1;
            Proxy proxy = (Proxy) list.get(i10);
            e(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f16187a.l().h() + "; exhausted proxy configurations: " + this.f16191e);
    }

    private final void e(Proxy proxy) throws SocketException, UnknownHostException {
        String strH;
        int iM;
        List listA;
        ArrayList arrayList = new ArrayList();
        this.f16193g = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strH = this.f16187a.l().h();
            iM = this.f16187a.l().m();
        } else {
            SocketAddress proxyAddress = proxy.address();
            if (!(proxyAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + proxyAddress.getClass()).toString());
            }
            a aVar = f16186i;
            k.e(proxyAddress, "proxyAddress");
            InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyAddress;
            strH = aVar.a(inetSocketAddress);
            iM = inetSocketAddress.getPort();
        }
        if (1 > iM || iM >= 65536) {
            throw new SocketException("No route to " + strH + ':' + iM + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strH, iM));
            return;
        }
        if (l9.d.i(strH)) {
            listA = kotlin.collections.k.e(InetAddress.getByName(strH));
        } else {
            this.f16190d.m(this.f16189c, strH);
            listA = this.f16187a.c().a(strH);
            if (listA.isEmpty()) {
                throw new UnknownHostException(this.f16187a.c() + " returned no addresses for " + strH);
            }
            this.f16190d.l(this.f16189c, strH, listA);
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress((InetAddress) it.next(), iM));
        }
    }

    private final void f(s sVar, Proxy proxy) {
        this.f16190d.o(this.f16189c, sVar);
        List listG = g(proxy, sVar, this);
        this.f16191e = listG;
        this.f16192f = 0;
        this.f16190d.n(this.f16189c, sVar, listG);
    }

    private static final List g(Proxy proxy, s sVar, h hVar) {
        if (proxy != null) {
            return kotlin.collections.k.e(proxy);
        }
        URI uriR = sVar.r();
        if (uriR.getHost() == null) {
            return l9.d.w(Proxy.NO_PROXY);
        }
        List<Proxy> proxiesOrNull = hVar.f16187a.i().select(uriR);
        if (proxiesOrNull == null || proxiesOrNull.isEmpty()) {
            return l9.d.w(Proxy.NO_PROXY);
        }
        k.e(proxiesOrNull, "proxiesOrNull");
        return l9.d.S(proxiesOrNull);
    }

    public final boolean a() {
        return b() || !this.f16194h.isEmpty();
    }

    public final b c() {
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (b()) {
            Proxy proxyD = d();
            Iterator it = this.f16193g.iterator();
            while (it.hasNext()) {
                b0 b0Var = new b0(this.f16187a, proxyD, (InetSocketAddress) it.next());
                if (this.f16188b.c(b0Var)) {
                    this.f16194h.add(b0Var);
                } else {
                    arrayList.add(b0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            kotlin.collections.k.z(arrayList, this.f16194h);
            this.f16194h.clear();
        }
        return new b(arrayList);
    }
}
