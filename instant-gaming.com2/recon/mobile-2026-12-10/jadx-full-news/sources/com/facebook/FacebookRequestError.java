package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.w0;
import com.google.firebase.messaging.Constants;
import java.net.HttpURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class FacebookRequestError implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7225a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7226c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7227e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f7230j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final JSONObject f7231k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final JSONObject f7232l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f7233m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final HttpURLConnection f7234n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f7235o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private FacebookException f7236p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Category f7237q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f7238r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f7223s = new b(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final c f7224t = new c(200, 299);
    public static final Parcelable.Creator<FacebookRequestError> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum Category {
        LOGIN_RECOVERABLE,
        OTHER,
        TRANSIENT
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FacebookRequestError createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.k.f(parcel, "parcel");
            return new FacebookRequestError(parcel, (kotlin.jvm.internal.f) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FacebookRequestError[] newArray(int i10) {
            return new FacebookRequestError[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final FacebookRequestError a(JSONObject singleResult, Object obj, HttpURLConnection httpURLConnection) {
            String strOptString;
            int iOptInt;
            String str;
            boolean zOptBoolean;
            String strOptString2;
            String strOptString3;
            String str2 = "body";
            kotlin.jvm.internal.k.f(singleResult, "singleResult");
            try {
                if (singleResult.has("code")) {
                    int i10 = singleResult.getInt("code");
                    Object objP = w0.P(singleResult, "body", "FACEBOOK_NON_JSON_RESULT");
                    if (objP == null || !(objP instanceof JSONObject)) {
                        str2 = "body";
                    } else {
                        boolean z10 = true;
                        int iOptInt2 = -1;
                        if (((JSONObject) objP).has(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                            JSONObject jSONObject = (JSONObject) w0.P((JSONObject) objP, Constants.IPC_BUNDLE_KEY_SEND_ERROR, null);
                            String strOptString4 = jSONObject != null ? jSONObject.optString("type", null) : null;
                            strOptString = jSONObject != null ? jSONObject.optString("message", null) : null;
                            int iOptInt3 = jSONObject != null ? jSONObject.optInt("code", -1) : -1;
                            iOptInt2 = jSONObject != null ? jSONObject.optInt("error_subcode", -1) : -1;
                            strOptString3 = jSONObject != null ? jSONObject.optString("error_user_msg", null) : null;
                            iOptInt = iOptInt2;
                            iOptInt2 = iOptInt3;
                            str = strOptString4;
                            strOptString2 = jSONObject != null ? jSONObject.optString("error_user_title", null) : null;
                            zOptBoolean = jSONObject != null ? jSONObject.optBoolean("is_transient", false) : false;
                        } else if (((JSONObject) objP).has("error_code") || ((JSONObject) objP).has("error_msg") || ((JSONObject) objP).has("error_reason")) {
                            String strOptString5 = ((JSONObject) objP).optString("error_reason", null);
                            strOptString = ((JSONObject) objP).optString("error_msg", null);
                            iOptInt2 = ((JSONObject) objP).optInt("error_code", -1);
                            iOptInt = ((JSONObject) objP).optInt("error_subcode", -1);
                            str = strOptString5;
                            zOptBoolean = false;
                            strOptString2 = null;
                            strOptString3 = null;
                        } else {
                            z10 = false;
                            zOptBoolean = false;
                            iOptInt = -1;
                            str = null;
                            strOptString2 = null;
                            strOptString = null;
                            strOptString3 = null;
                        }
                        if (z10) {
                            return new FacebookRequestError(i10, iOptInt2, iOptInt, str, strOptString, strOptString2, strOptString3, (JSONObject) objP, singleResult, obj, httpURLConnection, null, zOptBoolean, null);
                        }
                    }
                    if (!c().a(i10)) {
                        return new FacebookRequestError(i10, -1, -1, null, null, null, null, singleResult.has(str2) ? (JSONObject) w0.P(singleResult, str2, "FACEBOOK_NON_JSON_RESULT") : null, singleResult, obj, httpURLConnection, null, false, null);
                    }
                }
            } catch (JSONException unused) {
            }
            return null;
        }

        public final synchronized FacebookRequestErrorClassification b() {
            com.facebook.internal.s sVarF = FetchedAppSettingsManager.f(z.n());
            if (sVarF == null) {
                return FacebookRequestErrorClassification.f7923g.c();
            }
            return sVarF.h();
        }

        public final c c() {
            return FacebookRequestError.f7224t;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7244b;

        public c(int i10, int i11) {
            this.f7243a = i10;
            this.f7244b = i11;
        }

        public final boolean a(int i10) {
            return i10 <= this.f7244b && this.f7243a <= i10;
        }
    }

    public /* synthetic */ FacebookRequestError(int i10, int i11, int i12, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, FacebookException facebookException, boolean z10, kotlin.jvm.internal.f fVar) {
        this(i10, i11, i12, str, str2, str3, str4, jSONObject, jSONObject2, obj, httpURLConnection, facebookException, z10);
    }

    public final int b() {
        return this.f7226c;
    }

    public final String c() {
        String str = this.f7235o;
        if (str != null) {
            return str;
        }
        FacebookException facebookException = this.f7236p;
        if (facebookException != null) {
            return facebookException.getLocalizedMessage();
        }
        return null;
    }

    public final String d() {
        return this.f7228h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final FacebookException e() {
        return this.f7236p;
    }

    public final int f() {
        return this.f7225a;
    }

    public final int g() {
        return this.f7227e;
    }

    public String toString() {
        String str = "{HttpStatus: " + this.f7225a + ", errorCode: " + this.f7226c + ", subErrorCode: " + this.f7227e + ", errorType: " + this.f7228h + ", errorMessage: " + c() + "}";
        kotlin.jvm.internal.k.e(str, "StringBuilder(\"{HttpStat…(\"}\")\n        .toString()");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        kotlin.jvm.internal.k.f(out, "out");
        out.writeInt(this.f7225a);
        out.writeInt(this.f7226c);
        out.writeInt(this.f7227e);
        out.writeString(this.f7228h);
        out.writeString(c());
        out.writeString(this.f7229i);
        out.writeString(this.f7230j);
    }

    public /* synthetic */ FacebookRequestError(Parcel parcel, kotlin.jvm.internal.f fVar) {
        this(parcel);
    }

    private FacebookRequestError(int i10, int i11, int i12, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, FacebookException facebookException, boolean z10) {
        Category categoryB;
        this.f7225a = i10;
        this.f7226c = i11;
        this.f7227e = i12;
        this.f7228h = str;
        this.f7229i = str3;
        this.f7230j = str4;
        this.f7231k = jSONObject;
        this.f7232l = jSONObject2;
        this.f7233m = obj;
        this.f7234n = httpURLConnection;
        this.f7235o = str2;
        if (facebookException != null) {
            this.f7236p = facebookException;
            categoryB = Category.OTHER;
        } else {
            this.f7236p = new FacebookServiceException(this, c());
            categoryB = f7223s.b().b(i11, i12, z10);
        }
        this.f7237q = categoryB;
        this.f7238r = f7223s.b().c(categoryB);
    }

    public FacebookRequestError(HttpURLConnection httpURLConnection, Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, null, null, httpURLConnection, exc instanceof FacebookException ? (FacebookException) exc : new FacebookException(exc), false);
    }

    public FacebookRequestError(int i10, String str, String str2) {
        this(-1, i10, -1, str, str2, null, null, null, null, null, null, null, false);
    }

    private FacebookRequestError(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), null, null, null, null, null, false);
    }
}
