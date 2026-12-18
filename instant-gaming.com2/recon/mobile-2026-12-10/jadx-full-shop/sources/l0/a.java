package l0;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15425a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f15426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f15427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f15429e;

    /* JADX INFO: renamed from: l0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0194a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0194a f15430a = new C0194a();

        private C0194a() {
        }

        public final int a(int i10) {
            return SdkExtensions.getExtensionVersion(i10);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f15426b = i10 >= 30 ? C0194a.f15430a.a(30) : 0;
        f15427c = i10 >= 30 ? C0194a.f15430a.a(31) : 0;
        f15428d = i10 >= 30 ? C0194a.f15430a.a(33) : 0;
        f15429e = i10 >= 30 ? C0194a.f15430a.a(1000000) : 0;
    }

    private a() {
    }

    public static final boolean a(String codename, String buildCodename) {
        kotlin.jvm.internal.j.f(codename, "codename");
        kotlin.jvm.internal.j.f(buildCodename, "buildCodename");
        if (kotlin.jvm.internal.j.a("REL", buildCodename)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        kotlin.jvm.internal.j.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = codename.toUpperCase(locale);
        kotlin.jvm.internal.j.e(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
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
        kotlin.jvm.internal.j.e(CODENAME, "CODENAME");
        return a("VanillaIceCream", CODENAME);
    }
}
