package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.y0;
import com.google.firebase.messaging.Constants;
import java.net.HttpURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class FacebookRequestError implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7238a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7239c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7240e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f7243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final JSONObject f7244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final JSONObject f7245l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f7246m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final HttpURLConnection f7247n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f7248o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private FacebookException f7249p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Category f7250q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f7251r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f7236s = new b(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final c f7237t = new c(200, 299);
    public static final Parcelable.Creator<FacebookRequestError> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum Category {
        LOGIN_RECOVERABLE,
        OTHER,
        TRANSIENT
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FacebookRequestError createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.j.f(parcel, "parcel");
            return new FacebookRequestError(parcel, (kotlin.jvm.internal.f) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FacebookRequestError[] newArray(int i10) {
            return new FacebookRequestError[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final FacebookRequestError a(JSONObject singleResult, Object obj, HttpURLConnection httpURLConnection) {
            String strA;
            int iOptInt;
            String str;
            boolean zOptBoolean;
            String strA2;
            String strA3;
            String str2 = "body";
            kotlin.jvm.internal.j.f(singleResult, "singleResult");
            try {
                if (singleResult.has("code")) {
                    int i10 = singleResult.getInt("code");
                    Object objP = y0.P(singleResult, "body", "FACEBOOK_NON_JSON_RESULT");
                    if (objP == null || !(objP instanceof JSONObject)) {
                        str2 = "body";
                    } else {
                        boolean z10 = true;
                        int iOptInt2 = -1;
                        if (((JSONObject) objP).has(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                            JSONObject jSONObject = (JSONObject) y0.P((JSONObject) objP, Constants.IPC_BUNDLE_KEY_SEND_ERROR, null);
                            String strA4 = jSONObject != null ? com.facebook.internal.k0.a(jSONObject, "type") : null;
                            strA = jSONObject != null ? com.facebook.internal.k0.a(jSONObject, "message") : null;
                            int iOptInt3 = jSONObject != null ? jSONObject.optInt("code", -1) : -1;
                            iOptInt2 = jSONObject != null ? jSONObject.optInt("error_subcode", -1) : -1;
                            strA3 = jSONObject != null ? com.facebook.internal.k0.a(jSONObject, "error_user_msg") : null;
                            iOptInt = iOptInt2;
                            iOptInt2 = iOptInt3;
                            str = strA4;
                            strA2 = jSONObject != null ? com.facebook.internal.k0.a(jSONObject, "error_user_title") : null;
                            zOptBoolean = jSONObject != null ? jSONObject.optBoolean("is_transient", false) : false;
                        } else if (((JSONObject) objP).has("error_code") || ((JSONObject) objP).has("error_msg") || ((JSONObject) objP).has("error_reason")) {
                            String strA5 = com.facebook.internal.k0.a((JSONObject) objP, "error_reason");
                            strA = com.facebook.internal.k0.a((JSONObject) objP, "error_msg");
                            iOptInt2 = ((JSONObject) objP).optInt("error_code", -1);
                            iOptInt = ((JSONObject) objP).optInt("error_subcode", -1);
                            str = strA5;
                            zOptBoolean = false;
                            strA2 = null;
                            strA3 = null;
                        } else {
                            z10 = false;
                            zOptBoolean = false;
                            iOptInt = -1;
                            str = null;
                            strA2 = null;
                            strA = null;
                            strA3 = null;
                        }
                        if (z10) {
                            return new FacebookRequestError(i10, iOptInt2, iOptInt, str, strA, strA2, strA3, (JSONObject) objP, singleResult, obj, httpURLConnection, null, zOptBoolean, null);
                        }
                    }
                    if (!c().a(i10)) {
                        return new FacebookRequestError(i10, -1, -1, null, null, null, null, singleResult.has(str2) ? (JSONObject) y0.P(singleResult, str2, "FACEBOOK_NON_JSON_RESULT") : null, singleResult, obj, httpURLConnection, null, false, null);
                    }
                }
            } catch (JSONException unused) {
            }
            return null;
        }

        public final synchronized FacebookRequestErrorClassification b() {
            com.facebook.internal.s sVarF = FetchedAppSettingsManager.f(z.n());
            if (sVarF == null) {
                return FacebookRequestErrorClassification.f7936g.c();
            }
            return sVarF.h();
        }

        public final c c() {
            return FacebookRequestError.f7237t;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7257b;

        public c(int i10, int i11) {
            this.f7256a = i10;
            this.f7257b = i11;
        }

        public final boolean a(int i10) {
            return i10 <= this.f7257b && this.f7256a <= i10;
        }
    }

    public /* synthetic */ FacebookRequestError(int i10, int i11, int i12, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, FacebookException facebookException, boolean z10, kotlin.jvm.internal.f fVar) {
        this(i10, i11, i12, str, str2, str3, str4, jSONObject, jSONObject2, obj, httpURLConnection, facebookException, z10);
    }

    public final int b() {
        return this.f7239c;
    }

    public final String c() {
        String str = this.f7248o;
        if (str != null) {
            return str;
        }
        FacebookException facebookException = this.f7249p;
        if (facebookException != null) {
            return facebookException.getLocalizedMessage();
        }
        return null;
    }

    public final String d() {
        return this.f7241h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final FacebookException e() {
        return this.f7249p;
    }

    public final int f() {
        return this.f7238a;
    }

    public final int g() {
        return this.f7240e;
    }

    public String toString() {
        String str = "{HttpStatus: " + this.f7238a + ", errorCode: " + this.f7239c + ", subErrorCode: " + this.f7240e + ", errorType: " + this.f7241h + ", errorMessage: " + c() + "}";
        kotlin.jvm.internal.j.e(str, "StringBuilder(\"{HttpStat…(\"}\")\n        .toString()");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        kotlin.jvm.internal.j.f(out, "out");
        out.writeInt(this.f7238a);
        out.writeInt(this.f7239c);
        out.writeInt(this.f7240e);
        out.writeString(this.f7241h);
        out.writeString(c());
        out.writeString(this.f7242i);
        out.writeString(this.f7243j);
    }

    public /* synthetic */ FacebookRequestError(Parcel parcel, kotlin.jvm.internal.f fVar) {
        this(parcel);
    }

    private FacebookRequestError(int i10, int i11, int i12, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, FacebookException facebookException, boolean z10) {
        Category categoryB;
        this.f7238a = i10;
        this.f7239c = i11;
        this.f7240e = i12;
        this.f7241h = str;
        this.f7242i = str3;
        this.f7243j = str4;
        this.f7244k = jSONObject;
        this.f7245l = jSONObject2;
        this.f7246m = obj;
        this.f7247n = httpURLConnection;
        this.f7248o = str2;
        if (facebookException != null) {
            this.f7249p = facebookException;
            categoryB = Category.OTHER;
        } else {
            this.f7249p = new FacebookServiceException(this, c());
            categoryB = f7236s.b().b(i11, i12, z10);
        }
        this.f7250q = categoryB;
        this.f7251r = f7236s.b().c(categoryB);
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
