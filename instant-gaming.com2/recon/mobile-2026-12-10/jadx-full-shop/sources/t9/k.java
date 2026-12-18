package t9;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17586a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l.a f17587b = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements l.a {
        a() {
        }

        @Override // t9.l.a
        public boolean b(SSLSocket sslSocket) {
            kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
            return s9.d.f17350e.c() && Conscrypt.isConscrypt(sslSocket);
        }

        @Override // t9.l.a
        public m c(SSLSocket sslSocket) {
            kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
            return new k();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final l.a a() {
            return k.f17587b;
        }

        private b() {
        }
    }

    @Override // t9.m
    public boolean a() {
        return s9.d.f17350e.c();
    }

    @Override // t9.m
    public boolean b(SSLSocket sslSocket) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        return Conscrypt.isConscrypt(sslSocket);
    }

    @Override // t9.m
    public String c(SSLSocket sslSocket) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        if (b(sslSocket)) {
            return Conscrypt.getApplicationProtocol(sslSocket);
        }
        return null;
    }

    @Override // t9.m
    public void d(SSLSocket sslSocket, String str, List protocols) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        kotlin.jvm.internal.j.f(protocols, "protocols");
        if (b(sslSocket)) {
            Conscrypt.setUseSessionTickets(sslSocket, true);
            Conscrypt.setApplicationProtocols(sslSocket, (String[]) s9.j.f17368a.b(protocols).toArray(new String[0]));
        }
    }
}
