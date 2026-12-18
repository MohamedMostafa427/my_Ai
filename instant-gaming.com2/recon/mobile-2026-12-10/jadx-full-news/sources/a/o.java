package a;

import android.app.Activity;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String[] f76a = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String[] f77b = new String[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String[] f78c = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String[] f79d = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String[] f80e = {"android.permission.CAMERA"};

    public static boolean a(Activity activity, int i10) {
        if (d0.a.a(activity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0 || b().length <= 0) {
            return true;
        }
        androidx.core.app.b.w(activity, b(), i10);
        return false;
    }

    public static String[] b() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            return f78c;
        }
        return i10 == 33 ? f77b : f76a;
    }
}
