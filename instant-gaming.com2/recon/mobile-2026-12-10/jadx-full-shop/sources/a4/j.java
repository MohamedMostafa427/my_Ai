package a4;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.r;
import com.facebook.internal.s;
import com.facebook.z;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y3.u;
import y3.v;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f248a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f249b = j.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.facebook.appevents.f f250c = new com.facebook.appevents.f(z.m());

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BigDecimal f251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Currency f252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bundle f253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.facebook.appevents.g f254d;

        public a(BigDecimal purchaseAmount, Currency currency, Bundle param, com.facebook.appevents.g operationalData) {
            kotlin.jvm.internal.j.f(purchaseAmount, "purchaseAmount");
            kotlin.jvm.internal.j.f(currency, "currency");
            kotlin.jvm.internal.j.f(param, "param");
            kotlin.jvm.internal.j.f(operationalData, "operationalData");
            this.f251a = purchaseAmount;
            this.f252b = currency;
            this.f253c = param;
            this.f254d = operationalData;
        }

        public final Currency a() {
            return this.f252b;
        }

        public final com.facebook.appevents.g b() {
            return this.f254d;
        }

        public final Bundle c() {
            return this.f253c;
        }

        public final BigDecimal d() {
            return this.f251a;
        }
    }

    private j() {
    }

    public static final synchronized Bundle a(List purchaseLoggingParametersList) {
        ArrayList arrayList;
        long jCurrentTimeMillis;
        ArrayList arrayList2;
        try {
            kotlin.jvm.internal.j.f(purchaseLoggingParametersList, "purchaseLoggingParametersList");
            arrayList = new ArrayList(kotlin.collections.k.w(purchaseLoggingParametersList, 10));
            Iterator it = purchaseLoggingParametersList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                arrayList.add(new y3.a("fb_mobile_purchase", aVar.d().doubleValue(), aVar.a()));
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            arrayList2 = new ArrayList(kotlin.collections.k.w(purchaseLoggingParametersList, 10));
            Iterator it2 = purchaseLoggingParametersList.iterator();
            while (it2.hasNext()) {
                a aVar2 = (a) it2.next();
                arrayList2.add(new Pair(aVar2.c(), aVar2.b()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return com.facebook.appevents.iap.j.f(arrayList, jCurrentTimeMillis, true, arrayList2);
    }

    private final List b(String str, String str2, InAppPurchaseUtils.BillingClientVersion billingClientVersion) {
        return c(str, str2, new HashMap(), billingClientVersion);
    }

    private final List c(String str, String str2, Map map, InAppPurchaseUtils.BillingClientVersion billingClientVersion) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(str2);
            Bundle bundle = new Bundle(1);
            com.facebook.appevents.g gVar = new com.facebook.appevents.g();
            if (billingClientVersion != null) {
                com.facebook.appevents.g.f7594b.a(OperationalDataEnum.IAPParameters, "fb_iap_sdk_supported_library_versions", billingClientVersion.b(), bundle, gVar);
            }
            com.facebook.appevents.g.a aVar = com.facebook.appevents.g.f7594b;
            OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
            String string = jSONObject.getString("productId");
            kotlin.jvm.internal.j.e(string, "purchaseJSON.getString(C…stants.GP_IAP_PRODUCT_ID)");
            aVar.a(operationalDataEnum, "fb_iap_product_id", string, bundle, gVar);
            String string2 = jSONObject.getString("productId");
            kotlin.jvm.internal.j.e(string2, "purchaseJSON.getString(C…stants.GP_IAP_PRODUCT_ID)");
            aVar.a(operationalDataEnum, "fb_content_id", string2, bundle, gVar);
            aVar.a(operationalDataEnum, "android_dynamic_ads_content_id", "client_implicit", bundle, gVar);
            String string3 = jSONObject.getString("purchaseTime");
            kotlin.jvm.internal.j.e(string3, "purchaseJSON.getString(C…nts.GP_IAP_PURCHASE_TIME)");
            aVar.a(operationalDataEnum, "fb_iap_purchase_time", string3, bundle, gVar);
            String string4 = jSONObject.getString("purchaseToken");
            kotlin.jvm.internal.j.e(string4, "purchaseJSON.getString(C…ts.GP_IAP_PURCHASE_TOKEN)");
            aVar.a(operationalDataEnum, "fb_iap_purchase_token", string4, bundle, gVar);
            String orderId = jSONObject.optString("orderId");
            kotlin.jvm.internal.j.e(orderId, "orderId");
            if (orderId.length() > 0) {
                aVar.a(operationalDataEnum, "fb_order_id", orderId, bundle, gVar);
            }
            String strOptString = jSONObject.optString(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME);
            kotlin.jvm.internal.j.e(strOptString, "purchaseJSON.optString(C…ants.GP_IAP_PACKAGE_NAME)");
            aVar.a(operationalDataEnum, "fb_iap_package_name", strOptString, bundle, gVar);
            String strOptString2 = jSONObject2.optString("title");
            kotlin.jvm.internal.j.e(strOptString2, "skuDetailsJSON.optString(Constants.GP_IAP_TITLE)");
            aVar.a(operationalDataEnum, "fb_iap_product_title", strOptString2, bundle, gVar);
            String strOptString3 = jSONObject2.optString("description");
            kotlin.jvm.internal.j.e(strOptString3, "skuDetailsJSON.optString…tants.GP_IAP_DESCRIPTION)");
            aVar.a(operationalDataEnum, "fb_iap_product_description", strOptString3, bundle, gVar);
            String type = jSONObject2.optString("type");
            kotlin.jvm.internal.j.e(type, "type");
            aVar.a(operationalDataEnum, "fb_iap_product_type", type, bundle, gVar);
            String strE = com.facebook.appevents.iap.j.e();
            if (strE != null) {
                aVar.a(operationalDataEnum, "fb_iap_client_library_version", strE, bundle, gVar);
            }
            for (Map.Entry entry : map.entrySet()) {
                com.facebook.appevents.g.f7594b.a(OperationalDataEnum.IAPParameters, (String) entry.getKey(), (String) entry.getValue(), bundle, gVar);
            }
            if (jSONObject2.has("price_amount_micros")) {
                return kotlin.collections.k.r(d(type, bundle, gVar, jSONObject, jSONObject2));
            }
            if (!jSONObject2.has("subscriptionOfferDetails") && !jSONObject2.has("oneTimePurchaseOfferDetailsList") && !jSONObject2.has("oneTimePurchaseOfferDetails")) {
                return null;
            }
            try {
                return e(type, bundle, gVar, jSONObject2);
            } catch (JSONException | Exception unused) {
                return null;
            }
        } catch (JSONException unused2) {
        } catch (Exception unused3) {
        }
    }

    private final a d(String str, Bundle bundle, com.facebook.appevents.g gVar, JSONObject jSONObject, JSONObject jSONObject2) {
        Bundle bundle2;
        com.facebook.appevents.g gVar2;
        if (kotlin.jvm.internal.j.a(str, InAppPurchaseUtils.IAPProductType.SUBS.b())) {
            com.facebook.appevents.g.a aVar = com.facebook.appevents.g.f7594b;
            OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
            String string = Boolean.toString(jSONObject.optBoolean("autoRenewing", false));
            kotlin.jvm.internal.j.e(string, "toString(\n              …      )\n                )");
            bundle2 = bundle;
            gVar2 = gVar;
            aVar.a(operationalDataEnum, "fb_iap_subs_auto_renewing", string, bundle2, gVar2);
            String strOptString = jSONObject2.optString("subscriptionPeriod");
            kotlin.jvm.internal.j.e(strOptString, "skuDetailsJSON.optString…_IAP_SUBSCRIPTION_PERIOD)");
            aVar.a(operationalDataEnum, "fb_iap_subs_period", strOptString, bundle2, gVar2);
            String strOptString2 = jSONObject2.optString("freeTrialPeriod");
            kotlin.jvm.internal.j.e(strOptString2, "skuDetailsJSON.optString…GP_IAP_FREE_TRIAL_PERIOD)");
            aVar.a(operationalDataEnum, "fb_free_trial_period", strOptString2, bundle2, gVar2);
            String introductoryPriceCycles = jSONObject2.optString("introductoryPriceCycles");
            kotlin.jvm.internal.j.e(introductoryPriceCycles, "introductoryPriceCycles");
            if (introductoryPriceCycles.length() > 0) {
                aVar.a(operationalDataEnum, "fb_intro_price_cycles", introductoryPriceCycles, bundle2, gVar2);
            }
            String introductoryPricePeriod = jSONObject2.optString("introductoryPricePeriod");
            kotlin.jvm.internal.j.e(introductoryPricePeriod, "introductoryPricePeriod");
            if (introductoryPricePeriod.length() > 0) {
                aVar.a(operationalDataEnum, "fb_intro_period", introductoryPricePeriod, bundle2, gVar2);
            }
            String introductoryPriceAmountMicros = jSONObject2.optString("introductoryPriceAmountMicros");
            kotlin.jvm.internal.j.e(introductoryPriceAmountMicros, "introductoryPriceAmountMicros");
            if (introductoryPriceAmountMicros.length() > 0) {
                aVar.a(operationalDataEnum, "fb_intro_price_amount_micros", introductoryPriceAmountMicros, bundle2, gVar2);
            }
        } else {
            bundle2 = bundle;
            gVar2 = gVar;
        }
        BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
        Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
        kotlin.jvm.internal.j.e(currency, "getInstance(skuDetailsJS…RICE_CURRENCY_CODE_V2V4))");
        return new a(bigDecimal, currency, bundle2, gVar2);
    }

    private final List e(String str, Bundle bundle, com.facebook.appevents.g gVar, JSONObject jSONObject) throws JSONException {
        Pair pairG;
        int i10 = 0;
        if (!kotlin.jvm.internal.j.a(str, InAppPurchaseUtils.IAPProductType.SUBS.b())) {
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("oneTimePurchaseOfferDetails");
            if (jSONObjectOptJSONObject != null && (pairG = g(jSONObjectOptJSONObject)) != null) {
                f(linkedHashSet, arrayList, bundle, gVar, pairG);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("oneTimePurchaseOfferDetailsList");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                while (i10 < length) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                    Pair pairG2 = jSONObjectOptJSONObject2 != null ? g(jSONObjectOptJSONObject2) : null;
                    if (pairG2 != null) {
                        f(linkedHashSet, arrayList, bundle, gVar, pairG2);
                    }
                    i10++;
                }
            }
            arrayList.isEmpty();
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("subscriptionOfferDetails");
        if (jSONArray == null) {
            return null;
        }
        int length2 = jSONArray.length();
        while (i10 < length2) {
            JSONObject jSONObject2 = jSONObject.getJSONArray("subscriptionOfferDetails").getJSONObject(i10);
            if (jSONObject2 == null) {
                return null;
            }
            Bundle bundle2 = new Bundle(bundle);
            com.facebook.appevents.g gVarC = gVar.c();
            String basePlanId = jSONObject2.getString("basePlanId");
            com.facebook.appevents.g.a aVar = com.facebook.appevents.g.f7594b;
            OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
            kotlin.jvm.internal.j.e(basePlanId, "basePlanId");
            aVar.a(operationalDataEnum, "fb_iap_base_plan", basePlanId, bundle2, gVarC);
            JSONArray jSONArray2 = jSONObject2.getJSONArray("pricingPhases");
            JSONObject jSONObject3 = jSONArray2.getJSONObject(jSONArray2.length() - 1);
            if (jSONObject3 == null) {
                return null;
            }
            String strOptString = jSONObject3.optString("billingPeriod");
            kotlin.jvm.internal.j.e(strOptString, "subscriptionJSON.optStri…IOD\n                    )");
            aVar.a(operationalDataEnum, "fb_iap_subs_period", strOptString, bundle2, gVarC);
            if (!jSONObject3.has("recurrenceMode") || jSONObject3.getInt("recurrenceMode") == 3) {
                aVar.a(operationalDataEnum, "fb_iap_subs_auto_renewing", "false", bundle2, gVarC);
            } else {
                aVar.a(operationalDataEnum, "fb_iap_subs_auto_renewing", "true", bundle2, gVarC);
            }
            BigDecimal bigDecimal = new BigDecimal(jSONObject3.getLong("priceAmountMicros") / 1000000.0d);
            Currency currency = Currency.getInstance(jSONObject3.getString("priceCurrencyCode"));
            kotlin.jvm.internal.j.e(currency, "getInstance(subscription…RICE_CURRENCY_CODE_V5V7))");
            arrayList2.add(new a(bigDecimal, currency, bundle2, gVarC));
            i10++;
        }
        return arrayList2;
    }

    private static final void f(Set set, List list, Bundle bundle, com.facebook.appevents.g gVar, Pair pair) {
        if (set.add(pair)) {
            list.add(new a(new BigDecimal(((Number) pair.c()).doubleValue() / 1000000.0d), (Currency) pair.d(), new Bundle(bundle), gVar.c()));
        }
    }

    private static final Pair g(JSONObject jSONObject) {
        try {
            return new Pair(Long.valueOf(jSONObject.getLong("priceAmountMicros")), Currency.getInstance(jSONObject.getString("priceCurrencyCode")));
        } catch (IllegalArgumentException | JSONException unused) {
            return null;
        }
    }

    public static final synchronized Bundle h(List purchaseLoggingParametersList, String eventName) {
        ArrayList arrayList;
        long jCurrentTimeMillis;
        ArrayList arrayList2;
        try {
            kotlin.jvm.internal.j.f(purchaseLoggingParametersList, "purchaseLoggingParametersList");
            kotlin.jvm.internal.j.f(eventName, "eventName");
            arrayList = new ArrayList();
            Iterator it = purchaseLoggingParametersList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                arrayList.add(new y3.a(eventName, aVar.d().doubleValue(), aVar.a()));
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            arrayList2 = new ArrayList(kotlin.collections.k.w(purchaseLoggingParametersList, 10));
            Iterator it2 = purchaseLoggingParametersList.iterator();
            while (it2.hasNext()) {
                a aVar2 = (a) it2.next();
                arrayList2.add(new Pair(aVar2.c(), aVar2.b()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return com.facebook.appevents.iap.j.f(arrayList, jCurrentTimeMillis, true, arrayList2);
    }

    public static final boolean i() {
        s sVarF = FetchedAppSettingsManager.f(z.n());
        return sVarF != null && z.q() && sVarF.j();
    }

    public static final void j() {
        Context contextM = z.m();
        String strN = z.n();
        if (z.q() && (contextM instanceof Application)) {
            AppEventsLogger.f7321b.a((Application) contextM, strN);
        }
    }

    public static final void k(String str, long j10) {
        Context contextM = z.m();
        s sVarV = FetchedAppSettingsManager.v(z.n(), false);
        if (sVarV == null || !sVarV.a() || j10 <= 0) {
            return;
        }
        com.facebook.appevents.f fVar = new com.facebook.appevents.f(contextM);
        Bundle bundle = new Bundle(1);
        bundle.putCharSequence("fb_aa_time_spent_view_name", str);
        fVar.c("fb_aa_time_spent_on_view", j10, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8  */
    public static final void l(String purchase, String skuDetails, boolean z10, InAppPurchaseUtils.BillingClientVersion billingClientVersion, boolean z11) {
        List listB;
        String str;
        String str2;
        Bundle bundleA;
        kotlin.jvm.internal.j.f(purchase, "purchase");
        kotlin.jvm.internal.j.f(skuDetails, "skuDetails");
        if (!i() || (listB = f248a.b(purchase, skuDetails, billingClientVersion)) == null || listB.isEmpty()) {
            return;
        }
        if (!z10 || !r.d("app_events_if_auto_log_subs", z.n(), false)) {
            if (z11) {
                str2 = "fb_mobile_purchase_restored";
            } else {
                str = "fb_mobile_purchase";
            }
            if (!z10 && FeatureManager.g(FeatureManager.Feature.AndroidManualImplicitSubsDedupe)) {
                bundleA = h(listB, str);
            } else if (z10 && FeatureManager.g(FeatureManager.Feature.AndroidManualImplicitPurchaseDedupe)) {
                bundleA = a(listB);
            } else {
                bundleA = null;
            }
            u.f18698a.a(bundleA, ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
            if (kotlin.jvm.internal.j.a(str, "fb_mobile_purchase")) {
                f250c.j(((a) listB.get(0)).d(), ((a) listB.get(0)).a(), ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
            } else {
                f250c.i(str, ((a) listB.get(0)).d(), ((a) listB.get(0)).a(), ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
            }
        }
        if (z11) {
            str2 = "SubscriptionRestore";
        } else {
            str2 = v.f18703a.m(skuDetails) ? "StartTrial" : "Subscribe";
        }
        str = str2;
        if (!z10) {
            if (z10) {
                bundleA = null;
            } else {
                bundleA = null;
            }
        } else if (z10) {
            bundleA = null;
        } else {
            bundleA = null;
        }
        u.f18698a.a(bundleA, ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
        if (kotlin.jvm.internal.j.a(str, "fb_mobile_purchase")) {
            f250c.i(str, ((a) listB.get(0)).d(), ((a) listB.get(0)).a(), ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
        } else {
            f250c.j(((a) listB.get(0)).d(), ((a) listB.get(0)).a(), ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
        }
    }

    public static /* synthetic */ void m(String str, String str2, boolean z10, InAppPurchaseUtils.BillingClientVersion billingClientVersion, boolean z11, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        l(str, str2, z10, billingClientVersion, z11);
    }
}
