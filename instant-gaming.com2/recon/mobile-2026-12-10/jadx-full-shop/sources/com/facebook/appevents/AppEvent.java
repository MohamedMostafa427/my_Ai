package com.facebook.appevents;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.internal.n0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.o;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AppEvent implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7318a = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashSet f7319c = new HashSet();
    private static final long serialVersionUID = 1;
    private final boolean inBackground;
    private final boolean isImplicit;
    private final JSONObject jsonObject;
    private final String name;
    private final JSONObject operationalJsonObject;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class SerializationProxyV2 implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7320a = new a(null);
        private static final long serialVersionUID = 20160803001L;
        private final boolean inBackground;
        private final boolean isImplicit;
        private final String jsonString;
        private final String operationalJsonString;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private a() {
            }
        }

        public SerializationProxyV2(String jsonString, String operationalJsonString, boolean z10, boolean z11) {
            j.f(jsonString, "jsonString");
            j.f(operationalJsonString, "operationalJsonString");
            this.jsonString = jsonString;
            this.operationalJsonString = operationalJsonString;
            this.isImplicit = z10;
            this.inBackground = z11;
        }

        private final Object readResolve() {
            return new AppEvent(this.jsonString, this.operationalJsonString, this.isImplicit, this.inBackground, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(String identifier) {
            boolean zContains;
            j.f(identifier, "identifier");
            if (identifier.length() == 0 || identifier.length() > 40) {
                n nVar = n.f15029a;
                String str = String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{identifier, 40}, 2));
                j.e(str, "format(locale, format, *args)");
                throw new FacebookException(str);
            }
            synchronized (AppEvent.f7319c) {
                zContains = AppEvent.f7319c.contains(identifier);
                m mVar = m.f18844a;
            }
            if (zContains) {
                return;
            }
            if (new Regex("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$").c(identifier)) {
                synchronized (AppEvent.f7319c) {
                    AppEvent.f7319c.add(identifier);
                }
            } else {
                n nVar2 = n.f15029a;
                String str2 = String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{identifier}, 1));
                j.e(str2, "format(format, *args)");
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
        f7318a.a(str2);
        JSONObject jSONObject = new JSONObject();
        String strE = d4.a.e(str2);
        if (j.a(strE, str2)) {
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
        n0.a aVar = n0.f8195e;
        LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
        String string = jSONObject.toString();
        j.e(string, "eventObject.toString()");
        aVar.c(loggingBehavior, "AppEvents", "Created app event '%s'", string);
        return jSONObject;
    }

    private final Map i(Bundle bundle, boolean z10) {
        HashMap map = new HashMap();
        for (String key : bundle.keySet()) {
            a aVar = f7318a;
            j.e(key, "key");
            aVar.a(key);
            Object obj = bundle.get(key);
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                n nVar = n.f15029a;
                String str = String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, key}, 2));
                j.e(str, "format(format, *args)");
                throw new FacebookException(str);
            }
            map.put(key, obj.toString());
        }
        if (!z10) {
            z3.c.c(map);
            Map mapB = o.b(map);
            d4.a.f(mapB, this.name);
            v3.a.c(mapB, this.name);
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
        j.e(string, "jsonObject.toString()");
        String string2 = this.operationalJsonObject.toString();
        j.e(string2, "operationalJsonObject.toString()");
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
        n nVar = n.f15029a;
        String str = String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{this.jsonObject.optString("_eventName"), Boolean.valueOf(this.isImplicit), this.jsonObject.toString()}, 3));
        j.e(str, "format(format, *args)");
        return str;
    }

    public /* synthetic */ AppEvent(String str, String str2, Double d10, Bundle bundle, boolean z10, boolean z11, UUID uuid, g gVar, String str3, String str4, int i10, kotlin.jvm.internal.f fVar) {
        this(str, str2, d10, bundle, z10, z11, uuid, (i10 & 128) != 0 ? null : gVar, (i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : str3, (i10 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str4);
    }

    public AppEvent(String contextName, String eventName, Double d10, Bundle bundle, boolean z10, boolean z11, UUID uuid, g gVar, String str, String str2) {
        JSONObject jSONObjectE;
        j.f(contextName, "contextName");
        j.f(eventName, "eventName");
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
        j.e(strOptString, "jsonObject.optString(Con…nts.EVENT_NAME_EVENT_KEY)");
        this.name = strOptString;
        this.inBackground = z11;
    }
}
