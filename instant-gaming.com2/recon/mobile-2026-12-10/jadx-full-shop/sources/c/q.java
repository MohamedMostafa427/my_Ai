package c;

import Model.Enum.LoginMethod;
import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.instantgaming.android.R;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f6288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i0 f6289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b0 f6290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public okhttp3.w f6291d = new okhttp3.w.a().c(false).d(false).a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f6292e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements okhttp3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b.d f6293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LoginMethod f6294b;

        a(b.d dVar, LoginMethod loginMethod) {
            this.f6293a = dVar;
            this.f6294b = loginMethod;
        }

        @Override // okhttp3.f
        public void onFailure(okhttp3.e eVar, IOException iOException) {
            eVar.cancel();
        }

        @Override // okhttp3.f
        public void onResponse(okhttp3.e eVar, okhttp3.z zVar) {
            try {
                try {
                    if (zVar.f() < 300 || zVar.f() >= 400) {
                        a.g.e(zVar.x(), q.this.f6292e);
                        if (zVar.a() != null) {
                            JSONObject jSONObject = new JSONObject(zVar.a().k());
                            q.this.i(jSONObject);
                            q.this.d(this.f6293a, this.f6294b, jSONObject);
                        }
                    } else {
                        b.d dVar = this.f6293a;
                        if (dVar != null) {
                            dVar.d(new Error(q.this.f6292e.getString(R.string.error_please_try_again)));
                        } else {
                            zVar.f();
                        }
                    }
                    zVar.close();
                } catch (Throwable th) {
                    if (zVar != null) {
                        try {
                            zVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException | JSONException e10) {
                if (e10.getLocalizedMessage() != null) {
                    e10.getLocalizedMessage();
                }
            }
        }
    }

    public q(Context context) {
        this.f6292e = context;
        this.f6290c = new b0(context);
        this.f6288a = new r(context);
        this.f6289b = new i0(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(b.d dVar, LoginMethod loginMethod, JSONObject jSONObject) {
        if (dVar != null) {
            String strM = this.f6289b.m();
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
            String string2 = this.f6292e.getString(R.string.error_please_try_again);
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
        okhttp3.v.a aVarA = new okhttp3.v.a().d(okhttp3.v.f16429l).a("platform", "android").a("uag", "1").a("process", loginMethod == LoginMethod.GOOGLE ? "registerFromGoogle" : "registerFromFacebook");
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
                this.f6289b.p(jSONObject.getString("need_email"));
            }
            if (jSONObject.has("ok") && jSONObject.getBoolean("ok")) {
                this.f6289b.p("");
                this.f6289b.r(jSONObject.getString("user_id"));
            }
        } catch (JSONException unused) {
        }
    }

    private void j(okhttp3.y yVar, LoginMethod loginMethod, b.d dVar) {
        FirebasePerfOkHttpClient.enqueue(this.f6291d.w(e(yVar)), new a(dVar, loginMethod));
    }

    public okhttp3.x e(okhttp3.y yVar) {
        String strB = a.g.b(this.f6292e);
        okhttp3.x.a aVarF = new okhttp3.x.a().j(g()).a("Content-Type", "application/x-www-form-urlencoded").a("Accept", "application/json").a("User-Agent", services.Constants.a.a(this.f6292e)).a("Referer", this.f6292e.getString(R.string.refer_website)).f(FirebasePerformance.HttpMethod.POST, yVar);
        if (strB != null) {
            aVarF.a("Cookie", strB);
        }
        return aVarF.b();
    }

    public String g() {
        return this.f6292e.getString(R.string.host_service_auth_api) + this.f6289b.j() + "/register/";
    }

    public void h(LoginMethod loginMethod, String str, String str2, b.d dVar) {
        j(f(this.f6289b.l(), str, str2, loginMethod), loginMethod, dVar);
    }
}
