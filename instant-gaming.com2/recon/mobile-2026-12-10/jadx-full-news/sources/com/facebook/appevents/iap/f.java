package com.facebook.appevents.iap;

import android.content.Context;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements com.facebook.appevents.iap.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static f f7651s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f7657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f7658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f7659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f7660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f7661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f7662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f7663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Method f7664i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Method f7665j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Method f7666k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Method f7667l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Method f7668m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Method f7669n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Method f7670o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final k f7671p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f7649q = new b(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f7650r = f.class.getCanonicalName();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final AtomicBoolean f7652t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Map f7653u = new ConcurrentHashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Map f7654v = new ConcurrentHashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Map f7655w = new ConcurrentHashMap();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f7672a;

        public a(Runnable runnable) {
            this.f7672a = runnable;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            Method methodD;
            if (m4.a.c(this)) {
                return null;
            }
            try {
                kotlin.jvm.internal.k.f(proxy, "proxy");
                kotlin.jvm.internal.k.f(m10, "m");
                if (kotlin.jvm.internal.k.a(m10.getName(), "onBillingSetupFinished")) {
                    Object objH = objArr != null ? kotlin.collections.e.H(objArr, 0) : null;
                    Class clsA = InAppPurchaseUtils.a("com.android.billingclient.api.BillingResult");
                    if (clsA != null && (methodD = InAppPurchaseUtils.d(clsA, "getResponseCode", new Class[0])) != null && kotlin.jvm.internal.k.a(InAppPurchaseUtils.e(clsA, methodD, objH, new Object[0]), 0)) {
                        f.f7649q.g().set(true);
                        Runnable runnable = this.f7672a;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                } else {
                    String name = m10.getName();
                    kotlin.jvm.internal.k.e(name, "m.name");
                    if (kotlin.text.f.z(name, "onBillingServiceDisconnected", false, 2, null)) {
                        f.f7649q.g().set(false);
                    }
                }
                return null;
            } catch (Throwable th) {
                m4.a.b(th, this);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final Object a(Context context, Class cls) {
            Object objE;
            Object objE2;
            Object objE3;
            Class clsA = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClient$Builder");
            Class clsA2 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchasesUpdatedListener");
            if (clsA != null && clsA2 != null) {
                Method methodD = InAppPurchaseUtils.d(cls, "newBuilder", Context.class);
                Method methodD2 = InAppPurchaseUtils.d(clsA, "enablePendingPurchases", new Class[0]);
                Method methodD3 = InAppPurchaseUtils.d(clsA, "setListener", clsA2);
                Method methodD4 = InAppPurchaseUtils.d(clsA, "build", new Class[0]);
                if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || (objE = InAppPurchaseUtils.e(cls, methodD, null, context)) == null || (objE2 = InAppPurchaseUtils.e(clsA, methodD3, objE, Proxy.newProxyInstance(clsA2.getClassLoader(), new Class[]{clsA2}, new d()))) == null || (objE3 = InAppPurchaseUtils.e(clsA, methodD2, objE2, new Object[0])) == null) {
                    return null;
                }
                return InAppPurchaseUtils.e(clsA, methodD4, objE3, new Object[0]);
            }
            return null;
        }

        private final f b(Context context) {
            k kVarB = k.f7747g.b();
            if (kVarB == null) {
                return null;
            }
            Class clsA = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClient");
            Class clsA2 = InAppPurchaseUtils.a("com.android.billingclient.api.Purchase");
            Class clsA3 = InAppPurchaseUtils.a("com.android.billingclient.api.Purchase$PurchasesResult");
            Class clsA4 = InAppPurchaseUtils.a("com.android.billingclient.api.SkuDetails");
            Class clsA5 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchaseHistoryRecord");
            Class clsA6 = InAppPurchaseUtils.a("com.android.billingclient.api.SkuDetailsResponseListener");
            Class clsA7 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchaseHistoryResponseListener");
            if (clsA == null || clsA3 == null || clsA2 == null || clsA4 == null || clsA6 == null || clsA5 == null || clsA7 == null) {
                f.l();
                return null;
            }
            Method methodD = InAppPurchaseUtils.d(clsA, "queryPurchases", String.class);
            Method methodD2 = InAppPurchaseUtils.d(clsA3, "getPurchasesList", new Class[0]);
            Method methodD3 = InAppPurchaseUtils.d(clsA2, "getOriginalJson", new Class[0]);
            Method methodD4 = InAppPurchaseUtils.d(clsA4, "getOriginalJson", new Class[0]);
            Method methodD5 = InAppPurchaseUtils.d(clsA5, "getOriginalJson", new Class[0]);
            Method methodD6 = InAppPurchaseUtils.d(clsA, "querySkuDetailsAsync", kVarB.d(), clsA6);
            Method methodD7 = InAppPurchaseUtils.d(clsA, "queryPurchaseHistoryAsync", String.class, clsA7);
            if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || methodD5 == null || methodD6 == null || methodD7 == null) {
                f.l();
                return null;
            }
            Object objA = a(context, clsA);
            if (objA == null) {
                f.l();
                return null;
            }
            f.o(new f(objA, clsA, clsA3, clsA2, clsA4, clsA5, clsA6, clsA7, methodD, methodD2, methodD3, methodD4, methodD5, methodD6, methodD7, kVarB, null));
            return f.g();
        }

        public final Map c() {
            return f.f();
        }

        public final synchronized f d(Context context) {
            f fVarG;
            kotlin.jvm.internal.k.f(context, "context");
            fVarG = f.g();
            if (fVarG == null) {
                fVarG = b(context);
            }
            return fVarG;
        }

        public final Map e() {
            return f.j();
        }

        public final Map f() {
            return f.k();
        }

        public final AtomicBoolean g() {
            return f.m();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class c implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InAppPurchaseUtils.IAPProductType f7673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Runnable f7674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f7675c;

        public c(f fVar, InAppPurchaseUtils.IAPProductType skuType, Runnable completionHandler) {
            kotlin.jvm.internal.k.f(skuType, "skuType");
            kotlin.jvm.internal.k.f(completionHandler, "completionHandler");
            this.f7675c = fVar;
            this.f7673a = skuType;
            this.f7674b = completionHandler;
        }

        public void a(Object proxy, Method method, Object[] objArr) {
            if (m4.a.c(this)) {
                return;
            }
            try {
                kotlin.jvm.internal.k.f(proxy, "proxy");
                kotlin.jvm.internal.k.f(method, "method");
                if (kotlin.jvm.internal.k.a(method.getName(), "onPurchaseHistoryResponse")) {
                    Object objH = objArr != null ? kotlin.collections.e.H(objArr, 1) : null;
                    if (objH != null && (objH instanceof List)) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((List) objH).iterator();
                        while (it.hasNext()) {
                            try {
                                Object objE = InAppPurchaseUtils.e(f.h(this.f7675c), f.d(this.f7675c), it.next(), new Object[0]);
                                String str = objE instanceof String ? (String) objE : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String skuID = jSONObject.getString("productId");
                                        kotlin.jvm.internal.k.e(skuID, "skuID");
                                        arrayList.add(skuID);
                                        if (this.f7673a == InAppPurchaseUtils.IAPProductType.INAPP) {
                                            f.f7649q.c().put(skuID, jSONObject);
                                        } else {
                                            f.f7649q.f().put(skuID, jSONObject);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if (arrayList.isEmpty()) {
                            this.f7674b.run();
                        } else {
                            f.n(this.f7675c, this.f7673a, arrayList, this.f7674b);
                        }
                    }
                }
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Method method, Object[] objArr) {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                a(obj, method, objArr);
                return m.f18828a;
            } catch (Throwable th) {
                m4.a.b(th, this);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class d implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                kotlin.jvm.internal.k.f(proxy, "proxy");
                kotlin.jvm.internal.k.f(m10, "m");
                return null;
            } catch (Throwable th) {
                m4.a.b(th, this);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class e implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Runnable f7676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f7677b;

        public e(f fVar, Runnable completionHandler) {
            kotlin.jvm.internal.k.f(completionHandler, "completionHandler");
            this.f7677b = fVar;
            this.f7676a = completionHandler;
        }

        public void a(Object proxy, Method m10, Object[] objArr) {
            if (m4.a.c(this)) {
                return;
            }
            try {
                kotlin.jvm.internal.k.f(proxy, "proxy");
                kotlin.jvm.internal.k.f(m10, "m");
                if (kotlin.jvm.internal.k.a(m10.getName(), "onSkuDetailsResponse")) {
                    Object objH = objArr != null ? kotlin.collections.e.H(objArr, 1) : null;
                    if (objH != null && (objH instanceof List)) {
                        Iterator it = ((List) objH).iterator();
                        while (it.hasNext()) {
                            try {
                                Object objE = InAppPurchaseUtils.e(f.i(this.f7677b), f.e(this.f7677b), it.next(), new Object[0]);
                                String str = objE instanceof String ? (String) objE : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String skuID = jSONObject.getString("productId");
                                        Map mapE = f.f7649q.e();
                                        kotlin.jvm.internal.k.e(skuID, "skuID");
                                        mapE.put(skuID, jSONObject);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        this.f7676a.run();
                    }
                }
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Method method, Object[] objArr) {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                a(obj, method, objArr);
                return m.f18828a;
            } catch (Throwable th) {
                m4.a.b(th, this);
                return null;
            }
        }
    }

    public /* synthetic */ f(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, k kVar, kotlin.jvm.internal.f fVar) {
        this(obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, method, method2, method3, method4, method5, method6, method7, kVar);
    }

    public static final /* synthetic */ Method d(f fVar) {
        if (m4.a.c(f.class)) {
            return null;
        }
        try {
            return fVar.f7668m;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ Method e(f fVar) {
        if (m4.a.c(f.class)) {
            return null;
        }
        try {
            return fVar.f7667l;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ Map f() {
        if (m4.a.c(f.class)) {
            return null;
        }
        try {
            return f7653u;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ f g() {
        if (m4.a.c(f.class)) {
            return null;
        }
        try {
            return f7651s;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ Class h(f fVar) {
        if (m4.a.c(f.class)) {
            return null;
        }
        try {
            return fVar.f7661f;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ Class i(f fVar) {
        if (m4.a.c(f.class)) {
            return null;
        }
        try {
            return fVar.f7660e;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ Map j() {
        if (m4.a.c(f.class)) {
            return null;
        }
        try {
            return f7655w;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ Map k() {
        if (m4.a.c(f.class)) {
            return null;
        }
        try {
            return f7654v;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ String l() {
        if (m4.a.c(f.class)) {
            return null;
        }
        try {
            return f7650r;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ AtomicBoolean m() {
        if (m4.a.c(f.class)) {
            return null;
        }
        try {
            return f7652t;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ void n(f fVar, InAppPurchaseUtils.IAPProductType iAPProductType, List list, Runnable runnable) {
        if (m4.a.c(f.class)) {
            return;
        }
        try {
            fVar.s(iAPProductType, list, runnable);
        } catch (Throwable th) {
            m4.a.b(th, f.class);
        }
    }

    public static final /* synthetic */ void o(f fVar) {
        if (m4.a.c(f.class)) {
            return;
        }
        try {
            f7651s = fVar;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
        }
    }

    private final void p(Runnable runnable) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (f7652t.get()) {
                runnable.run();
            } else {
                u(runnable);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(f this$0, InAppPurchaseUtils.IAPProductType productType, Runnable completionHandler) {
        if (m4.a.c(f.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(this$0, "this$0");
            kotlin.jvm.internal.k.f(productType, "$productType");
            kotlin.jvm.internal.k.f(completionHandler, "$completionHandler");
            InAppPurchaseUtils.e(this$0.f7657b, this$0.f7670o, this$0.q(), productType.b(), Proxy.newProxyInstance(this$0.f7663h.getClassLoader(), new Class[]{this$0.f7663h}, new c(this$0, productType, completionHandler)));
        } catch (Throwable th) {
            m4.a.b(th, f.class);
        }
    }

    private final void s(final InAppPurchaseUtils.IAPProductType iAPProductType, final List list, final Runnable runnable) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            p(new Runnable() { // from class: y3.k
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.iap.f.t(this.f18651a, runnable, iAPProductType, list);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(f this$0, Runnable completionHandler, InAppPurchaseUtils.IAPProductType skuType, List skuIDs) {
        if (m4.a.c(f.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(this$0, "this$0");
            kotlin.jvm.internal.k.f(completionHandler, "$completionHandler");
            kotlin.jvm.internal.k.f(skuType, "$skuType");
            kotlin.jvm.internal.k.f(skuIDs, "$skuIDs");
            Object objNewProxyInstance = Proxy.newProxyInstance(this$0.f7662g.getClassLoader(), new Class[]{this$0.f7662g}, new e(this$0, completionHandler));
            InAppPurchaseUtils.e(this$0.f7657b, this$0.f7669n, this$0.q(), this$0.f7671p.c(skuType, skuIDs), objNewProxyInstance);
        } catch (Throwable th) {
            m4.a.b(th, f.class);
        }
    }

    private final void u(Runnable runnable) {
        Method methodD;
        if (m4.a.c(this)) {
            return;
        }
        try {
            Class clsA = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClientStateListener");
            if (clsA == null || (methodD = InAppPurchaseUtils.d(this.f7657b, "startConnection", clsA)) == null) {
                return;
            }
            InAppPurchaseUtils.e(this.f7657b, methodD, q(), Proxy.newProxyInstance(clsA.getClassLoader(), new Class[]{clsA}, new a(runnable)));
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @Override // com.facebook.appevents.iap.e
    public void a(final InAppPurchaseUtils.IAPProductType productType, final Runnable completionHandler) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(productType, "productType");
            kotlin.jvm.internal.k.f(completionHandler, "completionHandler");
            p(new Runnable() { // from class: y3.j
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.iap.f.r(this.f18648a, productType, completionHandler);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public Object q() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return this.f7656a;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private f(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, k kVar) {
        this.f7656a = obj;
        this.f7657b = cls;
        this.f7658c = cls2;
        this.f7659d = cls3;
        this.f7660e = cls4;
        this.f7661f = cls5;
        this.f7662g = cls6;
        this.f7663h = cls7;
        this.f7664i = method;
        this.f7665j = method2;
        this.f7666k = method3;
        this.f7667l = method4;
        this.f7668m = method5;
        this.f7669n = method6;
        this.f7670o = method7;
        this.f7671p = kVar;
    }
}
