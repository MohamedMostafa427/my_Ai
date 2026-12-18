package m0;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f15571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f15572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f15573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f15574d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f15575e;

        public b(Uri uri, int i10, int i11, boolean z10, int i12) {
            this.f15571a = (Uri) p0.g.g(uri);
            this.f15572b = i10;
            this.f15573c = i11;
            this.f15574d = z10;
            this.f15575e = i12;
        }

        static b a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        public int b() {
            return this.f15575e;
        }

        public int c() {
            return this.f15572b;
        }

        public Uri d() {
            return this.f15571a;
        }

        public int e() {
            return this.f15573c;
        }

        public boolean f() {
            return this.f15574d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class c {
        public abstract void a(int i10);

        public abstract void b(Typeface typeface);
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return g0.h.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, e eVar) {
        return d.e(context, g0.g.a(new Object[]{eVar}), cancellationSignal);
    }

    public static Typeface c(Context context, List list, int i10, boolean z10, int i11, Handler handler, c cVar) {
        m0.a aVar = new m0.a(cVar, h.b(handler));
        if (!z10) {
            return f.d(context, list, i10, null, aVar);
        }
        if (list.size() <= 1) {
            return f.e(context, (e) list.get(0), aVar, i10, i11);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f15569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f15570b;

        public a(int i10, b[] bVarArr) {
            this.f15569a = i10;
            this.f15570b = Collections.singletonList(bVarArr);
        }

        static a a(int i10, List list) {
            return new a(i10, list);
        }

        static a b(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        public b[] c() {
            return (b[]) this.f15570b.get(0);
        }

        public List d() {
            return this.f15570b;
        }

        public int e() {
            return this.f15569a;
        }

        boolean f() {
            return this.f15570b.size() > 1;
        }

        a(int i10, List list) {
            this.f15569a = i10;
            this.f15570b = list;
        }
    }
}
