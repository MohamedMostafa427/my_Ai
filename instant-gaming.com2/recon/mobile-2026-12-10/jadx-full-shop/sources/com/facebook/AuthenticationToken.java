package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.z0;
import java.io.IOException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationToken implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7174a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7175c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AuthenticationTokenHeader f7176e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AuthenticationTokenClaims f7177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f7173j = new b(null);
    public static final Parcelable.Creator<AuthenticationToken> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthenticationToken createFromParcel(Parcel source) {
            kotlin.jvm.internal.j.f(source, "source");
            return new AuthenticationToken(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthenticationToken[] newArray(int i10) {
            return new AuthenticationToken[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(AuthenticationToken authenticationToken) {
            AuthenticationTokenManager.f7204d.a().e(authenticationToken);
        }

        private b() {
        }
    }

    public AuthenticationToken(String token, String expectedNonce) {
        kotlin.jvm.internal.j.f(token, "token");
        kotlin.jvm.internal.j.f(expectedNonce, "expectedNonce");
        z0.j(token, "token");
        z0.j(expectedNonce, "expectedNonce");
        List listB0 = kotlin.text.f.B0(token, new String[]{"."}, false, 0, 6, null);
        if (listB0.size() != 3) {
            throw new IllegalArgumentException("Invalid IdToken string");
        }
        String str = (String) listB0.get(0);
        String str2 = (String) listB0.get(1);
        String str3 = (String) listB0.get(2);
        this.f7174a = token;
        this.f7175c = expectedNonce;
        AuthenticationTokenHeader authenticationTokenHeader = new AuthenticationTokenHeader(str);
        this.f7176e = authenticationTokenHeader;
        this.f7177h = new AuthenticationTokenClaims(str2, expectedNonce);
        if (!a(str, str2, str3, authenticationTokenHeader.a())) {
            throw new IllegalArgumentException("Invalid Signature");
        }
        this.f7178i = str3;
    }

    private final boolean a(String str, String str2, String str3, String str4) {
        try {
            String strC = q4.b.c(str4);
            if (strC == null) {
                return false;
            }
            return q4.b.e(q4.b.b(strC), str + '.' + str2, str3);
        } catch (IOException | InvalidKeySpecException unused) {
            return false;
        }
    }

    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("token_string", this.f7174a);
        jSONObject.put("expected_nonce", this.f7175c);
        jSONObject.put("header", this.f7176e.c());
        jSONObject.put("claims", this.f7177h.b());
        jSONObject.put("signature", this.f7178i);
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
        if (!(obj instanceof AuthenticationToken)) {
            return false;
        }
        AuthenticationToken authenticationToken = (AuthenticationToken) obj;
        return kotlin.jvm.internal.j.a(this.f7174a, authenticationToken.f7174a) && kotlin.jvm.internal.j.a(this.f7175c, authenticationToken.f7175c) && kotlin.jvm.internal.j.a(this.f7176e, authenticationToken.f7176e) && kotlin.jvm.internal.j.a(this.f7177h, authenticationToken.f7177h) && kotlin.jvm.internal.j.a(this.f7178i, authenticationToken.f7178i);
    }

    public int hashCode() {
        return ((((((((527 + this.f7174a.hashCode()) * 31) + this.f7175c.hashCode()) * 31) + this.f7176e.hashCode()) * 31) + this.f7177h.hashCode()) * 31) + this.f7178i.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.j.f(dest, "dest");
        dest.writeString(this.f7174a);
        dest.writeString(this.f7175c);
        dest.writeParcelable(this.f7176e, i10);
        dest.writeParcelable(this.f7177h, i10);
        dest.writeString(this.f7178i);
    }

    public AuthenticationToken(Parcel parcel) {
        kotlin.jvm.internal.j.f(parcel, "parcel");
        this.f7174a = z0.n(parcel.readString(), "token");
        this.f7175c = z0.n(parcel.readString(), "expectedNonce");
        Parcelable parcelable = parcel.readParcelable(AuthenticationTokenHeader.class.getClassLoader());
        if (parcelable != null) {
            this.f7176e = (AuthenticationTokenHeader) parcelable;
            Parcelable parcelable2 = parcel.readParcelable(AuthenticationTokenClaims.class.getClassLoader());
            if (parcelable2 != null) {
                this.f7177h = (AuthenticationTokenClaims) parcelable2;
                this.f7178i = z0.n(parcel.readString(), "signature");
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
