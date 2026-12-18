package s9;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f17354i = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f17355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f17356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Method f17357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f17358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f17359h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f17360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f17361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f17362c;

        public a(List protocols) {
            kotlin.jvm.internal.j.f(protocols, "protocols");
            this.f17360a = protocols;
        }

        public final String a() {
            return this.f17362c;
        }

        public final boolean b() {
            return this.f17361b;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] objArr) {
            kotlin.jvm.internal.j.f(proxy, "proxy");
            kotlin.jvm.internal.j.f(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (kotlin.jvm.internal.j.a(name, "supports") && kotlin.jvm.internal.j.a(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (kotlin.jvm.internal.j.a(name, "unsupported") && kotlin.jvm.internal.j.a(Void.TYPE, returnType)) {
                this.f17361b = true;
                return null;
            }
            if (kotlin.jvm.internal.j.a(name, "protocols") && objArr.length == 0) {
                return this.f17360a;
            }
            if ((kotlin.jvm.internal.j.a(name, "selectProtocol") || kotlin.jvm.internal.j.a(name, "select")) && kotlin.jvm.internal.j.a(String.class, returnType) && objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof List) {
                    kotlin.jvm.internal.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list = (List) obj;
                    int size = list.size();
                    if (size >= 0) {
                        int i10 = 0;
                        while (true) {
                            Object obj2 = list.get(i10);
                            kotlin.jvm.internal.j.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj2;
                            if (this.f17360a.contains(str)) {
                                this.f17362c = str;
                                return str;
                            }
                            if (i10 != size) {
                                i10++;
                            }
                        }
                    }
                    String str2 = (String) this.f17360a.get(0);
                    this.f17362c = str2;
                    return str2;
                }
            }
            if ((!kotlin.jvm.internal.j.a(name, "protocolSelected") && !kotlin.jvm.internal.j.a(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj3 = objArr[0];
            kotlin.jvm.internal.j.d(obj3, "null cannot be cast to non-null type kotlin.String");
            this.f17362c = (String) obj3;
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final j a() {
            String jvmVersion = System.getProperty("java.specification.version", "unknown");
            try {
                kotlin.jvm.internal.j.e(jvmVersion, "jvmVersion");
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
                kotlin.jvm.internal.j.e(putMethod, "putMethod");
                kotlin.jvm.internal.j.e(getMethod, "getMethod");
                kotlin.jvm.internal.j.e(removeMethod, "removeMethod");
                kotlin.jvm.internal.j.e(clientProviderClass, "clientProviderClass");
                kotlin.jvm.internal.j.e(serverProviderClass, "serverProviderClass");
                return new e(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }

        private b() {
        }
    }

    public e(Method putMethod, Method getMethod, Method removeMethod, Class clientProviderClass, Class serverProviderClass) {
        kotlin.jvm.internal.j.f(putMethod, "putMethod");
        kotlin.jvm.internal.j.f(getMethod, "getMethod");
        kotlin.jvm.internal.j.f(removeMethod, "removeMethod");
        kotlin.jvm.internal.j.f(clientProviderClass, "clientProviderClass");
        kotlin.jvm.internal.j.f(serverProviderClass, "serverProviderClass");
        this.f17355d = putMethod;
        this.f17356e = getMethod;
        this.f17357f = removeMethod;
        this.f17358g = clientProviderClass;
        this.f17359h = serverProviderClass;
    }

    @Override // s9.j
    public void b(SSLSocket sslSocket) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        try {
            this.f17357f.invoke(null, sslSocket);
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to remove ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to remove ALPN", e11);
        }
    }

    @Override // s9.j
    public void e(SSLSocket sslSocket, String str, List protocols) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        kotlin.jvm.internal.j.f(protocols, "protocols");
        try {
            this.f17355d.invoke(null, sslSocket, Proxy.newProxyInstance(j.class.getClassLoader(), new Class[]{this.f17358g, this.f17359h}, new a(j.f17368a.b(protocols))));
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to set ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to set ALPN", e11);
        }
    }

    @Override // s9.j
    public String g(SSLSocket sslSocket) {
        kotlin.jvm.internal.j.f(sslSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f17356e.invoke(null, sslSocket));
            kotlin.jvm.internal.j.d(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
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
