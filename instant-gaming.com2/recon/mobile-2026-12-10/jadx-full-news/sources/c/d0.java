package c;

import android.content.Context;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f6231a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6232b = "last_update_key";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6233c = "last_endpoint";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6234d = "crsTokenKey";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6235e = "confirmationTextKey";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6236f = "user_id_cookie";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6237g = "ig_location";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r f6238h;

    public d0(Context context) {
        this.f6238h = new r(context);
    }

    public static /* synthetic */ void e(d0 d0Var, Context context, Runnable runnable) {
        d0Var.getClass();
        String strC = a.g.c(context);
        if (strC != null && !strC.isEmpty() && !strC.equals(d0Var.l())) {
            d0Var.f6238h.i(strC, "crsTokenKey");
        }
        runnable.run();
    }

    public void g(final long j10) {
        this.f6231a.execute(new Runnable() { // from class: c.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6225a.f6238h.i(String.valueOf(j10), "last_update_key");
            }
        });
    }

    public void h() {
        this.f6238h.a();
    }

    public Boolean i() {
        new SimpleDateFormat("yyyyMMddHHmmss").setTimeZone(TimeZone.getTimeZone("UTC"));
        String strE = this.f6238h.e("last_update_key");
        if (strE == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(new Date(new Timestamp(System.currentTimeMillis()).getTime()).getTime() - new Date(new Timestamp(Long.parseLong(strE)).getTime()).getTime() > 3600000);
    }

    public String j() {
        return this.f6238h.e("ig_location");
    }

    public String k() {
        return this.f6238h.e("user_id_cookie");
    }

    public String l() {
        return this.f6238h.e("crsTokenKey");
    }

    public String m() {
        return this.f6238h.e("confirmationTextKey");
    }

    public String n() {
        return this.f6238h.e("last_endpoint");
    }

    public void o(final String str) {
        this.f6231a.execute(new Runnable() { // from class: c.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f6301a.f6238h.i(str, "crsTokenKey");
            }
        });
    }

    public void p(String str) {
        this.f6238h.i(str, "confirmationTextKey");
    }

    public void q(final String str) {
        this.f6231a.execute(new Runnable() { // from class: c.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6228a.f6238h.i(str, "last_endpoint");
            }
        });
    }

    public void r(final String str) {
        this.f6231a.execute(new Runnable() { // from class: c.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f6299a.f6238h.i(str, "user_id_cookie");
            }
        });
    }

    public void s(final String str) {
        this.f6231a.execute(new Runnable() { // from class: c.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f6303a.f6238h.i(str, "ig_location");
            }
        });
    }

    public void t(final Context context, final Runnable runnable) {
        this.f6231a.execute(new Runnable() { // from class: c.a0
            @Override // java.lang.Runnable
            public final void run() {
                d0.e(this.f6221a, context, runnable);
            }
        });
    }
}
