package com.facebook.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.facebook.GraphRequest;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class FetchedAppSettingsManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FetchedAppSettingsManager f7967a = new FetchedAppSettingsManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7968b = FetchedAppSettingsManager.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f7969c = kotlin.collections.k.o("supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled", "app_events_config.os_version(" + Build.VERSION.RELEASE + ')');

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f7970d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReference f7971e = new AtomicReference(FetchAppSettingState.NOT_LOADED);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConcurrentLinkedQueue f7972f = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile boolean f7973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile JSONArray f7974h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum FetchAppSettingState {
        NOT_LOADED,
        LOADING,
        SUCCESS,
        ERROR
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void a();

        void b(s sVar);
    }

    private FetchedAppSettingsManager() {
    }

    public static final void d(a callback) {
        kotlin.jvm.internal.k.f(callback, "callback");
        f7972f.add(callback);
        h();
    }

    private final JSONObject e(String str) {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f7969c);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        GraphRequest graphRequestX = GraphRequest.f7247n.x(null, "app", null);
        graphRequestX.D(true);
        graphRequestX.G(bundle);
        JSONObject jSONObjectD = graphRequestX.k().d();
        return jSONObjectD == null ? new JSONObject() : jSONObjectD;
    }

    public static final s f(String str) {
        if (str != null) {
            return (s) f7970d.get(str);
        }
        return null;
    }

    public static final Map g() {
        JSONObject jSONObject;
        Context contextM = com.facebook.z.m();
        String strN = com.facebook.z.n();
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strN}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        String string = contextM.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(str, null);
        if (!w0.e0(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                w0.k0("FacebookSDK", e10);
                jSONObject = null;
            }
            if (jSONObject != null) {
                return f7967a.p(jSONObject);
            }
        }
        return null;
    }

    public static final void h() {
        final Context contextM = com.facebook.z.m();
        final String strN = com.facebook.z.n();
        if (w0.e0(strN)) {
            f7971e.set(FetchAppSettingState.ERROR);
            f7967a.s();
            return;
        }
        if (f7970d.containsKey(strN)) {
            f7971e.set(FetchAppSettingState.SUCCESS);
            f7967a.s();
            return;
        }
        AtomicReference atomicReference = f7971e;
        FetchAppSettingState fetchAppSettingState = FetchAppSettingState.NOT_LOADED;
        FetchAppSettingState fetchAppSettingState2 = FetchAppSettingState.LOADING;
        if (!t.a(atomicReference, fetchAppSettingState, fetchAppSettingState2) && !t.a(atomicReference, FetchAppSettingState.ERROR, fetchAppSettingState2)) {
            f7967a.s();
            return;
        }
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        final String str = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strN}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        com.facebook.z.w().execute(new Runnable() { // from class: com.facebook.internal.u
            @Override // java.lang.Runnable
            public final void run() {
                FetchedAppSettingsManager.i(contextM, str, strN);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(Context context, String settingsKey, String applicationId) {
        JSONObject jSONObject;
        kotlin.jvm.internal.k.f(context, "$context");
        kotlin.jvm.internal.k.f(settingsKey, "$settingsKey");
        kotlin.jvm.internal.k.f(applicationId, "$applicationId");
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
            s sVarJ = null;
            String string = sharedPreferences.getString(settingsKey, null);
            if (!w0.e0(string)) {
                if (string == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException e10) {
                    w0.k0("FacebookSDK", e10);
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    sVarJ = f7967a.j(applicationId, jSONObject);
                }
            }
            FetchedAppSettingsManager fetchedAppSettingsManager = f7967a;
            JSONObject jSONObjectE = fetchedAppSettingsManager.e(applicationId);
            if (jSONObjectE != null) {
                fetchedAppSettingsManager.j(applicationId, jSONObjectE);
                sharedPreferences.edit().putString(settingsKey, jSONObjectE.toString()).apply();
            }
            if (sVarJ != null) {
                String strU = sVarJ.u();
                if (!f7973g && strU != null && strU.length() > 0) {
                    f7973g = true;
                }
            }
            r.n(applicationId, true);
            a4.j.h();
            f7971e.set(f7970d.containsKey(applicationId) ? FetchAppSettingState.SUCCESS : FetchAppSettingState.ERROR);
            fetchedAppSettingsManager.s();
        } catch (Exception e11) {
            f7971e.set(FetchAppSettingState.ERROR);
            w0.k0(f7968b, e11);
            f7967a.s();
        }
    }

    private final List k(JSONObject jSONObject, String str) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            if (kotlin.jvm.internal.k.a(jSONObject2.getString("key"), "prod_keys")) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                int length2 = jSONArray2.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                    if (kotlin.jvm.internal.k.a(jSONObject3.getString("key"), str)) {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                        ArrayList arrayList = new ArrayList();
                        int length3 = jSONArray3.length();
                        for (int i12 = 0; i12 < length3; i12++) {
                            arrayList.add(jSONArray3.getJSONObject(i12).getString("value"));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.addAll(arrayList);
                        return arrayList2;
                    }
                }
            }
        }
        return null;
    }

    private final ArrayList l(JSONObject jSONObject, boolean z10) {
        JSONArray jSONArray;
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
                return arrayList2;
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList arrayList3 = null;
        int i10 = 0;
        while (i10 < length) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            String string = jSONObject2.getString("key");
            if ((!kotlin.jvm.internal.k.a(string, "prod_keys") || !z10) && (!kotlin.jvm.internal.k.a(string, "test_keys") || z10)) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                int length2 = jSONArray2.length();
                int i11 = 0;
                while (i11 < length2) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                    String string2 = jSONObject3.getString("key");
                    if (kotlin.jvm.internal.k.a(string2, "_valueToSum") || kotlin.jvm.internal.k.a(string2, "fb_currency")) {
                        arrayList = arrayList2;
                    } else {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                        ArrayList arrayList4 = new ArrayList();
                        int length3 = jSONArray3.length();
                        int i12 = 0;
                        while (i12 < length3) {
                            ArrayList arrayList5 = arrayList2;
                            try {
                                arrayList4.add(jSONArray3.getJSONObject(i12).getString("value"));
                                i12++;
                                arrayList2 = arrayList5;
                            } catch (Exception unused2) {
                                return arrayList5;
                            }
                        }
                        arrayList = arrayList2;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(new Pair(string2, arrayList4));
                    }
                    i11++;
                    arrayList2 = arrayList;
                }
            }
            i10++;
            arrayList2 = arrayList2;
        }
        return arrayList3;
    }

    static /* synthetic */ ArrayList m(FetchedAppSettingsManager fetchedAppSettingsManager, JSONObject jSONObject, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fetchedAppSettingsManager.l(jSONObject, z10);
    }

    private final Long n(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return Long.valueOf(jSONObject.optLong("iap_manual_and_auto_log_dedup_window_millis"));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private final Map o(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        HashMap map = new HashMap();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                s.b.a aVar = s.b.f8261e;
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                kotlin.jvm.internal.k.e(jSONObjectOptJSONObject, "dialogConfigData.optJSONObject(i)");
                s.b bVarA = aVar.a(jSONObjectOptJSONObject);
                if (bVarA != null) {
                    String strA = bVarA.a();
                    Map map2 = (Map) map.get(strA);
                    if (map2 == null) {
                        map2 = new HashMap();
                        map.put(strA, map2);
                    }
                    map2.put(bVarA.b(), bVarA);
                }
            }
        }
        return map;
    }

    private final Map p(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (!jSONObject.isNull("auto_log_app_events_default")) {
            try {
                map.put("auto_log_app_events_default", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_default")));
            } catch (JSONException e10) {
                w0.k0("FacebookSDK", e10);
            }
        }
        if (!jSONObject.isNull("auto_log_app_events_enabled")) {
            try {
                map.put("auto_log_app_events_enabled", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_enabled")));
            } catch (JSONException e11) {
                w0.k0("FacebookSDK", e11);
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    private final JSONArray q(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    private final String r(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.isNull("vvp_config")) {
            return null;
        }
        return jSONObject.optString("vvp_config", null);
    }

    private final synchronized void s() {
        FetchAppSettingState fetchAppSettingState = (FetchAppSettingState) f7971e.get();
        if (FetchAppSettingState.NOT_LOADED != fetchAppSettingState && FetchAppSettingState.LOADING != fetchAppSettingState) {
            final s sVar = (s) f7970d.get(com.facebook.z.n());
            Handler handler = new Handler(Looper.getMainLooper());
            if (FetchAppSettingState.ERROR == fetchAppSettingState) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f7972f;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    }
                    final a aVar = (a) concurrentLinkedQueue.poll();
                    handler.post(new Runnable() { // from class: com.facebook.internal.v
                        @Override // java.lang.Runnable
                        public final void run() {
                            FetchedAppSettingsManager.t(aVar);
                        }
                    });
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = f7972f;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    }
                    final a aVar2 = (a) concurrentLinkedQueue2.poll();
                    handler.post(new Runnable() { // from class: com.facebook.internal.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            FetchedAppSettingsManager.u(aVar2, sVar);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(a aVar) {
        aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(a aVar, s sVar) {
        aVar.b(sVar);
    }

    public static final s v(String applicationId, boolean z10) {
        kotlin.jvm.internal.k.f(applicationId, "applicationId");
        if (!z10) {
            Map map = f7970d;
            if (map.containsKey(applicationId)) {
                return (s) map.get(applicationId);
            }
        }
        FetchedAppSettingsManager fetchedAppSettingsManager = f7967a;
        s sVarJ = fetchedAppSettingsManager.j(applicationId, fetchedAppSettingsManager.e(applicationId));
        if (kotlin.jvm.internal.k.a(applicationId, com.facebook.z.n())) {
            f7971e.set(FetchAppSettingState.SUCCESS);
            fetchedAppSettingsManager.s();
        }
        return sVarJ;
    }

    public final s j(String applicationId, JSONObject settingsJSON) {
        kotlin.jvm.internal.k.f(applicationId, "applicationId");
        kotlin.jvm.internal.k.f(settingsJSON, "settingsJSON");
        JSONArray jSONArrayOptJSONArray = settingsJSON.optJSONArray("android_sdk_error_categories");
        FacebookRequestErrorClassification.a aVar = FacebookRequestErrorClassification.f7923g;
        FacebookRequestErrorClassification facebookRequestErrorClassificationB = aVar.b(jSONArrayOptJSONArray);
        if (facebookRequestErrorClassificationB == null) {
            facebookRequestErrorClassificationB = aVar.c();
        }
        FacebookRequestErrorClassification facebookRequestErrorClassification = facebookRequestErrorClassificationB;
        int iOptInt = settingsJSON.optInt("app_events_feature_bitmask", 0);
        boolean z10 = (iOptInt & 8) != 0;
        boolean z11 = (iOptInt & 16) != 0;
        boolean z12 = (iOptInt & 32) != 0;
        boolean z13 = (iOptInt & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0;
        boolean z14 = (iOptInt & 16384) != 0;
        JSONArray jSONArrayOptJSONArray2 = settingsJSON.optJSONArray("auto_event_mapping_android");
        f7974h = jSONArrayOptJSONArray2;
        if (f7974h != null && j0.b()) {
            u3.c.c(jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.toString() : null);
        }
        JSONObject jSONObjectOptJSONObject = settingsJSON.optJSONObject("app_events_config");
        boolean zOptBoolean = settingsJSON.optBoolean("supports_implicit_sdk_logging", false);
        String strOptString = settingsJSON.optString("gdpv4_nux_content", "");
        kotlin.jvm.internal.k.e(strOptString, "settingsJSON.optString(A…_SETTING_NUX_CONTENT, \"\")");
        boolean zOptBoolean2 = settingsJSON.optBoolean("gdpv4_nux_enabled", false);
        int iOptInt2 = settingsJSON.optInt("app_events_session_timeout", a4.k.a());
        EnumSet enumSetA = SmartLoginOption.f7983a.a(settingsJSON.optLong("seamless_login"));
        Map mapO = o(settingsJSON.optJSONObject("android_dialog_configs"));
        String strOptString2 = settingsJSON.optString("smart_login_bookmark_icon_url");
        kotlin.jvm.internal.k.e(strOptString2, "settingsJSON.optString(S…_LOGIN_BOOKMARK_ICON_URL)");
        String strOptString3 = settingsJSON.optString("smart_login_menu_icon_url");
        kotlin.jvm.internal.k.e(strOptString3, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String strOptString4 = settingsJSON.optString("sdk_update_message");
        kotlin.jvm.internal.k.e(strOptString4, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        s sVar = new s(zOptBoolean, strOptString, zOptBoolean2, iOptInt2, enumSetA, mapO, z10, facebookRequestErrorClassification, strOptString2, strOptString3, z11, z12, jSONArrayOptJSONArray2, strOptString4, z13, z14, settingsJSON.optString("aam_rules"), settingsJSON.optString("suggested_events_setting"), settingsJSON.optString("restrictive_data_filter_params"), q(settingsJSON.optJSONObject("protected_mode_rules"), "standard_params"), q(settingsJSON.optJSONObject("protected_mode_rules"), "maca_rules"), p(settingsJSON), q(settingsJSON.optJSONObject("protected_mode_rules"), "blocklist_events"), q(settingsJSON.optJSONObject("protected_mode_rules"), "redacted_events"), q(settingsJSON.optJSONObject("protected_mode_rules"), "sensitive_params"), q(settingsJSON.optJSONObject("protected_mode_rules"), "standard_params_schema"), q(settingsJSON.optJSONObject("protected_mode_rules"), "standard_params_blocked"), r(settingsJSON.optJSONObject("protected_mode_rules")), k(jSONObjectOptJSONObject, "fb_currency"), k(jSONObjectOptJSONObject, "_valueToSum"), m(this, jSONObjectOptJSONObject, false, 2, null), l(jSONObjectOptJSONObject, true), n(settingsJSON.optJSONObject("app_events_config")));
        f7970d.put(applicationId, sVar);
        return sVar;
    }
}
