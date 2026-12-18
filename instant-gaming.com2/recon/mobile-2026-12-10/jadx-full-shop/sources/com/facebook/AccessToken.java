package com.facebook;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.internal.y0;
import com.facebook.internal.z0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AccessToken implements Parcelable {
    public static final Parcelable.Creator<AccessToken> CREATOR;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final c f7143p = new c(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Date f7144q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Date f7145r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Date f7146s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final AccessTokenSource f7147t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Date f7148a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f7149c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f7150e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f7151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AccessTokenSource f7153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Date f7154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f7155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f7156m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Date f7157n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f7158o;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void a(FacebookException facebookException);

        void b(AccessToken accessToken);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AccessToken createFromParcel(Parcel source) {
            kotlin.jvm.internal.j.f(source, "source");
            return new AccessToken(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AccessToken[] newArray(int i10) {
            return new AccessToken[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final AccessToken a(AccessToken current) {
            kotlin.jvm.internal.j.f(current, "current");
            return new AccessToken(current.l(), current.c(), current.m(), current.j(), current.e(), current.f(), current.k(), new Date(), new Date(), current.d(), null, 1024, null);
        }

        public final AccessToken b(JSONObject jsonObject) throws JSONException {
            kotlin.jvm.internal.j.f(jsonObject, "jsonObject");
            if (jsonObject.getInt("version") > 1) {
                throw new FacebookException("Unknown AccessToken serialization format.");
            }
            String token = jsonObject.getString("token");
            Date date = new Date(jsonObject.getLong("expires_at"));
            JSONArray permissionsArray = jsonObject.getJSONArray("permissions");
            JSONArray declinedPermissionsArray = jsonObject.getJSONArray("declined_permissions");
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("expired_permissions");
            Date date2 = new Date(jsonObject.getLong("last_refresh"));
            String string = jsonObject.getString("source");
            kotlin.jvm.internal.j.e(string, "jsonObject.getString(SOURCE_KEY)");
            AccessTokenSource accessTokenSourceValueOf = AccessTokenSource.valueOf(string);
            String applicationId = jsonObject.getString("application_id");
            String userId = jsonObject.getString("user_id");
            Date date3 = new Date(jsonObject.optLong("data_access_expiration_time", 0L));
            String strA = com.facebook.internal.k0.a(jsonObject, "graph_domain");
            kotlin.jvm.internal.j.e(token, "token");
            kotlin.jvm.internal.j.e(applicationId, "applicationId");
            kotlin.jvm.internal.j.e(userId, "userId");
            kotlin.jvm.internal.j.e(permissionsArray, "permissionsArray");
            List listI0 = y0.i0(permissionsArray);
            kotlin.jvm.internal.j.e(declinedPermissionsArray, "declinedPermissionsArray");
            return new AccessToken(token, applicationId, userId, listI0, y0.i0(declinedPermissionsArray), jSONArrayOptJSONArray == null ? new ArrayList() : y0.i0(jSONArrayOptJSONArray), accessTokenSourceValueOf, date, date2, date3, strA);
        }

        public final AccessToken c(Bundle bundle) {
            String string;
            AccessToken accessToken;
            kotlin.jvm.internal.j.f(bundle, "bundle");
            List listF = f(bundle, "com.facebook.TokenCachingStrategy.Permissions");
            List listF2 = f(bundle, "com.facebook.TokenCachingStrategy.DeclinedPermissions");
            List listF3 = f(bundle, "com.facebook.TokenCachingStrategy.ExpiredPermissions");
            g0.a aVar = g0.f7873c;
            String strA = aVar.a(bundle);
            if (y0.e0(strA)) {
                strA = z.n();
            }
            String str = strA;
            String strF = aVar.f(bundle);
            if (strF == null) {
                return null;
            }
            JSONObject jSONObjectF = y0.f(strF);
            if (jSONObjectF != null) {
                try {
                    string = jSONObjectF.getString("id");
                    accessToken = null;
                } catch (JSONException unused) {
                    return null;
                }
            } else {
                string = null;
                accessToken = null;
            }
            if (str == null || string == null) {
                return accessToken;
            }
            return new AccessToken(strF, str, string, listF, listF2, listF3, aVar.e(bundle), aVar.c(bundle), aVar.d(bundle), null, null, 1024, null);
        }

        public final void d() {
            AccessToken accessTokenM = j.f8308f.e().m();
            if (accessTokenM != null) {
                i(a(accessTokenM));
            }
        }

        public final AccessToken e() {
            return j.f8308f.e().m();
        }

        public final List f(Bundle bundle, String str) {
            kotlin.jvm.internal.j.f(bundle, "bundle");
            ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
            if (stringArrayList == null) {
                return kotlin.collections.k.l();
            }
            List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(stringArrayList));
            kotlin.jvm.internal.j.e(listUnmodifiableList, "{\n            Collection…Permissions))\n          }");
            return listUnmodifiableList;
        }

        public final boolean g() {
            AccessToken accessTokenM = j.f8308f.e().m();
            return (accessTokenM == null || accessTokenM.n()) ? false : true;
        }

        public final boolean h() {
            AccessToken accessTokenM = j.f8308f.e().m();
            return (accessTokenM == null || accessTokenM.n() || !accessTokenM.o()) ? false : true;
        }

        public final void i(AccessToken accessToken) {
            j.f8308f.e().y(accessToken);
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7159a;

        static {
            int[] iArr = new int[AccessTokenSource.values().length];
            try {
                iArr[AccessTokenSource.FACEBOOK_APPLICATION_WEB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccessTokenSource.CHROME_CUSTOM_TAB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AccessTokenSource.WEB_VIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7159a = iArr;
        }
    }

    static {
        Date date = new Date(Long.MAX_VALUE);
        f7144q = date;
        f7145r = date;
        f7146s = new Date();
        f7147t = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
        CREATOR = new b();
    }

    public /* synthetic */ AccessToken(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, AccessTokenSource accessTokenSource, Date date, Date date2, Date date3, String str4, int i10, kotlin.jvm.internal.f fVar) {
        this(str, str2, str3, collection, collection2, collection3, accessTokenSource, date, date2, date3, (i10 & 1024) != 0 ? "facebook" : str4);
    }

    private final void a(StringBuilder sb) {
        sb.append(" permissions:");
        sb.append("[");
        sb.append(TextUtils.join(", ", this.f7149c));
        sb.append("]");
    }

    private final AccessTokenSource b(AccessTokenSource accessTokenSource, String str) {
        if (str == null || !str.equals("instagram")) {
            return accessTokenSource;
        }
        int i10 = d.f7159a[accessTokenSource.ordinal()];
        if (i10 == 1) {
            return AccessTokenSource.INSTAGRAM_APPLICATION_WEB;
        }
        if (i10 != 2) {
            return i10 != 3 ? accessTokenSource : AccessTokenSource.INSTAGRAM_WEB_VIEW;
        }
        return AccessTokenSource.INSTAGRAM_CUSTOM_CHROME_TAB;
    }

    private final String q() {
        return z.N(LoggingBehavior.INCLUDE_ACCESS_TOKENS) ? this.f7152i : "ACCESS_TOKEN_REMOVED";
    }

    public final String c() {
        return this.f7155l;
    }

    public final Date d() {
        return this.f7157n;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Set e() {
        return this.f7150e;
    }

    public boolean equals(Object obj) {
        boolean zA;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessToken)) {
            return false;
        }
        AccessToken accessToken = (AccessToken) obj;
        if (kotlin.jvm.internal.j.a(this.f7148a, accessToken.f7148a) && kotlin.jvm.internal.j.a(this.f7149c, accessToken.f7149c) && kotlin.jvm.internal.j.a(this.f7150e, accessToken.f7150e) && kotlin.jvm.internal.j.a(this.f7151h, accessToken.f7151h) && kotlin.jvm.internal.j.a(this.f7152i, accessToken.f7152i) && this.f7153j == accessToken.f7153j && kotlin.jvm.internal.j.a(this.f7154k, accessToken.f7154k) && kotlin.jvm.internal.j.a(this.f7155l, accessToken.f7155l) && kotlin.jvm.internal.j.a(this.f7156m, accessToken.f7156m) && kotlin.jvm.internal.j.a(this.f7157n, accessToken.f7157n)) {
            String str = this.f7158o;
            String str2 = accessToken.f7158o;
            if (str == null) {
                zA = str2 == null;
            } else {
                zA = kotlin.jvm.internal.j.a(str, str2);
            }
            if (zA) {
                return true;
            }
        }
        return false;
    }

    public final Set f() {
        return this.f7151h;
    }

    public final Date g() {
        return this.f7148a;
    }

    public final String h() {
        return this.f7158o;
    }

    public int hashCode() {
        int iHashCode = (((((((((((((((((((527 + this.f7148a.hashCode()) * 31) + this.f7149c.hashCode()) * 31) + this.f7150e.hashCode()) * 31) + this.f7151h.hashCode()) * 31) + this.f7152i.hashCode()) * 31) + this.f7153j.hashCode()) * 31) + this.f7154k.hashCode()) * 31) + this.f7155l.hashCode()) * 31) + this.f7156m.hashCode()) * 31) + this.f7157n.hashCode()) * 31;
        String str = this.f7158o;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final Date i() {
        return this.f7154k;
    }

    public final Set j() {
        return this.f7149c;
    }

    public final AccessTokenSource k() {
        return this.f7153j;
    }

    public final String l() {
        return this.f7152i;
    }

    public final String m() {
        return this.f7156m;
    }

    public final boolean n() {
        return new Date().after(this.f7148a);
    }

    public final boolean o() {
        String str = this.f7158o;
        return str != null && str.equals("instagram");
    }

    public final JSONObject p() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.f7152i);
        jSONObject.put("expires_at", this.f7148a.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.f7149c));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.f7150e));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.f7151h));
        jSONObject.put("last_refresh", this.f7154k.getTime());
        jSONObject.put("source", this.f7153j.name());
        jSONObject.put("application_id", this.f7155l);
        jSONObject.put("user_id", this.f7156m);
        jSONObject.put("data_access_expiration_time", this.f7157n.getTime());
        String str = this.f7158o;
        if (str != null) {
            jSONObject.put("graph_domain", str);
        }
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{AccessToken");
        sb.append(" token:");
        sb.append(q());
        a(sb);
        sb.append("}");
        String string = sb.toString();
        kotlin.jvm.internal.j.e(string, "builder.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.j.f(dest, "dest");
        dest.writeLong(this.f7148a.getTime());
        dest.writeStringList(new ArrayList(this.f7149c));
        dest.writeStringList(new ArrayList(this.f7150e));
        dest.writeStringList(new ArrayList(this.f7151h));
        dest.writeString(this.f7152i);
        dest.writeString(this.f7153j.name());
        dest.writeLong(this.f7154k.getTime());
        dest.writeString(this.f7155l);
        dest.writeString(this.f7156m);
        dest.writeLong(this.f7157n.getTime());
        dest.writeString(this.f7158o);
    }

    public AccessToken(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, AccessTokenSource accessTokenSource, Date date, Date date2, Date date3, String str) {
        kotlin.jvm.internal.j.f(accessToken, "accessToken");
        kotlin.jvm.internal.j.f(applicationId, "applicationId");
        kotlin.jvm.internal.j.f(userId, "userId");
        z0.j(accessToken, "accessToken");
        z0.j(applicationId, "applicationId");
        z0.j(userId, "userId");
        this.f7148a = date == null ? f7145r : date;
        Set setUnmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        kotlin.jvm.internal.j.e(setUnmodifiableSet, "unmodifiableSet(if (perm…missions) else HashSet())");
        this.f7149c = setUnmodifiableSet;
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        kotlin.jvm.internal.j.e(setUnmodifiableSet2, "unmodifiableSet(\n       …missions) else HashSet())");
        this.f7150e = setUnmodifiableSet2;
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        kotlin.jvm.internal.j.e(setUnmodifiableSet3, "unmodifiableSet(\n       …missions) else HashSet())");
        this.f7151h = setUnmodifiableSet3;
        this.f7152i = accessToken;
        this.f7153j = b(accessTokenSource == null ? f7147t : accessTokenSource, str);
        this.f7154k = date2 == null ? f7146s : date2;
        this.f7155l = applicationId;
        this.f7156m = userId;
        this.f7157n = (date3 == null || date3.getTime() == 0) ? f7145r : date3;
        this.f7158o = str == null ? "facebook" : str;
    }

    public AccessToken(Parcel parcel) {
        AccessTokenSource accessTokenSourceValueOf;
        kotlin.jvm.internal.j.f(parcel, "parcel");
        this.f7148a = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.j.e(setUnmodifiableSet, "unmodifiableSet(HashSet(permissionsList))");
        this.f7149c = setUnmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.j.e(setUnmodifiableSet2, "unmodifiableSet(HashSet(permissionsList))");
        this.f7150e = setUnmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.j.e(setUnmodifiableSet3, "unmodifiableSet(HashSet(permissionsList))");
        this.f7151h = setUnmodifiableSet3;
        this.f7152i = z0.n(parcel.readString(), "token");
        String string = parcel.readString();
        if (string != null) {
            accessTokenSourceValueOf = AccessTokenSource.valueOf(string);
        } else {
            accessTokenSourceValueOf = f7147t;
        }
        this.f7153j = accessTokenSourceValueOf;
        this.f7154k = new Date(parcel.readLong());
        this.f7155l = z0.n(parcel.readString(), "applicationId");
        this.f7156m = z0.n(parcel.readString(), "userId");
        this.f7157n = new Date(parcel.readLong());
        this.f7158o = parcel.readString();
    }
}
