package t9;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class h implements m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f17572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l.a f17573g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f17574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f17575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f17576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f17577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f17578e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: t9.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0251a implements l.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f17579a;

            C0251a(String str) {
                this.f17579a = str;
            }

            @Override // t9.l.a
            public boolean b(SSLSocket sslSocket) {
                kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
                String name = sslSocket.getClass().getName();
                kotlin.jvm.internal.j.e(name, "sslSocket.javaClass.name");
                return kotlin.text.f.L(name, this.f17579a + '.', false, 2, null);
            }

            @Override // t9.l.a
            public m c(SSLSocket sslSocket) {
                kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
                return h.f17572f.b(sslSocket.getClass());
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final h b(Class cls) {
            Class superclass = cls;
            while (superclass != null && !kotlin.jvm.internal.j.a(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            kotlin.jvm.internal.j.c(superclass);
            return new h(superclass);
        }

        public final l.a c(String packageName) {
            kotlin.jvm.internal.j.f(packageName, "packageName");
            return new C0251a(packageName);
        }

        public final l.a d() {
            return h.f17573g;
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f17572f = aVar;
        f17573g = aVar.c("com.google.android.gms.org.conscrypt");
    }

    public h(Class sslSocketClass) throws NoSuchMethodException {
        kotlin.jvm.internal.j.f(sslSocketClass, "sslSocketClass");
        this.f17574a = sslSocketClass;
        Method declaredMethod = sslSocketClass.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        kotlin.jvm.internal.j.e(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f17575b = declaredMethod;
        this.f17576c = sslSocketClass.getMethod("setHostname", String.class);
        this.f17577d = sslSocketClass.getMethod("getAlpnSelectedProtocol", null);
        this.f17578e = sslSocketClass.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // t9.m
    public boolean a() {
        return s9.b.f17341f.b();
    }

    @Override // t9.m
    public boolean b(SSLSocket sslSocket) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        return this.f17574a.isInstance(sslSocket);
    }

    @Override // t9.m
    public String c(SSLSocket sslSocket) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        if (!b(sslSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f17577d.invoke(sslSocket, null);
            if (bArr != null) {
                return new String(bArr, u8.a.f17677b);
            }
            return null;
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if ((cause instanceof NullPointerException) && kotlin.jvm.internal.j.a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e11);
        }
    }

    @Override // t9.m
    public void d(SSLSocket sslSocket, String str, List protocols) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        kotlin.jvm.internal.j.f(protocols, "protocols");
        if (b(sslSocket)) {
            try {
                this.f17575b.invoke(sslSocket, Boolean.TRUE);
                if (str != null) {
                    this.f17576c.invoke(sslSocket, str);
                }
                this.f17578e.invoke(sslSocket, s9.j.f17368a.c(protocols));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }
}
