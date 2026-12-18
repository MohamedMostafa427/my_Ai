package c;

import android.content.Context;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.instantgaming.android.R;
import java.io.IOException;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import services.Constants;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r f6224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i0 f6225f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f6227h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6220a = "pref_token_user_key";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6221b = "pref_token_key";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6222c = "device_token_has_been_sent_as_guest_before";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6223d = "@@@";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public okhttp3.w f6226g = new okhttp3.w();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements okhttp3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6228a;

        a(String str) {
            this.f6228a = str;
        }

        @Override // okhttp3.f
        public void onFailure(okhttp3.e eVar, IOException iOException) {
            eVar.cancel();
        }

        @Override // okhttp3.f
        public void onResponse(okhttp3.e eVar, okhttp3.z zVar) {
            b0.this.p(this.f6228a, b0.this.f6225f.k());
            if (b0.this.j()) {
                return;
            }
            b0.this.l();
        }
    }

    public b0(Context context) {
        this.f6227h = context;
        this.f6224e = new r(context);
        this.f6225f = new i0(context);
    }

    private okhttp3.x g(String str) throws JSONException {
        okhttp3.y yVarF = f(str);
        String str2 = this.f6227h.getString(R.string.host_service_api) + "uag/?process=save_mobile_token";
        String string = this.f6227h.getString(R.string.refer_website);
        String strL = this.f6225f.l();
        okhttp3.x.a aVarF = new okhttp3.x.a().j(str2).a("Content-Type", "application/json").a("User-Agent", Constants.a.a(this.f6227h)).a("Accept", "application/json").a("Referer", string).f(FirebasePerformance.HttpMethod.POST, yVarF);
        if (strL != null && !strL.isEmpty()) {
            aVarF.a("Cookie", "PHPSESSID=" + strL);
        }
        return str != null ? aVarF.a("X-Auth", String.valueOf(a.e.a(str))).b() : aVarF.b();
    }

    private String i() {
        return this.f6224e.e("pref_token_key");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j() {
        return this.f6224e.c("device_token_has_been_sent_as_guest_before");
    }

    private boolean k() {
        String strH = h();
        if (strH != null) {
            return strH.contains("@@@G");
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        this.f6224e.h(true, "device_token_has_been_sent_as_guest_before");
    }

    private void m(String str) {
        try {
            FirebasePerfOkHttpClient.enqueue(this.f6226g.w(g(str)), new a(str));
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            str2 = "G";
        }
        if (str != null) {
            this.f6224e.i(str.concat("@@@").concat(str2), "pref_token_user_key");
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    public boolean d(String str) {
        String str2;
        String str3;
        if (str == null) {
            return false;
        }
        String strH = h();
        String strK = this.f6225f.k();
        if (strK == null || strK.isEmpty()) {
            strK = "G";
        }
        if (strH != null) {
            String[] strArrSplit = strH.split("@@@", 2);
            if (strArrSplit.length > 1) {
                str2 = strArrSplit[0];
                str3 = strArrSplit[1];
            } else {
                str2 = "";
                str3 = "";
            }
        } else {
            str2 = "";
            str3 = "";
        }
        if (str3.equals(strK) && str.equals(str2)) {
            return false;
        }
        if (k()) {
            j();
        }
        return true;
    }

    public void e() {
        n(i());
    }

    public okhttp3.y f(String str) throws JSONException {
        okhttp3.u uVarF = okhttp3.u.f("application/json; charset=utf-8");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "android");
        jSONObject.put("lang", Locale.getDefault().getLanguage().toLowerCase());
        if (str != null && !str.isEmpty()) {
            jSONObject.put("token", str);
            String strK = this.f6225f.k();
            if (strK != null && !strK.isEmpty()) {
                jSONObject.put("user_id", strK);
            }
        }
        return okhttp3.y.c(jSONObject.toString(), uVarF);
    }

    public String h() {
        return this.f6224e.e("pref_token_user_key");
    }

    public void n(String str) {
        if (d(str)) {
            m(str);
        }
    }

    public void o(String str) {
        if (str != null) {
            this.f6224e.i(str, "pref_token_key");
        }
    }
}
