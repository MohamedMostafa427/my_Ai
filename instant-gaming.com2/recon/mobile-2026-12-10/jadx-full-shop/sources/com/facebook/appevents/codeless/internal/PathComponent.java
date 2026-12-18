package com.facebook.appevents.codeless.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class PathComponent {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f7559i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f7566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f7567h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum MatchBitmaskType {
        ID(1),
        TEXT(2),
        TAG(4),
        DESCRIPTION(8),
        HINT(16);

        private final int value;

        MatchBitmaskType(int i10) {
            this.value = i10;
        }

        public final int b() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    public PathComponent(JSONObject component) throws JSONException {
        j.f(component, "component");
        String string = component.getString("class_name");
        j.e(string, "component.getString(PATH_CLASS_NAME_KEY)");
        this.f7560a = string;
        this.f7561b = component.optInt(FirebaseAnalytics.Param.INDEX, -1);
        this.f7562c = component.optInt("id");
        String strOptString = component.optString("text");
        j.e(strOptString, "component.optString(PATH_TEXT_KEY)");
        this.f7563d = strOptString;
        String strOptString2 = component.optString("tag");
        j.e(strOptString2, "component.optString(PATH_TAG_KEY)");
        this.f7564e = strOptString2;
        String strOptString3 = component.optString("description");
        j.e(strOptString3, "component.optString(PATH_DESCRIPTION_KEY)");
        this.f7565f = strOptString3;
        String strOptString4 = component.optString("hint");
        j.e(strOptString4, "component.optString(PATH_HINT_KEY)");
        this.f7566g = strOptString4;
        this.f7567h = component.optInt("match_bitmask");
    }

    public final String a() {
        return this.f7560a;
    }

    public final String b() {
        return this.f7565f;
    }

    public final String c() {
        return this.f7566g;
    }

    public final int d() {
        return this.f7562c;
    }

    public final int e() {
        return this.f7561b;
    }

    public final int f() {
        return this.f7567h;
    }

    public final String g() {
        return this.f7564e;
    }

    public final String h() {
        return this.f7563d;
    }
}
