package androidx.recyclerview.widget;

import android.view.View;
import com.karumi.dexter.R;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f4459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f4460b = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4461a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f4463c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f4464d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f4465e;

        a() {
        }

        void a(int i10) {
            this.f4461a = i10 | this.f4461a;
        }

        boolean b() {
            int i10 = this.f4461a;
            if ((i10 & 7) != 0 && (i10 & c(this.f4464d, this.f4462b)) == 0) {
                return false;
            }
            int i11 = this.f4461a;
            if ((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) != 0 && (i11 & (c(this.f4464d, this.f4463c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f4461a;
            if ((i12 & 1792) != 0 && (i12 & (c(this.f4465e, this.f4462b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f4461a;
            return (i13 & 28672) == 0 || (i13 & (c(this.f4465e, this.f4463c) << 12)) != 0;
        }

        int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        void d() {
            this.f4461a = 0;
        }

        void e(int i10, int i11, int i12, int i13) {
            this.f4462b = i10;
            this.f4463c = i11;
            this.f4464d = i12;
            this.f4465e = i13;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface b {
        View a(int i10);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    o(b bVar) {
        this.f4459a = bVar;
    }

    View a(int i10, int i11, int i12, int i13) {
        int iC = this.f4459a.c();
        int iD = this.f4459a.d();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewA = this.f4459a.a(i10);
            this.f4460b.e(iC, iD, this.f4459a.b(viewA), this.f4459a.e(viewA));
            if (i12 != 0) {
                this.f4460b.d();
                this.f4460b.a(i12);
                if (this.f4460b.b()) {
                    return viewA;
                }
            }
            if (i13 != 0) {
                this.f4460b.d();
                this.f4460b.a(i13);
                if (this.f4460b.b()) {
                    view = viewA;
                }
            }
            i10 += i14;
        }
        return view;
    }

    boolean b(View view, int i10) {
        this.f4460b.e(this.f4459a.c(), this.f4459a.d(), this.f4459a.b(view), this.f4459a.e(view));
        if (i10 == 0) {
            return false;
        }
        this.f4460b.d();
        this.f4460b.a(i10);
        return this.f4460b.b();
    }
}
