package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.facebook.internal.z0;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationTokenHeader implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7201a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7202c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7203e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f7200h = new b(null);
    public static final Parcelable.Creator<AuthenticationTokenHeader> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthenticationTokenHeader createFromParcel(Parcel source) {
            kotlin.jvm.internal.j.f(source, "source");
            return new AuthenticationTokenHeader(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthenticationTokenHeader[] newArray(int i10) {
            return new AuthenticationTokenHeader[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    public AuthenticationTokenHeader(String encodedHeaderString) throws JSONException {
        kotlin.jvm.internal.j.f(encodedHeaderString, "encodedHeaderString");
        if (!b(encodedHeaderString)) {
            throw new IllegalArgumentException("Invalid Header");
        }
        byte[] decodedBytes = Base64.decode(encodedHeaderString, 0);
        kotlin.jvm.internal.j.e(decodedBytes, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(decodedBytes, u8.a.f17677b));
        String string = jSONObject.getString("alg");
        kotlin.jvm.internal.j.e(string, "jsonObj.getString(\"alg\")");
        this.f7201a = string;
        String string2 = jSONObject.getString(ClientData.KEY_TYPE);
        kotlin.jvm.internal.j.e(string2, "jsonObj.getString(\"typ\")");
        this.f7202c = string2;
        String string3 = jSONObject.getString("kid");
        kotlin.jvm.internal.j.e(string3, "jsonObj.getString(\"kid\")");
        this.f7203e = string3;
    }

    private final boolean b(String str) {
        z0.j(str, "encodedHeaderString");
        byte[] decodedBytes = Base64.decode(str, 0);
        kotlin.jvm.internal.j.e(decodedBytes, "decodedBytes");
        try {
            JSONObject jSONObject = new JSONObject(new String(decodedBytes, u8.a.f17677b));
            String alg = jSONObject.optString("alg");
            kotlin.jvm.internal.j.e(alg, "alg");
            boolean z10 = alg.length() > 0 && kotlin.jvm.internal.j.a(alg, "RS256");
            String strOptString = jSONObject.optString("kid");
            kotlin.jvm.internal.j.e(strOptString, "jsonObj.optString(\"kid\")");
            boolean z11 = strOptString.length() > 0;
            String strOptString2 = jSONObject.optString(ClientData.KEY_TYPE);
            kotlin.jvm.internal.j.e(strOptString2, "jsonObj.optString(\"typ\")");
            return z10 && z11 && (strOptString2.length() > 0);
        } catch (JSONException unused) {
        }
    }

    public final String a() {
        return this.f7203e;
    }

    public final JSONObject c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.f7201a);
        jSONObject.put(ClientData.KEY_TYPE, this.f7202c);
        jSONObject.put("kid", this.f7203e);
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
        if (!(obj instanceof AuthenticationTokenHeader)) {
            return false;
        }
        AuthenticationTokenHeader authenticationTokenHeader = (AuthenticationTokenHeader) obj;
        return kotlin.jvm.internal.j.a(this.f7201a, authenticationTokenHeader.f7201a) && kotlin.jvm.internal.j.a(this.f7202c, authenticationTokenHeader.f7202c) && kotlin.jvm.internal.j.a(this.f7203e, authenticationTokenHeader.f7203e);
    }

    public int hashCode() {
        return ((((527 + this.f7201a.hashCode()) * 31) + this.f7202c.hashCode()) * 31) + this.f7203e.hashCode();
    }

    public String toString() {
        String string = c().toString();
        kotlin.jvm.internal.j.e(string, "headerJsonObject.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.j.f(dest, "dest");
        dest.writeString(this.f7201a);
        dest.writeString(this.f7202c);
        dest.writeString(this.f7203e);
    }

    public AuthenticationTokenHeader(Parcel parcel) {
        kotlin.jvm.internal.j.f(parcel, "parcel");
        this.f7201a = z0.n(parcel.readString(), "alg");
        this.f7202c = z0.n(parcel.readString(), ClientData.KEY_TYPE);
        this.f7203e = z0.n(parcel.readString(), "kid");
    }
}
