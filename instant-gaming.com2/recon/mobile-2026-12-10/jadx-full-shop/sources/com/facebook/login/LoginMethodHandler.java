package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import com.facebook.internal.y0;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class LoginMethodHandler implements Parcelable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f8469e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f8470a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LoginClient f8471c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final AccessToken a(Bundle bundle, AccessTokenSource accessTokenSource, String applicationId) {
            String string;
            kotlin.jvm.internal.j.f(bundle, "bundle");
            kotlin.jvm.internal.j.f(applicationId, "applicationId");
            Date dateY = y0.y(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
            ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
            Date dateY2 = y0.y(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
            if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
                return null;
            }
            return new AccessToken(string2, applicationId, string, stringArrayList, null, null, accessTokenSource, dateY, new Date(), dateY2, bundle.getString("graph_domain"));
        }

        public final AccessToken b(Collection collection, Bundle bundle, AccessTokenSource accessTokenSource, String applicationId) {
            Collection collectionG;
            ArrayList arrayListG;
            ArrayList arrayListG2;
            kotlin.jvm.internal.j.f(bundle, "bundle");
            kotlin.jvm.internal.j.f(applicationId, "applicationId");
            Date dateY = y0.y(bundle, "expires_in", new Date());
            String string = bundle.getString("access_token");
            if (string == null) {
                return null;
            }
            Date dateY2 = y0.y(bundle, "data_access_expiration_time", new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            if (string2 == null || string2.length() <= 0) {
                collectionG = collection;
            } else {
                String[] strArr = (String[]) kotlin.text.f.B0(string2, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                collectionG = kotlin.collections.k.g(Arrays.copyOf(strArr, strArr.length));
            }
            String string3 = bundle.getString("denied_scopes");
            if (string3 == null || string3.length() <= 0) {
                arrayListG = null;
            } else {
                String[] strArr2 = (String[]) kotlin.text.f.B0(string3, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                arrayListG = kotlin.collections.k.g(Arrays.copyOf(strArr2, strArr2.length));
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 == null || string4.length() <= 0) {
                arrayListG2 = null;
            } else {
                String[] strArr3 = (String[]) kotlin.text.f.B0(string4, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                arrayListG2 = kotlin.collections.k.g(Arrays.copyOf(strArr3, strArr3.length));
            }
            if (y0.e0(string)) {
                return null;
            }
            return new AccessToken(string, applicationId, e(bundle.getString("signed_request")), collectionG, arrayListG, arrayListG2, accessTokenSource, dateY, new Date(), dateY2, bundle.getString("graph_domain"));
        }

        public final AuthenticationToken c(Bundle bundle, String str) {
            kotlin.jvm.internal.j.f(bundle, "bundle");
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new AuthenticationToken(string, str);
            } catch (Exception e10) {
                throw new FacebookException(e10.getMessage());
            }
        }

        public final AuthenticationToken d(Bundle bundle, String str) {
            kotlin.jvm.internal.j.f(bundle, "bundle");
            String string = bundle.getString("id_token");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new AuthenticationToken(string, str);
            } catch (Exception e10) {
                throw new FacebookException(e10.getMessage(), e10);
            }
        }

        public final String e(String str) {
            if (str == null || str.length() == 0) {
                throw new FacebookException("Authorization response does not contain the signed_request");
            }
            try {
                String[] strArr = (String[]) kotlin.text.f.B0(str, new String[]{"."}, false, 0, 6, null).toArray(new String[0]);
                if (strArr.length == 2) {
                    byte[] data = Base64.decode(strArr[1], 0);
                    kotlin.jvm.internal.j.e(data, "data");
                    String string = new JSONObject(new String(data, u8.a.f17677b)).getString("user_id");
                    kotlin.jvm.internal.j.e(string, "jsonObject.getString(\"user_id\")");
                    return string;
                }
            } catch (UnsupportedEncodingException | JSONException unused) {
            }
            throw new FacebookException("Failed to retrieve user_id from signed_request");
        }

        private a() {
        }
    }

    public LoginMethodHandler(LoginClient loginClient) {
        kotlin.jvm.internal.j.f(loginClient, "loginClient");
        m(loginClient);
    }

    protected void a(String str, Object obj) {
        if (this.f8470a == null) {
            this.f8470a = new HashMap();
        }
        Map map = this.f8470a;
        if (map != null) {
        }
    }

    protected String c(String authId) {
        kotlin.jvm.internal.j.f(authId, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", authId);
            jSONObject.put("3_method", f());
            l(jSONObject);
        } catch (JSONException e10) {
            e10.getMessage();
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.j.e(string, "param.toString()");
        return string;
    }

    public final LoginClient d() {
        LoginClient loginClient = this.f8471c;
        if (loginClient != null) {
            return loginClient;
        }
        kotlin.jvm.internal.j.u("loginClient");
        return null;
    }

    public final Map e() {
        return this.f8470a;
    }

    public abstract String f();

    protected String g() {
        return "fb" + com.facebook.z.n() + "://authorize/";
    }

    protected void h(String str) {
        String strN;
        LoginClient.Request requestP = d().p();
        if (requestP == null || (strN = requestP.b()) == null) {
            strN = com.facebook.z.n();
        }
        com.facebook.appevents.f fVar = new com.facebook.appevents.f(d().j(), strN);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", str);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString("app_id", strN);
        fVar.h("fb_dialogs_web_login_dialog_complete", null, bundle);
    }

    public boolean i() {
        return false;
    }

    public boolean j(int i10, int i11, Intent intent) {
        return false;
    }

    protected Bundle k(LoginClient.Request request, Bundle values) {
        kotlin.jvm.internal.j.f(request, "request");
        kotlin.jvm.internal.j.f(values, "values");
        String string = values.getString("code");
        if (y0.e0(string)) {
            throw new FacebookException("No code param found from the request");
        }
        if (string != null) {
            String strG = g();
            String strG2 = request.g();
            if (strG2 == null) {
                strG2 = "";
            }
            GraphRequest graphRequestA = x.a(string, strG, strG2);
            if (graphRequestA != null) {
                com.facebook.f0 f0VarK = graphRequestA.k();
                FacebookRequestError facebookRequestErrorB = f0VarK.b();
                if (facebookRequestErrorB != null) {
                    throw new FacebookServiceException(facebookRequestErrorB, facebookRequestErrorB.c());
                }
                try {
                    JSONObject jSONObjectC = f0VarK.c();
                    String string2 = jSONObjectC != null ? jSONObjectC.getString("access_token") : null;
                    if (jSONObjectC == null || y0.e0(string2)) {
                        throw new FacebookException("No access token found from result");
                    }
                    values.putString("access_token", string2);
                    if (jSONObjectC.has("id_token")) {
                        values.putString("id_token", jSONObjectC.getString("id_token"));
                    }
                    return values;
                } catch (JSONException e10) {
                    throw new FacebookException("Fail to process code exchange response: " + e10.getMessage());
                }
            }
        }
        throw new FacebookException("Failed to create code exchange request");
    }

    public void l(JSONObject param) {
        kotlin.jvm.internal.j.f(param, "param");
    }

    public final void m(LoginClient loginClient) {
        kotlin.jvm.internal.j.f(loginClient, "<set-?>");
        this.f8471c = loginClient;
    }

    public boolean n() {
        return false;
    }

    public abstract int o(LoginClient.Request request);

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.j.f(dest, "dest");
        y0.K0(dest, this.f8470a);
    }

    protected LoginMethodHandler(Parcel source) {
        kotlin.jvm.internal.j.f(source, "source");
        Map mapW0 = y0.w0(source);
        this.f8470a = mapW0 != null ? kotlin.collections.w.t(mapW0) : null;
    }

    public void b() {
    }
}
