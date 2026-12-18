package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.facebook.internal.y0;
import com.facebook.internal.z0;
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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationTokenClaims implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7180a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7181c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7182e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f7184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f7185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f7186k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f7187l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f7188m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f7189n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f7190o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f7191p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f7192q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Set f7193r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f7194s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Map f7195t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map f7196u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map f7197v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f7198w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f7199x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f7179y = new b(null);
    public static final Parcelable.Creator<AuthenticationTokenClaims> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthenticationTokenClaims createFromParcel(Parcel source) {
            kotlin.jvm.internal.j.f(source, "source");
            return new AuthenticationTokenClaims(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthenticationTokenClaims[] newArray(int i10) {
            return new AuthenticationTokenClaims[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a(JSONObject jSONObject, String name) {
            kotlin.jvm.internal.j.f(jSONObject, "<this>");
            kotlin.jvm.internal.j.f(name, "name");
            if (jSONObject.has(name)) {
                return jSONObject.getString(name);
            }
            return null;
        }

        private b() {
        }
    }

    public AuthenticationTokenClaims(String encodedClaims, String expectedNonce) throws JSONException {
        Map mapUnmodifiableMap;
        kotlin.jvm.internal.j.f(encodedClaims, "encodedClaims");
        kotlin.jvm.internal.j.f(expectedNonce, "expectedNonce");
        z0.j(encodedClaims, "encodedClaims");
        byte[] decodedBytes = Base64.decode(encodedClaims, 8);
        kotlin.jvm.internal.j.e(decodedBytes, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(decodedBytes, u8.a.f17677b));
        if (!a(jSONObject, expectedNonce)) {
            throw new IllegalArgumentException("Invalid claims");
        }
        String string = jSONObject.getString("jti");
        kotlin.jvm.internal.j.e(string, "jsonObj.getString(JSON_KEY_JIT)");
        this.f7180a = string;
        String string2 = jSONObject.getString("iss");
        kotlin.jvm.internal.j.e(string2, "jsonObj.getString(JSON_KEY_ISS)");
        this.f7181c = string2;
        String string3 = jSONObject.getString("aud");
        kotlin.jvm.internal.j.e(string3, "jsonObj.getString(JSON_KEY_AUD)");
        this.f7182e = string3;
        String string4 = jSONObject.getString("nonce");
        kotlin.jvm.internal.j.e(string4, "jsonObj.getString(JSON_KEY_NONCE)");
        this.f7183h = string4;
        this.f7184i = jSONObject.getLong("exp");
        this.f7185j = jSONObject.getLong("iat");
        String string5 = jSONObject.getString("sub");
        kotlin.jvm.internal.j.e(string5, "jsonObj.getString(JSON_KEY_SUB)");
        this.f7186k = string5;
        b bVar = f7179y;
        this.f7187l = bVar.a(jSONObject, AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.f7188m = bVar.a(jSONObject, "given_name");
        this.f7189n = bVar.a(jSONObject, "middle_name");
        this.f7190o = bVar.a(jSONObject, "family_name");
        this.f7191p = bVar.a(jSONObject, Scopes.EMAIL);
        this.f7192q = bVar.a(jSONObject, "picture");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("user_friends");
        this.f7193r = jSONArrayOptJSONArray == null ? null : Collections.unmodifiableSet(y0.h0(jSONArrayOptJSONArray));
        this.f7194s = bVar.a(jSONObject, "user_birthday");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user_age_range");
        if (jSONObjectOptJSONObject == null) {
            mapUnmodifiableMap = null;
        } else {
            Map mapO = y0.o(jSONObjectOptJSONObject);
            kotlin.jvm.internal.j.d(mapO, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Int>");
            mapUnmodifiableMap = Collections.unmodifiableMap(mapO);
        }
        this.f7195t = mapUnmodifiableMap;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("user_hometown");
        this.f7196u = jSONObjectOptJSONObject2 == null ? null : Collections.unmodifiableMap(y0.p(jSONObjectOptJSONObject2));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("user_location");
        this.f7197v = jSONObjectOptJSONObject3 != null ? Collections.unmodifiableMap(y0.p(jSONObjectOptJSONObject3)) : null;
        this.f7198w = bVar.a(jSONObject, "user_gender");
        this.f7199x = bVar.a(jSONObject, "user_link");
    }

    private final boolean a(JSONObject jSONObject, String str) {
        String jti = jSONObject.optString("jti");
        kotlin.jvm.internal.j.e(jti, "jti");
        if (jti.length() == 0) {
            return false;
        }
        try {
            String iss = jSONObject.optString("iss");
            kotlin.jvm.internal.j.e(iss, "iss");
            if (iss.length() != 0 && (kotlin.jvm.internal.j.a(new URL(iss).getHost(), "facebook.com") || kotlin.jvm.internal.j.a(new URL(iss).getHost(), "www.facebook.com"))) {
                String aud = jSONObject.optString("aud");
                kotlin.jvm.internal.j.e(aud, "aud");
                if (aud.length() == 0 || !kotlin.jvm.internal.j.a(aud, z.n())) {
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
                kotlin.jvm.internal.j.e(sub, "sub");
                if (sub.length() == 0) {
                    return false;
                }
                String nonce = jSONObject.optString("nonce");
                kotlin.jvm.internal.j.e(nonce, "nonce");
                return nonce.length() != 0 && kotlin.jvm.internal.j.a(nonce, str);
            }
            return false;
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.f7180a);
        jSONObject.put("iss", this.f7181c);
        jSONObject.put("aud", this.f7182e);
        jSONObject.put("nonce", this.f7183h);
        jSONObject.put("exp", this.f7184i);
        jSONObject.put("iat", this.f7185j);
        jSONObject.put("sub", this.f7186k);
        String str = this.f7187l;
        if (str != null) {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, str);
        }
        String str2 = this.f7188m;
        if (str2 != null) {
            jSONObject.put("given_name", str2);
        }
        String str3 = this.f7189n;
        if (str3 != null) {
            jSONObject.put("middle_name", str3);
        }
        String str4 = this.f7190o;
        if (str4 != null) {
            jSONObject.put("family_name", str4);
        }
        String str5 = this.f7191p;
        if (str5 != null) {
            jSONObject.put(Scopes.EMAIL, str5);
        }
        String str6 = this.f7192q;
        if (str6 != null) {
            jSONObject.put("picture", str6);
        }
        if (this.f7193r != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) this.f7193r));
        }
        String str7 = this.f7194s;
        if (str7 != null) {
            jSONObject.put("user_birthday", str7);
        }
        if (this.f7195t != null) {
            jSONObject.put("user_age_range", new JSONObject(this.f7195t));
        }
        if (this.f7196u != null) {
            jSONObject.put("user_hometown", new JSONObject(this.f7196u));
        }
        if (this.f7197v != null) {
            jSONObject.put("user_location", new JSONObject(this.f7197v));
        }
        String str8 = this.f7198w;
        if (str8 != null) {
            jSONObject.put("user_gender", str8);
        }
        String str9 = this.f7199x;
        if (str9 != null) {
            jSONObject.put("user_link", str9);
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
        return kotlin.jvm.internal.j.a(this.f7180a, authenticationTokenClaims.f7180a) && kotlin.jvm.internal.j.a(this.f7181c, authenticationTokenClaims.f7181c) && kotlin.jvm.internal.j.a(this.f7182e, authenticationTokenClaims.f7182e) && kotlin.jvm.internal.j.a(this.f7183h, authenticationTokenClaims.f7183h) && this.f7184i == authenticationTokenClaims.f7184i && this.f7185j == authenticationTokenClaims.f7185j && kotlin.jvm.internal.j.a(this.f7186k, authenticationTokenClaims.f7186k) && kotlin.jvm.internal.j.a(this.f7187l, authenticationTokenClaims.f7187l) && kotlin.jvm.internal.j.a(this.f7188m, authenticationTokenClaims.f7188m) && kotlin.jvm.internal.j.a(this.f7189n, authenticationTokenClaims.f7189n) && kotlin.jvm.internal.j.a(this.f7190o, authenticationTokenClaims.f7190o) && kotlin.jvm.internal.j.a(this.f7191p, authenticationTokenClaims.f7191p) && kotlin.jvm.internal.j.a(this.f7192q, authenticationTokenClaims.f7192q) && kotlin.jvm.internal.j.a(this.f7193r, authenticationTokenClaims.f7193r) && kotlin.jvm.internal.j.a(this.f7194s, authenticationTokenClaims.f7194s) && kotlin.jvm.internal.j.a(this.f7195t, authenticationTokenClaims.f7195t) && kotlin.jvm.internal.j.a(this.f7196u, authenticationTokenClaims.f7196u) && kotlin.jvm.internal.j.a(this.f7197v, authenticationTokenClaims.f7197v) && kotlin.jvm.internal.j.a(this.f7198w, authenticationTokenClaims.f7198w) && kotlin.jvm.internal.j.a(this.f7199x, authenticationTokenClaims.f7199x);
    }

    public int hashCode() {
        int iHashCode = (((((((((((((527 + this.f7180a.hashCode()) * 31) + this.f7181c.hashCode()) * 31) + this.f7182e.hashCode()) * 31) + this.f7183h.hashCode()) * 31) + Long.hashCode(this.f7184i)) * 31) + Long.hashCode(this.f7185j)) * 31) + this.f7186k.hashCode()) * 31;
        String str = this.f7187l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f7188m;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f7189n;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f7190o;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f7191p;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f7192q;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Set set = this.f7193r;
        int iHashCode8 = (iHashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        String str7 = this.f7194s;
        int iHashCode9 = (iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Map map = this.f7195t;
        int iHashCode10 = (iHashCode9 + (map != null ? map.hashCode() : 0)) * 31;
        Map map2 = this.f7196u;
        int iHashCode11 = (iHashCode10 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map map3 = this.f7197v;
        int iHashCode12 = (iHashCode11 + (map3 != null ? map3.hashCode() : 0)) * 31;
        String str8 = this.f7198w;
        int iHashCode13 = (iHashCode12 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.f7199x;
        return iHashCode13 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        String string = b().toString();
        kotlin.jvm.internal.j.e(string, "claimsJsonObject.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.j.f(dest, "dest");
        dest.writeString(this.f7180a);
        dest.writeString(this.f7181c);
        dest.writeString(this.f7182e);
        dest.writeString(this.f7183h);
        dest.writeLong(this.f7184i);
        dest.writeLong(this.f7185j);
        dest.writeString(this.f7186k);
        dest.writeString(this.f7187l);
        dest.writeString(this.f7188m);
        dest.writeString(this.f7189n);
        dest.writeString(this.f7190o);
        dest.writeString(this.f7191p);
        dest.writeString(this.f7192q);
        if (this.f7193r == null) {
            dest.writeStringList(null);
        } else {
            dest.writeStringList(new ArrayList(this.f7193r));
        }
        dest.writeString(this.f7194s);
        dest.writeMap(this.f7195t);
        dest.writeMap(this.f7196u);
        dest.writeMap(this.f7197v);
        dest.writeString(this.f7198w);
        dest.writeString(this.f7199x);
    }

    public AuthenticationTokenClaims(Parcel parcel) {
        kotlin.jvm.internal.j.f(parcel, "parcel");
        this.f7180a = z0.n(parcel.readString(), "jti");
        this.f7181c = z0.n(parcel.readString(), "iss");
        this.f7182e = z0.n(parcel.readString(), "aud");
        this.f7183h = z0.n(parcel.readString(), "nonce");
        this.f7184i = parcel.readLong();
        this.f7185j = parcel.readLong();
        this.f7186k = z0.n(parcel.readString(), "sub");
        this.f7187l = parcel.readString();
        this.f7188m = parcel.readString();
        this.f7189n = parcel.readString();
        this.f7190o = parcel.readString();
        this.f7191p = parcel.readString();
        this.f7192q = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        this.f7193r = arrayListCreateStringArrayList != null ? Collections.unmodifiableSet(new HashSet(arrayListCreateStringArrayList)) : null;
        this.f7194s = parcel.readString();
        HashMap hashMap = parcel.readHashMap(AuthenticationTokenClaims.class.getClassLoader());
        hashMap = hashMap == null ? null : hashMap;
        this.f7195t = hashMap != null ? Collections.unmodifiableMap(hashMap) : null;
        HashMap hashMap2 = parcel.readHashMap(AuthenticationTokenClaims.class.getClassLoader());
        hashMap2 = hashMap2 == null ? null : hashMap2;
        this.f7196u = hashMap2 != null ? Collections.unmodifiableMap(hashMap2) : null;
        HashMap hashMap3 = parcel.readHashMap(AuthenticationTokenClaims.class.getClassLoader());
        hashMap3 = hashMap3 == null ? null : hashMap3;
        this.f7197v = hashMap3 != null ? Collections.unmodifiableMap(hashMap3) : null;
        this.f7198w = parcel.readString();
        this.f7199x = parcel.readString();
    }
}
