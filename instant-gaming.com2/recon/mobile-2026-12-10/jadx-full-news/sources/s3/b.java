package s3;

import android.app.Activity;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.w0;
import com.facebook.z;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17278a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17279b = b.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f17280c;

    private b() {
    }

    public static final void b() {
        try {
            if (m4.a.c(b.class)) {
                return;
            }
            try {
                z.w().execute(new Runnable() { // from class: s3.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.c();
                    }
                });
            } catch (Exception e10) {
                w0.k0(f17279b, e10);
            }
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c() {
        if (m4.a.c(b.class)) {
            return;
        }
        try {
            if (com.facebook.internal.b.f8051h.k(z.m())) {
                return;
            }
            f17278a.e();
            f17280c = true;
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }

    public static final void d(Activity activity) {
        if (m4.a.c(b.class)) {
            return;
        }
        try {
            k.f(activity, "activity");
            try {
                if (f17280c && !d.f17282d.c().isEmpty()) {
                    f.f17289i.e(activity);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }

    private final void e() {
        String strQ;
        if (m4.a.c(this)) {
            return;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(z.n(), false);
            if (sVarV == null || (strQ = sVarV.q()) == null) {
                return;
            }
            d.f17282d.d(strQ);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
