package com.facebook.appevents.cloudbridge;

import android.content.SharedPreferences;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.LoggingBehavior;
import com.facebook.f0;
import com.facebook.internal.n0;
import com.facebook.internal.y0;
import com.facebook.z;
import com.google.firebase.messaging.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import kotlin.text.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7498a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7499b = b.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f7500c;

    private b() {
    }

    public static final void b() {
        try {
            GraphRequest graphRequest = new GraphRequest(null, z.n() + "/cloudbridge_settings", null, HttpMethod.GET, new GraphRequest.b() { // from class: com.facebook.appevents.cloudbridge.a
                @Override // com.facebook.GraphRequest.b
                public final void a(f0 f0Var) {
                    b.c(f0Var);
                }
            }, null, 32, null);
            n0.a aVar = n0.f8195e;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String str = f7499b;
            j.d(str, "null cannot be cast to non-null type kotlin.String");
            aVar.c(loggingBehavior, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", graphRequest);
            graphRequest.l();
        } catch (JSONException e10) {
            n0.a aVar2 = n0.f8195e;
            LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
            String str2 = f7499b;
            j.d(str2, "null cannot be cast to non-null type kotlin.String");
            aVar2.c(loggingBehavior2, str2, " \n\nGraph Request Exception: \n=============\n%s\n\n ", z7.a.b(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(f0 response) {
        j.f(response, "response");
        f7498a.d(response);
    }

    public static final Map e() {
        if (m4.a.c(b.class)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
            if (sharedPreferences == null) {
                return null;
            }
            SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
            String string = sharedPreferences.getString(settingsAPIFields.b(), null);
            SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
            String string2 = sharedPreferences.getString(settingsAPIFields2.b(), null);
            SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
            String string3 = sharedPreferences.getString(settingsAPIFields3.b(), null);
            if (string != null && !f.d0(string) && string2 != null && !f.d0(string2) && string3 != null && !f.d0(string3)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(settingsAPIFields2.b(), string2);
                linkedHashMap.put(settingsAPIFields.b(), string);
                linkedHashMap.put(settingsAPIFields3.b(), string3);
                return linkedHashMap;
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, b.class);
            return null;
        }
    }

    public final void d(f0 response) {
        Object obj;
        boolean zBooleanValue;
        j.f(response, "response");
        if (response.b() != null) {
            n0.a aVar = n0.f8195e;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String str = f7499b;
            j.d(str, "null cannot be cast to non-null type kotlin.String");
            aVar.c(loggingBehavior, str, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", response.b().toString(), String.valueOf(response.b().e()));
            Map mapE = e();
            if (mapE != null) {
                URL url = new URL(String.valueOf(mapE.get(SettingsAPIFields.URL.b())));
                AppEventsConversionsAPITransformerWebRequests.d(String.valueOf(mapE.get(SettingsAPIFields.DATASETID.b())), url.getProtocol() + "://" + url.getHost(), String.valueOf(mapE.get(SettingsAPIFields.ACCESSKEY.b())));
                f7500c = true;
                return;
            }
            return;
        }
        n0.a aVar2 = n0.f8195e;
        LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
        String TAG = f7499b;
        j.d(TAG, "null cannot be cast to non-null type kotlin.String");
        aVar2.c(loggingBehavior2, TAG, " \n\nGraph Response Received: \n================\n%s\n\n ", response);
        JSONObject jSONObjectC = response.c();
        if (jSONObjectC != null) {
            try {
                obj = jSONObjectC.get(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
            } catch (NullPointerException e10) {
                n0.a aVar3 = n0.f8195e;
                LoggingBehavior loggingBehavior3 = LoggingBehavior.APP_EVENTS;
                String TAG2 = f7499b;
                j.e(TAG2, "TAG");
                aVar3.c(loggingBehavior3, TAG2, "CloudBridge Settings API response is not a valid json: \n%s ", z7.a.b(e10));
                return;
            } catch (JSONException e11) {
                n0.a aVar4 = n0.f8195e;
                LoggingBehavior loggingBehavior4 = LoggingBehavior.APP_EVENTS;
                String TAG3 = f7499b;
                j.e(TAG3, "TAG");
                aVar4.c(loggingBehavior4, TAG3, "CloudBridge Settings API response is not a valid json: \n%s ", z7.a.b(e11));
                return;
            }
        } else {
            obj = null;
        }
        j.d(obj, "null cannot be cast to non-null type org.json.JSONArray");
        Object objO = k.O(y0.n((JSONArray) obj));
        j.c(objO);
        Map mapO = y0.o(new JSONObject((String) objO));
        String str2 = (String) mapO.get(SettingsAPIFields.URL.b());
        String str3 = (String) mapO.get(SettingsAPIFields.DATASETID.b());
        String str4 = (String) mapO.get(SettingsAPIFields.ACCESSKEY.b());
        if (str2 == null || str3 == null || str4 == null) {
            j.e(TAG, "TAG");
            aVar2.b(loggingBehavior2, TAG, "CloudBridge Settings API response doesn't have valid data");
            return;
        }
        try {
            AppEventsConversionsAPITransformerWebRequests.d(str3, str2, str4);
            g(mapO);
            SettingsAPIFields settingsAPIFields = SettingsAPIFields.ENABLED;
            if (mapO.get(settingsAPIFields.b()) != null) {
                Object obj2 = mapO.get(settingsAPIFields.b());
                j.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = ((Boolean) obj2).booleanValue();
            } else {
                zBooleanValue = false;
            }
            f7500c = zBooleanValue;
        } catch (MalformedURLException e12) {
            n0.a aVar5 = n0.f8195e;
            LoggingBehavior loggingBehavior5 = LoggingBehavior.APP_EVENTS;
            String TAG4 = f7499b;
            j.e(TAG4, "TAG");
            aVar5.c(loggingBehavior5, TAG4, "CloudBridge Settings API response doesn't have valid url\n %s ", z7.a.b(e12));
        }
    }

    public final boolean f() {
        return f7500c;
    }

    public final void g(Map map) {
        SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        if (map == null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.apply();
            return;
        }
        SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
        Object obj = map.get(settingsAPIFields.b());
        SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
        Object obj2 = map.get(settingsAPIFields2.b());
        SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
        Object obj3 = map.get(settingsAPIFields3.b());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putString(settingsAPIFields.b(), obj.toString());
        editorEdit2.putString(settingsAPIFields2.b(), obj2.toString());
        editorEdit2.putString(settingsAPIFields3.b(), obj3.toString());
        editorEdit2.apply();
        n0.a aVar = n0.f8195e;
        LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
        String str = f7499b;
        j.d(str, "null cannot be cast to non-null type kotlin.String");
        aVar.c(loggingBehavior, str, " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }
}
