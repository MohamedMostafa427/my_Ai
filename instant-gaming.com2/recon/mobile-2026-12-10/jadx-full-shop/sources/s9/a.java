package s9;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.k;
import t9.l;
import t9.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0245a f17338e = new C0245a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f17339f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f17340d;

    /* JADX INFO: renamed from: s9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0245a {
        public /* synthetic */ C0245a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final j a() {
            if (b()) {
                return new a();
            }
            return null;
        }

        public final boolean b() {
            return a.f17339f;
        }

        private C0245a() {
        }
    }

    static {
        f17339f = j.f17368a.h() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        List listQ = k.q(t9.c.f17564a.a(), new l(t9.h.f17572f.d()), new l(t9.k.f17586a.a()), new l(t9.i.f17580a.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((m) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.f17340d = arrayList;
    }

    @Override // s9.j
    public v9.c c(X509TrustManager trustManager) {
        kotlin.jvm.internal.j.f(trustManager, "trustManager");
        t9.d dVarA = t9.d.f17565d.a(trustManager);
        return dVarA != null ? dVarA : super.c(trustManager);
    }

    @Override // s9.j
    public void e(SSLSocket sslSocket, String str, List protocols) {
        Object next;
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        kotlin.jvm.internal.j.f(protocols, "protocols");
        Iterator it = this.f17340d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((m) next).b(sslSocket));
        m mVar = (m) next;
        if (mVar != null) {
            mVar.d(sslSocket, str, protocols);
        }
    }

    @Override // s9.j
    public String g(SSLSocket sslSocket) {
        Object next;
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        Iterator it = this.f17340d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((m) next).b(sslSocket));
        m mVar = (m) next;
        if (mVar != null) {
            return mVar.c(sslSocket);
        }
        return null;
    }

    @Override // s9.j
    public boolean i(String hostname) {
        kotlin.jvm.internal.j.f(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }
}
