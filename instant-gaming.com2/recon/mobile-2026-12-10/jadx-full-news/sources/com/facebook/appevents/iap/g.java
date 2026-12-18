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
import kotlin.text.Regex;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements e {
    private static g Q;
    private final Method A;
    private final Method B;
    private final Method C;
    private final Method D;
    private final Method E;
    private final Method F;
    private final Method G;
    private final Method H;
    private final Method I;
    private final Method J;
    private final Method K;
    private final Method L;
    private final Method M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f7679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f7680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f7681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f7682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f7683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f7684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f7685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Class f7686i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class f7687j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Class f7688k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Class f7689l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Class f7690m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Class f7691n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Class f7692o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Class f7693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Class f7694q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Class f7695r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Method f7696s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Method f7697t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Method f7698u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Method f7699v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Method f7700w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Method f7701x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Method f7702y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Method f7703z;
    public static final a N = new a(null);
    private static final String O = g.class.getCanonicalName();
    private static final AtomicBoolean P = new AtomicBoolean(false);
    private static final Map R = new ConcurrentHashMap();
    private static final Map S = new ConcurrentHashMap();
    private static final Map T = new ConcurrentHashMap();
    private static final Map U = new ConcurrentHashMap();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements InvocationHandler {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final Object a(Context context, Class cls, Class cls2, Class cls3) {
            Object objE;
            Method methodD = InAppPurchaseUtils.d(cls, "newBuilder", Context.class);
            Method methodD2 = InAppPurchaseUtils.d(cls2, "setListener", cls3);
            Method methodD3 = InAppPurchaseUtils.d(cls2, "enablePendingPurchases", new Class[0]);
            Method methodD4 = InAppPurchaseUtils.d(cls2, "build", new Class[0]);
            if (methodD4 == null || methodD2 == null || methodD == null || methodD3 == null || (objE = InAppPurchaseUtils.e(cls2, methodD2, InAppPurchaseUtils.e(cls, methodD, null, context), Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, this))) == null) {
                return null;
            }
            return InAppPurchaseUtils.e(cls2, methodD4, InAppPurchaseUtils.e(cls2, methodD3, objE, new Object[0]), new Object[0]);
        }

        private final g b(Context context) {
            Class clsA = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClient");
            Class clsA2 = InAppPurchaseUtils.a("com.android.billingclient.api.Purchase");
            Class clsA3 = InAppPurchaseUtils.a("com.android.billingclient.api.ProductDetails");
            Class clsA4 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchaseHistoryRecord");
            Class clsA5 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams$Product");
            Class clsA6 = InAppPurchaseUtils.a("com.android.billingclient.api.BillingResult");
            Class clsA7 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams");
            Class clsA8 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryPurchaseHistoryParams");
            Class clsA9 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryPurchasesParams");
            Class clsA10 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams$Builder");
            Class clsA11 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryPurchaseHistoryParams$Builder");
            Class clsA12 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryPurchasesParams$Builder");
            Class clsA13 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams$Product$Builder");
            Class clsA14 = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClient$Builder");
            Class clsA15 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchasesUpdatedListener");
            Class clsA16 = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClientStateListener");
            Class clsA17 = InAppPurchaseUtils.a("com.android.billingclient.api.ProductDetailsResponseListener");
            Class clsA18 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchasesResponseListener");
            Class clsA19 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchaseHistoryResponseListener");
            if (clsA == null || clsA2 == null || clsA3 == null || clsA4 == null || clsA5 == null || clsA6 == null || clsA7 == null || clsA8 == null || clsA9 == null || clsA10 == null || clsA11 == null || clsA12 == null || clsA13 == null || clsA14 == null || clsA15 == null || clsA16 == null || clsA17 == null || clsA18 == null || clsA19 == null) {
                g.j();
                return null;
            }
            Method methodD = InAppPurchaseUtils.d(clsA, "queryPurchasesAsync", clsA9, clsA18);
            Method methodD2 = InAppPurchaseUtils.d(clsA9, "newBuilder", new Class[0]);
            Method methodD3 = InAppPurchaseUtils.d(clsA12, "build", new Class[0]);
            Method methodD4 = InAppPurchaseUtils.d(clsA12, "setProductType", String.class);
            Method methodD5 = InAppPurchaseUtils.d(clsA2, "getOriginalJson", new Class[0]);
            Method methodD6 = InAppPurchaseUtils.d(clsA, "queryPurchaseHistoryAsync", clsA8, clsA19);
            Method methodD7 = InAppPurchaseUtils.d(clsA8, "newBuilder", new Class[0]);
            Method methodD8 = InAppPurchaseUtils.d(clsA11, "build", new Class[0]);
            Method methodD9 = InAppPurchaseUtils.d(clsA11, "setProductType", String.class);
            Method methodD10 = InAppPurchaseUtils.d(clsA4, "getOriginalJson", new Class[0]);
            Method methodD11 = InAppPurchaseUtils.d(clsA, "queryProductDetailsAsync", clsA7, clsA17);
            Method methodD12 = InAppPurchaseUtils.d(clsA7, "newBuilder", new Class[0]);
            Method methodD13 = InAppPurchaseUtils.d(clsA10, "build", new Class[0]);
            Method methodD14 = InAppPurchaseUtils.d(clsA10, "setProductList", List.class);
            Method methodD15 = InAppPurchaseUtils.d(clsA5, "newBuilder", new Class[0]);
            Method methodD16 = InAppPurchaseUtils.d(clsA13, "build", new Class[0]);
            Method methodD17 = InAppPurchaseUtils.d(clsA13, "setProductId", String.class);
            Method methodD18 = InAppPurchaseUtils.d(clsA13, "setProductType", String.class);
            Method methodD19 = InAppPurchaseUtils.d(clsA3, "toString", new Class[0]);
            Method methodD20 = InAppPurchaseUtils.d(clsA, "startConnection", clsA16);
            Method methodD21 = InAppPurchaseUtils.d(clsA6, "getResponseCode", new Class[0]);
            if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || methodD5 == null || methodD6 == null || methodD7 == null || methodD8 == null || methodD9 == null || methodD10 == null || methodD11 == null || methodD12 == null || methodD13 == null || methodD14 == null || methodD15 == null || methodD16 == null || methodD17 == null || methodD18 == null || methodD19 == null || methodD20 == null || methodD21 == null) {
                g.j();
                return null;
            }
            Object objA = a(context, clsA, clsA14, clsA15);
            if (objA == null) {
                g.j();
                return null;
            }
            g.q(new g(objA, clsA, clsA2, clsA3, clsA4, clsA5, clsA6, clsA7, clsA8, clsA9, clsA10, clsA11, clsA12, clsA13, clsA16, clsA17, clsA18, clsA19, methodD, methodD2, methodD3, methodD4, methodD5, methodD6, methodD7, methodD8, methodD9, methodD10, methodD11, methodD12, methodD13, methodD14, methodD15, methodD16, methodD17, methodD18, methodD19, methodD20, methodD21, null));
            return g.f();
        }

        public final Map c() {
            return g.e();
        }

        public final synchronized g d(Context context) {
            g gVarF;
            kotlin.jvm.internal.k.f(context, "context");
            gVarF = g.f();
            if (gVarF == null) {
                gVarF = b(context);
            }
            return gVarF;
        }

        public final Map e() {
            return g.g();
        }

        public final Map f() {
            return g.h();
        }

        public final Map g() {
            return g.i();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            kotlin.jvm.internal.k.f(proxy, "proxy");
            kotlin.jvm.internal.k.f(m10, "m");
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class b implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object[] f7704a;

        public b(Object[] objArr) {
            this.f7704a = objArr;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            kotlin.jvm.internal.k.f(proxy, "proxy");
            kotlin.jvm.internal.k.f(m10, "m");
            String name = m10.getName();
            if (name == null) {
                return null;
            }
            switch (name.hashCode()) {
                case -1642587947:
                    if (name.equals("onPurchaseHistoryResponse")) {
                        g.n(g.this, this.f7704a, objArr);
                        break;
                    }
                    break;
                case -1599362358:
                    if (name.equals("onQueryPurchasesResponse")) {
                        g.p(g.this, this.f7704a, objArr);
                        break;
                    }
                    break;
                case -79406125:
                    if (name.equals("onBillingSetupFinished")) {
                        g.l(g.this, this.f7704a, objArr);
                        break;
                    }
                    break;
                case 1227540564:
                    if (name.equals("onBillingServiceDisconnected")) {
                        g.k(g.this, this.f7704a, objArr);
                        break;
                    }
                    break;
                case 1940131955:
                    if (name.equals("onProductDetailsResponse")) {
                        g.m(g.this, this.f7704a, objArr);
                        break;
                    }
                    break;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class c implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f7706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f7707b;

        public c(g gVar, Runnable completionHandler) {
            kotlin.jvm.internal.k.f(completionHandler, "completionHandler");
            this.f7707b = gVar;
            this.f7706a = completionHandler;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            kotlin.jvm.internal.k.f(proxy, "proxy");
            kotlin.jvm.internal.k.f(m10, "m");
            if (!kotlin.jvm.internal.k.a(m10.getName(), "onQueryPurchasesResponse")) {
                return null;
            }
            g.o(this.f7707b, this.f7706a, objArr);
            return null;
        }
    }

    public /* synthetic */ g(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Class cls14, Class cls15, Class cls16, Class cls17, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17, Method method18, Method method19, Method method20, Method method21, kotlin.jvm.internal.f fVar) {
        this(obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, cls8, cls9, cls10, cls11, cls12, cls13, cls14, cls15, cls16, cls17, method, method2, method3, method4, method5, method6, method7, method8, method9, method10, method11, method12, method13, method14, method15, method16, method17, method18, method19, method20, method21);
    }

    private final void A(Object[] objArr, Object[] objArr2) {
        Object objH;
        if (m4.a.c(this)) {
            return;
        }
        if (objArr != null) {
            try {
                objH = kotlin.collections.e.H(objArr, 0);
            } catch (Throwable th) {
                m4.a.b(th, this);
                return;
            }
        } else {
            objH = null;
        }
        if (objH != null && (objH instanceof InAppPurchaseUtils.IAPProductType)) {
            Object objH2 = kotlin.collections.e.H(objArr, 1);
            if (objH2 instanceof Runnable) {
                Object objH3 = objArr2 != null ? kotlin.collections.e.H(objArr2, 1) : null;
                if (objH3 != null && (objH3 instanceof List)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((List) objH3).iterator();
                    while (it.hasNext()) {
                        try {
                            Object objE = InAppPurchaseUtils.e(this.f7682e, this.B, it.next(), new Object[0]);
                            String str = objE instanceof String ? (String) objE : null;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                String str2 = (String) U.get(jSONObject.optString("purchaseToken"));
                                if (str2 != null && !jSONObject.has("orderId")) {
                                    jSONObject.put("orderId", str2);
                                }
                                if (jSONObject.has("productId")) {
                                    String productId = jSONObject.getString("productId");
                                    if (!T.containsKey(productId)) {
                                        kotlin.jvm.internal.k.e(productId, "productId");
                                        arrayList.add(productId);
                                    }
                                    if (objH == InAppPurchaseUtils.IAPProductType.INAPP) {
                                        Map map = R;
                                        kotlin.jvm.internal.k.e(productId, "productId");
                                        map.put(productId, jSONObject);
                                    } else {
                                        Map map2 = S;
                                        kotlin.jvm.internal.k.e(productId, "productId");
                                        map2.put(productId, jSONObject);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (arrayList.isEmpty()) {
                        ((Runnable) objH2).run();
                    } else {
                        D((InAppPurchaseUtils.IAPProductType) objH, arrayList, (Runnable) objH2);
                    }
                }
            }
        }
    }

    private final void B(Runnable runnable, Object[] objArr) {
        Object objH;
        if (m4.a.c(this)) {
            return;
        }
        if (objArr != null) {
            try {
                objH = kotlin.collections.e.H(objArr, 1);
            } catch (Throwable th) {
                m4.a.b(th, this);
                return;
            }
        } else {
            objH = null;
        }
        if (objH instanceof List) {
            Iterator it = ((List) objH).iterator();
            while (it.hasNext()) {
                try {
                    Object objE = InAppPurchaseUtils.e(this.f7680c, this.f7700w, it.next(), new Object[0]);
                    String str = objE instanceof String ? (String) objE : null;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        String purchaseToken = jSONObject.optString("purchaseToken");
                        String orderId = jSONObject.optString("orderId");
                        kotlin.jvm.internal.k.e(purchaseToken, "purchaseToken");
                        if (purchaseToken.length() > 0) {
                            kotlin.jvm.internal.k.e(orderId, "orderId");
                            if (orderId.length() > 0) {
                                U.put(purchaseToken, orderId);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        runnable.run();
    }

    private final void C(Object[] objArr, Object[] objArr2) {
        Object objH;
        if (m4.a.c(this)) {
            return;
        }
        if (objArr != null) {
            try {
                objH = kotlin.collections.e.H(objArr, 0);
            } catch (Throwable th) {
                m4.a.b(th, this);
                return;
            }
        } else {
            objH = null;
        }
        if (objH != null && (objH instanceof InAppPurchaseUtils.IAPProductType)) {
            Object objH2 = kotlin.collections.e.H(objArr, 1);
            if (objH2 instanceof Runnable) {
                Object objH3 = objArr2 != null ? kotlin.collections.e.H(objArr2, 1) : null;
                if (objH3 != null && (objH3 instanceof List)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((List) objH3).iterator();
                    while (it.hasNext()) {
                        Object objE = InAppPurchaseUtils.e(this.f7680c, this.f7700w, it.next(), new Object[0]);
                        String str = objE instanceof String ? (String) objE : null;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            if (jSONObject.has("productId")) {
                                String productId = jSONObject.getString("productId");
                                if (!T.containsKey(productId)) {
                                    kotlin.jvm.internal.k.e(productId, "productId");
                                    arrayList.add(productId);
                                }
                                if (objH == InAppPurchaseUtils.IAPProductType.INAPP) {
                                    Map map = R;
                                    kotlin.jvm.internal.k.e(productId, "productId");
                                    map.put(productId, jSONObject);
                                } else {
                                    Map map2 = S;
                                    kotlin.jvm.internal.k.e(productId, "productId");
                                    map2.put(productId, jSONObject);
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        ((Runnable) objH2).run();
                    } else {
                        D((InAppPurchaseUtils.IAPProductType) objH, arrayList, (Runnable) objH2);
                    }
                }
            }
        }
    }

    private final void D(final InAppPurchaseUtils.IAPProductType iAPProductType, final List list, final Runnable runnable) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            r(new Runnable() { // from class: y3.n
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.iap.g.E(this.f18661a, runnable, iAPProductType, list);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(g this$0, Runnable completionHandler, InAppPurchaseUtils.IAPProductType productType, List productIds) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(this$0, "this$0");
            kotlin.jvm.internal.k.f(completionHandler, "$completionHandler");
            kotlin.jvm.internal.k.f(productType, "$productType");
            kotlin.jvm.internal.k.f(productIds, "$productIds");
            Object objNewProxyInstance = Proxy.newProxyInstance(this$0.f7693p.getClassLoader(), new Class[]{this$0.f7693p}, this$0.new b(new Object[]{completionHandler}));
            Object objU = this$0.u(productType, productIds);
            if (objU != null) {
                InAppPurchaseUtils.e(this$0.f7679b, this$0.C, this$0.s(), objU, objNewProxyInstance);
            }
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(g this$0, InAppPurchaseUtils.IAPProductType productType, Runnable completionHandler) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(this$0, "this$0");
            kotlin.jvm.internal.k.f(productType, "$productType");
            kotlin.jvm.internal.k.f(completionHandler, "$completionHandler");
            InAppPurchaseUtils.e(this$0.f7679b, this$0.f7701x, this$0.s(), this$0.v(productType), Proxy.newProxyInstance(this$0.f7695r.getClassLoader(), new Class[]{this$0.f7695r}, this$0.new b(new Object[]{productType, completionHandler})));
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(g this$0, Runnable completionHandler, InAppPurchaseUtils.IAPProductType productType) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(this$0, "this$0");
            kotlin.jvm.internal.k.f(completionHandler, "$completionHandler");
            kotlin.jvm.internal.k.f(productType, "$productType");
            InAppPurchaseUtils.e(this$0.f7679b, this$0.f7696s, this$0.s(), this$0.w(productType), Proxy.newProxyInstance(this$0.f7694q.getClassLoader(), new Class[]{this$0.f7694q}, new c(this$0, completionHandler)));
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    private final void I(Runnable runnable) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            InAppPurchaseUtils.e(this.f7679b, this.L, s(), Proxy.newProxyInstance(this.f7692o.getClassLoader(), new Class[]{this.f7692o}, new b(new Object[]{runnable})));
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final /* synthetic */ Map e() {
        if (m4.a.c(g.class)) {
            return null;
        }
        try {
            return R;
        } catch (Throwable th) {
            m4.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ g f() {
        if (m4.a.c(g.class)) {
            return null;
        }
        try {
            return Q;
        } catch (Throwable th) {
            m4.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ Map g() {
        if (m4.a.c(g.class)) {
            return null;
        }
        try {
            return T;
        } catch (Throwable th) {
            m4.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ Map h() {
        if (m4.a.c(g.class)) {
            return null;
        }
        try {
            return U;
        } catch (Throwable th) {
            m4.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ Map i() {
        if (m4.a.c(g.class)) {
            return null;
        }
        try {
            return S;
        } catch (Throwable th) {
            m4.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ String j() {
        if (m4.a.c(g.class)) {
            return null;
        }
        try {
            return O;
        } catch (Throwable th) {
            m4.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ void k(g gVar, Object[] objArr, Object[] objArr2) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            gVar.x(objArr, objArr2);
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    public static final /* synthetic */ void l(g gVar, Object[] objArr, Object[] objArr2) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            gVar.y(objArr, objArr2);
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    public static final /* synthetic */ void m(g gVar, Object[] objArr, Object[] objArr2) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            gVar.z(objArr, objArr2);
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    public static final /* synthetic */ void n(g gVar, Object[] objArr, Object[] objArr2) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            gVar.A(objArr, objArr2);
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    public static final /* synthetic */ void o(g gVar, Runnable runnable, Object[] objArr) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            gVar.B(runnable, objArr);
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    public static final /* synthetic */ void p(g gVar, Object[] objArr, Object[] objArr2) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            gVar.C(objArr, objArr2);
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    public static final /* synthetic */ void q(g gVar) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            Q = gVar;
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    private final void r(Runnable runnable) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (P.get()) {
                runnable.run();
            } else {
                I(runnable);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final Object u(InAppPurchaseUtils.IAPProductType iAPProductType, List list) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            if (list.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Object objE = InAppPurchaseUtils.e(this.f7691n, this.H, InAppPurchaseUtils.e(this.f7691n, this.J, InAppPurchaseUtils.e(this.f7691n, this.I, InAppPurchaseUtils.e(this.f7683f, this.G, null, new Object[0]), str), iAPProductType.b()), new Object[0]);
                if (objE != null) {
                    arrayList.add(objE);
                }
            }
            return InAppPurchaseUtils.e(this.f7688k, this.E, InAppPurchaseUtils.e(this.f7688k, this.F, InAppPurchaseUtils.e(this.f7685h, this.D, null, new Object[0]), arrayList), new Object[0]);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final Object v(InAppPurchaseUtils.IAPProductType iAPProductType) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return InAppPurchaseUtils.e(this.f7689l, this.f7703z, InAppPurchaseUtils.e(this.f7689l, this.A, InAppPurchaseUtils.e(this.f7686i, this.f7702y, null, new Object[0]), iAPProductType.b()), new Object[0]);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final Object w(InAppPurchaseUtils.IAPProductType iAPProductType) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            Object objE = InAppPurchaseUtils.e(this.f7687j, this.f7697t, null, new Object[0]);
            if (objE == null) {
                return null;
            }
            return InAppPurchaseUtils.e(this.f7690m, this.f7698u, InAppPurchaseUtils.e(this.f7690m, this.f7699v, objE, iAPProductType.b()), new Object[0]);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final void x(Object[] objArr, Object[] objArr2) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            P.set(false);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void y(Object[] objArr, Object[] objArr2) {
        Runnable runnable;
        if (m4.a.c(this) || objArr2 == null) {
            return;
        }
        try {
            if (objArr2.length == 0) {
                return;
            }
            if (kotlin.jvm.internal.k.a(InAppPurchaseUtils.e(this.f7684g, this.M, objArr2[0], new Object[0]), 0)) {
                P.set(true);
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[0];
                    if (!(obj instanceof Runnable) || (runnable = (Runnable) obj) == null) {
                        return;
                    }
                    runnable.run();
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void z(Object[] objArr, Object[] objArr2) {
        Object objH;
        String strT;
        if (m4.a.c(this)) {
            return;
        }
        if (objArr != null) {
            try {
                objH = kotlin.collections.e.H(objArr, 0);
            } catch (Throwable th) {
                m4.a.b(th, this);
                return;
            }
        } else {
            objH = null;
        }
        Object objH2 = objArr2 != null ? kotlin.collections.e.H(objArr2, 1) : null;
        if (objH2 != null && (objH2 instanceof List)) {
            Iterator it = ((List) objH2).iterator();
            while (it.hasNext()) {
                try {
                    Object objE = InAppPurchaseUtils.e(this.f7681d, this.K, it.next(), new Object[0]);
                    String str = objE instanceof String ? (String) objE : null;
                    if (str != null && (strT = t(str)) != null) {
                        JSONObject jSONObject = new JSONObject(strT);
                        if (jSONObject.has("productId")) {
                            String productId = jSONObject.getString("productId");
                            Map map = T;
                            kotlin.jvm.internal.k.e(productId, "productId");
                            map.put(productId, jSONObject);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (objH == null || !(objH instanceof Runnable)) {
                return;
            }
            ((Runnable) objH).run();
        }
    }

    public final void G(final InAppPurchaseUtils.IAPProductType productType, final Runnable completionHandler) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(productType, "productType");
            kotlin.jvm.internal.k.f(completionHandler, "completionHandler");
            r(new Runnable() { // from class: y3.l
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.iap.g.H(this.f18655a, completionHandler, productType);
                }
            });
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
            r(new Runnable() { // from class: y3.m
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.iap.g.F(this.f18658a, productType, completionHandler);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public Object s() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return this.f7678a;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final String t(String productDetailsString) {
        List listA;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(productDetailsString, "productDetailsString");
            u8.d dVarB = Regex.b(new Regex("jsonString='(.*?)'"), productDetailsString, 0, 2, null);
            if (dVarB == null || (listA = dVarB.a()) == null) {
                return null;
            }
            return (String) kotlin.collections.k.P(listA, 1);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private g(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Class cls14, Class cls15, Class cls16, Class cls17, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17, Method method18, Method method19, Method method20, Method method21) {
        this.f7678a = obj;
        this.f7679b = cls;
        this.f7680c = cls2;
        this.f7681d = cls3;
        this.f7682e = cls4;
        this.f7683f = cls5;
        this.f7684g = cls6;
        this.f7685h = cls7;
        this.f7686i = cls8;
        this.f7687j = cls9;
        this.f7688k = cls10;
        this.f7689l = cls11;
        this.f7690m = cls12;
        this.f7691n = cls13;
        this.f7692o = cls14;
        this.f7693p = cls15;
        this.f7694q = cls16;
        this.f7695r = cls17;
        this.f7696s = method;
        this.f7697t = method2;
        this.f7698u = method3;
        this.f7699v = method4;
        this.f7700w = method5;
        this.f7701x = method6;
        this.f7702y = method7;
        this.f7703z = method8;
        this.A = method9;
        this.B = method10;
        this.C = method11;
        this.D = method12;
        this.E = method13;
        this.F = method14;
        this.G = method15;
        this.H = method16;
        this.I = method17;
        this.J = method18;
        this.K = method19;
        this.L = method20;
        this.M = method21;
    }
}
