package m0;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f15587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f15588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f15589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f15590d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f15591e;

        public b(Uri uri, int i10, int i11, boolean z10, int i12) {
            this.f15587a = (Uri) p0.g.g(uri);
            this.f15588b = i10;
            this.f15589c = i11;
            this.f15590d = z10;
            this.f15591e = i12;
        }

        static b a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        public int b() {
            return this.f15591e;
        }

        public int c() {
            return this.f15588b;
        }

        public Uri d() {
            return this.f15587a;
        }

        public int e() {
            return this.f15589c;
        }

        public boolean f() {
            return this.f15590d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f15585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f15586b;

        public a(int i10, b[] bVarArr) {
            this.f15585a = i10;
            this.f15586b = Collections.singletonList(bVarArr);
        }

        static a a(int i10, List list) {
            return new a(i10, list);
        }

        static a b(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        public b[] c() {
            return (b[]) this.f15586b.get(0);
        }

        public List d() {
            return this.f15586b;
        }

        public int e() {
            return this.f15585a;
        }

        boolean f() {
            return this.f15586b.size() > 1;
        }

        a(int i10, List list) {
            this.f15585a = i10;
            this.f15586b = list;
        }
    }
}
