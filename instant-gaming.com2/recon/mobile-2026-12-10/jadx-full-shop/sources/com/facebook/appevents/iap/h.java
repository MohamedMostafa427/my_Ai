package com.facebook.appevents.iap;

import android.content.Context;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.w;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.o;
import m8.p;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements com.facebook.appevents.iap.e {
    private static volatile h H;
    private static volatile p J;
    private final Method A;
    private final Method B;
    private final Method C;
    private final Method D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f7722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f7723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f7724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f7725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f7726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f7727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f7728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Class f7729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class f7730j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Class f7731k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Class f7732l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Class f7733m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Class f7734n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Method f7735o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Method f7736p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Method f7737q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Method f7738r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Method f7739s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Method f7740t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Method f7741u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Method f7742v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Method f7743w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Method f7744x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Method f7745y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Method f7746z;
    public static final a E = new a(null);
    private static final String F = h.class.getCanonicalName();
    private static final AtomicBoolean G = new AtomicBoolean(false);
    private static final Object I = new Object();
    private static final Map K = new ConcurrentHashMap();
    private static final Map L = new ConcurrentHashMap();
    private static final Map M = new ConcurrentHashMap();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements InvocationHandler {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final Object a(Context context, Class cls, Class cls2, Class cls3, Class cls4, Class cls5) {
            Object objE;
            Object objE2;
            Object objE3;
            Object objE4;
            Object objE5;
            Object objE6;
            Method methodD = InAppPurchaseUtils.d(cls, "newBuilder", Context.class);
            Method methodD2 = InAppPurchaseUtils.d(cls2, "setListener", cls3);
            Method methodD3 = InAppPurchaseUtils.d(cls2, "enablePendingPurchases", cls4);
            Method methodD4 = InAppPurchaseUtils.d(cls2, "build", new Class[0]);
            Method methodD5 = InAppPurchaseUtils.d(cls4, "newBuilder", new Class[0]);
            Method methodD6 = InAppPurchaseUtils.d(cls5, "enableOneTimeProducts", new Class[0]);
            Method methodD7 = InAppPurchaseUtils.d(cls5, "build", new Class[0]);
            if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || methodD5 == null || methodD6 == null || methodD7 == null || (objE = InAppPurchaseUtils.e(cls, methodD, null, context)) == null || (objE2 = InAppPurchaseUtils.e(cls2, methodD2, objE, Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, this))) == null || (objE3 = InAppPurchaseUtils.e(cls4, methodD5, null, new Object[0])) == null || (objE4 = InAppPurchaseUtils.e(cls5, methodD6, objE3, new Object[0])) == null || (objE5 = InAppPurchaseUtils.e(cls5, methodD7, objE4, new Object[0])) == null || (objE6 = InAppPurchaseUtils.e(cls2, methodD3, objE2, objE5)) == null) {
                return null;
            }
            return InAppPurchaseUtils.e(cls2, methodD4, objE6, new Object[0]);
        }

        private final h b(Context context) {
            Class clsA = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClient");
            Class clsA2 = InAppPurchaseUtils.a("com.android.billingclient.api.Purchase");
            Class clsA3 = InAppPurchaseUtils.a("com.android.billingclient.api.ProductDetails");
            Class clsA4 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams$Product");
            Class clsA5 = InAppPurchaseUtils.a("com.android.billingclient.api.BillingResult");
            Class clsA6 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams");
            Class clsA7 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryPurchasesParams");
            Class clsA8 = InAppPurchaseUtils.a("com.android.billingclient.api.PendingPurchasesParams");
            Class clsA9 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams$Builder");
            Class clsA10 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryPurchasesParams$Builder");
            Class clsA11 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams$Product$Builder");
            Class clsA12 = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClient$Builder");
            Class clsA13 = InAppPurchaseUtils.a("com.android.billingclient.api.PendingPurchasesParams$Builder");
            Class clsA14 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchasesUpdatedListener");
            Class clsA15 = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClientStateListener");
            Class clsA16 = InAppPurchaseUtils.a("com.android.billingclient.api.ProductDetailsResponseListener");
            Class clsA17 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchasesResponseListener");
            if (clsA == null || clsA2 == null || clsA3 == null || clsA4 == null || clsA5 == null || clsA6 == null || clsA7 == null || clsA8 == null || clsA9 == null || clsA10 == null || clsA11 == null || clsA12 == null || clsA13 == null || clsA14 == null || clsA15 == null || clsA16 == null || clsA17 == null) {
                h.r();
                return null;
            }
            Method methodD = InAppPurchaseUtils.d(clsA, "queryPurchasesAsync", clsA7, clsA17);
            Method methodD2 = InAppPurchaseUtils.d(clsA7, "newBuilder", new Class[0]);
            Method methodD3 = InAppPurchaseUtils.d(clsA10, "build", new Class[0]);
            Method methodD4 = InAppPurchaseUtils.d(clsA10, "setProductType", String.class);
            Method methodD5 = InAppPurchaseUtils.d(clsA2, "getOriginalJson", new Class[0]);
            Method methodD6 = InAppPurchaseUtils.d(clsA, "queryProductDetailsAsync", clsA6, clsA16);
            Method methodD7 = InAppPurchaseUtils.d(clsA6, "newBuilder", new Class[0]);
            Method methodD8 = InAppPurchaseUtils.d(clsA9, "build", new Class[0]);
            Method methodD9 = InAppPurchaseUtils.d(clsA9, "setProductList", List.class);
            Method methodD10 = InAppPurchaseUtils.d(clsA4, "newBuilder", new Class[0]);
            Method methodD11 = InAppPurchaseUtils.d(clsA11, "build", new Class[0]);
            Method methodD12 = InAppPurchaseUtils.d(clsA11, "setProductId", String.class);
            Method methodD13 = InAppPurchaseUtils.d(clsA11, "setProductType", String.class);
            Method methodD14 = InAppPurchaseUtils.d(clsA3, "toString", new Class[0]);
            Method methodD15 = InAppPurchaseUtils.d(clsA, "startConnection", clsA15);
            Method methodD16 = InAppPurchaseUtils.d(clsA5, "getResponseCode", new Class[0]);
            if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || methodD5 == null || methodD6 == null || methodD7 == null || methodD8 == null || methodD9 == null || methodD10 == null || methodD11 == null || methodD12 == null || methodD13 == null || methodD14 == null || methodD15 == null || methodD16 == null) {
                h.r();
                return null;
            }
            Object objA = a(context, clsA, clsA12, clsA14, clsA8, clsA13);
            if (objA == null) {
                h.r();
                return null;
            }
            h.w(new h(objA, clsA, clsA2, clsA3, clsA4, clsA5, clsA6, clsA7, clsA9, clsA10, clsA11, clsA15, clsA16, clsA17, methodD, methodD2, methodD3, methodD4, methodD5, methodD6, methodD7, methodD8, methodD9, methodD10, methodD11, methodD12, methodD13, methodD14, methodD15, methodD16, null));
            return h.k();
        }

        private final void h(Object[] objArr) {
            Object objH;
            h hVarK = h.k();
            if (hVarK == null || objArr == null || (objH = kotlin.collections.e.H(objArr, 0)) == null) {
                return;
            }
            Object objH2 = kotlin.collections.e.H(objArr, 1);
            List list = objH2 instanceof List ? (List) objH2 : null;
            if (list == null) {
                return;
            }
            Object objE = InAppPurchaseUtils.e(h.h(hVarK), h.i(hVarK), objH, new Object[0]);
            Integer num = objE instanceof Integer ? (Integer) objE : null;
            if (num != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        Object objE2 = InAppPurchaseUtils.e(h.n(hVarK), h.o(hVarK), it.next(), new Object[0]);
                        String str = objE2 instanceof String ? (String) objE2 : null;
                        if (str != null) {
                            arrayList.add(new JSONObject(str));
                        }
                    } catch (Exception unused) {
                        h.r();
                    }
                }
                p pVarF = f();
                if (pVarF != null) {
                    pVarF.invoke(num, arrayList);
                }
            }
        }

        public final Map c() {
            return h.j();
        }

        public final h d(Context context) {
            h hVarK;
            kotlin.jvm.internal.j.f(context, "context");
            synchronized (h.l()) {
                hVarK = h.k();
                if (hVarK == null) {
                    hVarK = h.E.b(context);
                }
            }
            return hVarK;
        }

        public final Map e() {
            return h.m();
        }

        public final p f() {
            return h.p();
        }

        public final Map g() {
            return h.q();
        }

        public final void i(c result) {
            kotlin.jvm.internal.j.f(result, "result");
            e().putAll(result.a());
            (result.b() == InAppPurchaseUtils.IAPProductType.INAPP ? c() : g()).putAll(result.c());
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] objArr) {
            kotlin.jvm.internal.j.f(proxy, "proxy");
            kotlin.jvm.internal.j.f(method, "method");
            if (!kotlin.jvm.internal.j.a(method.getName(), "onPurchasesUpdated")) {
                return null;
            }
            h(objArr);
            return null;
        }

        public final void j(p pVar) {
            h.x(pVar);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class b implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object[] f7747a;

        public b(Object[] objArr) {
            this.f7747a = objArr;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] objArr) {
            kotlin.jvm.internal.j.f(proxy, "proxy");
            kotlin.jvm.internal.j.f(method, "method");
            String name = method.getName();
            if (name == null) {
                return null;
            }
            switch (name.hashCode()) {
                case -1599362358:
                    if (name.equals("onQueryPurchasesResponse")) {
                        h.v(h.this, this.f7747a, objArr);
                        break;
                    }
                    break;
                case -79406125:
                    if (name.equals("onBillingSetupFinished")) {
                        h.t(h.this, this.f7747a, objArr);
                        break;
                    }
                    break;
                case 1227540564:
                    if (name.equals("onBillingServiceDisconnected")) {
                        h.s(h.this);
                        break;
                    }
                    break;
                case 1940131955:
                    if (name.equals("onProductDetailsResponse")) {
                        h.u(h.this, this.f7747a, objArr);
                        break;
                    }
                    break;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface d {
        void a(c cVar);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface e {
        void a(boolean z10);
    }

    public /* synthetic */ h(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, kotlin.jvm.internal.f fVar) {
        this(obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, cls8, cls9, cls10, cls11, cls12, cls13, method, method2, method3, method4, method5, method6, method7, method8, method9, method10, method11, method12, method13, method14, method15, method16);
    }

    private final List B(JSONObject jSONObject) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productIds");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    String it = jSONArrayOptJSONArray.optString(i10);
                    kotlin.jvm.internal.j.e(it, "it");
                    if (it.length() <= 0) {
                        it = null;
                    }
                    if (it != null) {
                        arrayList.add(it);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                String it2 = jSONObject.optString("productId");
                kotlin.jvm.internal.j.e(it2, "it");
                if (it2.length() <= 0) {
                    it2 = null;
                }
                if (it2 != null) {
                    arrayList.add(it2);
                }
            }
            return kotlin.collections.k.G(arrayList);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final Object C(InAppPurchaseUtils.IAPProductType iAPProductType, List list) {
        Object objE;
        Object objE2;
        Object objE3;
        Object objE4;
        Object objE5;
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
                Object objE6 = InAppPurchaseUtils.e(this.f7725e, this.f7744x, null, new Object[0]);
                if (objE6 != null && (objE3 = InAppPurchaseUtils.e(this.f7731k, this.f7746z, objE6, str)) != null && (objE4 = InAppPurchaseUtils.e(this.f7731k, this.A, objE3, iAPProductType.b())) != null && (objE5 = InAppPurchaseUtils.e(this.f7731k, this.f7745y, objE4, new Object[0])) != null) {
                    arrayList.add(objE5);
                }
            }
            if (arrayList.isEmpty() || (objE = InAppPurchaseUtils.e(this.f7727g, this.f7741u, null, new Object[0])) == null || (objE2 = InAppPurchaseUtils.e(this.f7729i, this.f7743w, objE, arrayList)) == null) {
                return null;
            }
            return InAppPurchaseUtils.e(this.f7729i, this.f7742v, objE2, new Object[0]);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final Object D(InAppPurchaseUtils.IAPProductType iAPProductType) {
        Object objE;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            Object objE2 = InAppPurchaseUtils.e(this.f7728h, this.f7736p, null, new Object[0]);
            if (objE2 == null || (objE = InAppPurchaseUtils.e(this.f7730j, this.f7738r, objE2, iAPProductType.b())) == null) {
                return null;
            }
            return InAppPurchaseUtils.e(this.f7730j, this.f7737q, objE, new Object[0]);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final boolean E(Object[] objArr, String str) {
        Object objH;
        if (m4.a.c(this)) {
            return false;
        }
        Integer num = null;
        if (objArr != null) {
            try {
                objH = kotlin.collections.e.H(objArr, 0);
            } catch (Throwable th) {
                m4.a.b(th, this);
                return false;
            }
        } else {
            objH = null;
        }
        if (objH != null) {
            Object objE = InAppPurchaseUtils.e(this.f7726f, this.D, objH, new Object[0]);
            if (objE instanceof Integer) {
                num = (Integer) objE;
            }
        }
        return num != null && num.intValue() == 0;
    }

    private final void F() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            G.set(false);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void G(Object[] objArr, Object[] objArr2) {
        Object objH;
        Object objH2;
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
        Runnable runnable = objH instanceof Runnable ? (Runnable) objH : null;
        if (objArr2 != null && (objH2 = kotlin.collections.e.H(objArr2, 0)) != null) {
            Object objE = InAppPurchaseUtils.e(this.f7726f, this.D, objH2, new Object[0]);
            if (!kotlin.jvm.internal.j.a(objE, 0)) {
                Objects.toString(objE);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            }
            G.set(true);
            Object objH3 = objArr != null ? kotlin.collections.e.H(objArr, 0) : null;
            Runnable runnable2 = objH3 instanceof Runnable ? (Runnable) objH3 : null;
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    private final void H(Object[] objArr, Object[] objArr2) {
        Object objH;
        Object objH2;
        List list;
        String strA;
        if (m4.a.c(this)) {
            return;
        }
        boolean z10 = false;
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
        List list2 = objH instanceof List ? (List) objH : null;
        if (list2 == null) {
            return;
        }
        Object objH3 = kotlin.collections.e.H(objArr, 1);
        Map map = o.h(objH3) ? (Map) objH3 : null;
        if (map == null) {
            return;
        }
        Object objH4 = kotlin.collections.e.H(objArr, 2);
        e eVar = objH4 instanceof e ? (e) objH4 : null;
        if (eVar == null) {
            return;
        }
        if (!E(objArr2, "product details query")) {
            eVar.a(false);
            return;
        }
        if (objArr2 != null && (objH2 = kotlin.collections.e.H(objArr2, 1)) != null) {
            if (objH2 instanceof List) {
                list = (List) objH2;
            } else {
                try {
                    Object objInvoke = objH2.getClass().getMethod("getProductDetailsList", null).invoke(objH2, null);
                    list = objInvoke instanceof List ? (List) objInvoke : null;
                } catch (Exception unused) {
                }
            }
            if (list == null) {
                eVar.a(false);
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    Object objE = InAppPurchaseUtils.e(this.f7724d, this.B, it.next(), new Object[0]);
                    String str = objE instanceof String ? (String) objE : null;
                    if (str != null && (strA = A(str)) != null) {
                        JSONObject jSONObject = new JSONObject(strA);
                        if (jSONObject.has("productId")) {
                            String string = jSONObject.getString("productId");
                            kotlin.jvm.internal.j.e(string, "productDetailsJson.getString(PRODUCT_ID)");
                            map.put(string, jSONObject);
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                z10 = true;
            } else {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    if (!map.containsKey((String) obj2)) {
                    }
                }
                z10 = true;
            }
            eVar.a(z10);
            return;
        }
        eVar.a(false);
    }

    private final void I(Object[] objArr, Object[] objArr2) {
        Throwable th;
        Object objH;
        if (!m4.a.c(this)) {
            if (objArr != null) {
                try {
                    objH = kotlin.collections.e.H(objArr, 1);
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                objH = null;
            }
            try {
                d dVar = objH instanceof d ? (d) objH : null;
                if (dVar != null) {
                    Object objH2 = kotlin.collections.e.H(objArr, 0);
                    InAppPurchaseUtils.IAPProductType iAPProductType = objH2 instanceof InAppPurchaseUtils.IAPProductType ? (InAppPurchaseUtils.IAPProductType) objH2 : null;
                    if (iAPProductType == null) {
                        return;
                    }
                    Object objH3 = objArr2 != null ? kotlin.collections.e.H(objArr2, 1) : null;
                    List list = objH3 instanceof List ? (List) objH3 : null;
                    if (!E(objArr2, "purchases query")) {
                        dVar.a(new c(iAPProductType, false, null, null, 12, null));
                        return;
                    }
                    if (list == null) {
                        dVar.a(new c(iAPProductType, false, null, null, 12, null));
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        try {
                            Object objE = InAppPurchaseUtils.e(this.f7723c, this.f7739s, it.next(), new Object[0]);
                            String str = objE instanceof String ? (String) objE : null;
                            if (str != null) {
                                arrayList.add(new JSONObject(str));
                            }
                        } catch (Exception unused) {
                        }
                    }
                    final d dVar2 = dVar;
                    final InAppPurchaseUtils.IAPProductType iAPProductType2 = iAPProductType;
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    try {
                        K(iAPProductType2, arrayList, linkedHashMap, linkedHashMap2, new e() { // from class: y3.q
                            @Override // com.facebook.appevents.iap.h.e
                            public final void a(boolean z10) {
                                com.facebook.appevents.iap.h.J(dVar2, iAPProductType2, linkedHashMap, linkedHashMap2, z10);
                            }
                        });
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    th = th;
                    m4.a.b(th, this);
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(d completionHandler, InAppPurchaseUtils.IAPProductType iAPProductType, Map purchaseDetails, Map queryProductDetails, boolean z10) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(completionHandler, "$completionHandler");
            kotlin.jvm.internal.j.f(purchaseDetails, "$purchaseDetails");
            kotlin.jvm.internal.j.f(queryProductDetails, "$queryProductDetails");
            completionHandler.a(new c(iAPProductType, true, w.r(purchaseDetails), w.r(queryProductDetails)));
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(e completionHandler, Ref$BooleanRef mappedEveryPurchase, boolean z10) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(completionHandler, "$completionHandler");
            kotlin.jvm.internal.j.f(mappedEveryPurchase, "$mappedEveryPurchase");
            completionHandler.a(mappedEveryPurchase.element && z10);
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    private final void M(final InAppPurchaseUtils.IAPProductType iAPProductType, final List list, final Map map, final e eVar) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            try {
                y(new Runnable() { // from class: y3.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.facebook.appevents.iap.h.N(this.f18692a, iAPProductType, list, eVar, map);
                    }
                }, new Runnable() { // from class: y3.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.facebook.appevents.iap.h.O(eVar);
                    }
                });
            } catch (Throwable th) {
                th = th;
                m4.a.b(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(h this$0, InAppPurchaseUtils.IAPProductType productType, List productIds, e completionHandler, Map productDetailsTarget) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(this$0, "this$0");
            kotlin.jvm.internal.j.f(productType, "$productType");
            kotlin.jvm.internal.j.f(productIds, "$productIds");
            kotlin.jvm.internal.j.f(completionHandler, "$completionHandler");
            kotlin.jvm.internal.j.f(productDetailsTarget, "$productDetailsTarget");
            Object objC = this$0.C(productType, productIds);
            if (objC == null) {
                completionHandler.a(false);
            } else {
                InAppPurchaseUtils.e(this$0.f7722b, this$0.f7740t, this$0.z(), objC, Proxy.newProxyInstance(this$0.f7733m.getClassLoader(), new Class[]{this$0.f7733m}, this$0.new b(new Object[]{productIds, productDetailsTarget, completionHandler})));
            }
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(e completionHandler) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(completionHandler, "$completionHandler");
            completionHandler.a(false);
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(h this$0, InAppPurchaseUtils.IAPProductType productType, d completionHandler) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(this$0, "this$0");
            kotlin.jvm.internal.j.f(productType, "$productType");
            kotlin.jvm.internal.j.f(completionHandler, "$completionHandler");
            Object objD = this$0.D(productType);
            if (objD != null) {
                InAppPurchaseUtils.e(this$0.f7722b, this$0.f7735o, this$0.z(), objD, Proxy.newProxyInstance(this$0.f7734n.getClassLoader(), new Class[]{this$0.f7734n}, this$0.new b(new Object[]{productType, completionHandler})));
            } else {
                completionHandler.a(new c(productType, false, null, null, 12, null));
            }
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(d completionHandler, InAppPurchaseUtils.IAPProductType productType) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(completionHandler, "$completionHandler");
            kotlin.jvm.internal.j.f(productType, "$productType");
            completionHandler.a(new c(productType, false, null, null, 12, null));
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    private final void S(Runnable runnable, Runnable runnable2) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            InAppPurchaseUtils.e(this.f7722b, this.C, z(), Proxy.newProxyInstance(this.f7732l.getClassLoader(), new Class[]{this.f7732l}, new b(new Object[]{runnable, runnable2})));
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final /* synthetic */ Class h(h hVar) {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return hVar.f7726f;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Method i(h hVar) {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return hVar.D;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Map j() {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return K;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ h k() {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return H;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Object l() {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return I;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Map m() {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return M;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Class n(h hVar) {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return hVar.f7723c;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Method o(h hVar) {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return hVar.f7739s;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ p p() {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return J;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Map q() {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return L;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ String r() {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return F;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ void s(h hVar) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            hVar.F();
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    public static final /* synthetic */ void t(h hVar, Object[] objArr, Object[] objArr2) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            hVar.G(objArr, objArr2);
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    public static final /* synthetic */ void u(h hVar, Object[] objArr, Object[] objArr2) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            hVar.H(objArr, objArr2);
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    public static final /* synthetic */ void v(h hVar, Object[] objArr, Object[] objArr2) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            hVar.I(objArr, objArr2);
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    public static final /* synthetic */ void w(h hVar) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            H = hVar;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    public static final /* synthetic */ void x(p pVar) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            J = pVar;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    private final void y(Runnable runnable, Runnable runnable2) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (G.get()) {
                runnable.run();
            } else {
                S(runnable, runnable2);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final String A(String productDetailsString) {
        int i10;
        int iH0;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(productDetailsString, "productDetailsString");
            int iB0 = kotlin.text.f.b0(productDetailsString, "jsonString='", 0, false, 6, null);
            if (iB0 < 0 || (iH0 = kotlin.text.f.h0(productDetailsString, "', parsedJson=", 0, false, 6, null)) < (i10 = iB0 + 12)) {
                return null;
            }
            String strSubstring = productDetailsString.substring(i10, iH0);
            kotlin.jvm.internal.j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final void K(InAppPurchaseUtils.IAPProductType productType, List purchaseJsons, Map purchaseDetailsTarget, Map productDetailsTarget, final e completionHandler) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(productType, "productType");
            kotlin.jvm.internal.j.f(purchaseJsons, "purchaseJsons");
            kotlin.jvm.internal.j.f(purchaseDetailsTarget, "purchaseDetailsTarget");
            kotlin.jvm.internal.j.f(productDetailsTarget, "productDetailsTarget");
            kotlin.jvm.internal.j.f(completionHandler, "completionHandler");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.element = true;
            Iterator it = purchaseJsons.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = (JSONObject) it.next();
                List<String> listB = B(jSONObject);
                if (listB.isEmpty()) {
                    ref$BooleanRef.element = false;
                } else {
                    for (String str : listB) {
                        JSONObject normalizedPurchase = new JSONObject(jSONObject.toString()).put("productId", str);
                        JSONObject jSONObject2 = (JSONObject) M.get(str);
                        if (jSONObject2 == null) {
                            linkedHashSet.add(str);
                        } else {
                            productDetailsTarget.put(str, jSONObject2);
                        }
                        kotlin.jvm.internal.j.e(normalizedPurchase, "normalizedPurchase");
                        purchaseDetailsTarget.put(str, normalizedPurchase);
                    }
                }
            }
            if (linkedHashSet.isEmpty()) {
                completionHandler.a(ref$BooleanRef.element);
            } else {
                M(productType, kotlin.collections.k.k0(linkedHashSet), productDetailsTarget, new e() { // from class: y3.r
                    @Override // com.facebook.appevents.iap.h.e
                    public final void a(boolean z10) {
                        com.facebook.appevents.iap.h.L(completionHandler, ref$BooleanRef, z10);
                    }
                });
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void P(final InAppPurchaseUtils.IAPProductType productType, final d completionHandler) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(productType, "productType");
            kotlin.jvm.internal.j.f(completionHandler, "completionHandler");
            y(new Runnable() { // from class: y3.o
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.iap.h.Q(this.f18681a, productType, completionHandler);
                }
            }, new Runnable() { // from class: y3.p
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.iap.h.R(completionHandler, productType);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @Override // com.facebook.appevents.iap.e
    public void a(InAppPurchaseUtils.IAPProductType productType, Runnable completionHandler) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(productType, "productType");
            kotlin.jvm.internal.j.f(completionHandler, "completionHandler");
            completionHandler.run();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public Object z() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return this.f7721a;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private h(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16) {
        this.f7721a = obj;
        this.f7722b = cls;
        this.f7723c = cls2;
        this.f7724d = cls3;
        this.f7725e = cls4;
        this.f7726f = cls5;
        this.f7727g = cls6;
        this.f7728h = cls7;
        this.f7729i = cls8;
        this.f7730j = cls9;
        this.f7731k = cls10;
        this.f7732l = cls11;
        this.f7733m = cls12;
        this.f7734n = cls13;
        this.f7735o = method;
        this.f7736p = method2;
        this.f7737q = method3;
        this.f7738r = method4;
        this.f7739s = method5;
        this.f7740t = method6;
        this.f7741u = method7;
        this.f7742v = method8;
        this.f7743w = method9;
        this.f7744x = method10;
        this.f7745y = method11;
        this.f7746z = method12;
        this.A = method13;
        this.B = method14;
        this.C = method15;
        this.D = method16;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InAppPurchaseUtils.IAPProductType f7749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f7750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f7751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f7752d;

        public c(InAppPurchaseUtils.IAPProductType productType, boolean z10, Map purchaseDetails, Map productDetails) {
            kotlin.jvm.internal.j.f(productType, "productType");
            kotlin.jvm.internal.j.f(purchaseDetails, "purchaseDetails");
            kotlin.jvm.internal.j.f(productDetails, "productDetails");
            this.f7749a = productType;
            this.f7750b = z10;
            this.f7751c = purchaseDetails;
            this.f7752d = productDetails;
        }

        public final Map a() {
            return this.f7752d;
        }

        public final InAppPurchaseUtils.IAPProductType b() {
            return this.f7749a;
        }

        public final Map c() {
            return this.f7751c;
        }

        public final boolean d() {
            return this.f7750b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f7749a == cVar.f7749a && this.f7750b == cVar.f7750b && kotlin.jvm.internal.j.a(this.f7751c, cVar.f7751c) && kotlin.jvm.internal.j.a(this.f7752d, cVar.f7752d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public int hashCode() {
            int iHashCode = this.f7749a.hashCode() * 31;
            boolean z10 = this.f7750b;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            return ((((iHashCode + r10) * 31) + this.f7751c.hashCode()) * 31) + this.f7752d.hashCode();
        }

        public String toString() {
            return "PurchaseQueryResult(productType=" + this.f7749a + ", succeeded=" + this.f7750b + ", purchaseDetails=" + this.f7751c + ", productDetails=" + this.f7752d + ')';
        }

        public /* synthetic */ c(InAppPurchaseUtils.IAPProductType iAPProductType, boolean z10, Map map, Map map2, int i10, kotlin.jvm.internal.f fVar) {
            this(iAPProductType, z10, (i10 & 4) != 0 ? w.h() : map, (i10 & 8) != 0 ? w.h() : map2);
        }
    }
}
