package com.facebook.appevents.codeless.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class PathComponent {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f7546i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f7553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f7554h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    public PathComponent(JSONObject component) throws JSONException {
        k.f(component, "component");
        String string = component.getString("class_name");
        k.e(string, "component.getString(PATH_CLASS_NAME_KEY)");
        this.f7547a = string;
        this.f7548b = component.optInt(FirebaseAnalytics.Param.INDEX, -1);
        this.f7549c = component.optInt("id");
        String strOptString = component.optString("text");
        k.e(strOptString, "component.optString(PATH_TEXT_KEY)");
        this.f7550d = strOptString;
        String strOptString2 = component.optString("tag");
        k.e(strOptString2, "component.optString(PATH_TAG_KEY)");
        this.f7551e = strOptString2;
        String strOptString3 = component.optString("description");
        k.e(strOptString3, "component.optString(PATH_DESCRIPTION_KEY)");
        this.f7552f = strOptString3;
        String strOptString4 = component.optString("hint");
        k.e(strOptString4, "component.optString(PATH_HINT_KEY)");
        this.f7553g = strOptString4;
        this.f7554h = component.optInt("match_bitmask");
    }

    public final String a() {
        return this.f7547a;
    }

    public final String b() {
        return this.f7552f;
    }

    public final String c() {
        return this.f7553g;
    }

    public final int d() {
        return this.f7549c;
    }

    public final int e() {
        return this.f7548b;
    }

    public final int f() {
        return this.f7554h;
    }

    public final String g() {
        return this.f7551e;
    }

    public final String h() {
        return this.f7550d;
    }
}
