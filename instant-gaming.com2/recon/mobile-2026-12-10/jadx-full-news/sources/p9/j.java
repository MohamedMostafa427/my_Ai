package p9;

import com.google.android.gms.common.api.Api;
import com.google.firebase.perf.FirebasePerformance;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.text.Regex;
import okhttp3.a0;
import okhttp3.b0;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.s;
import okhttp3.t;
import okhttp3.w;
import okhttp3.x;
import okhttp3.y;
import okhttp3.z;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f16660b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f16661a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public j(w client) {
        kotlin.jvm.internal.k.f(client, "client");
        this.f16661a = client;
    }

    private final x b(z zVar, String str) {
        String strP;
        s sVarP;
        if (!this.f16661a.q() || (strP = z.p(zVar, "Location", null, 2, null)) == null || (sVarP = zVar.Z().i().p(strP)) == null) {
            return null;
        }
        if (!kotlin.jvm.internal.k.a(sVarP.q(), zVar.Z().i().q()) && !this.f16661a.r()) {
            return null;
        }
        x.a aVarH = zVar.Z().h();
        if (f.a(str)) {
            int iF = zVar.f();
            f fVar = f.f16646a;
            boolean z10 = fVar.c(str) || iF == 308 || iF == 307;
            if (!fVar.b(str) || iF == 308 || iF == 307) {
                aVarH.e(str, z10 ? zVar.Z().a() : null);
            } else {
                aVarH.e(FirebasePerformance.HttpMethod.GET, null);
            }
            if (!z10) {
                aVarH.g("Transfer-Encoding");
                aVarH.g("Content-Length");
                aVarH.g("Content-Type");
            }
        }
        if (!l9.d.j(zVar.Z().i(), sVarP)) {
            aVarH.g("Authorization");
        }
        return aVarH.i(sVarP).b();
    }

    private final x c(z zVar, okhttp3.internal.connection.c cVar) throws ProtocolException {
        RealConnection realConnectionH;
        b0 b0VarZ = (cVar == null || (realConnectionH = cVar.h()) == null) ? null : realConnectionH.z();
        int iF = zVar.f();
        String strG = zVar.Z().g();
        if (iF != 307 && iF != 308) {
            if (iF == 401) {
                return this.f16661a.f().a(b0VarZ, zVar);
            }
            if (iF == 421) {
                y yVarA = zVar.Z().a();
                if ((yVarA != null && yVarA.f()) || cVar == null || !cVar.l()) {
                    return null;
                }
                cVar.h().x();
                return zVar.Z();
            }
            if (iF == 503) {
                z zVarJ = zVar.J();
                if ((zVarJ == null || zVarJ.f() != 503) && g(zVar, Api.BaseClientBuilder.API_PRIORITY_OTHER) == 0) {
                    return zVar.Z();
                }
                return null;
            }
            if (iF == 407) {
                kotlin.jvm.internal.k.c(b0VarZ);
                if (b0VarZ.b().type() == Proxy.Type.HTTP) {
                    return this.f16661a.A().a(b0VarZ, zVar);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iF == 408) {
                if (!this.f16661a.D()) {
                    return null;
                }
                y yVarA2 = zVar.Z().a();
                if (yVarA2 != null && yVarA2.f()) {
                    return null;
                }
                z zVarJ2 = zVar.J();
                if ((zVarJ2 == null || zVarJ2.f() != 408) && g(zVar, 0) <= 0) {
                    return zVar.Z();
                }
                return null;
            }
            switch (iF) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return b(zVar, strG);
    }

    private final boolean d(IOException iOException, boolean z10) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z10;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final boolean e(IOException iOException, okhttp3.internal.connection.e eVar, x xVar, boolean z10) {
        if (this.f16661a.D()) {
            return !(z10 && f(iOException, xVar)) && d(iOException, z10) && eVar.z();
        }
        return false;
    }

    private final boolean f(IOException iOException, x xVar) {
        y yVarA = xVar.a();
        return (yVarA != null && yVarA.f()) || (iOException instanceof FileNotFoundException);
    }

    private final int g(z zVar, int i10) {
        String strP = z.p(zVar, "Retry-After", null, 2, null);
        if (strP == null) {
            return i10;
        }
        if (!new Regex("\\d+").c(strP)) {
            return Api.BaseClientBuilder.API_PRIORITY_OTHER;
        }
        Integer numValueOf = Integer.valueOf(strP);
        kotlin.jvm.internal.k.e(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // okhttp3.t
    public z a(t.a chain) {
        z zVarB;
        kotlin.jvm.internal.k.f(chain, "chain");
        g gVar = (g) chain;
        x xVarI = gVar.i();
        okhttp3.internal.connection.e eVarE = gVar.e();
        List listL = kotlin.collections.k.l();
        int i10 = 0;
        z zVar = null;
        while (true) {
            boolean z10 = true;
            while (true) {
                eVarE.k(xVarI, z10);
                try {
                    if (eVarE.u()) {
                        throw new IOException("Canceled");
                    }
                    try {
                        zVarB = gVar.b(xVarI);
                    } catch (IOException e10) {
                        if (!e(e10, eVarE, xVarI, !(e10 instanceof ConnectionShutdownException))) {
                            throw l9.d.Y(e10, listL);
                        }
                        listL = kotlin.collections.k.a0(listL, e10);
                        eVarE.l(true);
                        z10 = false;
                    } catch (RouteException e11) {
                        if (!e(e11.c(), eVarE, xVarI, false)) {
                            throw l9.d.Y(e11.b(), listL);
                        }
                        listL = kotlin.collections.k.a0(listL, e11.b());
                        eVarE.l(true);
                        z10 = false;
                    }
                    eVarE.l(true);
                    z10 = false;
                } catch (Throwable th) {
                    eVarE.l(true);
                    throw th;
                }
            }
            if (zVar != null) {
                zVarB = zVarB.F().o(zVar.F().b(null).c()).c();
            }
            zVar = zVarB;
            okhttp3.internal.connection.c cVarQ = eVarE.q();
            x xVarC = c(zVar, cVarQ);
            if (xVarC == null) {
                if (cVarQ != null && cVarQ.m()) {
                    eVarE.B();
                }
                eVarE.l(false);
                return zVar;
            }
            y yVarA = xVarC.a();
            if (yVarA != null && yVarA.f()) {
                eVarE.l(false);
                return zVar;
            }
            a0 a0VarA = zVar.a();
            if (a0VarA != null) {
                l9.d.m(a0VarA);
            }
            i10++;
            if (i10 > 20) {
                throw new ProtocolException("Too many follow-up requests: " + i10);
            }
            eVarE.l(true);
            xVarI = xVarC;
        }
    }
}
