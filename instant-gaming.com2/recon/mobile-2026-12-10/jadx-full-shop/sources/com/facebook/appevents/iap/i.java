package com.facebook.appevents.iap;

import android.content.SharedPreferences;
import com.facebook.z;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.w;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f7753a = new i();

    private i() {
    }

    public static final void d() {
        if (m4.a.c(i.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
            SharedPreferences sharedPreferences2 = z.m().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
            sharedPreferences.edit().clear().apply();
            sharedPreferences2.edit().clear().apply();
            z.m().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0).edit().clear().apply();
        } catch (Throwable th) {
            m4.a.b(th, i.class);
        }
    }

    public static final Set e(Map purchaseDetailsMap, Map skuDetailsMap, boolean z10, String packageName, InAppPurchaseUtils.BillingClientVersion billingClientVersion, boolean z11) {
        InAppPurchaseUtils.BillingClientVersion billingClientVersion2;
        if (m4.a.c(i.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(purchaseDetailsMap, "purchaseDetailsMap");
            kotlin.jvm.internal.j.f(skuDetailsMap, "skuDetailsMap");
            kotlin.jvm.internal.j.f(packageName, "packageName");
            kotlin.jvm.internal.j.f(billingClientVersion, "billingClientVersion");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : purchaseDetailsMap.entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                if (skuDetailsMap.get(str) != null && (billingClientVersion != (billingClientVersion2 = InAppPurchaseUtils.BillingClientVersion.V8_PLUS) || jSONObject.optInt("purchaseState", 1) != 4)) {
                    if (billingClientVersion == billingClientVersion2) {
                        String strOptString = jSONObject.optString("purchaseToken");
                        kotlin.jvm.internal.j.e(strOptString, "purchase.optString(Const…ts.GP_IAP_PURCHASE_TOKEN)");
                        if (strOptString.length() > 0) {
                        }
                    }
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Set setO0 = kotlin.collections.k.o0(linkedHashMap.keySet());
            InAppPurchaseUtils.BillingClientVersion billingClientVersion3 = InAppPurchaseUtils.BillingClientVersion.V8_PLUS;
            Map mapB = billingClientVersion == billingClientVersion3 ? f7753a.b(linkedHashMap, z10) : f7753a.a(linkedHashMap, z10, false);
            i iVar = f7753a;
            iVar.h(iVar.c(mapB, skuDetailsMap, packageName), z10, billingClientVersion, z11);
            if (billingClientVersion == billingClientVersion3) {
                iVar.l(mapB, z10);
                return setO0;
            }
            iVar.k(mapB, z10);
            return setO0;
        } catch (Throwable th) {
            m4.a.b(th, i.class);
            return null;
        }
    }

    public static final boolean f() {
        if (m4.a.c(i.class)) {
            return false;
        }
        try {
            return !z.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).contains("APP_HAS_BEEN_LAUNCHED_KEY");
        } catch (Throwable th) {
            m4.a.b(th, i.class);
            return false;
        }
    }

    private final String g(String str, boolean z10) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return (z10 ? "LAST_LOGGED_SUBSCRIPTION_TOKEN_" : "LAST_LOGGED_PURCHASE_TOKEN_") + str;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final void h(Map map, boolean z10, InAppPurchaseUtils.BillingClientVersion billingClientVersion, boolean z11) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                a4.j.l((String) entry.getKey(), (String) entry.getValue(), z10, billingClientVersion, z11);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final void i() {
        if (m4.a.c(i.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            long jMax = Math.max(Math.max(sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 0L), sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 0L)), 1736528400000L);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            SharedPreferences sharedPreferences2 = z.m().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
            if (sharedPreferences2.contains("PURCHASE_DETAILS_SET")) {
                Set<String> stringSet = sharedPreferences2.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
                if (stringSet == null) {
                    stringSet = new HashSet<>();
                }
                copyOnWriteArraySet.addAll(stringSet);
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    try {
                        long j10 = Long.parseLong((String) kotlin.text.f.B0((String) it.next(), new String[]{";"}, false, 2, 2, null).get(1)) * 1000;
                        if (Math.abs(String.valueOf(j10).length() - 13) < Math.log10(1000.0d)) {
                            jMax = Math.max(jMax, j10);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jMax).apply();
            sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jMax).apply();
            d();
        } catch (Throwable th) {
            m4.a.b(th, i.class);
        }
    }

    public static final void j() {
        if (m4.a.c(i.class)) {
            return;
        }
        try {
            try {
                z.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).edit().putBoolean("APP_HAS_BEEN_LAUNCHED_KEY", true).apply();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, i.class);
        }
    }

    private final void k(Map map, boolean z10) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            long jMax = 0;
            for (JSONObject jSONObject : map.values()) {
                if (jSONObject.has("purchaseTime")) {
                    jMax = Math.max(jMax, jSONObject.optLong("purchaseTime"));
                }
            }
            if (jMax == 0) {
                return;
            }
            z.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).edit().putLong(z10 ? "TIME_OF_LAST_LOGGED_SUBSCRIPTION" : "TIME_OF_LAST_LOGGED_PURCHASE", jMax).apply();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void l(Map map, boolean z10) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (map.isEmpty()) {
                return;
            }
            SharedPreferences.Editor editorEdit = z.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).edit();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String purchaseToken = ((JSONObject) entry.getValue()).optString("purchaseToken");
                kotlin.jvm.internal.j.e(purchaseToken, "purchaseToken");
                if (purchaseToken.length() > 0) {
                    editorEdit.putString(g(str, z10), purchaseToken);
                }
            }
            editorEdit.apply();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final void m() {
        if (m4.a.c(i.class)) {
            return;
        }
        try {
            j();
            try {
                SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
                long jCurrentTimeMillis = System.currentTimeMillis();
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jCurrentTimeMillis).apply();
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jCurrentTimeMillis).apply();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, i.class);
        }
    }

    public final Map a(Map purchaseDetailsMap, boolean z10, boolean z11) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(purchaseDetailsMap, "purchaseDetailsMap");
            SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            long j10 = z10 ? sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 1736528400000L) : sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 1736528400000L);
            long jMax = 0;
            for (Map.Entry entry : w.r(purchaseDetailsMap).entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                try {
                    if (jSONObject.has("purchaseToken") && jSONObject.has("purchaseTime")) {
                        long j11 = jSONObject.getLong("purchaseTime");
                        if (j11 <= j10) {
                            purchaseDetailsMap.remove(str);
                        }
                        jMax = Math.max(jMax, j11);
                    }
                } catch (Exception unused) {
                }
            }
            if (z11 && jMax >= j10) {
                if (z10) {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jMax).apply();
                } else {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jMax).apply();
                }
            }
            return new HashMap(purchaseDetailsMap);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final Map b(Map purchaseDetailsMap, boolean z10) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(purchaseDetailsMap, "purchaseDetailsMap");
            SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            for (Map.Entry entry : w.r(purchaseDetailsMap).entrySet()) {
                String str = (String) entry.getKey();
                String purchaseToken = ((JSONObject) entry.getValue()).optString("purchaseToken");
                String string = sharedPreferences.getString(g(str, z10), null);
                kotlin.jvm.internal.j.e(purchaseToken, "purchaseToken");
                if (purchaseToken.length() == 0 || kotlin.jvm.internal.j.a(purchaseToken, string)) {
                    purchaseDetailsMap.remove(str);
                }
            }
            return new HashMap(purchaseDetailsMap);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final Map c(Map purchaseDetailsMap, Map skuDetailsMap, String packageName) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(purchaseDetailsMap, "purchaseDetailsMap");
            kotlin.jvm.internal.j.f(skuDetailsMap, "skuDetailsMap");
            kotlin.jvm.internal.j.f(packageName, "packageName");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : purchaseDetailsMap.entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                JSONObject jSONObject2 = (JSONObject) skuDetailsMap.get(str);
                try {
                    jSONObject.put(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, packageName);
                    if (jSONObject2 != null) {
                        String string = jSONObject.toString();
                        kotlin.jvm.internal.j.e(string, "purchaseDetail.toString()");
                        String string2 = jSONObject2.toString();
                        kotlin.jvm.internal.j.e(string2, "skuDetail.toString()");
                        linkedHashMap.put(string, string2);
                    }
                } catch (Exception unused) {
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }
}
