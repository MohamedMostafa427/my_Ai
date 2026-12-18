package s3;

import android.app.Activity;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.z;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17294a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17295b = b.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f17296c;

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
                y0.k0(f17295b, e10);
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
            if (com.facebook.internal.b.f8063h.k(z.m())) {
                return;
            }
            f17294a.e();
            f17296c = true;
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }

    public static final void d(Activity activity) {
        if (m4.a.c(b.class)) {
            return;
        }
        try {
            j.f(activity, "activity");
            try {
                if (f17296c && !d.f17298d.c().isEmpty()) {
                    f.f17305i.e(activity);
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
            d.f17298d.d(strQ);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
