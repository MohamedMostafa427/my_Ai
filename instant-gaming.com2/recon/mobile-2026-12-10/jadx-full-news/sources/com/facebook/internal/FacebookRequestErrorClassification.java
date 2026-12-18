package com.facebook.internal;

import com.facebook.FacebookRequestError;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class FacebookRequestErrorClassification {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f7923g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final z7.f f7924h = kotlin.a.b(new m8.a() { // from class: com.facebook.internal.FacebookRequestErrorClassification$Companion$defaultErrorClassification$2
        @Override // m8.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FacebookRequestErrorClassification invoke() {
            return FacebookRequestErrorClassification.f7923g.d();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f7925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f7926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f7927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7930f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final FacebookRequestErrorClassification d() {
            return new FacebookRequestErrorClassification(null, kotlin.collections.w.j(z7.g.a(2, null), z7.g.a(4, null), z7.g.a(9, null), z7.g.a(17, null), z7.g.a(341, null)), kotlin.collections.w.j(z7.g.a(Integer.valueOf(R.styleable.AppCompatTheme_textAppearanceLargePopupMenu), null), z7.g.a(190, null), z7.g.a(412, null)), null, null, null);
        }

        private final Map e(JSONObject jSONObject) {
            int iOptInt;
            HashSet hashSet;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(FirebaseAnalytics.Param.ITEMS);
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                return null;
            }
            HashMap map = new HashMap();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("code")) != 0) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("subcodes");
                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                        hashSet = null;
                    } else {
                        hashSet = new HashSet();
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i11 = 0; i11 < length2; i11++) {
                            int iOptInt2 = jSONArrayOptJSONArray2.optInt(i11);
                            if (iOptInt2 != 0) {
                                hashSet.add(Integer.valueOf(iOptInt2));
                            }
                        }
                    }
                    map.put(Integer.valueOf(iOptInt), hashSet);
                }
            }
            return map;
        }

        public final FacebookRequestErrorClassification b(JSONArray jSONArray) {
            String strOptString;
            if (jSONArray == null) {
                return null;
            }
            int length = jSONArray.length();
            Map mapE = null;
            Map mapE2 = null;
            Map mapE3 = null;
            String strOptString2 = null;
            String strOptString3 = null;
            String strOptString4 = null;
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME)) != null) {
                    if (kotlin.text.f.A(strOptString, "other", true)) {
                        strOptString2 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapE = e(jSONObjectOptJSONObject);
                    } else if (kotlin.text.f.A(strOptString, "transient", true)) {
                        strOptString3 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapE2 = e(jSONObjectOptJSONObject);
                    } else if (kotlin.text.f.A(strOptString, "login_recoverable", true)) {
                        strOptString4 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapE3 = e(jSONObjectOptJSONObject);
                    }
                }
            }
            return new FacebookRequestErrorClassification(mapE, mapE2, mapE3, strOptString2, strOptString3, strOptString4);
        }

        public final FacebookRequestErrorClassification c() {
            return (FacebookRequestErrorClassification) FacebookRequestErrorClassification.f7924h.getValue();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7932a;

        static {
            int[] iArr = new int[FacebookRequestError.Category.values().length];
            try {
                iArr[FacebookRequestError.Category.OTHER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FacebookRequestError.Category.LOGIN_RECOVERABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FacebookRequestError.Category.TRANSIENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7932a = iArr;
        }
    }

    public FacebookRequestErrorClassification(Map map, Map map2, Map map3, String str, String str2, String str3) {
        this.f7925a = map;
        this.f7926b = map2;
        this.f7927c = map3;
        this.f7928d = str;
        this.f7929e = str2;
        this.f7930f = str3;
    }

    public final FacebookRequestError.Category b(int i10, int i11, boolean z10) {
        Set set;
        Set set2;
        Set set3;
        if (z10) {
            return FacebookRequestError.Category.TRANSIENT;
        }
        Map map = this.f7925a;
        if (map != null && map.containsKey(Integer.valueOf(i10)) && ((set3 = (Set) this.f7925a.get(Integer.valueOf(i10))) == null || set3.contains(Integer.valueOf(i11)))) {
            return FacebookRequestError.Category.OTHER;
        }
        Map map2 = this.f7927c;
        if (map2 != null && map2.containsKey(Integer.valueOf(i10)) && ((set2 = (Set) this.f7927c.get(Integer.valueOf(i10))) == null || set2.contains(Integer.valueOf(i11)))) {
            return FacebookRequestError.Category.LOGIN_RECOVERABLE;
        }
        Map map3 = this.f7926b;
        return (map3 != null && map3.containsKey(Integer.valueOf(i10)) && ((set = (Set) this.f7926b.get(Integer.valueOf(i10))) == null || set.contains(Integer.valueOf(i11)))) ? FacebookRequestError.Category.TRANSIENT : FacebookRequestError.Category.OTHER;
    }

    public final String c(FacebookRequestError.Category category) {
        int i10 = category == null ? -1 : b.f7932a[category.ordinal()];
        if (i10 == 1) {
            return this.f7928d;
        }
        if (i10 == 2) {
            return this.f7930f;
        }
        if (i10 != 3) {
            return null;
        }
        return this.f7929e;
    }
}
