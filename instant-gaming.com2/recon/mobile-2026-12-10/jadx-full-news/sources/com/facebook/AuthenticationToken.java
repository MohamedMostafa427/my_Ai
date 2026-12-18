package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x0;
import java.io.IOException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationToken implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7161a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7162c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AuthenticationTokenHeader f7163e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AuthenticationTokenClaims f7164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f7160j = new b(null);
    public static final Parcelable.Creator<AuthenticationToken> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthenticationToken createFromParcel(Parcel source) {
            kotlin.jvm.internal.k.f(source, "source");
            return new AuthenticationToken(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthenticationToken[] newArray(int i10) {
            return new AuthenticationToken[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(AuthenticationToken authenticationToken) {
            AuthenticationTokenManager.f7191d.a().e(authenticationToken);
        }

        private b() {
        }
    }

    public AuthenticationToken(String token, String expectedNonce) {
        kotlin.jvm.internal.k.f(token, "token");
        kotlin.jvm.internal.k.f(expectedNonce, "expectedNonce");
        x0.j(token, "token");
        x0.j(expectedNonce, "expectedNonce");
        List listB0 = kotlin.text.f.B0(token, new String[]{"."}, false, 0, 6, null);
        if (listB0.size() != 3) {
            throw new IllegalArgumentException("Invalid IdToken string");
        }
        String str = (String) listB0.get(0);
        String str2 = (String) listB0.get(1);
        String str3 = (String) listB0.get(2);
        this.f7161a = token;
        this.f7162c = expectedNonce;
        AuthenticationTokenHeader authenticationTokenHeader = new AuthenticationTokenHeader(str);
        this.f7163e = authenticationTokenHeader;
        this.f7164h = new AuthenticationTokenClaims(str2, expectedNonce);
        if (!a(str, str2, str3, authenticationTokenHeader.a())) {
            throw new IllegalArgumentException("Invalid Signature");
        }
        this.f7165i = str3;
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
        jSONObject.put("token_string", this.f7161a);
        jSONObject.put("expected_nonce", this.f7162c);
        jSONObject.put("header", this.f7163e.c());
        jSONObject.put("claims", this.f7164h.b());
        jSONObject.put("signature", this.f7165i);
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
        return kotlin.jvm.internal.k.a(this.f7161a, authenticationToken.f7161a) && kotlin.jvm.internal.k.a(this.f7162c, authenticationToken.f7162c) && kotlin.jvm.internal.k.a(this.f7163e, authenticationToken.f7163e) && kotlin.jvm.internal.k.a(this.f7164h, authenticationToken.f7164h) && kotlin.jvm.internal.k.a(this.f7165i, authenticationToken.f7165i);
    }

    public int hashCode() {
        return ((((((((527 + this.f7161a.hashCode()) * 31) + this.f7162c.hashCode()) * 31) + this.f7163e.hashCode()) * 31) + this.f7164h.hashCode()) * 31) + this.f7165i.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeString(this.f7161a);
        dest.writeString(this.f7162c);
        dest.writeParcelable(this.f7163e, i10);
        dest.writeParcelable(this.f7164h, i10);
        dest.writeString(this.f7165i);
    }

    public AuthenticationToken(Parcel parcel) {
        kotlin.jvm.internal.k.f(parcel, "parcel");
        this.f7161a = x0.n(parcel.readString(), "token");
        this.f7162c = x0.n(parcel.readString(), "expectedNonce");
        Parcelable parcelable = parcel.readParcelable(AuthenticationTokenHeader.class.getClassLoader());
        if (parcelable != null) {
            this.f7163e = (AuthenticationTokenHeader) parcelable;
            Parcelable parcelable2 = parcel.readParcelable(AuthenticationTokenClaims.class.getClassLoader());
            if (parcelable2 != null) {
                this.f7164h = (AuthenticationTokenClaims) parcelable2;
                this.f7165i = x0.n(parcel.readString(), "signature");
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
