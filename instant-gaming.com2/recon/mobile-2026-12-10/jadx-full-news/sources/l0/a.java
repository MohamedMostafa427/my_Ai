package l0;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15409a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f15410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f15411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f15413e;

    /* JADX INFO: renamed from: l0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class C0193a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0193a f15414a = new C0193a();

        private C0193a() {
        }

        public final int a(int i10) {
            return SdkExtensions.getExtensionVersion(i10);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f15410b = i10 >= 30 ? C0193a.f15414a.a(30) : 0;
        f15411c = i10 >= 30 ? C0193a.f15414a.a(31) : 0;
        f15412d = i10 >= 30 ? C0193a.f15414a.a(33) : 0;
        f15413e = i10 >= 30 ? C0193a.f15414a.a(1000000) : 0;
    }

    private a() {
    }

    public static final boolean a(String codename, String buildCodename) {
        kotlin.jvm.internal.k.f(codename, "codename");
        kotlin.jvm.internal.k.f(buildCodename, "buildCodename");
        if (kotlin.jvm.internal.k.a("REL", buildCodename)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        kotlin.jvm.internal.k.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = codename.toUpperCase(locale);
        kotlin.jvm.internal.k.e(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    public static final boolean b() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            return true;
        }
        if (i10 < 34) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        kotlin.jvm.internal.k.e(CODENAME, "CODENAME");
        return a("VanillaIceCream", CODENAME);
    }
}
