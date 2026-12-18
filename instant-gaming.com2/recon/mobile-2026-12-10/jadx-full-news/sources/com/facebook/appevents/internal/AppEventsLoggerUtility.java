package com.facebook.appevents.internal;

import android.content.Context;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.internal.b;
import com.facebook.internal.m0;
import com.facebook.internal.w0;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.w;
import kotlin.jvm.internal.k;
import org.json.JSONException;
import org.json.JSONObject;
import z7.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class AppEventsLoggerUtility {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AppEventsLoggerUtility f7760a = new AppEventsLoggerUtility();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f7761b = w.j(g.a(GraphAPIActivityType.MOBILE_INSTALL_EVENT, "MOBILE_APP_INSTALL"), g.a(GraphAPIActivityType.CUSTOM_APP_EVENTS, "CUSTOM_APP_EVENTS"));

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum GraphAPIActivityType {
        MOBILE_INSTALL_EVENT,
        CUSTOM_APP_EVENTS
    }

    private AppEventsLoggerUtility() {
    }

    public static final JSONObject a(GraphAPIActivityType activityType, b bVar, String str, boolean z10, Context context) throws JSONException {
        k.f(activityType, "activityType");
        k.f(context, "context");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", f7761b.get(activityType));
        String strD = AppEventsLogger.f7308b.d();
        if (strD != null) {
            jSONObject.put("app_user_id", strD);
        }
        w0.F0(jSONObject, bVar, str, z10, context);
        try {
            w0.G0(jSONObject, context);
        } catch (Exception e10) {
            m0.f8180e.c(LoggingBehavior.APP_EVENTS, "AppEvents", "Fetching extended device info parameters failed: '%s'", e10.toString());
        }
        JSONObject jSONObjectD = w0.D();
        if (jSONObjectD != null) {
            Iterator<String> itKeys = jSONObjectD.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectD.get(next));
            }
        }
        jSONObject.put("application_package_name", context.getPackageName());
        return jSONObject;
    }
}
