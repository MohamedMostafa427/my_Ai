package com.facebook.appevents.iap;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.internal.FeatureManager;
import com.facebook.z;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import y3.u;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f7744d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f7741a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f7742b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentHashMap f7743c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f7745e = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7746a;

        static {
            int[] iArr = new int[InAppPurchaseUtils.BillingClientVersion.values().length];
            try {
                iArr[InAppPurchaseUtils.BillingClientVersion.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InAppPurchaseUtils.BillingClientVersion.V1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InAppPurchaseUtils.BillingClientVersion.V2_V4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InAppPurchaseUtils.BillingClientVersion.V5_V7.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InAppPurchaseUtils.BillingClientVersion.V8_PLUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f7746a = iArr;
        }
    }

    private j() {
    }

    public static final void a() {
        if (m4.a.c(j.class)) {
            return;
        }
        try {
            if (!a4.j.g()) {
                i.m();
            } else {
                f7745e.set(true);
                h();
            }
        } catch (Throwable th) {
            m4.a.b(th, j.class);
        }
    }

    private final InAppPurchaseUtils.BillingClientVersion b() {
        try {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                Context contextM = z.m();
                ApplicationInfo applicationInfo = contextM.getPackageManager().getApplicationInfo(contextM.getPackageName(), 128);
                kotlin.jvm.internal.k.e(applicationInfo, "context.packageManager.g…TA_DATA\n                )");
                String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
                if (string == null) {
                    return InAppPurchaseUtils.BillingClientVersion.NONE;
                }
                List listB0 = kotlin.text.f.B0(string, new String[]{"."}, false, 3, 2, null);
                if (string.length() == 0) {
                    return InAppPurchaseUtils.BillingClientVersion.V5_V7;
                }
                g("GPBL." + string);
                Integer numQ = kotlin.text.f.q((String) listB0.get(0));
                if (numQ == null) {
                    return InAppPurchaseUtils.BillingClientVersion.V5_V7;
                }
                int iIntValue = numQ.intValue();
                if (iIntValue == 1) {
                    return InAppPurchaseUtils.BillingClientVersion.V1;
                }
                if (iIntValue < 5) {
                    return InAppPurchaseUtils.BillingClientVersion.V2_V4;
                }
                return iIntValue < 8 ? InAppPurchaseUtils.BillingClientVersion.V5_V7 : InAppPurchaseUtils.BillingClientVersion.V8_PLUS;
            } catch (Exception unused) {
                return InAppPurchaseUtils.BillingClientVersion.V5_V7;
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static /* synthetic */ String d(j jVar, Bundle bundle, com.facebook.appevents.g gVar, Bundle bundle2, com.facebook.appevents.g gVar2, boolean z10, boolean z11, int i10, Object obj) {
        if (m4.a.c(j.class)) {
            return null;
        }
        try {
            return jVar.c(bundle, gVar, bundle2, gVar2, z10, (i10 & 32) != 0 ? false : z11);
        } catch (Throwable th) {
            m4.a.b(th, j.class);
            return null;
        }
    }

    public static final String e() {
        if (m4.a.c(j.class)) {
            return null;
        }
        try {
            return f7744d;
        } catch (Throwable th) {
            m4.a.b(th, j.class);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static final synchronized Bundle f(List list, long j10, boolean z10, List list2) {
        Bundle bundle;
        ?? r10;
        ?? ValueOf;
        ?? D;
        boolean z11;
        List purchases = list;
        List purchaseParameters = list2;
        synchronized (j.class) {
            Bundle bundle2 = null;
            if (m4.a.c(j.class)) {
                return null;
            }
            try {
                kotlin.jvm.internal.k.f(purchases, "purchases");
                kotlin.jvm.internal.k.f(purchaseParameters, "purchaseParameters");
                if (purchaseParameters.isEmpty()) {
                    return null;
                }
                if (purchases.size() != purchaseParameters.size()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                int size = purchases.size();
                ?? bundle3 = 0;
                int i10 = 0;
                while (i10 < size) {
                    y3.a aVar = (y3.a) purchases.get(i10);
                    Pair pair = (Pair) purchaseParameters.get(i10);
                    Bundle bundle4 = (Bundle) pair.a();
                    com.facebook.appevents.g gVar = (com.facebook.appevents.g) pair.b();
                    bundle = bundle2;
                    try {
                        int i11 = i10;
                        y3.a aVar2 = new y3.a(aVar.c(), new BigDecimal(String.valueOf(aVar.a())).setScale(2, RoundingMode.HALF_UP).doubleValue(), aVar.b());
                        List<Pair> list3 = z10 ? (List) f7742b.get(aVar2) : (List) f7743c.get(aVar2);
                        if (list3 == null || list3.isEmpty()) {
                            r10 = bundle;
                            ValueOf = r10;
                            D = ValueOf;
                            z11 = false;
                        } else {
                            r10 = bundle;
                            ValueOf = r10;
                            D = ValueOf;
                            z11 = false;
                            for (Pair pair2 : list3) {
                                long jLongValue = ((Number) pair2.c()).longValue();
                                Pair pair3 = (Pair) pair2.d();
                                Bundle bundle5 = (Bundle) pair3.a();
                                com.facebook.appevents.g gVar2 = (com.facebook.appevents.g) pair3.b();
                                if (Math.abs(j10 - jLongValue) <= u.f18682a.e() && (ValueOf == 0 || jLongValue < ValueOf.longValue())) {
                                    j jVar = f7741a;
                                    D = d(jVar, bundle4, gVar, bundle5, gVar2, !z10, false, 32, null);
                                    String strC = jVar.c(bundle4, gVar, bundle5, gVar2, !z10, true);
                                    r10 = r10;
                                    if (strC != null) {
                                        r10 = strC;
                                    }
                                    if (D != 0) {
                                        ValueOf = Long.valueOf(jLongValue);
                                        arrayList.add(new Pair(aVar2, Long.valueOf(jLongValue)));
                                        z11 = true;
                                    }
                                }
                            }
                        }
                        if (r10 != 0) {
                            if (bundle3 == 0) {
                                bundle3 = new Bundle();
                            }
                            bundle3.putString("fb_iap_test_dedup_result", "1");
                            bundle3.putString("fb_iap_test_dedup_key_used", r10);
                        }
                        if (z11) {
                            if (bundle3 == 0) {
                                bundle3 = new Bundle();
                            }
                            bundle3.putString("fb_iap_non_deduped_event_time", String.valueOf(ValueOf != 0 ? ValueOf.longValue() / ((long) 1000) : 0L));
                            bundle3.putString("fb_iap_actual_dedup_result", "1");
                            bundle3.putString("fb_iap_actual_dedup_key_used", D);
                        }
                        if (z10 && !z11) {
                            ConcurrentHashMap concurrentHashMap = f7743c;
                            if (concurrentHashMap.get(aVar2) == null) {
                                concurrentHashMap.put(aVar2, new ArrayList());
                            }
                            List list4 = (List) concurrentHashMap.get(aVar2);
                            if (list4 != null) {
                                list4.add(new Pair(Long.valueOf(j10), new Pair(bundle4, gVar)));
                            }
                        } else if (!z10 && !z11) {
                            ConcurrentHashMap concurrentHashMap2 = f7742b;
                            if (concurrentHashMap2.get(aVar2) == null) {
                                concurrentHashMap2.put(aVar2, new ArrayList());
                            }
                            List list5 = (List) concurrentHashMap2.get(aVar2);
                            if (list5 != null) {
                                list5.add(new Pair(Long.valueOf(j10), new Pair(bundle4, gVar)));
                            }
                        }
                        i10 = i11 + 1;
                        purchases = list;
                        purchaseParameters = list2;
                        bundle2 = bundle;
                        bundle3 = bundle3;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
                bundle = bundle2;
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj = arrayList.get(i12);
                    i12++;
                    Pair pair4 = (Pair) obj;
                    List list6 = z10 ? (List) f7742b.get(pair4.c()) : (List) f7743c.get(pair4.c());
                    if (list6 != null) {
                        Iterator it = list6.iterator();
                        int i13 = 0;
                        while (it.hasNext()) {
                            int i14 = i13 + 1;
                            if (((Number) ((Pair) it.next()).c()).longValue() == ((Number) pair4.d()).longValue()) {
                                list6.remove(i13);
                                break;
                            }
                            i13 = i14;
                        }
                        if (z10) {
                            if (list6.isEmpty()) {
                                f7742b.remove(pair4.c());
                            } else {
                                f7742b.put(pair4.c(), list6);
                            }
                        } else if (list6.isEmpty()) {
                            f7743c.remove(pair4.c());
                        } else {
                            f7743c.put(pair4.c(), list6);
                        }
                    }
                }
                return bundle3;
            } catch (Throwable th2) {
                th = th2;
                bundle = bundle2;
            }
            m4.a.b(th, j.class);
            return bundle;
        }
    }

    private static final void g(String str) {
        if (m4.a.c(j.class)) {
            return;
        }
        try {
            f7744d = str;
        } catch (Throwable th) {
            m4.a.b(th, j.class);
        }
    }

    public static final void h() {
        if (m4.a.c(j.class)) {
            return;
        }
        try {
            if (f7745e.get()) {
                InAppPurchaseUtils.BillingClientVersion billingClientVersionB = f7741a.b();
                int i10 = a.f7746a[billingClientVersionB.ordinal()];
                if (i10 == 2) {
                    com.facebook.appevents.iap.a.g(InAppPurchaseUtils.BillingClientVersion.V1);
                    return;
                }
                if (i10 == 3) {
                    if (FeatureManager.g(FeatureManager.Feature.IapLoggingLib2)) {
                        InAppPurchaseAutoLogger.q(z.m(), billingClientVersionB);
                        return;
                    } else {
                        com.facebook.appevents.iap.a.g(InAppPurchaseUtils.BillingClientVersion.V2_V4);
                        return;
                    }
                }
                if (i10 == 4) {
                    if (FeatureManager.g(FeatureManager.Feature.IapLoggingLib5To7)) {
                        InAppPurchaseAutoLogger.q(z.m(), billingClientVersionB);
                    }
                } else if (i10 == 5 && FeatureManager.g(FeatureManager.Feature.IapLoggingLib8Plus)) {
                    InAppPurchaseAutoLogger.q(z.m(), billingClientVersionB);
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, j.class);
        }
    }

    public final String c(Bundle bundle, com.facebook.appevents.g gVar, Bundle bundle2, com.facebook.appevents.g gVar2, boolean z10, boolean z11) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            List<Pair> listF = z11 ? u.f18682a.f(z10) : u.f18682a.d(z10);
            if (listF == null) {
                return null;
            }
            for (Pair pair : listF) {
                Object objC = com.facebook.appevents.g.f7581b.c(OperationalDataEnum.IAPParameters, (String) pair.c(), bundle, gVar);
                String str = objC instanceof String ? (String) objC : null;
                if (str != null && str.length() != 0) {
                    for (String str2 : (List) pair.d()) {
                        Object objC2 = com.facebook.appevents.g.f7581b.c(OperationalDataEnum.IAPParameters, str2, bundle2, gVar2);
                        String str3 = objC2 instanceof String ? (String) objC2 : null;
                        if (str3 != null && str3.length() != 0 && kotlin.jvm.internal.k.a(str3, str)) {
                            return z10 ? (String) pair.c() : str2;
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }
}
