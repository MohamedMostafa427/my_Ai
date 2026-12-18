package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0052b f4318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f4319b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List f4320c = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f4321a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f4322b;

        a() {
        }

        private void c() {
            if (this.f4322b == null) {
                this.f4322b = new a();
            }
        }

        void a(int i10) {
            if (i10 < 64) {
                this.f4321a &= ~(1 << i10);
                return;
            }
            a aVar = this.f4322b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        int b(int i10) {
            a aVar = this.f4322b;
            if (aVar == null) {
                return i10 >= 64 ? Long.bitCount(this.f4321a) : Long.bitCount(this.f4321a & ((1 << i10) - 1));
            }
            return i10 < 64 ? Long.bitCount(this.f4321a & ((1 << i10) - 1)) : aVar.b(i10 - 64) + Long.bitCount(this.f4321a);
        }

        boolean d(int i10) {
            if (i10 < 64) {
                return (this.f4321a & (1 << i10)) != 0;
            }
            c();
            return this.f4322b.d(i10 - 64);
        }

        void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f4322b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f4321a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f4321a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f4322b != null) {
                c();
                this.f4322b.e(0, z11);
            }
        }

        boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f4322b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f4321a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f4321a = j12;
            long j13 = j10 - 1;
            this.f4321a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f4322b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f4322b.f(0);
            }
            return z10;
        }

        void g() {
            this.f4321a = 0L;
            a aVar = this.f4322b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i10) {
            if (i10 < 64) {
                this.f4321a |= 1 << i10;
            } else {
                c();
                this.f4322b.h(i10 - 64);
            }
        }

        public String toString() {
            if (this.f4322b == null) {
                return Long.toBinaryString(this.f4321a);
            }
            return this.f4322b.toString() + "xx" + Long.toBinaryString(this.f4321a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface InterfaceC0052b {
        View a(int i10);

        void b(View view);

        int c();

        void d();

        int e(View view);

        RecyclerView.c0 f(View view);

        void g(int i10);

        void h(View view);

        void i(View view, int i10);

        void j(int i10);

        void k(View view, int i10, ViewGroup.LayoutParams layoutParams);
    }

    b(InterfaceC0052b interfaceC0052b) {
        this.f4318a = interfaceC0052b;
    }

    private int h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int iC = this.f4318a.c();
        int i11 = i10;
        while (i11 < iC) {
            int iB = i10 - (i11 - this.f4319b.b(i11));
            if (iB == 0) {
                while (this.f4319b.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.f4320c.add(view);
        this.f4318a.b(view);
    }

    private boolean t(View view) {
        if (!this.f4320c.remove(view)) {
            return false;
        }
        this.f4318a.h(view);
        return true;
    }

    void a(View view, int i10, boolean z10) {
        int iC = i10 < 0 ? this.f4318a.c() : h(i10);
        this.f4319b.e(iC, z10);
        if (z10) {
            l(view);
        }
        this.f4318a.i(view, iC);
    }

    void b(View view, boolean z10) {
        a(view, -1, z10);
    }

    void c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int iC = i10 < 0 ? this.f4318a.c() : h(i10);
        this.f4319b.e(iC, z10);
        if (z10) {
            l(view);
        }
        this.f4318a.k(view, iC, layoutParams);
    }

    void d(int i10) {
        int iH = h(i10);
        this.f4319b.f(iH);
        this.f4318a.g(iH);
    }

    View e(int i10) {
        int size = this.f4320c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) this.f4320c.get(i11);
            RecyclerView.c0 c0VarF = this.f4318a.f(view);
            if (c0VarF.m() == i10 && !c0VarF.t() && !c0VarF.v()) {
                return view;
            }
        }
        return null;
    }

    View f(int i10) {
        return this.f4318a.a(h(i10));
    }

    int g() {
        return this.f4318a.c() - this.f4320c.size();
    }

    View i(int i10) {
        return this.f4318a.a(i10);
    }

    int j() {
        return this.f4318a.c();
    }

    void k(View view) {
        int iE = this.f4318a.e(view);
        if (iE >= 0) {
            this.f4319b.h(iE);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int iE = this.f4318a.e(view);
        if (iE == -1 || this.f4319b.d(iE)) {
            return -1;
        }
        return iE - this.f4319b.b(iE);
    }

    boolean n(View view) {
        return this.f4320c.contains(view);
    }

    void o() {
        this.f4319b.g();
        for (int size = this.f4320c.size() - 1; size >= 0; size--) {
            this.f4318a.h((View) this.f4320c.get(size));
            this.f4320c.remove(size);
        }
        this.f4318a.d();
    }

    void p(View view) {
        int iE = this.f4318a.e(view);
        if (iE < 0) {
            return;
        }
        if (this.f4319b.f(iE)) {
            t(view);
        }
        this.f4318a.j(iE);
    }

    void q(int i10) {
        int iH = h(i10);
        View viewA = this.f4318a.a(iH);
        if (viewA == null) {
            return;
        }
        if (this.f4319b.f(iH)) {
            t(viewA);
        }
        this.f4318a.j(iH);
    }

    boolean r(View view) {
        int iE = this.f4318a.e(view);
        if (iE == -1) {
            t(view);
            return true;
        }
        if (!this.f4319b.d(iE)) {
            return false;
        }
        this.f4319b.f(iE);
        t(view);
        this.f4318a.j(iE);
        return true;
    }

    void s(View view) {
        int iE = this.f4318a.e(view);
        if (iE < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f4319b.d(iE)) {
            this.f4319b.a(iE);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f4319b.toString() + ", hidden list:" + this.f4320c.size();
    }
}
