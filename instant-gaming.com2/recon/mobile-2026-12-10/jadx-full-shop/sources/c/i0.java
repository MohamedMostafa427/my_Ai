package c;

import android.content.Context;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f6253a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6254b = "last_update_key";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6255c = "last_endpoint";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6256d = "crsTokenKey";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6257e = "confirmationTextKey";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6258f = "user_id_cookie";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6259g = "ig_location";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r f6260h;

    public i0(Context context) {
        this.f6260h = new r(context);
    }

    public static /* synthetic */ void e(i0 i0Var, Context context, Runnable runnable) {
        i0Var.getClass();
        String strC = a.g.c(context);
        if (strC != null && !strC.isEmpty() && !strC.equals(i0Var.l())) {
            i0Var.f6260h.i(strC, "crsTokenKey");
        }
        runnable.run();
    }

    public void g(final long j10) {
        this.f6253a.execute(new Runnable() { // from class: c.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6242a.f6260h.i(String.valueOf(j10), "last_update_key");
            }
        });
    }

    public void h() {
        this.f6260h.a();
    }

    public Boolean i() {
        new SimpleDateFormat("yyyyMMddHHmmss").setTimeZone(TimeZone.getTimeZone("UTC"));
        String strE = this.f6260h.e("last_update_key");
        if (strE == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(new Date(new Timestamp(System.currentTimeMillis()).getTime()).getTime() - new Date(new Timestamp(Long.parseLong(strE)).getTime()).getTime() > 3600000);
    }

    public String j() {
        return this.f6260h.e("ig_location");
    }

    public String k() {
        return this.f6260h.e("user_id_cookie");
    }

    public String l() {
        return this.f6260h.e("crsTokenKey");
    }

    public String m() {
        return this.f6260h.e("confirmationTextKey");
    }

    public String n() {
        return this.f6260h.e("last_endpoint");
    }

    public void o(final String str) {
        this.f6253a.execute(new Runnable() { // from class: c.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6234a.f6260h.i(str, "crsTokenKey");
            }
        });
    }

    public void p(String str) {
        this.f6260h.i(str, "confirmationTextKey");
    }

    public void q(final String str) {
        this.f6253a.execute(new Runnable() { // from class: c.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6249a.f6260h.i(str, "last_endpoint");
            }
        });
    }

    public void r(final String str) {
        this.f6253a.execute(new Runnable() { // from class: c.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6231a.f6260h.i(str, "user_id_cookie");
            }
        });
    }

    public void s(final String str) {
        this.f6253a.execute(new Runnable() { // from class: c.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6236a.f6260h.i(str, "ig_location");
            }
        });
    }

    public void t(final Context context, final Runnable runnable) {
        this.f6253a.execute(new Runnable() { // from class: c.f0
            @Override // java.lang.Runnable
            public final void run() {
                i0.e(this.f6238a, context, runnable);
            }
        });
    }
}
