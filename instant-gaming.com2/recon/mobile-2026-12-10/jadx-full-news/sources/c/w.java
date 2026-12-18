package c;

import android.content.Context;
import com.google.firebase.perf.FirebasePerformance;
import com.instantgaming.android.news.R;
import java.io.IOException;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import services.Constants;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r f6293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d0 f6294f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f6296h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6289a = "pref_token_user_key";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6290b = "pref_token_key";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6291c = "device_token_has_been_sent_as_guest_before";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6292d = "@@@";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public okhttp3.w f6295g = new okhttp3.w();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements okhttp3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6297a;

        a(String str) {
            this.f6297a = str;
        }

        @Override // okhttp3.f
        public void onFailure(okhttp3.e eVar, IOException iOException) {
            eVar.cancel();
        }

        @Override // okhttp3.f
        public void onResponse(okhttp3.e eVar, okhttp3.z zVar) {
            w.this.p(this.f6297a, w.this.f6294f.k());
            if (w.this.j()) {
                return;
            }
            w.this.l();
        }
    }

    public w(Context context) {
        this.f6296h = context;
        this.f6293e = new r(context);
        this.f6294f = new d0(context);
    }

    private okhttp3.x g(String str) throws JSONException {
        okhttp3.y yVarF = f(str);
        String str2 = this.f6296h.getString(R.string.host_service_api) + "uag/?process=save_mobile_token";
        String string = this.f6296h.getString(R.string.refer_website);
        String strL = this.f6294f.l();
        okhttp3.x.a aVarE = new okhttp3.x.a().h(str2).a("Content-Type", "application/json").a("User-Agent", Constants.a.a(this.f6296h)).a("Accept", "application/json").a("Referer", string).e(FirebasePerformance.HttpMethod.POST, yVarF);
        if (strL != null && !strL.isEmpty()) {
            aVarE.a("Cookie", "PHPSESSID=" + strL);
        }
        return str != null ? aVarE.a("X-Auth", String.valueOf(a.e.a(str))).b() : aVarE.b();
    }

    private String i() {
        return this.f6293e.e("pref_token_key");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j() {
        return this.f6293e.c("device_token_has_been_sent_as_guest_before");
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
        this.f6293e.h(true, "device_token_has_been_sent_as_guest_before");
    }

    private void m(String str) {
        try {
            this.f6295g.w(g(str)).b(new a(str));
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            str2 = "G";
        }
        if (str != null) {
            this.f6293e.i(str.concat("@@@").concat(str2), "pref_token_user_key");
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
        String strK = this.f6294f.k();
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
            String strK = this.f6294f.k();
            if (strK != null && !strK.isEmpty()) {
                jSONObject.put("user_id", strK);
            }
        }
        return okhttp3.y.c(jSONObject.toString(), uVarF);
    }

    public String h() {
        return this.f6293e.e("pref_token_user_key");
    }

    public void n(String str) {
        if (d(str)) {
            m(str);
        }
    }

    public void o(String str) {
        if (str != null) {
            this.f6293e.i(str, "pref_token_key");
        }
    }
}
