package com.facebook;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.y0;
import com.facebook.internal.z0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class Profile implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7304a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7305c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7306e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Uri f7309j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Uri f7310k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f7302l = new b(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f7303m = Profile.class.getSimpleName();
    public static final Parcelable.Creator<Profile> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Profile createFromParcel(Parcel source) {
            kotlin.jvm.internal.j.f(source, "source");
            return new Profile(source, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Profile[] newArray(int i10) {
            return new Profile[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a implements y0.a {
            a() {
            }

            @Override // com.facebook.internal.y0.a
            public void a(JSONObject jSONObject) {
                String strOptString = jSONObject != null ? jSONObject.optString("id") : null;
                if (strOptString == null) {
                    String unused = Profile.f7303m;
                    return;
                }
                String strOptString2 = jSONObject.optString("link");
                String strA = com.facebook.internal.k0.a(jSONObject, "profile_picture");
                Profile.f7302l.c(new Profile(strOptString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME), Uri.parse(strOptString2), strA != null ? Uri.parse(strA) : null));
            }

            @Override // com.facebook.internal.y0.a
            public void b(FacebookException facebookException) {
                String unused = Profile.f7303m;
                Objects.toString(facebookException);
            }
        }

        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a() {
            AccessToken.c cVar = AccessToken.f7143p;
            AccessToken accessTokenE = cVar.e();
            if (accessTokenE == null) {
                return;
            }
            if (cVar.g()) {
                y0.H(accessTokenE.l(), new a());
            } else {
                c(null);
            }
        }

        public final Profile b() {
            return i0.f7904d.a().c();
        }

        public final void c(Profile profile) {
            i0.f7904d.a().f(profile);
        }

        private b() {
        }
    }

    public /* synthetic */ Profile(Parcel parcel, kotlin.jvm.internal.f fVar) {
        this(parcel);
    }

    public final String b() {
        return this.f7304a;
    }

    public final String c() {
        return this.f7308i;
    }

    public final Uri d(int i10, int i11) {
        String strL;
        Uri uri = this.f7310k;
        if (uri != null) {
            return uri;
        }
        AccessToken.c cVar = AccessToken.f7143p;
        if (cVar.g()) {
            AccessToken accessTokenE = cVar.e();
            strL = accessTokenE != null ? accessTokenE.l() : null;
        } else {
            strL = "";
        }
        return com.facebook.internal.e0.f8111f.a(this.f7304a, i10, i11, strL);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f7304a);
            jSONObject.put("first_name", this.f7305c);
            jSONObject.put("middle_name", this.f7306e);
            jSONObject.put("last_name", this.f7307h);
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f7308i);
            Uri uri = this.f7309j;
            if (uri != null) {
                jSONObject.put("link_uri", uri.toString());
            }
            Uri uri2 = this.f7310k;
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
        String str5 = this.f7304a;
        return ((str5 == null && ((Profile) obj).f7304a == null) || kotlin.jvm.internal.j.a(str5, ((Profile) obj).f7304a)) && (((str = this.f7305c) == null && ((Profile) obj).f7305c == null) || kotlin.jvm.internal.j.a(str, ((Profile) obj).f7305c)) && ((((str2 = this.f7306e) == null && ((Profile) obj).f7306e == null) || kotlin.jvm.internal.j.a(str2, ((Profile) obj).f7306e)) && ((((str3 = this.f7307h) == null && ((Profile) obj).f7307h == null) || kotlin.jvm.internal.j.a(str3, ((Profile) obj).f7307h)) && ((((str4 = this.f7308i) == null && ((Profile) obj).f7308i == null) || kotlin.jvm.internal.j.a(str4, ((Profile) obj).f7308i)) && ((((uri = this.f7309j) == null && ((Profile) obj).f7309j == null) || kotlin.jvm.internal.j.a(uri, ((Profile) obj).f7309j)) && (((uri2 = this.f7310k) == null && ((Profile) obj).f7310k == null) || kotlin.jvm.internal.j.a(uri2, ((Profile) obj).f7310k))))));
    }

    public int hashCode() {
        String str = this.f7304a;
        int iHashCode = 527 + (str != null ? str.hashCode() : 0);
        String str2 = this.f7305c;
        if (str2 != null) {
            iHashCode = (iHashCode * 31) + str2.hashCode();
        }
        String str3 = this.f7306e;
        if (str3 != null) {
            iHashCode = (iHashCode * 31) + str3.hashCode();
        }
        String str4 = this.f7307h;
        if (str4 != null) {
            iHashCode = (iHashCode * 31) + str4.hashCode();
        }
        String str5 = this.f7308i;
        if (str5 != null) {
            iHashCode = (iHashCode * 31) + str5.hashCode();
        }
        Uri uri = this.f7309j;
        if (uri != null) {
            iHashCode = (iHashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f7310k;
        return uri2 != null ? (iHashCode * 31) + uri2.hashCode() : iHashCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.j.f(dest, "dest");
        dest.writeString(this.f7304a);
        dest.writeString(this.f7305c);
        dest.writeString(this.f7306e);
        dest.writeString(this.f7307h);
        dest.writeString(this.f7308i);
        Uri uri = this.f7309j;
        dest.writeString(uri != null ? uri.toString() : null);
        Uri uri2 = this.f7310k;
        dest.writeString(uri2 != null ? uri2.toString() : null);
    }

    public Profile(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2) {
        z0.n(str, "id");
        this.f7304a = str;
        this.f7305c = str2;
        this.f7306e = str3;
        this.f7307h = str4;
        this.f7308i = str5;
        this.f7309j = uri;
        this.f7310k = uri2;
    }

    public Profile(JSONObject jsonObject) {
        kotlin.jvm.internal.j.f(jsonObject, "jsonObject");
        this.f7304a = com.facebook.internal.k0.a(jsonObject, "id");
        this.f7305c = com.facebook.internal.k0.a(jsonObject, "first_name");
        this.f7306e = com.facebook.internal.k0.a(jsonObject, "middle_name");
        this.f7307h = com.facebook.internal.k0.a(jsonObject, "last_name");
        this.f7308i = com.facebook.internal.k0.a(jsonObject, AppMeasurementSdk.ConditionalUserProperty.NAME);
        String strA = com.facebook.internal.k0.a(jsonObject, "link_uri");
        this.f7309j = strA == null ? null : Uri.parse(strA);
        String strA2 = com.facebook.internal.k0.a(jsonObject, "picture_uri");
        this.f7310k = strA2 != null ? Uri.parse(strA2) : null;
    }

    private Profile(Parcel parcel) {
        this.f7304a = parcel.readString();
        this.f7305c = parcel.readString();
        this.f7306e = parcel.readString();
        this.f7307h = parcel.readString();
        this.f7308i = parcel.readString();
        String string = parcel.readString();
        this.f7309j = string == null ? null : Uri.parse(string);
        String string2 = parcel.readString();
        this.f7310k = string2 != null ? Uri.parse(string2) : null;
    }
}
