package com.facebook.appevents.iap;

import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f7760g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static k f7761h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f7762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f7763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f7764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f7765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f7766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Method f7767f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        kotlin.jvm.internal.j.f(skuDetailsParamsClazz, "skuDetailsParamsClazz");
        kotlin.jvm.internal.j.f(builderClazz, "builderClazz");
        kotlin.jvm.internal.j.f(newBuilderMethod, "newBuilderMethod");
        kotlin.jvm.internal.j.f(setTypeMethod, "setTypeMethod");
        kotlin.jvm.internal.j.f(setSkusListMethod, "setSkusListMethod");
        kotlin.jvm.internal.j.f(buildMethod, "buildMethod");
        this.f7762a = skuDetailsParamsClazz;
        this.f7763b = builderClazz;
        this.f7764c = newBuilderMethod;
        this.f7765d = setTypeMethod;
        this.f7766e = setSkusListMethod;
        this.f7767f = buildMethod;
    }

    public static final /* synthetic */ k a() {
        if (m4.a.c(k.class)) {
            return null;
        }
        try {
            return f7761h;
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
            f7761h = kVar;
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
            kotlin.jvm.internal.j.f(productType, "productType");
            Object objE3 = InAppPurchaseUtils.e(this.f7762a, this.f7764c, null, new Object[0]);
            if (objE3 == null || (objE = InAppPurchaseUtils.e(this.f7763b, this.f7765d, objE3, productType.b())) == null || (objE2 = InAppPurchaseUtils.e(this.f7763b, this.f7766e, objE, list)) == null) {
                return null;
            }
            return InAppPurchaseUtils.e(this.f7763b, this.f7767f, objE2, new Object[0]);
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
            return this.f7762a;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }
}
