package g0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f13449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final androidx.collection.n f13450b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a extends m0.g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f0.h.e f13451a;

        public a(f0.h.e eVar) {
            this.f13451a = eVar;
        }

        @Override // m0.g.c
        public void a(int i10) {
            f0.h.e eVar = this.f13451a;
            if (eVar != null) {
                eVar.f(i10);
            }
        }

        @Override // m0.g.c
        public void b(Typeface typeface) {
            f0.h.e eVar = this.f13451a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        e2.a.c("TypefaceCompat static init");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f13449a = new l();
        } else if (i10 >= 28) {
            f13449a = new k();
        } else {
            f13449a = new j();
        }
        f13450b = new androidx.collection.n(16);
        e2.a.f();
    }

    public static Typeface a(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, m0.g.b[] bVarArr, int i10) {
        e2.a.c("TypefaceCompat.createFromFontInfo");
        try {
            return f13449a.b(context, cancellationSignal, bVarArr, i10);
        } finally {
            e2.a.f();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        e2.a.c("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f13449a.c(context, cancellationSignal, list, i10);
        } finally {
            e2.a.f();
        }
    }

    public static Typeface d(Context context, f0.e.b bVar, Resources resources, int i10, String str, int i11, int i12, f0.h.e eVar, Handler handler, boolean z10) {
        Typeface typefaceA;
        if (bVar instanceof f0.e.C0165e) {
            f0.e.C0165e c0165e = (f0.e.C0165e) bVar;
            Typeface typefaceH = h(c0165e.d());
            if (typefaceH != null) {
                if (eVar != null) {
                    eVar.d(typefaceH, handler);
                }
                return typefaceH;
            }
            typefaceA = m0.g.c(context, c0165e.a() != null ? g.a(new Object[]{c0165e.c(), c0165e.a()}) : g.a(new Object[]{c0165e.c()}), i12, !z10 ? eVar != null : c0165e.b() != 0, z10 ? c0165e.e() : -1, f0.h.e.e(handler), new a(eVar));
        } else {
            typefaceA = f13449a.a(context, (f0.e.c) bVar, resources, i12);
            if (eVar != null) {
                if (typefaceA != null) {
                    eVar.d(typefaceA, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f13450b.put(f(resources, i10, str, i11, i12), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface e(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceD = f13449a.d(context, resources, i10, str, i12);
        if (typefaceD != null) {
            f13450b.put(f(resources, i10, str, i11, i12), typefaceD);
        }
        return typefaceD;
    }

    private static String f(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    public static Typeface g(Resources resources, int i10, String str, int i11, int i12) {
        return (Typeface) f13450b.get(f(resources, i10, str, i11, i12));
    }

    private static Typeface h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}
