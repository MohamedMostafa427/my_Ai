package c;

import Model.Enum.LoginMethod;
import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.perf.FirebasePerformance;
import com.instantgaming.android.news.R;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f6274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d0 f6275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w f6276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public okhttp3.w f6277d = new okhttp3.w();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f6278e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements okhttp3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b.d f6279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LoginMethod f6280b;

        a(b.d dVar, LoginMethod loginMethod) {
            this.f6279a = dVar;
            this.f6280b = loginMethod;
        }

        @Override // okhttp3.f
        public void onFailure(okhttp3.e eVar, IOException iOException) {
            eVar.cancel();
        }

        @Override // okhttp3.f
        public void onResponse(okhttp3.e eVar, okhttp3.z zVar) {
            try {
                a.g.e(zVar.x(), q.this.f6278e);
                if (zVar.a() != null) {
                    JSONObject jSONObject = new JSONObject(zVar.a().k());
                    q.this.i(jSONObject);
                    q.this.d(this.f6279a, this.f6280b, jSONObject);
                }
            } catch (IOException | JSONException e10) {
                if (e10.getLocalizedMessage() != null) {
                    e10.getLocalizedMessage();
                }
            }
        }
    }

    public q(Context context) {
        this.f6278e = context;
        this.f6276c = new w(context);
        this.f6274a = new r(context);
        this.f6275b = new d0(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(b.d dVar, LoginMethod loginMethod, JSONObject jSONObject) {
        if (dVar != null) {
            String strM = this.f6275b.m();
            boolean z10 = false;
            boolean z11 = (strM == null || strM.isEmpty()) ? false : true;
            boolean z12 = (jSONObject.has("ok") && jSONObject.getBoolean("ok")) || (jSONObject.has(FirebaseAnalytics.Param.SUCCESS) && jSONObject.getBoolean(FirebaseAnalytics.Param.SUCCESS));
            if (jSONObject.has("redirect") && jSONObject.getString("redirect").equals("two-factor auth")) {
                z10 = true;
            }
            boolean zHas = jSONObject.has(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            String string = (jSONObject.has("sso_token") && !jSONObject.isNull("sso_token") && (jSONObject.get("sso_token") instanceof String)) ? jSONObject.getString("sso_token") : "";
            if (!z11 && z12 && !zHas) {
                dVar.b(string);
                return;
            }
            if (z11) {
                dVar.c(strM, loginMethod);
                return;
            }
            if (z10) {
                dVar.a();
                return;
            }
            String string2 = this.f6278e.getString(R.string.error_please_try_again);
            if (zHas) {
                try {
                    string2 = jSONObject.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                } catch (JSONException unused) {
                }
            }
            dVar.d(new Error(string2));
        }
    }

    private okhttp3.y f(String str, String str2, String str3, LoginMethod loginMethod) {
        okhttp3.v.a aVarA = new okhttp3.v.a().d(okhttp3.v.f16413l).a("platform", "android").a("uag", "1").a("process", loginMethod == LoginMethod.GOOGLE ? "registerFromGoogle" : "registerFromFacebook");
        if (str != null) {
            aVarA.a("usid", str);
        }
        if (str2 != null) {
            aVarA.a("access_token", str2);
        }
        if (str3 != null) {
            aVarA.a("confirm_email", str3);
        }
        return aVarA.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(JSONObject jSONObject) {
        try {
            if (jSONObject.has(FirebaseAnalytics.Param.SUCCESS)) {
                this.f6275b.p(jSONObject.getString("need_email"));
            }
            if (jSONObject.has("ok") && jSONObject.getBoolean("ok")) {
                this.f6275b.p("");
                this.f6275b.r(jSONObject.getString("user_id"));
            }
        } catch (JSONException unused) {
        }
    }

    private void j(okhttp3.y yVar, LoginMethod loginMethod, b.d dVar) {
        this.f6277d.w(e(yVar)).b(new a(dVar, loginMethod));
    }

    public okhttp3.x e(okhttp3.y yVar) {
        String strB = a.g.b(this.f6278e);
        okhttp3.x.a aVarE = new okhttp3.x.a().h(g()).a("Content-Type", "application/x-www-form-urlencoded").a("Accept", "application/json").a("User-Agent", services.Constants.a.a(this.f6278e)).a("Referer", this.f6278e.getString(R.string.refer_website)).e(FirebasePerformance.HttpMethod.POST, yVar);
        if (strB != null) {
            aVarE.a("Cookie", strB);
        }
        return aVarE.b();
    }

    public String g() {
        return this.f6278e.getString(R.string.host_service_auth_api) + this.f6275b.j() + "/register/";
    }

    public void h(LoginMethod loginMethod, String str, String str2, b.d dVar) {
        j(f(this.f6275b.l(), str, str2, loginMethod), loginMethod, dVar);
    }
}
