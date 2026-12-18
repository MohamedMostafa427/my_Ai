package s9;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f17338i = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f17339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f17340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Method f17341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f17342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f17343h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f17344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f17345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f17346c;

        public a(List protocols) {
            k.f(protocols, "protocols");
            this.f17344a = protocols;
        }

        public final String a() {
            return this.f17346c;
        }

        public final boolean b() {
            return this.f17345b;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] objArr) {
            k.f(proxy, "proxy");
            k.f(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (k.a(name, "supports") && k.a(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (k.a(name, "unsupported") && k.a(Void.TYPE, returnType)) {
                this.f17345b = true;
                return null;
            }
            if (k.a(name, "protocols") && objArr.length == 0) {
                return this.f17344a;
            }
            if ((k.a(name, "selectProtocol") || k.a(name, "select")) && k.a(String.class, returnType) && objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof List) {
                    k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list = (List) obj;
                    int size = list.size();
                    if (size >= 0) {
                        int i10 = 0;
                        while (true) {
                            Object obj2 = list.get(i10);
                            k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj2;
                            if (this.f17344a.contains(str)) {
                                this.f17346c = str;
                                return str;
                            }
                            if (i10 != size) {
                                i10++;
                            }
                        }
                    }
                    String str2 = (String) this.f17344a.get(0);
                    this.f17346c = str2;
                    return str2;
                }
            }
            if ((!k.a(name, "protocolSelected") && !k.a(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj3 = objArr[0];
            k.d(obj3, "null cannot be cast to non-null type kotlin.String");
            this.f17346c = (String) obj3;
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final j a() {
            String jvmVersion = System.getProperty("java.specification.version", "unknown");
            try {
                k.e(jvmVersion, "jvmVersion");
                if (Integer.parseInt(jvmVersion) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                Class<?> clientProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                Class<?> serverProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
                Method getMethod = cls.getMethod("get", SSLSocket.class);
                Method removeMethod = cls.getMethod("remove", SSLSocket.class);
                k.e(putMethod, "putMethod");
                k.e(getMethod, "getMethod");
                k.e(removeMethod, "removeMethod");
                k.e(clientProviderClass, "clientProviderClass");
                k.e(serverProviderClass, "serverProviderClass");
                return new e(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }

        private b() {
        }
    }

    public e(Method putMethod, Method getMethod, Method removeMethod, Class clientProviderClass, Class serverProviderClass) {
        k.f(putMethod, "putMethod");
        k.f(getMethod, "getMethod");
        k.f(removeMethod, "removeMethod");
        k.f(clientProviderClass, "clientProviderClass");
        k.f(serverProviderClass, "serverProviderClass");
        this.f17339d = putMethod;
        this.f17340e = getMethod;
        this.f17341f = removeMethod;
        this.f17342g = clientProviderClass;
        this.f17343h = serverProviderClass;
    }

    @Override // s9.j
    public void b(SSLSocket sslSocket) {
        k.f(sslSocket, "sslSocket");
        try {
            this.f17341f.invoke(null, sslSocket);
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to remove ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to remove ALPN", e11);
        }
    }

    @Override // s9.j
    public void e(SSLSocket sslSocket, String str, List protocols) {
        k.f(sslSocket, "sslSocket");
        k.f(protocols, "protocols");
        try {
            this.f17339d.invoke(null, sslSocket, Proxy.newProxyInstance(j.class.getClassLoader(), new Class[]{this.f17342g, this.f17343h}, new a(j.f17352a.b(protocols))));
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to set ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to set ALPN", e11);
        }
    }

    @Override // s9.j
    public String g(SSLSocket sslSocket) {
        k.f(sslSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f17340e.invoke(null, sslSocket));
            k.d(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            a aVar = (a) invocationHandler;
            if (!aVar.b() && aVar.a() == null) {
                j.k(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            }
            if (aVar.b()) {
                return null;
            }
            return aVar.a();
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to get ALPN selected protocol", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to get ALPN selected protocol", e11);
        }
    }
}
