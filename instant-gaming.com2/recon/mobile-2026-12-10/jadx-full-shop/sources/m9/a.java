package m9;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import kotlin.text.f;
import okhttp3.b;
import okhttp3.b0;
import okhttp3.g;
import okhttp3.n;
import okhttp3.p;
import okhttp3.s;
import okhttp3.x;
import okhttp3.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f15633d;

    /* JADX INFO: renamed from: m9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class C0200a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15634a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f15634a = iArr;
        }
    }

    public a(p defaultDns) {
        j.f(defaultDns, "defaultDns");
        this.f15633d = defaultDns;
    }

    private final InetAddress b(Proxy proxy, s sVar, p pVar) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : C0200a.f15634a[type.ordinal()]) == 1) {
            return (InetAddress) k.M(pVar.a(sVar.h()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        j.d(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        j.e(address, "address() as InetSocketAddress).address");
        return address;
    }

    @Override // okhttp3.b
    public x a(b0 b0Var, z response) {
        Proxy proxy;
        p pVarC;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        okhttp3.a aVarA;
        j.f(response, "response");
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
                    pVarC = this.f15633d;
                }
                if (z10) {
                    SocketAddress socketAddressAddress = proxy.address();
                    j.d(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    j.e(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, b(proxy, sVarI, pVarC), inetSocketAddress.getPort(), sVarI.r(), gVar.b(), gVar.c(), sVarI.t(), Authenticator.RequestorType.PROXY);
                } else {
                    String strH = sVarI.h();
                    j.e(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strH, b(proxy, sVarI, pVarC), sVarI.n(), sVarI.r(), gVar.b(), gVar.c(), sVarI.t(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z10 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    j.e(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    j.e(password, "auth.password");
                    return xVarZ.h().d(str, n.a(userName, new String(password), gVar.a())).b();
                }
            }
        }
        return null;
    }

    public /* synthetic */ a(p pVar, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? p.f16389b : pVar);
    }
}
