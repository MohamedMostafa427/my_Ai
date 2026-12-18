package okhttp3.internal.connection;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.firebase.perf.FirebasePerformance;
import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.k;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.i;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.q;
import okhttp3.s;
import okhttp3.w;
import okhttp3.x;
import okhttp3.z;
import s9.j;
import w9.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class RealConnection extends okhttp3.internal.http2.b.c implements i {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f16103t = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f16104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b0 f16105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Socket f16106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Socket f16107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handshake f16108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Protocol f16109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private okhttp3.internal.http2.b f16110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private w9.e f16111j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private w9.d f16112k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16113l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16114m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f16115n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f16116o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f16117p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f16118q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f16119r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f16120s;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16121a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16121a = iArr;
        }
    }

    public RealConnection(f connectionPool, b0 route) {
        k.f(connectionPool, "connectionPool");
        k.f(route, "route");
        this.f16104c = connectionPool;
        this.f16105d = route;
        this.f16118q = 1;
        this.f16119r = new ArrayList();
        this.f16120s = Long.MAX_VALUE;
    }

    private final boolean A(List list) {
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) it.next();
            Proxy.Type type = b0Var.b().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.f16105d.b().type() == type2 && k.a(this.f16105d.d(), b0Var.d())) {
                return true;
            }
        }
        return false;
    }

    private final void E(int i10) throws SocketException {
        Socket socket = this.f16107f;
        k.c(socket);
        w9.e eVar = this.f16111j;
        k.c(eVar);
        w9.d dVar = this.f16112k;
        k.c(dVar);
        socket.setSoTimeout(0);
        okhttp3.internal.http2.b bVarA = new okhttp3.internal.http2.b.a(true, o9.e.f15948i).q(socket, this.f16105d.a().l().h(), eVar, dVar).k(this).l(i10).a();
        this.f16110i = bVarA;
        this.f16118q = okhttp3.internal.http2.b.G.a().d();
        okhttp3.internal.http2.b.W0(bVarA, false, null, 3, null);
    }

    private final boolean F(s sVar) {
        Handshake handshake;
        if (l9.d.f15530h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        s sVarL = this.f16105d.a().l();
        if (sVar.m() != sVarL.m()) {
            return false;
        }
        if (k.a(sVar.h(), sVarL.h())) {
            return true;
        }
        if (!this.f16114m && (handshake = this.f16108g) != null) {
            k.c(handshake);
            if (e(sVar, handshake)) {
                return true;
            }
        }
        return false;
    }

    private final boolean e(s sVar, Handshake handshake) {
        List listD = handshake.d();
        if (!listD.isEmpty()) {
            v9.d dVar = v9.d.f17761a;
            String strH = sVar.h();
            Object obj = listD.get(0);
            k.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (dVar.e(strH, (X509Certificate) obj)) {
                return true;
            }
        }
        return false;
    }

    private final void h(int i10, int i11, okhttp3.e eVar, q qVar) throws IOException {
        Socket socketCreateSocket;
        Proxy proxyB = this.f16105d.b();
        okhttp3.a aVarA = this.f16105d.a();
        Proxy.Type type = proxyB.type();
        int i12 = type == null ? -1 : b.f16121a[type.ordinal()];
        if (i12 == 1 || i12 == 2) {
            socketCreateSocket = aVarA.j().createSocket();
            k.c(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxyB);
        }
        this.f16106e = socketCreateSocket;
        qVar.i(eVar, this.f16105d.d(), proxyB);
        socketCreateSocket.setSoTimeout(i11);
        try {
            j.f17352a.g().f(socketCreateSocket, this.f16105d.d(), i10);
            try {
                this.f16111j = l.b(l.f(socketCreateSocket));
                this.f16112k = l.a(l.d(socketCreateSocket));
            } catch (NullPointerException e10) {
                if (k.a(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f16105d.d());
            connectException.initCause(e11);
            throw connectException;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void i(okhttp3.internal.connection.b bVar) throws Throwable {
        final okhttp3.a aVarA = this.f16105d.a();
        SSLSocketFactory sSLSocketFactoryK = aVarA.k();
        SSLSocket sSLSocket = null;
        try {
            k.c(sSLSocketFactoryK);
            Socket socketCreateSocket = sSLSocketFactoryK.createSocket(this.f16106e, aVarA.l().h(), aVarA.l().m(), true);
            k.d(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                okhttp3.k kVarA = bVar.a(sSLSocket2);
                if (kVarA.h()) {
                    j.f17352a.g().e(sSLSocket2, aVarA.l().h(), aVarA.f());
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                Handshake.Companion companion = Handshake.f15964e;
                k.e(sslSocketSession, "sslSocketSession");
                final Handshake handshakeA = companion.a(sslSocketSession);
                HostnameVerifier hostnameVerifierE = aVarA.e();
                k.c(hostnameVerifierE);
                if (hostnameVerifierE.verify(aVarA.l().h(), sslSocketSession)) {
                    final CertificatePinner certificatePinnerA = aVarA.a();
                    k.c(certificatePinnerA);
                    this.f16108g = new Handshake(handshakeA.e(), handshakeA.a(), handshakeA.c(), new m8.a() { // from class: okhttp3.internal.connection.RealConnection$connectTls$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // m8.a
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final List invoke() {
                            v9.c cVarD = certificatePinnerA.d();
                            k.c(cVarD);
                            return cVarD.a(handshakeA.d(), aVarA.l().h());
                        }
                    });
                    certificatePinnerA.b(aVarA.l().h(), new m8.a() { // from class: okhttp3.internal.connection.RealConnection$connectTls$2
                        {
                            super(0);
                        }

                        @Override // m8.a
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final List invoke() {
                            Handshake handshake = this.this$0.f16108g;
                            k.c(handshake);
                            List<Certificate> listD = handshake.d();
                            ArrayList arrayList = new ArrayList(kotlin.collections.k.w(listD, 10));
                            for (Certificate certificate : listD) {
                                k.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                arrayList.add((X509Certificate) certificate);
                            }
                            return arrayList;
                        }
                    });
                    String strG = kVarA.h() ? j.f17352a.g().g(sSLSocket2) : null;
                    this.f16107f = sSLSocket2;
                    this.f16111j = l.b(l.f(sSLSocket2));
                    this.f16112k = l.a(l.d(sSLSocket2));
                    this.f16109h = strG != null ? Protocol.f15969a.a(strG) : Protocol.HTTP_1_1;
                    j.f17352a.g().b(sSLSocket2);
                    return;
                }
                List listD = handshakeA.d();
                if (listD.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + aVarA.l().h() + " not verified (no certificates)");
                }
                Object obj = listD.get(0);
                k.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                throw new SSLPeerUnverifiedException(kotlin.text.f.p("\n              |Hostname " + aVarA.l().h() + " not verified:\n              |    certificate: " + CertificatePinner.f15959c.a(x509Certificate) + "\n              |    DN: " + x509Certificate.getSubjectDN().getName() + "\n              |    subjectAltNames: " + v9.d.f17761a.a(x509Certificate) + "\n              ", null, 1, null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    j.f17352a.g().b(sSLSocket);
                }
                if (sSLSocket != null) {
                    l9.d.n(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void j(int i10, int i11, int i12, okhttp3.e eVar, q qVar) throws IOException {
        x xVarL = l();
        s sVarI = xVarL.i();
        for (int i13 = 0; i13 < 21; i13++) {
            h(i10, i11, eVar, qVar);
            xVarL = k(i11, i12, xVarL, sVarI);
            if (xVarL == null) {
                return;
            }
            Socket socket = this.f16106e;
            if (socket != null) {
                l9.d.n(socket);
            }
            this.f16106e = null;
            this.f16112k = null;
            this.f16111j = null;
            qVar.g(eVar, this.f16105d.d(), this.f16105d.b(), null);
        }
    }

    private final x k(int i10, int i11, x xVar, s sVar) throws IOException {
        String str = "CONNECT " + l9.d.Q(sVar, true) + " HTTP/1.1";
        while (true) {
            w9.e eVar = this.f16111j;
            k.c(eVar);
            w9.d dVar = this.f16112k;
            k.c(dVar);
            q9.b bVar = new q9.b(null, this, eVar, dVar);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            eVar.i().g(i10, timeUnit);
            dVar.i().g(i11, timeUnit);
            bVar.A(xVar.e(), str);
            bVar.a();
            z.a aVarD = bVar.d(false);
            k.c(aVarD);
            z zVarC = aVarD.r(xVar).c();
            bVar.z(zVarC);
            int iF = zVarC.f();
            if (iF == 200) {
                if (eVar.h().H() && dVar.h().H()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iF != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + zVarC.f());
            }
            x xVarA = this.f16105d.a().h().a(this.f16105d, zVarC);
            if (xVarA == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (kotlin.text.f.A("close", z.p(zVarC, "Connection", null, 2, null), true)) {
                return xVarA;
            }
            xVar = xVarA;
        }
    }

    private final x l() {
        x xVarB = new x.a().i(this.f16105d.a().l()).e(FirebasePerformance.HttpMethod.CONNECT, null).c("Host", l9.d.Q(this.f16105d.a().l(), true)).c("Proxy-Connection", "Keep-Alive").c("User-Agent", "okhttp/4.12.0").b();
        x xVarA = this.f16105d.a().h().a(this.f16105d, new z.a().r(xVarB).p(Protocol.HTTP_1_1).g(407).m("Preemptive Authenticate").b(l9.d.f15525c).s(-1L).q(-1L).j("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return xVarA == null ? xVarB : xVarA;
    }

    private final void m(okhttp3.internal.connection.b bVar, int i10, okhttp3.e eVar, q qVar) throws Throwable {
        if (this.f16105d.a().k() != null) {
            qVar.B(eVar);
            i(bVar);
            qVar.A(eVar, this.f16108g);
            if (this.f16109h == Protocol.HTTP_2) {
                E(i10);
                return;
            }
            return;
        }
        List listF = this.f16105d.a().f();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        if (!listF.contains(protocol)) {
            this.f16107f = this.f16106e;
            this.f16109h = Protocol.HTTP_1_1;
        } else {
            this.f16107f = this.f16106e;
            this.f16109h = protocol;
            E(i10);
        }
    }

    public final void B(long j10) {
        this.f16120s = j10;
    }

    public final void C(boolean z10) {
        this.f16113l = z10;
    }

    public Socket D() {
        Socket socket = this.f16107f;
        k.c(socket);
        return socket;
    }

    public final synchronized void G(e call, IOException iOException) {
        try {
            k.f(call, "call");
            if (iOException instanceof StreamResetException) {
                if (((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
                    int i10 = this.f16117p + 1;
                    this.f16117p = i10;
                    if (i10 > 1) {
                        this.f16113l = true;
                        this.f16115n++;
                    }
                } else if (((StreamResetException) iOException).errorCode != ErrorCode.CANCEL || !call.u()) {
                    this.f16113l = true;
                    this.f16115n++;
                }
            } else if (!v() || (iOException instanceof ConnectionShutdownException)) {
                this.f16113l = true;
                if (this.f16116o == 0) {
                    if (iOException != null) {
                        g(call.m(), this.f16105d, iOException);
                    }
                    this.f16115n++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // okhttp3.internal.http2.b.c
    public synchronized void a(okhttp3.internal.http2.b connection, r9.g settings) {
        k.f(connection, "connection");
        k.f(settings, "settings");
        this.f16118q = settings.d();
    }

    @Override // okhttp3.internal.http2.b.c
    public void b(r9.d stream) {
        k.f(stream, "stream");
        stream.d(ErrorCode.REFUSED_STREAM, null);
    }

    public final void d() {
        Socket socket = this.f16106e;
        if (socket != null) {
            l9.d.n(socket);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:57:0x012e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0133  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139 A[LOOP:0: B:69:0x0092->B:61:0x0139, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x013f A[SYNTHETIC] */
    public final void f(int i10, int i11, int i12, int i13, boolean z10, okhttp3.e eVar, q qVar) throws Throwable {
        IOException iOException;
        Socket socket;
        Socket socket2;
        okhttp3.e call = eVar;
        q eventListener = qVar;
        k.f(call, "call");
        k.f(eventListener, "eventListener");
        if (this.f16109h != null) {
            throw new IllegalStateException("already connected");
        }
        List listB = this.f16105d.a().b();
        okhttp3.internal.connection.b bVar = new okhttp3.internal.connection.b(listB);
        if (this.f16105d.a().k() == null) {
            if (!listB.contains(okhttp3.k.f16338k)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strH = this.f16105d.a().l().h();
            if (!j.f17352a.g().i(strH)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + strH + " not permitted by network security policy"));
            }
        } else if (this.f16105d.a().f().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                if (this.f16105d.c()) {
                    q qVar2 = eventListener;
                    okhttp3.e eVar2 = call;
                    try {
                        j(i10, i11, i12, eVar2, qVar2);
                        call = eVar2;
                        eventListener = qVar2;
                        try {
                            if (this.f16106e != null) {
                                break;
                            } else {
                                break;
                            }
                        } catch (IOException e10) {
                            e = e10;
                            iOException = e;
                            socket = this.f16107f;
                            if (socket != null) {
                                l9.d.n(socket);
                            }
                            socket2 = this.f16106e;
                            if (socket2 != null) {
                                l9.d.n(socket2);
                            }
                            this.f16107f = null;
                            this.f16106e = null;
                            this.f16111j = null;
                            this.f16112k = null;
                            this.f16108g = null;
                            this.f16109h = null;
                            this.f16110i = null;
                            this.f16118q = 1;
                            eventListener.h(call, this.f16105d.d(), this.f16105d.b(), null, iOException);
                            if (routeException == null) {
                                routeException = new RouteException(iOException);
                            } else {
                                routeException.a(iOException);
                            }
                            if (z10) {
                                throw routeException;
                            }
                            if (bVar.b(iOException)) {
                                throw routeException;
                            }
                            call = eVar;
                            eventListener = qVar;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        call = eVar2;
                        eventListener = qVar2;
                    }
                } else {
                    h(i10, i11, call, eventListener);
                }
                try {
                    m(bVar, i13, call, eventListener);
                    eventListener.g(call, this.f16105d.d(), this.f16105d.b(), this.f16109h);
                    break;
                } catch (IOException e12) {
                    e = e12;
                    iOException = e;
                    socket = this.f16107f;
                    if (socket != null) {
                        l9.d.n(socket);
                    }
                    socket2 = this.f16106e;
                    if (socket2 != null) {
                        l9.d.n(socket2);
                    }
                    this.f16107f = null;
                    this.f16106e = null;
                    this.f16111j = null;
                    this.f16112k = null;
                    this.f16108g = null;
                    this.f16109h = null;
                    this.f16110i = null;
                    this.f16118q = 1;
                    eventListener.h(call, this.f16105d.d(), this.f16105d.b(), null, iOException);
                    if (routeException == null) {
                        routeException = new RouteException(iOException);
                    } else {
                        routeException.a(iOException);
                    }
                    if (z10) {
                        throw routeException;
                    }
                    if (bVar.b(iOException)) {
                        throw routeException;
                    }
                    call = eVar;
                    eventListener = qVar;
                }
            } catch (IOException e13) {
                e = e13;
            }
            call = eVar;
            eventListener = qVar;
        }
        if (this.f16105d.c() && this.f16106e == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f16120s = System.nanoTime();
    }

    public final void g(w client, b0 failedRoute, IOException failure) {
        k.f(client, "client");
        k.f(failedRoute, "failedRoute");
        k.f(failure, "failure");
        if (failedRoute.b().type() != Proxy.Type.DIRECT) {
            okhttp3.a aVarA = failedRoute.a();
            aVarA.i().connectFailed(aVarA.l().r(), failedRoute.b().address(), failure);
        }
        client.s().b(failedRoute);
    }

    public final List n() {
        return this.f16119r;
    }

    public final long o() {
        return this.f16120s;
    }

    public final boolean p() {
        return this.f16113l;
    }

    public final int q() {
        return this.f16115n;
    }

    public Handshake r() {
        return this.f16108g;
    }

    public final synchronized void s() {
        this.f16116o++;
    }

    public final boolean t(okhttp3.a address, List list) {
        k.f(address, "address");
        if (l9.d.f15530h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.f16119r.size() >= this.f16118q || this.f16113l || !this.f16105d.a().d(address)) {
            return false;
        }
        if (k.a(address.l().h(), z().a().l().h())) {
            return true;
        }
        if (this.f16110i == null || list == null || !A(list) || address.e() != v9.d.f17761a || !F(address.l())) {
            return false;
        }
        try {
            CertificatePinner certificatePinnerA = address.a();
            k.c(certificatePinnerA);
            String strH = address.l().h();
            Handshake handshakeR = r();
            k.c(handshakeR);
            certificatePinnerA.a(strH, handshakeR.d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public String toString() {
        Object objA;
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f16105d.a().l().h());
        sb.append(':');
        sb.append(this.f16105d.a().l().m());
        sb.append(", proxy=");
        sb.append(this.f16105d.b());
        sb.append(" hostAddress=");
        sb.append(this.f16105d.d());
        sb.append(" cipherSuite=");
        Handshake handshake = this.f16108g;
        if (handshake == null || (objA = handshake.a()) == null) {
            objA = DevicePublicKeyStringDef.NONE;
        }
        sb.append(objA);
        sb.append(" protocol=");
        sb.append(this.f16109h);
        sb.append('}');
        return sb.toString();
    }

    public final boolean u(boolean z10) {
        long j10;
        if (l9.d.f15530h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.f16106e;
        k.c(socket);
        Socket socket2 = this.f16107f;
        k.c(socket2);
        w9.e eVar = this.f16111j;
        k.c(eVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        okhttp3.internal.http2.b bVar = this.f16110i;
        if (bVar != null) {
            return bVar.I0(jNanoTime);
        }
        synchronized (this) {
            j10 = jNanoTime - this.f16120s;
        }
        if (j10 < 10000000000L || !z10) {
            return true;
        }
        return l9.d.F(socket2, eVar);
    }

    public final boolean v() {
        return this.f16110i != null;
    }

    public final p9.d w(w client, p9.g chain) throws SocketException {
        k.f(client, "client");
        k.f(chain, "chain");
        Socket socket = this.f16107f;
        k.c(socket);
        w9.e eVar = this.f16111j;
        k.c(eVar);
        w9.d dVar = this.f16112k;
        k.c(dVar);
        okhttp3.internal.http2.b bVar = this.f16110i;
        if (bVar != null) {
            return new r9.c(client, this, chain, bVar);
        }
        socket.setSoTimeout(chain.k());
        w9.x xVarI = eVar.i();
        long jH = chain.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xVarI.g(jH, timeUnit);
        dVar.i().g(chain.j(), timeUnit);
        return new q9.b(client, this, eVar, dVar);
    }

    public final synchronized void x() {
        this.f16114m = true;
    }

    public final synchronized void y() {
        this.f16113l = true;
    }

    public b0 z() {
        return this.f16105d;
    }
}
