package com.facebook.appevents;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.internal.m0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.p;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class AppEvent implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7305a = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashSet f7306c = new HashSet();
    private static final long serialVersionUID = 1;
    private final boolean inBackground;
    private final boolean isImplicit;
    private final JSONObject jsonObject;
    private final String name;
    private final JSONObject operationalJsonObject;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class SerializationProxyV2 implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7307a = new a(null);
        private static final long serialVersionUID = 20160803001L;
        private final boolean inBackground;
        private final boolean isImplicit;
        private final String jsonString;
        private final String operationalJsonString;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private a() {
            }
        }

        public SerializationProxyV2(String jsonString, String operationalJsonString, boolean z10, boolean z11) {
            k.f(jsonString, "jsonString");
            k.f(operationalJsonString, "operationalJsonString");
            this.jsonString = jsonString;
            this.operationalJsonString = operationalJsonString;
            this.isImplicit = z10;
            this.inBackground = z11;
        }

        private final Object readResolve() {
            return new AppEvent(this.jsonString, this.operationalJsonString, this.isImplicit, this.inBackground, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(String identifier) {
            boolean zContains;
            k.f(identifier, "identifier");
            if (identifier.length() == 0 || identifier.length() > 40) {
                o oVar = o.f15013a;
                String str = String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{identifier, 40}, 2));
                k.e(str, "format(locale, format, *args)");
                throw new FacebookException(str);
            }
            synchronized (AppEvent.f7306c) {
                zContains = AppEvent.f7306c.contains(identifier);
                m mVar = m.f18828a;
            }
            if (zContains) {
                return;
            }
            if (new Regex("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$").c(identifier)) {
                synchronized (AppEvent.f7306c) {
                    AppEvent.f7306c.add(identifier);
                }
            } else {
                o oVar2 = o.f15013a;
                String str2 = String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{identifier}, 1));
                k.e(str2, "format(format, *args)");
                throw new FacebookException(str2);
            }
        }

        private a() {
        }
    }

    public /* synthetic */ AppEvent(String str, String str2, boolean z10, boolean z11, kotlin.jvm.internal.f fVar) {
        this(str, str2, z10, z11);
    }

    private final JSONObject d(String str, String str2, Double d10, Bundle bundle, UUID uuid, String str3, String str4) throws JSONException {
        f7305a.a(str2);
        JSONObject jSONObject = new JSONObject();
        String strE = d4.a.e(str2);
        if (k.a(strE, str2)) {
            strE = z3.e.d(str2);
        }
        jSONObject.put("_eventName", strE);
        jSONObject.put("_logTime", System.currentTimeMillis() / ((long) 1000));
        jSONObject.put("_ui", str);
        if (uuid != null) {
            jSONObject.put("_session_id", uuid);
        }
        if (bundle != null) {
            Map mapJ = j(this, bundle, false, 2, null);
            for (String str5 : mapJ.keySet()) {
                jSONObject.put(str5, mapJ.get(str5));
            }
        }
        if (str3 != null && str3.length() != 0) {
            jSONObject.put("inbound_url", str3);
        }
        if (str4 != null && str4.length() != 0) {
            jSONObject.put("fb_screen_title", str4);
        }
        if (d10 != null) {
            jSONObject.put("_valueToSum", d10.doubleValue());
        }
        if (this.inBackground) {
            jSONObject.put("_inBackground", "1");
        }
        if (this.isImplicit) {
            jSONObject.put("_implicitlyLogged", "1");
            return jSONObject;
        }
        m0.a aVar = m0.f8180e;
        LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
        String string = jSONObject.toString();
        k.e(string, "eventObject.toString()");
        aVar.c(loggingBehavior, "AppEvents", "Created app event '%s'", string);
        return jSONObject;
    }

    private final Map i(Bundle bundle, boolean z10) {
        HashMap map = new HashMap();
        for (String key : bundle.keySet()) {
            a aVar = f7305a;
            k.e(key, "key");
            aVar.a(key);
            Object obj = bundle.get(key);
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                o oVar = o.f15013a;
                String str = String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, key}, 2));
                k.e(str, "format(format, *args)");
                throw new FacebookException(str);
            }
            map.put(key, obj.toString());
        }
        if (!z10) {
            z3.c.c(map);
            d4.a.f(p.b(map), this.name);
            v3.a.c(p.b(map), this.name);
        }
        return map;
    }

    static /* synthetic */ Map j(AppEvent appEvent, Bundle bundle, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return appEvent.i(bundle, z10);
    }

    private final Object writeReplace() {
        String string = this.jsonObject.toString();
        k.e(string, "jsonObject.toString()");
        String string2 = this.operationalJsonObject.toString();
        k.e(string2, "operationalJsonObject.toString()");
        return new SerializationProxyV2(string, string2, this.isImplicit, this.inBackground);
    }

    public final boolean b() {
        return this.isImplicit;
    }

    public final JSONObject c() {
        return this.jsonObject;
    }

    public final JSONObject e() {
        return this.jsonObject;
    }

    public final String f() {
        return this.name;
    }

    public final JSONObject g() {
        return this.operationalJsonObject;
    }

    public final boolean h() {
        return this.isImplicit;
    }

    public String toString() {
        o oVar = o.f15013a;
        String str = String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{this.jsonObject.optString("_eventName"), Boolean.valueOf(this.isImplicit), this.jsonObject.toString()}, 3));
        k.e(str, "format(format, *args)");
        return str;
    }

    public /* synthetic */ AppEvent(String str, String str2, Double d10, Bundle bundle, boolean z10, boolean z11, UUID uuid, g gVar, String str3, String str4, int i10, kotlin.jvm.internal.f fVar) {
        this(str, str2, d10, bundle, z10, z11, uuid, (i10 & 128) != 0 ? null : gVar, (i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : str3, (i10 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str4);
    }

    public AppEvent(String contextName, String eventName, Double d10, Bundle bundle, boolean z10, boolean z11, UUID uuid, g gVar, String str, String str2) {
        JSONObject jSONObjectE;
        k.f(contextName, "contextName");
        k.f(eventName, "eventName");
        this.isImplicit = z10;
        this.inBackground = z11;
        this.name = eventName;
        this.operationalJsonObject = (gVar == null || (jSONObjectE = gVar.e()) == null) ? new JSONObject() : jSONObjectE;
        this.jsonObject = d(contextName, eventName, d10, bundle, uuid, str, str2);
    }

    private AppEvent(String str, String str2, boolean z10, boolean z11) {
        JSONObject jSONObject = new JSONObject(str);
        this.jsonObject = jSONObject;
        this.operationalJsonObject = new JSONObject(str2);
        this.isImplicit = z10;
        String strOptString = jSONObject.optString("_eventName");
        k.e(strOptString, "jsonObject.optString(Con…nts.EVENT_NAME_EVENT_KEY)");
        this.name = strOptString;
        this.inBackground = z11;
    }
}
