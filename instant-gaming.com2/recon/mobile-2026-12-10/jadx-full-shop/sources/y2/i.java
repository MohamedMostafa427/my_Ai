package y2;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f18628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18629d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f18630i = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f18631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f18632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f18633c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f18635e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f18634d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f18636f = 0.4f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f18637g = 0.33f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f18638h = 4194304;

        public a(Context context) {
            this.f18635e = f18630i;
            this.f18631a = context;
            this.f18632b = (ActivityManager) context.getSystemService("activity");
            this.f18633c = new b(context.getResources().getDisplayMetrics());
            if (i.e(this.f18632b)) {
                this.f18635e = 0.0f;
            }
        }

        public i a() {
            return new i(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f18639a;

        b(DisplayMetrics displayMetrics) {
            this.f18639a = displayMetrics;
        }

        @Override // y2.i.c
        public int a() {
            return this.f18639a.heightPixels;
        }

        @Override // y2.i.c
        public int b() {
            return this.f18639a.widthPixels;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        this.f18628c = aVar.f18631a;
        int i10 = e(aVar.f18632b) ? aVar.f18638h / 2 : aVar.f18638h;
        this.f18629d = i10;
        int iC = c(aVar.f18632b, aVar.f18636f, aVar.f18637g);
        float fB = aVar.f18633c.b() * aVar.f18633c.a() * 4;
        int iRound = Math.round(aVar.f18635e * fB);
        int iRound2 = Math.round(fB * aVar.f18634d);
        int i11 = iC - i10;
        if (iRound2 + iRound <= i11) {
            this.f18627b = iRound2;
            this.f18626a = iRound;
        } else {
            float f10 = i11;
            float f11 = aVar.f18635e;
            float f12 = aVar.f18634d;
            float f13 = f10 / (f11 + f12);
            this.f18627b = Math.round(f12 * f13);
            this.f18626a = Math.round(f13 * aVar.f18635e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            f(this.f18627b);
            f(this.f18626a);
            f(i10);
            f(iC);
            aVar.f18632b.getMemoryClass();
            e(aVar.f18632b);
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
        return Formatter.formatFileSize(this.f18628c, i10);
    }

    public int a() {
        return this.f18629d;
    }

    public int b() {
        return this.f18626a;
    }

    public int d() {
        return this.f18627b;
    }
}
