package com.facebook.appevents.codeless.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class EventBinding {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f7542j = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MappingMethod f7544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ActionType f7545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f7547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f7548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f7549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7551i;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum ActionType {
        CLICK,
        SELECTED,
        TEXT_CHANGED
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum MappingMethod {
        MANUAL,
        INFERENCE
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        public final EventBinding a(JSONObject mapping) throws JSONException {
            j.f(mapping, "mapping");
            String eventName = mapping.getString("event_name");
            String string = mapping.getString(FirebaseAnalytics.Param.METHOD);
            j.e(string, "mapping.getString(\"method\")");
            Locale ENGLISH = Locale.ENGLISH;
            j.e(ENGLISH, "ENGLISH");
            String upperCase = string.toUpperCase(ENGLISH);
            j.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
            MappingMethod mappingMethodValueOf = MappingMethod.valueOf(upperCase);
            String string2 = mapping.getString("event_type");
            j.e(string2, "mapping.getString(\"event_type\")");
            j.e(ENGLISH, "ENGLISH");
            String upperCase2 = string2.toUpperCase(ENGLISH);
            j.e(upperCase2, "this as java.lang.String).toUpperCase(locale)");
            ActionType actionTypeValueOf = ActionType.valueOf(upperCase2);
            String appVersion = mapping.getString("app_version");
            JSONArray jSONArray = mapping.getJSONArray("path");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jsonPath = jSONArray.getJSONObject(i10);
                j.e(jsonPath, "jsonPath");
                arrayList.add(new PathComponent(jsonPath));
            }
            String pathType = mapping.optString("path_type", "absolute");
            JSONArray jSONArrayOptJSONArray = mapping.optJSONArray("parameters");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length2 = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    JSONObject jsonParameter = jSONArrayOptJSONArray.getJSONObject(i11);
                    j.e(jsonParameter, "jsonParameter");
                    arrayList2.add(new u3.a(jsonParameter));
                }
            }
            String componentId = mapping.optString("component_id");
            String activityName = mapping.optString("activity_name");
            j.e(eventName, "eventName");
            j.e(appVersion, "appVersion");
            j.e(componentId, "componentId");
            j.e(pathType, "pathType");
            j.e(activityName, "activityName");
            return new EventBinding(eventName, mappingMethodValueOf, actionTypeValueOf, appVersion, arrayList, arrayList2, componentId, pathType, activityName);
        }

        public final List b(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                try {
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i10);
                        j.e(jSONObject, "array.getJSONObject(i)");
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
        j.f(eventName, "eventName");
        j.f(method, "method");
        j.f(type, "type");
        j.f(appVersion, "appVersion");
        j.f(path, "path");
        j.f(parameters, "parameters");
        j.f(componentId, "componentId");
        j.f(pathType, "pathType");
        j.f(activityName, "activityName");
        this.f7543a = eventName;
        this.f7544b = method;
        this.f7545c = type;
        this.f7546d = appVersion;
        this.f7547e = path;
        this.f7548f = parameters;
        this.f7549g = componentId;
        this.f7550h = pathType;
        this.f7551i = activityName;
    }

    public final String a() {
        return this.f7551i;
    }

    public final String b() {
        return this.f7543a;
    }

    public final List c() {
        List listUnmodifiableList = Collections.unmodifiableList(this.f7548f);
        j.e(listUnmodifiableList, "unmodifiableList(parameters)");
        return listUnmodifiableList;
    }

    public final List d() {
        List listUnmodifiableList = Collections.unmodifiableList(this.f7547e);
        j.e(listUnmodifiableList, "unmodifiableList(path)");
        return listUnmodifiableList;
    }
}
