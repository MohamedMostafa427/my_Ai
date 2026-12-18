package com.facebook.internal;

import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
    private final boolean f8247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EnumSet f8251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f8252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f8253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final FacebookRequestErrorClassification f8254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8255i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f8256j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f8257k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f8258l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final JSONArray f8259m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f8260n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f8261o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f8262p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f8263q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f8264r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f8265s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final JSONArray f8266t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final JSONArray f8267u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map f8268v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final JSONArray f8269w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final JSONArray f8270x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final JSONArray f8271y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final JSONArray f8272z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final b a(String applicationId, String actionName, String featureName) {
            Map mapG;
            kotlin.jvm.internal.j.f(applicationId, "applicationId");
            kotlin.jvm.internal.j.f(actionName, "actionName");
            kotlin.jvm.internal.j.f(featureName, "featureName");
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f8273e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f8275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f8276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f8277d;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
                        if (!y0.e0(versionString)) {
                            try {
                                kotlin.jvm.internal.j.e(versionString, "versionString");
                                i11 = Integer.parseInt(versionString);
                            } catch (NumberFormatException e10) {
                                y0.k0("FacebookSDK", e10);
                            }
                            iOptInt = i11;
                        }
                    }
                    iArr[i10] = iOptInt;
                }
                return iArr;
            }

            public final b a(JSONObject dialogConfigJSON) {
                kotlin.jvm.internal.j.f(dialogConfigJSON, "dialogConfigJSON");
                String dialogNameWithFeature = dialogConfigJSON.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                if (y0.e0(dialogNameWithFeature)) {
                    return null;
                }
                kotlin.jvm.internal.j.e(dialogNameWithFeature, "dialogNameWithFeature");
                List listB0 = kotlin.text.f.B0(dialogNameWithFeature, new String[]{"|"}, false, 0, 6, null);
                if (listB0.size() != 2) {
                    return null;
                }
                String str = (String) kotlin.collections.k.M(listB0);
                String str2 = (String) kotlin.collections.k.W(listB0);
                if (y0.e0(str) || y0.e0(str2)) {
                    return null;
                }
                String strOptString = dialogConfigJSON.optString(ImagesContract.URL);
                return new b(str, str2, y0.e0(strOptString) ? null : Uri.parse(strOptString), b(dialogConfigJSON.optJSONArray("versions")), null);
            }

            private a() {
            }
        }

        public /* synthetic */ b(String str, String str2, Uri uri, int[] iArr, kotlin.jvm.internal.f fVar) {
            this(str, str2, uri, iArr);
        }

        public final String a() {
            return this.f8274a;
        }

        public final String b() {
            return this.f8275b;
        }

        public final int[] c() {
            return this.f8277d;
        }

        private b(String str, String str2, Uri uri, int[] iArr) {
            this.f8274a = str;
            this.f8275b = str2;
            this.f8276c = uri;
            this.f8277d = iArr;
        }
    }

    public s(boolean z10, String nuxContent, boolean z11, int i10, EnumSet smartLoginOptions, Map dialogConfigurations, boolean z12, FacebookRequestErrorClassification errorClassification, String smartLoginBookmarkIconURL, String smartLoginMenuIconURL, boolean z13, boolean z14, JSONArray jSONArray, String sdkUpdateMessage, boolean z15, boolean z16, String str, String str2, String str3, JSONArray jSONArray2, JSONArray jSONArray3, Map map, JSONArray jSONArray4, JSONArray jSONArray5, JSONArray jSONArray6, JSONArray jSONArray7, JSONArray jSONArray8, String str4, List list, List list2, List list3, List list4, Long l10) {
        kotlin.jvm.internal.j.f(nuxContent, "nuxContent");
        kotlin.jvm.internal.j.f(smartLoginOptions, "smartLoginOptions");
        kotlin.jvm.internal.j.f(dialogConfigurations, "dialogConfigurations");
        kotlin.jvm.internal.j.f(errorClassification, "errorClassification");
        kotlin.jvm.internal.j.f(smartLoginBookmarkIconURL, "smartLoginBookmarkIconURL");
        kotlin.jvm.internal.j.f(smartLoginMenuIconURL, "smartLoginMenuIconURL");
        kotlin.jvm.internal.j.f(sdkUpdateMessage, "sdkUpdateMessage");
        this.f8247a = z10;
        this.f8248b = nuxContent;
        this.f8249c = z11;
        this.f8250d = i10;
        this.f8251e = smartLoginOptions;
        this.f8252f = dialogConfigurations;
        this.f8253g = z12;
        this.f8254h = errorClassification;
        this.f8255i = smartLoginBookmarkIconURL;
        this.f8256j = smartLoginMenuIconURL;
        this.f8257k = z13;
        this.f8258l = z14;
        this.f8259m = jSONArray;
        this.f8260n = sdkUpdateMessage;
        this.f8261o = z15;
        this.f8262p = z16;
        this.f8263q = str;
        this.f8264r = str2;
        this.f8265s = str3;
        this.f8266t = jSONArray2;
        this.f8267u = jSONArray3;
        this.f8268v = map;
        this.f8269w = jSONArray4;
        this.f8270x = jSONArray5;
        this.f8271y = jSONArray6;
        this.f8272z = jSONArray7;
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
        return this.f8247a;
    }

    public final boolean a() {
        return this.f8253g;
    }

    public final JSONArray b() {
        return this.A;
    }

    public final JSONArray c() {
        return this.f8269w;
    }

    public final boolean d() {
        return this.f8258l;
    }

    public final List e() {
        return this.C;
    }

    public final Long f() {
        return this.G;
    }

    public final Map g() {
        return this.f8252f;
    }

    public final FacebookRequestErrorClassification h() {
        return this.f8254h;
    }

    public final JSONArray i() {
        return this.f8259m;
    }

    public final boolean j() {
        return this.f8257k;
    }

    public final JSONArray k() {
        return this.f8267u;
    }

    public final String l() {
        return this.f8248b;
    }

    public final boolean m() {
        return this.f8249c;
    }

    public final List n() {
        return this.E;
    }

    public final JSONArray o() {
        return this.f8266t;
    }

    public final List p() {
        return this.D;
    }

    public final String q() {
        return this.f8263q;
    }

    public final JSONArray r() {
        return this.f8270x;
    }

    public final String s() {
        return this.f8265s;
    }

    public final JSONArray t() {
        return this.f8272z;
    }

    public final String u() {
        return this.f8260n;
    }

    public final JSONArray v() {
        return this.f8271y;
    }

    public final int w() {
        return this.f8250d;
    }

    public final EnumSet x() {
        return this.f8251e;
    }

    public final String y() {
        return this.f8264r;
    }

    public final List z() {
        return this.F;
    }
}
