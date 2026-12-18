package t9;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class h implements m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f17557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l.a f17558g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f17559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f17560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f17561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f17562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f17563e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: t9.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0250a implements l.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f17564a;

            C0250a(String str) {
                this.f17564a = str;
            }

            @Override // t9.l.a
            public boolean b(SSLSocket sslSocket) {
                kotlin.jvm.internal.k.f(sslSocket, "sslSocket");
                String name = sslSocket.getClass().getName();
                kotlin.jvm.internal.k.e(name, "sslSocket.javaClass.name");
                return kotlin.text.f.L(name, this.f17564a + '.', false, 2, null);
            }

            @Override // t9.l.a
            public m c(SSLSocket sslSocket) {
                kotlin.jvm.internal.k.f(sslSocket, "sslSocket");
                return h.f17557f.b(sslSocket.getClass());
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final h b(Class cls) {
            Class superclass = cls;
            while (superclass != null && !kotlin.jvm.internal.k.a(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            kotlin.jvm.internal.k.c(superclass);
            return new h(superclass);
        }

        public final l.a c(String packageName) {
            kotlin.jvm.internal.k.f(packageName, "packageName");
            return new C0250a(packageName);
        }

        public final l.a d() {
            return h.f17558g;
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f17557f = aVar;
        f17558g = aVar.c("com.google.android.gms.org.conscrypt");
    }

    public h(Class sslSocketClass) throws NoSuchMethodException {
        kotlin.jvm.internal.k.f(sslSocketClass, "sslSocketClass");
        this.f17559a = sslSocketClass;
        Method declaredMethod = sslSocketClass.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        kotlin.jvm.internal.k.e(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f17560b = declaredMethod;
        this.f17561c = sslSocketClass.getMethod("setHostname", String.class);
        this.f17562d = sslSocketClass.getMethod("getAlpnSelectedProtocol", null);
        this.f17563e = sslSocketClass.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // t9.m
    public boolean a() {
        return s9.b.f17325f.b();
    }

    @Override // t9.m
    public boolean b(SSLSocket sslSocket) {
        kotlin.jvm.internal.k.f(sslSocket, "sslSocket");
        return this.f17559a.isInstance(sslSocket);
    }

    @Override // t9.m
    public String c(SSLSocket sslSocket) {
        kotlin.jvm.internal.k.f(sslSocket, "sslSocket");
        if (!b(sslSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f17562d.invoke(sslSocket, null);
            if (bArr != null) {
                return new String(bArr, u8.a.f17662b);
            }
            return null;
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if ((cause instanceof NullPointerException) && kotlin.jvm.internal.k.a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e11);
        }
    }

    @Override // t9.m
    public void d(SSLSocket sslSocket, String str, List protocols) {
        kotlin.jvm.internal.k.f(sslSocket, "sslSocket");
        kotlin.jvm.internal.k.f(protocols, "protocols");
        if (b(sslSocket)) {
            try {
                this.f17560b.invoke(sslSocket, Boolean.TRUE);
                if (str != null) {
                    this.f17561c.invoke(sslSocket, str);
                }
                this.f17563e.invoke(sslSocket, s9.j.f17352a.c(protocols));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }
}
