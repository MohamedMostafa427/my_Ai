package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import q0.y0;
import r0.s;
import r0.v;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b1.c f9282a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c f9283c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9284e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9285h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9287j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f9286i = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f9288k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f9289l = 0.5f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f9290m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f9291n = 0.5f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b1.c.AbstractC0088c f9292o = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends b1.c.AbstractC0088c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9294b = -1;

        a() {
        }

        private boolean n(View view, float f10) {
            if (f10 == 0.0f) {
                return Math.abs(view.getLeft() - this.f9293a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f9289l);
            }
            boolean z10 = view.getLayoutDirection() == 1;
            int i10 = SwipeDismissBehavior.this.f9288k;
            if (i10 == 2) {
                return true;
            }
            if (i10 == 0) {
                if (z10) {
                    return f10 < 0.0f;
                }
                return f10 > 0.0f;
            }
            if (i10 == 1) {
                if (z10) {
                    return f10 > 0.0f;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // b1.c.AbstractC0088c
        public int a(View view, int i10, int i11) {
            int width;
            int width2;
            int width3;
            boolean z10 = view.getLayoutDirection() == 1;
            int i12 = SwipeDismissBehavior.this.f9288k;
            if (i12 == 0) {
                if (z10) {
                    width = this.f9293a - view.getWidth();
                    width2 = this.f9293a;
                } else {
                    width = this.f9293a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 != 1) {
                width = this.f9293a - view.getWidth();
                width2 = view.getWidth() + this.f9293a;
            } else if (z10) {
                width = this.f9293a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f9293a - view.getWidth();
                width2 = this.f9293a;
            }
            return SwipeDismissBehavior.H(width, i10, width2);
        }

        @Override // b1.c.AbstractC0088c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // b1.c.AbstractC0088c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // b1.c.AbstractC0088c
        public void i(View view, int i10) {
            this.f9294b = i10;
            this.f9293a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f9285h = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f9285h = false;
            }
        }

        @Override // b1.c.AbstractC0088c
        public void j(int i10) {
            c cVar = SwipeDismissBehavior.this.f9283c;
            if (cVar != null) {
                cVar.b(i10);
            }
        }

        @Override // b1.c.AbstractC0088c
        public void k(View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f9290m;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f9291n;
            float fAbs = Math.abs(i10 - this.f9293a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.G(0.0f, 1.0f - SwipeDismissBehavior.J(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // b1.c.AbstractC0088c
        public void l(View view, float f10, float f11) {
            int i10;
            boolean z10;
            c cVar;
            this.f9294b = -1;
            int width = view.getWidth();
            if (n(view, f10)) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i11 = this.f9293a;
                    if (left < i11) {
                        i10 = this.f9293a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f9293a - width;
                }
                z10 = true;
            } else {
                i10 = this.f9293a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.f9282a.P(i10, view.getTop())) {
                view.postOnAnimation(new d(view, z10));
            } else {
                if (!z10 || (cVar = SwipeDismissBehavior.this.f9283c) == null) {
                    return;
                }
                cVar.a(view);
            }
        }

        @Override // b1.c.AbstractC0088c
        public boolean m(View view, int i10) {
            int i11 = this.f9294b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.F(view);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements v {
        b() {
        }

        @Override // r0.v
        public boolean a(View view, v.a aVar) {
            if (!SwipeDismissBehavior.this.F(view)) {
                return false;
            }
            boolean z10 = view.getLayoutDirection() == 1;
            int i10 = SwipeDismissBehavior.this.f9288k;
            y0.T(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f9283c;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface c {
        void a(View view);

        void b(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f9297a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f9298c;

        d(View view, boolean z10) {
            this.f9297a = view;
            this.f9298c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            b1.c cVar2 = SwipeDismissBehavior.this.f9282a;
            if (cVar2 != null && cVar2.n(true)) {
                this.f9297a.postOnAnimation(this);
            } else {
                if (!this.f9298c || (cVar = SwipeDismissBehavior.this.f9283c) == null) {
                    return;
                }
                cVar.a(this.f9297a);
            }
        }
    }

    static float G(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    static int H(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    private void I(ViewGroup viewGroup) {
        if (this.f9282a == null) {
            this.f9282a = this.f9287j ? b1.c.o(viewGroup, this.f9286i, this.f9292o) : b1.c.p(viewGroup, this.f9292o);
        }
    }

    static float J(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    private void O(View view) {
        y0.d0(view, 1048576);
        if (F(view)) {
            y0.f0(view, s.a.f17087y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f9282a == null) {
            return false;
        }
        if (this.f9285h && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f9282a.G(motionEvent);
        return true;
    }

    public boolean F(View view) {
        return true;
    }

    public void K(float f10) {
        this.f9291n = G(0.0f, f10, 1.0f);
    }

    public void L(c cVar) {
        this.f9283c = cVar;
    }

    public void M(float f10) {
        this.f9290m = G(0.0f, f10, 1.0f);
    }

    public void N(int i10) {
        this.f9288k = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zIsPointInChildBounds = this.f9284e;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zIsPointInChildBounds = coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f9284e = zIsPointInChildBounds;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f9284e = false;
        }
        if (zIsPointInChildBounds) {
            I(coordinatorLayout);
            if (!this.f9285h && this.f9282a.Q(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        boolean zL = super.l(coordinatorLayout, view, i10);
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            O(view);
        }
        return zL;
    }
}
