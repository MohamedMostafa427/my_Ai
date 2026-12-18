package com.facebook.internal;

import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static final a H = new a(null);
    private final JSONArray A;
    private final String B;
    private final List C;
    private final List D;
    private final List E;
    private final List F;
    private final Long G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f8235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EnumSet f8239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f8240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f8241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final FacebookRequestErrorClassification f8242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f8244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f8245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f8246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final JSONArray f8247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f8248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f8249o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f8250p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f8251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f8252r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f8253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final JSONArray f8254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final JSONArray f8255u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map f8256v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final JSONArray f8257w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final JSONArray f8258x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final JSONArray f8259y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final JSONArray f8260z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final b a(String applicationId, String actionName, String featureName) {
            Map mapG;
            kotlin.jvm.internal.k.f(applicationId, "applicationId");
            kotlin.jvm.internal.k.f(actionName, "actionName");
            kotlin.jvm.internal.k.f(featureName, "featureName");
            if (actionName.length() == 0 || featureName.length() == 0) {
                return null;
            }
            s sVarF = FetchedAppSettingsManager.f(applicationId);
            Map map = (sVarF == null || (mapG = sVarF.g()) == null) ? null : (Map) mapG.get(actionName);
            if (map != null) {
                return (b) map.get(featureName);
            }
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f8261e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f8263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f8264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f8265d;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private final int[] b(JSONArray jSONArray) {
                if (jSONArray == null) {
                    return null;
                }
                int length = jSONArray.length();
                int[] iArr = new int[length];
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = -1;
                    int iOptInt = jSONArray.optInt(i10, -1);
                    if (iOptInt == -1) {
                        String versionString = jSONArray.optString(i10);
                        if (!w0.e0(versionString)) {
                            try {
                                kotlin.jvm.internal.k.e(versionString, "versionString");
                                i11 = Integer.parseInt(versionString);
                            } catch (NumberFormatException e10) {
                                w0.k0("FacebookSDK", e10);
                            }
                            iOptInt = i11;
                        }
                    }
                    iArr[i10] = iOptInt;
                }
                return iArr;
            }

            public final b a(JSONObject dialogConfigJSON) {
                kotlin.jvm.internal.k.f(dialogConfigJSON, "dialogConfigJSON");
                String dialogNameWithFeature = dialogConfigJSON.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                if (w0.e0(dialogNameWithFeature)) {
                    return null;
                }
                kotlin.jvm.internal.k.e(dialogNameWithFeature, "dialogNameWithFeature");
                List listB0 = kotlin.text.f.B0(dialogNameWithFeature, new String[]{"|"}, false, 0, 6, null);
                if (listB0.size() != 2) {
                    return null;
                }
                String str = (String) kotlin.collections.k.M(listB0);
                String str2 = (String) kotlin.collections.k.W(listB0);
                if (w0.e0(str) || w0.e0(str2)) {
                    return null;
                }
                String strOptString = dialogConfigJSON.optString(ImagesContract.URL);
                return new b(str, str2, w0.e0(strOptString) ? null : Uri.parse(strOptString), b(dialogConfigJSON.optJSONArray("versions")), null);
            }

            private a() {
            }
        }

        public /* synthetic */ b(String str, String str2, Uri uri, int[] iArr, kotlin.jvm.internal.f fVar) {
            this(str, str2, uri, iArr);
        }

        public final String a() {
            return this.f8262a;
        }

        public final String b() {
            return this.f8263b;
        }

        public final int[] c() {
            return this.f8265d;
        }

        private b(String str, String str2, Uri uri, int[] iArr) {
            this.f8262a = str;
            this.f8263b = str2;
            this.f8264c = uri;
            this.f8265d = iArr;
        }
    }

    public s(boolean z10, String nuxContent, boolean z11, int i10, EnumSet smartLoginOptions, Map dialogConfigurations, boolean z12, FacebookRequestErrorClassification errorClassification, String smartLoginBookmarkIconURL, String smartLoginMenuIconURL, boolean z13, boolean z14, JSONArray jSONArray, String sdkUpdateMessage, boolean z15, boolean z16, String str, String str2, String str3, JSONArray jSONArray2, JSONArray jSONArray3, Map map, JSONArray jSONArray4, JSONArray jSONArray5, JSONArray jSONArray6, JSONArray jSONArray7, JSONArray jSONArray8, String str4, List list, List list2, List list3, List list4, Long l10) {
        kotlin.jvm.internal.k.f(nuxContent, "nuxContent");
        kotlin.jvm.internal.k.f(smartLoginOptions, "smartLoginOptions");
        kotlin.jvm.internal.k.f(dialogConfigurations, "dialogConfigurations");
        kotlin.jvm.internal.k.f(errorClassification, "errorClassification");
        kotlin.jvm.internal.k.f(smartLoginBookmarkIconURL, "smartLoginBookmarkIconURL");
        kotlin.jvm.internal.k.f(smartLoginMenuIconURL, "smartLoginMenuIconURL");
        kotlin.jvm.internal.k.f(sdkUpdateMessage, "sdkUpdateMessage");
        this.f8235a = z10;
        this.f8236b = nuxContent;
        this.f8237c = z11;
        this.f8238d = i10;
        this.f8239e = smartLoginOptions;
        this.f8240f = dialogConfigurations;
        this.f8241g = z12;
        this.f8242h = errorClassification;
        this.f8243i = smartLoginBookmarkIconURL;
        this.f8244j = smartLoginMenuIconURL;
        this.f8245k = z13;
        this.f8246l = z14;
        this.f8247m = jSONArray;
        this.f8248n = sdkUpdateMessage;
        this.f8249o = z15;
        this.f8250p = z16;
        this.f8251q = str;
        this.f8252r = str2;
        this.f8253s = str3;
        this.f8254t = jSONArray2;
        this.f8255u = jSONArray3;
        this.f8256v = map;
        this.f8257w = jSONArray4;
        this.f8258x = jSONArray5;
        this.f8259y = jSONArray6;
        this.f8260z = jSONArray7;
        this.A = jSONArray8;
        this.B = str4;
        this.C = list;
        this.D = list2;
        this.E = list3;
        this.F = list4;
        this.G = l10;
    }

    public final String A() {
        return this.B;
    }

    public final boolean B() {
        return this.f8235a;
    }

    public final boolean a() {
        return this.f8241g;
    }

    public final JSONArray b() {
        return this.A;
    }

    public final JSONArray c() {
        return this.f8257w;
    }

    public final boolean d() {
        return this.f8246l;
    }

    public final List e() {
        return this.C;
    }

    public final Long f() {
        return this.G;
    }

    public final Map g() {
        return this.f8240f;
    }

    public final FacebookRequestErrorClassification h() {
        return this.f8242h;
    }

    public final JSONArray i() {
        return this.f8247m;
    }

    public final boolean j() {
        return this.f8245k;
    }

    public final JSONArray k() {
        return this.f8255u;
    }

    public final String l() {
        return this.f8236b;
    }

    public final boolean m() {
        return this.f8237c;
    }

    public final List n() {
        return this.E;
    }

    public final JSONArray o() {
        return this.f8254t;
    }

    public final List p() {
        return this.D;
    }

    public final String q() {
        return this.f8251q;
    }

    public final JSONArray r() {
        return this.f8258x;
    }

    public final String s() {
        return this.f8253s;
    }

    public final JSONArray t() {
        return this.f8260z;
    }

    public final String u() {
        return this.f8248n;
    }

    public final JSONArray v() {
        return this.f8259y;
    }

    public final int w() {
        return this.f8238d;
    }

    public final EnumSet x() {
        return this.f8239e;
    }

    public final String y() {
        return this.f8252r;
    }

    public final List z() {
        return this.F;
    }
}
