package m9;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.text.f;
import okhttp3.b;
import okhttp3.b0;
import okhttp3.g;
import okhttp3.n;
import okhttp3.p;
import okhttp3.s;
import okhttp3.x;
import okhttp3.z;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f15617d;

    /* JADX INFO: renamed from: m9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class C0199a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15618a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f15618a = iArr;
        }
    }

    public a(p defaultDns) {
        k.f(defaultDns, "defaultDns");
        this.f15617d = defaultDns;
    }

    private final InetAddress b(Proxy proxy, s sVar, p pVar) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : C0199a.f15618a[type.ordinal()]) == 1) {
            return (InetAddress) kotlin.collections.k.M(pVar.a(sVar.h()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        k.d(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        k.e(address, "address() as InetSocketAddress).address");
        return address;
    }

    @Override // okhttp3.b
    public x a(b0 b0Var, z response) {
        Proxy proxy;
        p pVarC;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        okhttp3.a aVarA;
        k.f(response, "response");
        List<g> listE = response.e();
        x xVarZ = response.Z();
        s sVarI = xVarZ.i();
        boolean z10 = response.f() == 407;
        if (b0Var == null || (proxy = b0Var.b()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (g gVar : listE) {
            if (f.A("Basic", gVar.c(), true)) {
                if (b0Var == null || (aVarA = b0Var.a()) == null || (pVarC = aVarA.c()) == null) {
                    pVarC = this.f15617d;
                }
                if (z10) {
                    SocketAddress socketAddressAddress = proxy.address();
                    k.d(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    k.e(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, b(proxy, sVarI, pVarC), inetSocketAddress.getPort(), sVarI.q(), gVar.b(), gVar.c(), sVarI.s(), Authenticator.RequestorType.PROXY);
                } else {
                    String strH = sVarI.h();
                    k.e(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strH, b(proxy, sVarI, pVarC), sVarI.m(), sVarI.q(), gVar.b(), gVar.c(), sVarI.s(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z10 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    k.e(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    k.e(password, "auth.password");
                    return xVarZ.h().c(str, n.a(userName, new String(password), gVar.a())).b();
                }
            }
        }
        return null;
    }

    public /* synthetic */ a(p pVar, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? p.f16373b : pVar);
    }
}
