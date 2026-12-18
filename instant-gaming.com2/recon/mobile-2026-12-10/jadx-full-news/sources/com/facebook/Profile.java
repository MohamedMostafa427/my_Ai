package com.facebook;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.w0;
import com.facebook.internal.x0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class Profile implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7291a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7292c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7293e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Uri f7296j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Uri f7297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f7289l = new b(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f7290m = Profile.class.getSimpleName();
    public static final Parcelable.Creator<Profile> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Profile createFromParcel(Parcel source) {
            kotlin.jvm.internal.k.f(source, "source");
            return new Profile(source, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Profile[] newArray(int i10) {
            return new Profile[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a implements w0.a {
            a() {
            }

            @Override // com.facebook.internal.w0.a
            public void a(JSONObject jSONObject) {
                String strOptString = jSONObject != null ? jSONObject.optString("id") : null;
                if (strOptString == null) {
                    String unused = Profile.f7290m;
                    return;
                }
                String strOptString2 = jSONObject.optString("link");
                String strOptString3 = jSONObject.optString("profile_picture", null);
                Profile.f7289l.c(new Profile(strOptString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME), strOptString2 != null ? Uri.parse(strOptString2) : null, strOptString3 != null ? Uri.parse(strOptString3) : null));
            }

            @Override // com.facebook.internal.w0.a
            public void b(FacebookException facebookException) {
                String unused = Profile.f7290m;
                Objects.toString(facebookException);
            }
        }

        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a() {
            AccessToken.c cVar = AccessToken.f7130p;
            AccessToken accessTokenE = cVar.e();
            if (accessTokenE == null) {
                return;
            }
            if (cVar.g()) {
                w0.H(accessTokenE.l(), new a());
            } else {
                c(null);
            }
        }

        public final Profile b() {
            return i0.f7891d.a().c();
        }

        public final void c(Profile profile) {
            i0.f7891d.a().f(profile);
        }

        private b() {
        }
    }

    public /* synthetic */ Profile(Parcel parcel, kotlin.jvm.internal.f fVar) {
        this(parcel);
    }

    public final String b() {
        return this.f7291a;
    }

    public final String c() {
        return this.f7295i;
    }

    public final Uri d(int i10, int i11) {
        String strL;
        Uri uri = this.f7297k;
        if (uri != null) {
            return uri;
        }
        AccessToken.c cVar = AccessToken.f7130p;
        if (cVar.g()) {
            AccessToken accessTokenE = cVar.e();
            strL = accessTokenE != null ? accessTokenE.l() : null;
        } else {
            strL = "";
        }
        return com.facebook.internal.e0.f8111f.a(this.f7291a, i10, i11, strL);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f7291a);
            jSONObject.put("first_name", this.f7292c);
            jSONObject.put("middle_name", this.f7293e);
            jSONObject.put("last_name", this.f7294h);
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f7295i);
            Uri uri = this.f7296j;
            if (uri != null) {
                jSONObject.put("link_uri", uri.toString());
            }
            Uri uri2 = this.f7297k;
            if (uri2 != null) {
                jSONObject.put("picture_uri", uri2.toString());
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        Uri uri;
        Uri uri2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Profile)) {
            return false;
        }
        String str5 = this.f7291a;
        return ((str5 == null && ((Profile) obj).f7291a == null) || kotlin.jvm.internal.k.a(str5, ((Profile) obj).f7291a)) && (((str = this.f7292c) == null && ((Profile) obj).f7292c == null) || kotlin.jvm.internal.k.a(str, ((Profile) obj).f7292c)) && ((((str2 = this.f7293e) == null && ((Profile) obj).f7293e == null) || kotlin.jvm.internal.k.a(str2, ((Profile) obj).f7293e)) && ((((str3 = this.f7294h) == null && ((Profile) obj).f7294h == null) || kotlin.jvm.internal.k.a(str3, ((Profile) obj).f7294h)) && ((((str4 = this.f7295i) == null && ((Profile) obj).f7295i == null) || kotlin.jvm.internal.k.a(str4, ((Profile) obj).f7295i)) && ((((uri = this.f7296j) == null && ((Profile) obj).f7296j == null) || kotlin.jvm.internal.k.a(uri, ((Profile) obj).f7296j)) && (((uri2 = this.f7297k) == null && ((Profile) obj).f7297k == null) || kotlin.jvm.internal.k.a(uri2, ((Profile) obj).f7297k))))));
    }

    public int hashCode() {
        String str = this.f7291a;
        int iHashCode = 527 + (str != null ? str.hashCode() : 0);
        String str2 = this.f7292c;
        if (str2 != null) {
            iHashCode = (iHashCode * 31) + str2.hashCode();
        }
        String str3 = this.f7293e;
        if (str3 != null) {
            iHashCode = (iHashCode * 31) + str3.hashCode();
        }
        String str4 = this.f7294h;
        if (str4 != null) {
            iHashCode = (iHashCode * 31) + str4.hashCode();
        }
        String str5 = this.f7295i;
        if (str5 != null) {
            iHashCode = (iHashCode * 31) + str5.hashCode();
        }
        Uri uri = this.f7296j;
        if (uri != null) {
            iHashCode = (iHashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f7297k;
        return uri2 != null ? (iHashCode * 31) + uri2.hashCode() : iHashCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeString(this.f7291a);
        dest.writeString(this.f7292c);
        dest.writeString(this.f7293e);
        dest.writeString(this.f7294h);
        dest.writeString(this.f7295i);
        Uri uri = this.f7296j;
        dest.writeString(uri != null ? uri.toString() : null);
        Uri uri2 = this.f7297k;
        dest.writeString(uri2 != null ? uri2.toString() : null);
    }

    public Profile(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2) {
        x0.n(str, "id");
        this.f7291a = str;
        this.f7292c = str2;
        this.f7293e = str3;
        this.f7294h = str4;
        this.f7295i = str5;
        this.f7296j = uri;
        this.f7297k = uri2;
    }

    public Profile(JSONObject jsonObject) {
        kotlin.jvm.internal.k.f(jsonObject, "jsonObject");
        this.f7291a = jsonObject.optString("id", null);
        this.f7292c = jsonObject.optString("first_name", null);
        this.f7293e = jsonObject.optString("middle_name", null);
        this.f7294h = jsonObject.optString("last_name", null);
        this.f7295i = jsonObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME, null);
        String strOptString = jsonObject.optString("link_uri", null);
        this.f7296j = strOptString == null ? null : Uri.parse(strOptString);
        String strOptString2 = jsonObject.optString("picture_uri", null);
        this.f7297k = strOptString2 != null ? Uri.parse(strOptString2) : null;
    }

    private Profile(Parcel parcel) {
        this.f7291a = parcel.readString();
        this.f7292c = parcel.readString();
        this.f7293e = parcel.readString();
        this.f7294h = parcel.readString();
        this.f7295i = parcel.readString();
        String string = parcel.readString();
        this.f7296j = string == null ? null : Uri.parse(string);
        String string2 = parcel.readString();
        this.f7297k = string2 != null ? Uri.parse(string2) : null;
    }
}
