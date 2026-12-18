package a4;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.facebook.internal.w0;
import com.facebook.z;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f252a = new i();

    private i() {
    }

    public static final String c() {
        Context contextM = z.m();
        try {
            String str = contextM.getPackageManager().getPackageInfo(contextM.getPackageName(), 0).versionName;
            kotlin.jvm.internal.k.e(str, "{\n      val packageInfo …ageInfo.versionName\n    }");
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static final View d(Activity activity) {
        if (m4.a.c(i.class) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            m4.a.b(th, i.class);
            return null;
        }
    }

    public static final boolean e() {
        String FINGERPRINT = Build.FINGERPRINT;
        kotlin.jvm.internal.k.e(FINGERPRINT, "FINGERPRINT");
        if (kotlin.text.f.L(FINGERPRINT, "generic", false, 2, null)) {
            return true;
        }
        kotlin.jvm.internal.k.e(FINGERPRINT, "FINGERPRINT");
        if (kotlin.text.f.L(FINGERPRINT, "unknown", false, 2, null)) {
            return true;
        }
        String MODEL = Build.MODEL;
        kotlin.jvm.internal.k.e(MODEL, "MODEL");
        if (kotlin.text.f.R(MODEL, "google_sdk", false, 2, null)) {
            return true;
        }
        kotlin.jvm.internal.k.e(MODEL, "MODEL");
        if (kotlin.text.f.R(MODEL, "Emulator", false, 2, null)) {
            return true;
        }
        kotlin.jvm.internal.k.e(MODEL, "MODEL");
        if (kotlin.text.f.R(MODEL, "Android SDK built for x86", false, 2, null)) {
            return true;
        }
        String MANUFACTURER = Build.MANUFACTURER;
        kotlin.jvm.internal.k.e(MANUFACTURER, "MANUFACTURER");
        if (kotlin.text.f.R(MANUFACTURER, "Genymotion", false, 2, null)) {
            return true;
        }
        String BRAND = Build.BRAND;
        kotlin.jvm.internal.k.e(BRAND, "BRAND");
        if (kotlin.text.f.L(BRAND, "generic", false, 2, null)) {
            String DEVICE = Build.DEVICE;
            kotlin.jvm.internal.k.e(DEVICE, "DEVICE");
            if (kotlin.text.f.L(DEVICE, "generic", false, 2, null)) {
                return true;
            }
        }
        return kotlin.jvm.internal.k.a("google_sdk", Build.PRODUCT);
    }

    public static final double f(String str) {
        try {
            Matcher matcher = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(str);
            if (!matcher.find()) {
                return 0.0d;
            }
            return NumberFormat.getNumberInstance(w0.B()).parse(matcher.group(0)).doubleValue();
        } catch (ParseException unused) {
            return 0.0d;
        }
    }

    public static final void a() {
    }

    public static final void b() {
    }
}
