package a4;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.facebook.internal.y0;
import com.facebook.z;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f247a = new i();

    private i() {
    }

    public static final String c() {
        Context contextM = z.m();
        try {
            String str = contextM.getPackageManager().getPackageInfo(contextM.getPackageName(), 0).versionName;
            kotlin.jvm.internal.j.e(str, "{\n      val packageInfo …ageInfo.versionName\n    }");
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
        kotlin.jvm.internal.j.e(FINGERPRINT, "FINGERPRINT");
        if (kotlin.text.f.L(FINGERPRINT, "generic", false, 2, null)) {
            return true;
        }
        kotlin.jvm.internal.j.e(FINGERPRINT, "FINGERPRINT");
        if (kotlin.text.f.L(FINGERPRINT, "unknown", false, 2, null)) {
            return true;
        }
        String MODEL = Build.MODEL;
        kotlin.jvm.internal.j.e(MODEL, "MODEL");
        if (kotlin.text.f.R(MODEL, "google_sdk", false, 2, null)) {
            return true;
        }
        kotlin.jvm.internal.j.e(MODEL, "MODEL");
        if (kotlin.text.f.R(MODEL, "Emulator", false, 2, null)) {
            return true;
        }
        kotlin.jvm.internal.j.e(MODEL, "MODEL");
        if (kotlin.text.f.R(MODEL, "Android SDK built for x86", false, 2, null)) {
            return true;
        }
        String MANUFACTURER = Build.MANUFACTURER;
        kotlin.jvm.internal.j.e(MANUFACTURER, "MANUFACTURER");
        if (kotlin.text.f.R(MANUFACTURER, "Genymotion", false, 2, null)) {
            return true;
        }
        String BRAND = Build.BRAND;
        kotlin.jvm.internal.j.e(BRAND, "BRAND");
        if (kotlin.text.f.L(BRAND, "generic", false, 2, null)) {
            String DEVICE = Build.DEVICE;
            kotlin.jvm.internal.j.e(DEVICE, "DEVICE");
            if (kotlin.text.f.L(DEVICE, "generic", false, 2, null)) {
                return true;
            }
        }
        return kotlin.jvm.internal.j.a("google_sdk", Build.PRODUCT);
    }

    public static final double f(String str) {
        try {
            Pattern patternCompile = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8);
            kotlin.jvm.internal.j.c(str);
            Matcher matcher = patternCompile.matcher(str);
            if (!matcher.find()) {
                return 0.0d;
            }
            String strGroup = matcher.group(0);
            kotlin.jvm.internal.j.c(strGroup);
            Number number = NumberFormat.getNumberInstance(y0.B()).parse(strGroup);
            kotlin.jvm.internal.j.c(number);
            return number.doubleValue();
        } catch (ParseException unused) {
            return 0.0d;
        }
    }

    public static final void a() {
    }

    public static final void b() {
    }
}
