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
import kotlin.jvm.internal.j;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.i;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.k;
import okhttp3.q;
import okhttp3.s;
import okhttp3.w;
import okhttp3.x;
import okhttp3.z;
import w9.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class RealConnection extends okhttp3.internal.http2.b.c implements i {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f16119t = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f16120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b0 f16121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Socket f16122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Socket f16123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handshake f16124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Protocol f16125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private okhttp3.internal.http2.b f16126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private w9.e f16127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private w9.d f16128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16130m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f16131n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f16132o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f16133p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f16134q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f16135r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f16136s;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16137a;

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
            f16137a = iArr;
        }
    }

    public RealConnection(f connectionPool, b0 route) {
        j.f(connectionPool, "connectionPool");
        j.f(route, "route");
        this.f16120c = connectionPool;
        this.f16121d = route;
        this.f16134q = 1;
        this.f16135r = new ArrayList();
        this.f16136s = Long.MAX_VALUE;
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
            if (type == type2 && this.f16121d.b().type() == type2 && j.a(this.f16121d.d(), b0Var.d())) {
                return true;
            }
        }
        return false;
    }

    private final void E(int i10) throws SocketException {
        Socket socket = this.f16123f;
        j.c(socket);
        w9.e eVar = this.f16127j;
        j.c(eVar);
        w9.d dVar = this.f16128k;
        j.c(dVar);
        socket.setSoTimeout(0);
        okhttp3.internal.http2.b bVarA = new okhttp3.internal.http2.b.a(true, o9.e.f15964i).q(socket, this.f16121d.a().l().h(), eVar, dVar).k(this).l(i10).a();
        this.f16126i = bVarA;
        this.f16134q = okhttp3.internal.http2.b.G.a().d();
        okhttp3.internal.http2.b.W0(bVarA, false, null, 3, null);
    }

    private final boolean F(s sVar) {
        Handshake handshake;
        if (l9.d.f15546h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        s sVarL = this.f16121d.a().l();
        if (sVar.n() != sVarL.n()) {
            return false;
        }
        if (j.a(sVar.h(), sVarL.h())) {
            return true;
        }
        if (!this.f16130m && (handshake = this.f16124g) != null) {
            j.c(handshake);
            if (e(sVar, handshake)) {
                return true;
            }
        }
        return false;
    }

    private final boolean e(s sVar, Handshake handshake) {
        List listD = handshake.d();
        if (!listD.isEmpty()) {
            v9.d dVar = v9.d.f17776a;
            String strH = sVar.h();
            Object obj = listD.get(0);
            j.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (dVar.e(strH, (X509Certificate) obj)) {
                return true;
            }
        }
        return false;
    }

    private final void h(int i10, int i11, okhttp3.e eVar, q qVar) throws IOException {
        Socket socketCreateSocket;
        Proxy proxyB = this.f16121d.b();
        okhttp3.a aVarA = this.f16121d.a();
        Proxy.Type type = proxyB.type();
        int i12 = type == null ? -1 : b.f16137a[type.ordinal()];
        if (i12 == 1 || i12 == 2) {
            socketCreateSocket = aVarA.j().createSocket();
            j.c(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxyB);
        }
        this.f16122e = socketCreateSocket;
        qVar.i(eVar, this.f16121d.d(), proxyB);
        socketCreateSocket.setSoTimeout(i11);
        try {
            s9.j.f17368a.g().f(socketCreateSocket, this.f16121d.d(), i10);
            try {
                this.f16127j = l.b(l.f(socketCreateSocket));
                this.f16128k = l.a(l.d(socketCreateSocket));
            } catch (NullPointerException e10) {
                if (j.a(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f16121d.d());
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
        final okhttp3.a aVarA = this.f16121d.a();
        SSLSocketFactory sSLSocketFactoryK = aVarA.k();
        SSLSocket sSLSocket = null;
        try {
            j.c(sSLSocketFactoryK);
            Socket socketCreateSocket = sSLSocketFactoryK.createSocket(this.f16122e, aVarA.l().h(), aVarA.l().n(), true);
            j.d(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                k kVarA = bVar.a(sSLSocket2);
                if (kVarA.h()) {
                    s9.j.f17368a.g().e(sSLSocket2, aVarA.l().h(), aVarA.f());
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                Handshake.Companion companion = Handshake.f15980e;
                j.e(sslSocketSession, "sslSocketSession");
                final Handshake handshakeA = companion.a(sslSocketSession);
                HostnameVerifier hostnameVerifierE = aVarA.e();
                j.c(hostnameVerifierE);
                if (hostnameVerifierE.verify(aVarA.l().h(), sslSocketSession)) {
                    final CertificatePinner certificatePinnerA = aVarA.a();
                    j.c(certificatePinnerA);
                    this.f16124g = new Handshake(handshakeA.e(), handshakeA.a(), handshakeA.c(), new m8.a() { // from class: okhttp3.internal.connection.RealConnection$connectTls$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // m8.a
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final List invoke() {
                            v9.c cVarD = certificatePinnerA.d();
                            j.c(cVarD);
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
                            Handshake handshake = this.this$0.f16124g;
                            j.c(handshake);
                            List<Certificate> listD = handshake.d();
                            ArrayList arrayList = new ArrayList(kotlin.collections.k.w(listD, 10));
                            for (Certificate certificate : listD) {
                                j.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                arrayList.add((X509Certificate) certificate);
                            }
                            return arrayList;
                        }
                    });
                    String strG = kVarA.h() ? s9.j.f17368a.g().g(sSLSocket2) : null;
                    this.f16123f = sSLSocket2;
                    this.f16127j = l.b(l.f(sSLSocket2));
                    this.f16128k = l.a(l.d(sSLSocket2));
                    this.f16125h = strG != null ? Protocol.f15985a.a(strG) : Protocol.HTTP_1_1;
                    s9.j.f17368a.g().b(sSLSocket2);
                    return;
                }
                List listD = handshakeA.d();
                if (listD.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + aVarA.l().h() + " not verified (no certificates)");
                }
                Object obj = listD.get(0);
                j.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                throw new SSLPeerUnverifiedException(kotlin.text.f.p("\n              |Hostname " + aVarA.l().h() + " not verified:\n              |    certificate: " + CertificatePinner.f15975c.a(x509Certificate) + "\n              |    DN: " + x509Certificate.getSubjectDN().getName() + "\n              |    subjectAltNames: " + v9.d.f17776a.a(x509Certificate) + "\n              ", null, 1, null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    s9.j.f17368a.g().b(sSLSocket);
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
            Socket socket = this.f16122e;
            if (socket != null) {
                l9.d.n(socket);
            }
            this.f16122e = null;
            this.f16128k = null;
            this.f16127j = null;
            qVar.g(eVar, this.f16121d.d(), this.f16121d.b(), null);
        }
    }

    private final x k(int i10, int i11, x xVar, s sVar) throws IOException {
        String str = "CONNECT " + l9.d.Q(sVar, true) + " HTTP/1.1";
        while (true) {
            w9.e eVar = this.f16127j;
            j.c(eVar);
            w9.d dVar = this.f16128k;
            j.c(dVar);
            q9.b bVar = new q9.b(null, this, eVar, dVar);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            eVar.i().g(i10, timeUnit);
            dVar.i().g(i11, timeUnit);
            bVar.A(xVar.e(), str);
            bVar.a();
            z.a aVarD = bVar.d(false);
            j.c(aVarD);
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
            x xVarA = this.f16121d.a().h().a(this.f16121d, zVarC);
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
        x xVarB = new x.a().k(this.f16121d.a().l()).f(FirebasePerformance.HttpMethod.CONNECT, null).d("Host", l9.d.Q(this.f16121d.a().l(), true)).d("Proxy-Connection", "Keep-Alive").d("User-Agent", "okhttp/4.12.0").b();
        x xVarA = this.f16121d.a().h().a(this.f16121d, new z.a().r(xVarB).p(Protocol.HTTP_1_1).g(407).m("Preemptive Authenticate").b(l9.d.f15541c).s(-1L).q(-1L).j("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return xVarA == null ? xVarB : xVarA;
    }

    private final void m(okhttp3.internal.connection.b bVar, int i10, okhttp3.e eVar, q qVar) throws Throwable {
        if (this.f16121d.a().k() != null) {
            qVar.B(eVar);
            i(bVar);
            qVar.A(eVar, this.f16124g);
            if (this.f16125h == Protocol.HTTP_2) {
                E(i10);
                return;
            }
            return;
        }
        List listF = this.f16121d.a().f();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        if (!listF.contains(protocol)) {
            this.f16123f = this.f16122e;
            this.f16125h = Protocol.HTTP_1_1;
        } else {
            this.f16123f = this.f16122e;
            this.f16125h = protocol;
            E(i10);
        }
    }

    public final void B(long j10) {
        this.f16136s = j10;
    }

    public final void C(boolean z10) {
        this.f16129l = z10;
    }

    public Socket D() {
        Socket socket = this.f16123f;
        j.c(socket);
        return socket;
    }

    public final synchronized void G(e call, IOException iOException) {
        try {
            j.f(call, "call");
            if (iOException instanceof StreamResetException) {
                if (((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
                    int i10 = this.f16133p + 1;
                    this.f16133p = i10;
                    if (i10 > 1) {
                        this.f16129l = true;
                        this.f16131n++;
                    }
                } else if (((StreamResetException) iOException).errorCode != ErrorCode.CANCEL || !call.u()) {
                    this.f16129l = true;
                    this.f16131n++;
                }
            } else if (!v() || (iOException instanceof ConnectionShutdownException)) {
                this.f16129l = true;
                if (this.f16132o == 0) {
                    if (iOException != null) {
                        g(call.m(), this.f16121d, iOException);
                    }
                    this.f16131n++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // okhttp3.internal.http2.b.c
    public synchronized void a(okhttp3.internal.http2.b connection, r9.g settings) {
        j.f(connection, "connection");
        j.f(settings, "settings");
        this.f16134q = settings.d();
    }

    @Override // okhttp3.internal.http2.b.c
    public void b(r9.d stream) {
        j.f(stream, "stream");
        stream.d(ErrorCode.REFUSED_STREAM, null);
    }

    public final void d() {
        Socket socket = this.f16122e;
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
        j.f(call, "call");
        j.f(eventListener, "eventListener");
        if (this.f16125h != null) {
            throw new IllegalStateException("already connected");
        }
        List listB = this.f16121d.a().b();
        okhttp3.internal.connection.b bVar = new okhttp3.internal.connection.b(listB);
        if (this.f16121d.a().k() == null) {
            if (!listB.contains(k.f16354k)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strH = this.f16121d.a().l().h();
            if (!s9.j.f17368a.g().i(strH)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + strH + " not permitted by network security policy"));
            }
        } else if (this.f16121d.a().f().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                if (this.f16121d.c()) {
                    q qVar2 = eventListener;
                    okhttp3.e eVar2 = call;
                    try {
                        j(i10, i11, i12, eVar2, qVar2);
                        call = eVar2;
                        eventListener = qVar2;
                        try {
                            if (this.f16122e != null) {
                                break;
                            } else {
                                break;
                            }
                        } catch (IOException e10) {
                            e = e10;
                            iOException = e;
                            socket = this.f16123f;
                            if (socket != null) {
                                l9.d.n(socket);
                            }
                            socket2 = this.f16122e;
                            if (socket2 != null) {
                                l9.d.n(socket2);
                            }
                            this.f16123f = null;
                            this.f16122e = null;
                            this.f16127j = null;
                            this.f16128k = null;
                            this.f16124g = null;
                            this.f16125h = null;
                            this.f16126i = null;
                            this.f16134q = 1;
                            eventListener.h(call, this.f16121d.d(), this.f16121d.b(), null, iOException);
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
                    eventListener.g(call, this.f16121d.d(), this.f16121d.b(), this.f16125h);
                    break;
                } catch (IOException e12) {
                    e = e12;
                    iOException = e;
                    socket = this.f16123f;
                    if (socket != null) {
                        l9.d.n(socket);
                    }
                    socket2 = this.f16122e;
                    if (socket2 != null) {
                        l9.d.n(socket2);
                    }
                    this.f16123f = null;
                    this.f16122e = null;
                    this.f16127j = null;
                    this.f16128k = null;
                    this.f16124g = null;
                    this.f16125h = null;
                    this.f16126i = null;
                    this.f16134q = 1;
                    eventListener.h(call, this.f16121d.d(), this.f16121d.b(), null, iOException);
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
        if (this.f16121d.c() && this.f16122e == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f16136s = System.nanoTime();
    }

    public final void g(w client, b0 failedRoute, IOException failure) {
        j.f(client, "client");
        j.f(failedRoute, "failedRoute");
        j.f(failure, "failure");
        if (failedRoute.b().type() != Proxy.Type.DIRECT) {
            okhttp3.a aVarA = failedRoute.a();
            aVarA.i().connectFailed(aVarA.l().s(), failedRoute.b().address(), failure);
        }
        client.s().b(failedRoute);
    }

    public final List n() {
        return this.f16135r;
    }

    public final long o() {
        return this.f16136s;
    }

    public final boolean p() {
        return this.f16129l;
    }

    public final int q() {
        return this.f16131n;
    }

    public Handshake r() {
        return this.f16124g;
    }

    public final synchronized void s() {
        this.f16132o++;
    }

    public final boolean t(okhttp3.a address, List list) {
        j.f(address, "address");
        if (l9.d.f15546h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.f16135r.size() >= this.f16134q || this.f16129l || !this.f16121d.a().d(address)) {
            return false;
        }
        if (j.a(address.l().h(), z().a().l().h())) {
            return true;
        }
        if (this.f16126i == null || list == null || !A(list) || address.e() != v9.d.f17776a || !F(address.l())) {
            return false;
        }
        try {
            CertificatePinner certificatePinnerA = address.a();
            j.c(certificatePinnerA);
            String strH = address.l().h();
            Handshake handshakeR = r();
            j.c(handshakeR);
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
        sb.append(this.f16121d.a().l().h());
        sb.append(':');
        sb.append(this.f16121d.a().l().n());
        sb.append(", proxy=");
        sb.append(this.f16121d.b());
        sb.append(" hostAddress=");
        sb.append(this.f16121d.d());
        sb.append(" cipherSuite=");
        Handshake handshake = this.f16124g;
        if (handshake == null || (objA = handshake.a()) == null) {
            objA = DevicePublicKeyStringDef.NONE;
        }
        sb.append(objA);
        sb.append(" protocol=");
        sb.append(this.f16125h);
        sb.append('}');
        return sb.toString();
    }

    public final boolean u(boolean z10) {
        long j10;
        if (l9.d.f15546h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.f16122e;
        j.c(socket);
        Socket socket2 = this.f16123f;
        j.c(socket2);
        w9.e eVar = this.f16127j;
        j.c(eVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        okhttp3.internal.http2.b bVar = this.f16126i;
        if (bVar != null) {
            return bVar.I0(jNanoTime);
        }
        synchronized (this) {
            j10 = jNanoTime - this.f16136s;
        }
        if (j10 < 10000000000L || !z10) {
            return true;
        }
        return l9.d.F(socket2, eVar);
    }

    public final boolean v() {
        return this.f16126i != null;
    }

    public final p9.d w(w client, p9.g chain) throws SocketException {
        j.f(client, "client");
        j.f(chain, "chain");
        Socket socket = this.f16123f;
        j.c(socket);
        w9.e eVar = this.f16127j;
        j.c(eVar);
        w9.d dVar = this.f16128k;
        j.c(dVar);
        okhttp3.internal.http2.b bVar = this.f16126i;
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
        this.f16130m = true;
    }

    public final synchronized void y() {
        this.f16129l = true;
    }

    public b0 z() {
        return this.f16121d;
    }
}
