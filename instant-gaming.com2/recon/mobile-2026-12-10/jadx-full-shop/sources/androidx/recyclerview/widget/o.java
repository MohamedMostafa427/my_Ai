package androidx.recyclerview.widget;

import android.view.View;
import com.karumi.dexter.R;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f4454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f4455b = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4456a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f4458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f4459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f4460e;

        a() {
        }

        void a(int i10) {
            this.f4456a = i10 | this.f4456a;
        }

        boolean b() {
            int i10 = this.f4456a;
            if ((i10 & 7) != 0 && (i10 & c(this.f4459d, this.f4457b)) == 0) {
                return false;
            }
            int i11 = this.f4456a;
            if ((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) != 0 && (i11 & (c(this.f4459d, this.f4458c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f4456a;
            if ((i12 & 1792) != 0 && (i12 & (c(this.f4460e, this.f4457b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f4456a;
            return (i13 & 28672) == 0 || (i13 & (c(this.f4460e, this.f4458c) << 12)) != 0;
        }

        int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        void d() {
            this.f4456a = 0;
        }

        void e(int i10, int i11, int i12, int i13) {
            this.f4457b = i10;
            this.f4458c = i11;
            this.f4459d = i12;
            this.f4460e = i13;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface b {
        View a(int i10);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    o(b bVar) {
        this.f4454a = bVar;
    }

    View a(int i10, int i11, int i12, int i13) {
        int iC = this.f4454a.c();
        int iD = this.f4454a.d();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewA = this.f4454a.a(i10);
            this.f4455b.e(iC, iD, this.f4454a.b(viewA), this.f4454a.e(viewA));
            if (i12 != 0) {
                this.f4455b.d();
                this.f4455b.a(i12);
                if (this.f4455b.b()) {
                    return viewA;
                }
            }
            if (i13 != 0) {
                this.f4455b.d();
                this.f4455b.a(i13);
                if (this.f4455b.b()) {
                    view = viewA;
                }
            }
            i10 += i14;
        }
        return view;
    }

    boolean b(View view, int i10) {
        this.f4455b.e(this.f4454a.c(), this.f4454a.d(), this.f4454a.b(view), this.f4454a.e(view));
        if (i10 == 0) {
            return false;
        }
        this.f4455b.d();
        this.f4455b.a(i10);
        return this.f4455b.b();
    }
}
