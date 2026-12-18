package com.facebook.appevents.ondeviceprocessing;

import android.os.Bundle;
import com.facebook.appevents.AppEvent;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import java.util.List;
import kotlin.jvm.internal.k;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7816a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7817b = RemoteServiceWrapper.class.getSimpleName();

    private b() {
    }

    public static final Bundle a(RemoteServiceWrapper.EventType eventType, String applicationId, List appEvents) {
        if (m4.a.c(b.class)) {
            return null;
        }
        try {
            k.f(eventType, "eventType");
            k.f(applicationId, "applicationId");
            k.f(appEvents, "appEvents");
            Bundle bundle = new Bundle();
            bundle.putString("event", eventType.toString());
            bundle.putString("app_id", applicationId);
            if (RemoteServiceWrapper.EventType.CUSTOM_APP_EVENTS != eventType) {
                return bundle;
            }
            JSONArray jSONArrayB = f7816a.b(appEvents, applicationId);
            if (jSONArrayB.length() == 0) {
                return null;
            }
            bundle.putString("custom_events", jSONArrayB.toString());
            return bundle;
        } catch (Throwable th) {
            m4.a.b(th, b.class);
            return null;
        }
    }

    private final JSONArray b(List list, String str) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            List<AppEvent> listM0 = kotlin.collections.k.m0(list);
            v3.a.d(listM0);
            boolean zC = c(str);
            for (AppEvent appEvent : listM0) {
                if (!appEvent.h() || (appEvent.h() && zC)) {
                    jSONArray.put(appEvent.e());
                }
            }
            return jSONArray;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final boolean c(String str) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(str, false);
            if (sVarV != null) {
                return sVarV.B();
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }
}
