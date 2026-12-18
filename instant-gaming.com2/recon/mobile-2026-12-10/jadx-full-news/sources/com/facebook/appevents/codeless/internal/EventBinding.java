package com.facebook.appevents.codeless.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class EventBinding {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f7529j = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MappingMethod f7531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ActionType f7532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f7534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f7535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f7536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7538i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum ActionType {
        CLICK,
        SELECTED,
        TEXT_CHANGED
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum MappingMethod {
        MANUAL,
        INFERENCE
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        public final EventBinding a(JSONObject mapping) throws JSONException {
            k.f(mapping, "mapping");
            String eventName = mapping.getString("event_name");
            String string = mapping.getString(FirebaseAnalytics.Param.METHOD);
            k.e(string, "mapping.getString(\"method\")");
            Locale ENGLISH = Locale.ENGLISH;
            k.e(ENGLISH, "ENGLISH");
            String upperCase = string.toUpperCase(ENGLISH);
            k.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
            MappingMethod mappingMethodValueOf = MappingMethod.valueOf(upperCase);
            String string2 = mapping.getString("event_type");
            k.e(string2, "mapping.getString(\"event_type\")");
            k.e(ENGLISH, "ENGLISH");
            String upperCase2 = string2.toUpperCase(ENGLISH);
            k.e(upperCase2, "this as java.lang.String).toUpperCase(locale)");
            ActionType actionTypeValueOf = ActionType.valueOf(upperCase2);
            String appVersion = mapping.getString("app_version");
            JSONArray jSONArray = mapping.getJSONArray("path");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jsonPath = jSONArray.getJSONObject(i10);
                k.e(jsonPath, "jsonPath");
                arrayList.add(new PathComponent(jsonPath));
            }
            String pathType = mapping.optString("path_type", "absolute");
            JSONArray jSONArrayOptJSONArray = mapping.optJSONArray("parameters");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length2 = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    JSONObject jsonParameter = jSONArrayOptJSONArray.getJSONObject(i11);
                    k.e(jsonParameter, "jsonParameter");
                    arrayList2.add(new u3.a(jsonParameter));
                }
            }
            String componentId = mapping.optString("component_id");
            String activityName = mapping.optString("activity_name");
            k.e(eventName, "eventName");
            k.e(appVersion, "appVersion");
            k.e(componentId, "componentId");
            k.e(pathType, "pathType");
            k.e(activityName, "activityName");
            return new EventBinding(eventName, mappingMethodValueOf, actionTypeValueOf, appVersion, arrayList, arrayList2, componentId, pathType, activityName);
        }

        public final List b(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                try {
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i10);
                        k.e(jSONObject, "array.getJSONObject(i)");
                        arrayList.add(a(jSONObject));
                    }
                } catch (IllegalArgumentException | JSONException unused) {
                }
            }
            return arrayList;
        }

        private a() {
        }
    }

    public EventBinding(String eventName, MappingMethod method, ActionType type, String appVersion, List path, List parameters, String componentId, String pathType, String activityName) {
        k.f(eventName, "eventName");
        k.f(method, "method");
        k.f(type, "type");
        k.f(appVersion, "appVersion");
        k.f(path, "path");
        k.f(parameters, "parameters");
        k.f(componentId, "componentId");
        k.f(pathType, "pathType");
        k.f(activityName, "activityName");
        this.f7530a = eventName;
        this.f7531b = method;
        this.f7532c = type;
        this.f7533d = appVersion;
        this.f7534e = path;
        this.f7535f = parameters;
        this.f7536g = componentId;
        this.f7537h = pathType;
        this.f7538i = activityName;
    }

    public final String a() {
        return this.f7538i;
    }

    public final String b() {
        return this.f7530a;
    }

    public final List c() {
        List listUnmodifiableList = Collections.unmodifiableList(this.f7535f);
        k.e(listUnmodifiableList, "unmodifiableList(parameters)");
        return listUnmodifiableList;
    }

    public final List d() {
        List listUnmodifiableList = Collections.unmodifiableList(this.f7534e);
        k.e(listUnmodifiableList, "unmodifiableList(path)");
        return listUnmodifiableList;
    }
}
