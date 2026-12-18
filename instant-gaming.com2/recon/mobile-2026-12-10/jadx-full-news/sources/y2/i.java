package y2;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f18612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18613d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f18614i = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f18615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f18616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f18617c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f18619e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f18618d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f18620f = 0.4f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f18621g = 0.33f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f18622h = 4194304;

        public a(Context context) {
            this.f18619e = f18614i;
            this.f18615a = context;
            this.f18616b = (ActivityManager) context.getSystemService("activity");
            this.f18617c = new b(context.getResources().getDisplayMetrics());
            if (i.e(this.f18616b)) {
                this.f18619e = 0.0f;
            }
        }

        public i a() {
            return new i(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f18623a;

        b(DisplayMetrics displayMetrics) {
            this.f18623a = displayMetrics;
        }

        @Override // y2.i.c
        public int a() {
            return this.f18623a.heightPixels;
        }

        @Override // y2.i.c
        public int b() {
            return this.f18623a.widthPixels;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        this.f18612c = aVar.f18615a;
        int i10 = e(aVar.f18616b) ? aVar.f18622h / 2 : aVar.f18622h;
        this.f18613d = i10;
        int iC = c(aVar.f18616b, aVar.f18620f, aVar.f18621g);
        float fB = aVar.f18617c.b() * aVar.f18617c.a() * 4;
        int iRound = Math.round(aVar.f18619e * fB);
        int iRound2 = Math.round(fB * aVar.f18618d);
        int i11 = iC - i10;
        if (iRound2 + iRound <= i11) {
            this.f18611b = iRound2;
            this.f18610a = iRound;
        } else {
            float f10 = i11;
            float f11 = aVar.f18619e;
            float f12 = aVar.f18618d;
            float f13 = f10 / (f11 + f12);
            this.f18611b = Math.round(f12 * f13);
            this.f18610a = Math.round(f13 * aVar.f18619e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            f(this.f18611b);
            f(this.f18610a);
            f(i10);
            f(iC);
            aVar.f18616b.getMemoryClass();
            e(aVar.f18616b);
        }
    }

    private static int c(ActivityManager activityManager, float f10, float f11) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (e(activityManager)) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i10) {
        return Formatter.formatFileSize(this.f18612c, i10);
    }

    public int a() {
        return this.f18613d;
    }

    public int b() {
        return this.f18610a;
    }

    public int d() {
        return this.f18611b;
    }
}
