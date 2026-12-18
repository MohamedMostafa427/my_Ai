package com.facebook.appevents.iap;

import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f7747g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static k f7748h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f7749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f7750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f7751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f7752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f7753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Method f7754f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final k a() {
            Class clsA = InAppPurchaseUtils.a("com.android.billingclient.api.SkuDetailsParams");
            Class clsA2 = InAppPurchaseUtils.a("com.android.billingclient.api.SkuDetailsParams$Builder");
            if (clsA == null || clsA2 == null) {
                return null;
            }
            Method methodD = InAppPurchaseUtils.d(clsA, "newBuilder", new Class[0]);
            Method methodD2 = InAppPurchaseUtils.d(clsA2, "setType", String.class);
            Method methodD3 = InAppPurchaseUtils.d(clsA2, "setSkusList", List.class);
            Method methodD4 = InAppPurchaseUtils.d(clsA2, "build", new Class[0]);
            if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null) {
                return null;
            }
            k.b(new k(clsA, clsA2, methodD, methodD2, methodD3, methodD4));
            return k.a();
        }

        public final synchronized k b() {
            k kVarA;
            kVarA = k.a();
            if (kVarA == null) {
                kVarA = a();
            }
            return kVarA;
        }

        private a() {
        }
    }

    public k(Class skuDetailsParamsClazz, Class builderClazz, Method newBuilderMethod, Method setTypeMethod, Method setSkusListMethod, Method buildMethod) {
        kotlin.jvm.internal.k.f(skuDetailsParamsClazz, "skuDetailsParamsClazz");
        kotlin.jvm.internal.k.f(builderClazz, "builderClazz");
        kotlin.jvm.internal.k.f(newBuilderMethod, "newBuilderMethod");
        kotlin.jvm.internal.k.f(setTypeMethod, "setTypeMethod");
        kotlin.jvm.internal.k.f(setSkusListMethod, "setSkusListMethod");
        kotlin.jvm.internal.k.f(buildMethod, "buildMethod");
        this.f7749a = skuDetailsParamsClazz;
        this.f7750b = builderClazz;
        this.f7751c = newBuilderMethod;
        this.f7752d = setTypeMethod;
        this.f7753e = setSkusListMethod;
        this.f7754f = buildMethod;
    }

    public static final /* synthetic */ k a() {
        if (m4.a.c(k.class)) {
            return null;
        }
        try {
            return f7748h;
        } catch (Throwable th) {
            m4.a.b(th, k.class);
            return null;
        }
    }

    public static final /* synthetic */ void b(k kVar) {
        if (m4.a.c(k.class)) {
            return;
        }
        try {
            f7748h = kVar;
        } catch (Throwable th) {
            m4.a.b(th, k.class);
        }
    }

    public final Object c(InAppPurchaseUtils.IAPProductType productType, List list) {
        Object objE;
        Object objE2;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(productType, "productType");
            Object objE3 = InAppPurchaseUtils.e(this.f7749a, this.f7751c, null, new Object[0]);
            if (objE3 == null || (objE = InAppPurchaseUtils.e(this.f7750b, this.f7752d, objE3, productType.b())) == null || (objE2 = InAppPurchaseUtils.e(this.f7750b, this.f7753e, objE, list)) == null) {
                return null;
            }
            return InAppPurchaseUtils.e(this.f7750b, this.f7754f, objE2, new Object[0]);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final Class d() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return this.f7749a;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }
}
