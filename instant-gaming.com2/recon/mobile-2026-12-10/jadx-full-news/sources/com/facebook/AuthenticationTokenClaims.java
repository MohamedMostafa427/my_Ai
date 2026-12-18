package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.facebook.internal.w0;
import com.facebook.internal.x0;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationTokenClaims implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7167a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7168c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7169e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f7171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f7172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f7173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f7174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f7175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f7176n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f7177o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f7178p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f7179q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Set f7180r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f7181s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Map f7182t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map f7183u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map f7184v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f7185w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f7186x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f7166y = new b(null);
    public static final Parcelable.Creator<AuthenticationTokenClaims> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthenticationTokenClaims createFromParcel(Parcel source) {
            kotlin.jvm.internal.k.f(source, "source");
            return new AuthenticationTokenClaims(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthenticationTokenClaims[] newArray(int i10) {
            return new AuthenticationTokenClaims[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a(JSONObject jSONObject, String name) {
            kotlin.jvm.internal.k.f(jSONObject, "<this>");
            kotlin.jvm.internal.k.f(name, "name");
            if (jSONObject.has(name)) {
                return jSONObject.getString(name);
            }
            return null;
        }

        private b() {
        }
    }

    public AuthenticationTokenClaims(String encodedClaims, String expectedNonce) throws JSONException {
        kotlin.jvm.internal.k.f(encodedClaims, "encodedClaims");
        kotlin.jvm.internal.k.f(expectedNonce, "expectedNonce");
        x0.j(encodedClaims, "encodedClaims");
        byte[] decodedBytes = Base64.decode(encodedClaims, 8);
        kotlin.jvm.internal.k.e(decodedBytes, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(decodedBytes, u8.a.f17662b));
        if (!a(jSONObject, expectedNonce)) {
            throw new IllegalArgumentException("Invalid claims");
        }
        String string = jSONObject.getString("jti");
        kotlin.jvm.internal.k.e(string, "jsonObj.getString(JSON_KEY_JIT)");
        this.f7167a = string;
        String string2 = jSONObject.getString("iss");
        kotlin.jvm.internal.k.e(string2, "jsonObj.getString(JSON_KEY_ISS)");
        this.f7168c = string2;
        String string3 = jSONObject.getString("aud");
        kotlin.jvm.internal.k.e(string3, "jsonObj.getString(JSON_KEY_AUD)");
        this.f7169e = string3;
        String string4 = jSONObject.getString("nonce");
        kotlin.jvm.internal.k.e(string4, "jsonObj.getString(JSON_KEY_NONCE)");
        this.f7170h = string4;
        this.f7171i = jSONObject.getLong("exp");
        this.f7172j = jSONObject.getLong("iat");
        String string5 = jSONObject.getString("sub");
        kotlin.jvm.internal.k.e(string5, "jsonObj.getString(JSON_KEY_SUB)");
        this.f7173k = string5;
        b bVar = f7166y;
        this.f7174l = bVar.a(jSONObject, AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.f7175m = bVar.a(jSONObject, "given_name");
        this.f7176n = bVar.a(jSONObject, "middle_name");
        this.f7177o = bVar.a(jSONObject, "family_name");
        this.f7178p = bVar.a(jSONObject, Scopes.EMAIL);
        this.f7179q = bVar.a(jSONObject, "picture");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("user_friends");
        this.f7180r = jSONArrayOptJSONArray == null ? null : Collections.unmodifiableSet(w0.h0(jSONArrayOptJSONArray));
        this.f7181s = bVar.a(jSONObject, "user_birthday");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user_age_range");
        this.f7182t = jSONObjectOptJSONObject == null ? null : Collections.unmodifiableMap(w0.o(jSONObjectOptJSONObject));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("user_hometown");
        this.f7183u = jSONObjectOptJSONObject2 == null ? null : Collections.unmodifiableMap(w0.p(jSONObjectOptJSONObject2));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("user_location");
        this.f7184v = jSONObjectOptJSONObject3 != null ? Collections.unmodifiableMap(w0.p(jSONObjectOptJSONObject3)) : null;
        this.f7185w = bVar.a(jSONObject, "user_gender");
        this.f7186x = bVar.a(jSONObject, "user_link");
    }

    private final boolean a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return false;
        }
        String jti = jSONObject.optString("jti");
        kotlin.jvm.internal.k.e(jti, "jti");
        if (jti.length() == 0) {
            return false;
        }
        try {
            String iss = jSONObject.optString("iss");
            kotlin.jvm.internal.k.e(iss, "iss");
            if (iss.length() != 0 && (kotlin.jvm.internal.k.a(new URL(iss).getHost(), "facebook.com") || kotlin.jvm.internal.k.a(new URL(iss).getHost(), "www.facebook.com"))) {
                String aud = jSONObject.optString("aud");
                kotlin.jvm.internal.k.e(aud, "aud");
                if (aud.length() == 0 || !kotlin.jvm.internal.k.a(aud, z.n())) {
                    return false;
                }
                long j10 = 1000;
                if (new Date().after(new Date(jSONObject.optLong("exp") * j10))) {
                    return false;
                }
                if (new Date().after(new Date((jSONObject.optLong("iat") * j10) + 600000))) {
                    return false;
                }
                String sub = jSONObject.optString("sub");
                kotlin.jvm.internal.k.e(sub, "sub");
                if (sub.length() == 0) {
                    return false;
                }
                String nonce = jSONObject.optString("nonce");
                kotlin.jvm.internal.k.e(nonce, "nonce");
                return nonce.length() != 0 && kotlin.jvm.internal.k.a(nonce, str);
            }
            return false;
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.f7167a);
        jSONObject.put("iss", this.f7168c);
        jSONObject.put("aud", this.f7169e);
        jSONObject.put("nonce", this.f7170h);
        jSONObject.put("exp", this.f7171i);
        jSONObject.put("iat", this.f7172j);
        String str = this.f7173k;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.f7174l;
        if (str2 != null) {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, str2);
        }
        String str3 = this.f7175m;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.f7176n;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.f7177o;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.f7178p;
        if (str6 != null) {
            jSONObject.put(Scopes.EMAIL, str6);
        }
        String str7 = this.f7179q;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        if (this.f7180r != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) this.f7180r));
        }
        String str8 = this.f7181s;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        if (this.f7182t != null) {
            jSONObject.put("user_age_range", new JSONObject(this.f7182t));
        }
        if (this.f7183u != null) {
            jSONObject.put("user_hometown", new JSONObject(this.f7183u));
        }
        if (this.f7184v != null) {
            jSONObject.put("user_location", new JSONObject(this.f7184v));
        }
        String str9 = this.f7185w;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.f7186x;
        if (str10 != null) {
            jSONObject.put("user_link", str10);
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenClaims)) {
            return false;
        }
        AuthenticationTokenClaims authenticationTokenClaims = (AuthenticationTokenClaims) obj;
        return kotlin.jvm.internal.k.a(this.f7167a, authenticationTokenClaims.f7167a) && kotlin.jvm.internal.k.a(this.f7168c, authenticationTokenClaims.f7168c) && kotlin.jvm.internal.k.a(this.f7169e, authenticationTokenClaims.f7169e) && kotlin.jvm.internal.k.a(this.f7170h, authenticationTokenClaims.f7170h) && this.f7171i == authenticationTokenClaims.f7171i && this.f7172j == authenticationTokenClaims.f7172j && kotlin.jvm.internal.k.a(this.f7173k, authenticationTokenClaims.f7173k) && kotlin.jvm.internal.k.a(this.f7174l, authenticationTokenClaims.f7174l) && kotlin.jvm.internal.k.a(this.f7175m, authenticationTokenClaims.f7175m) && kotlin.jvm.internal.k.a(this.f7176n, authenticationTokenClaims.f7176n) && kotlin.jvm.internal.k.a(this.f7177o, authenticationTokenClaims.f7177o) && kotlin.jvm.internal.k.a(this.f7178p, authenticationTokenClaims.f7178p) && kotlin.jvm.internal.k.a(this.f7179q, authenticationTokenClaims.f7179q) && kotlin.jvm.internal.k.a(this.f7180r, authenticationTokenClaims.f7180r) && kotlin.jvm.internal.k.a(this.f7181s, authenticationTokenClaims.f7181s) && kotlin.jvm.internal.k.a(this.f7182t, authenticationTokenClaims.f7182t) && kotlin.jvm.internal.k.a(this.f7183u, authenticationTokenClaims.f7183u) && kotlin.jvm.internal.k.a(this.f7184v, authenticationTokenClaims.f7184v) && kotlin.jvm.internal.k.a(this.f7185w, authenticationTokenClaims.f7185w) && kotlin.jvm.internal.k.a(this.f7186x, authenticationTokenClaims.f7186x);
    }

    public int hashCode() {
        int iHashCode = (((((((((((((527 + this.f7167a.hashCode()) * 31) + this.f7168c.hashCode()) * 31) + this.f7169e.hashCode()) * 31) + this.f7170h.hashCode()) * 31) + Long.hashCode(this.f7171i)) * 31) + Long.hashCode(this.f7172j)) * 31) + this.f7173k.hashCode()) * 31;
        String str = this.f7174l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f7175m;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f7176n;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f7177o;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f7178p;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f7179q;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Set set = this.f7180r;
        int iHashCode8 = (iHashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        String str7 = this.f7181s;
        int iHashCode9 = (iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Map map = this.f7182t;
        int iHashCode10 = (iHashCode9 + (map != null ? map.hashCode() : 0)) * 31;
        Map map2 = this.f7183u;
        int iHashCode11 = (iHashCode10 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map map3 = this.f7184v;
        int iHashCode12 = (iHashCode11 + (map3 != null ? map3.hashCode() : 0)) * 31;
        String str8 = this.f7185w;
        int iHashCode13 = (iHashCode12 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.f7186x;
        return iHashCode13 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        String string = b().toString();
        kotlin.jvm.internal.k.e(string, "claimsJsonObject.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeString(this.f7167a);
        dest.writeString(this.f7168c);
        dest.writeString(this.f7169e);
        dest.writeString(this.f7170h);
        dest.writeLong(this.f7171i);
        dest.writeLong(this.f7172j);
        dest.writeString(this.f7173k);
        dest.writeString(this.f7174l);
        dest.writeString(this.f7175m);
        dest.writeString(this.f7176n);
        dest.writeString(this.f7177o);
        dest.writeString(this.f7178p);
        dest.writeString(this.f7179q);
        if (this.f7180r == null) {
            dest.writeStringList(null);
        } else {
            dest.writeStringList(new ArrayList(this.f7180r));
        }
        dest.writeString(this.f7181s);
        dest.writeMap(this.f7182t);
        dest.writeMap(this.f7183u);
        dest.writeMap(this.f7184v);
        dest.writeString(this.f7185w);
        dest.writeString(this.f7186x);
    }

    public AuthenticationTokenClaims(Parcel parcel) {
        kotlin.jvm.internal.k.f(parcel, "parcel");
        this.f7167a = x0.n(parcel.readString(), "jti");
        this.f7168c = x0.n(parcel.readString(), "iss");
        this.f7169e = x0.n(parcel.readString(), "aud");
        this.f7170h = x0.n(parcel.readString(), "nonce");
        this.f7171i = parcel.readLong();
        this.f7172j = parcel.readLong();
        this.f7173k = x0.n(parcel.readString(), "sub");
        this.f7174l = parcel.readString();
        this.f7175m = parcel.readString();
        this.f7176n = parcel.readString();
        this.f7177o = parcel.readString();
        this.f7178p = parcel.readString();
        this.f7179q = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        this.f7180r = arrayListCreateStringArrayList != null ? Collections.unmodifiableSet(new HashSet(arrayListCreateStringArrayList)) : null;
        this.f7181s = parcel.readString();
        HashMap hashMap = parcel.readHashMap(kotlin.jvm.internal.j.f15008a.getClass().getClassLoader());
        hashMap = hashMap == null ? null : hashMap;
        this.f7182t = hashMap != null ? Collections.unmodifiableMap(hashMap) : null;
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        HashMap hashMap2 = parcel.readHashMap(oVar.getClass().getClassLoader());
        hashMap2 = hashMap2 == null ? null : hashMap2;
        this.f7183u = hashMap2 != null ? Collections.unmodifiableMap(hashMap2) : null;
        HashMap hashMap3 = parcel.readHashMap(oVar.getClass().getClassLoader());
        hashMap3 = hashMap3 == null ? null : hashMap3;
        this.f7184v = hashMap3 != null ? Collections.unmodifiableMap(hashMap3) : null;
        this.f7185w = parcel.readString();
        this.f7186x = parcel.readString();
    }
}
