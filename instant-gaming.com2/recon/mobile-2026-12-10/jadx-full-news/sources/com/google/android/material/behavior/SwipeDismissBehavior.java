package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import q0.y0;
import r0.s;
import r0.v;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b1.c f9268a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c f9269c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9270e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9271h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9273j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f9272i = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f9274k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f9275l = 0.5f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f9276m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f9277n = 0.5f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b1.c.AbstractC0088c f9278o = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends b1.c.AbstractC0088c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9280b = -1;

        a() {
        }

        private boolean n(View view, float f10) {
            if (f10 == 0.0f) {
                return Math.abs(view.getLeft() - this.f9279a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f9275l);
            }
            boolean z10 = view.getLayoutDirection() == 1;
            int i10 = SwipeDismissBehavior.this.f9274k;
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
            int i12 = SwipeDismissBehavior.this.f9274k;
            if (i12 == 0) {
                if (z10) {
                    width = this.f9279a - view.getWidth();
                    width2 = this.f9279a;
                } else {
                    width = this.f9279a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 != 1) {
                width = this.f9279a - view.getWidth();
                width2 = view.getWidth() + this.f9279a;
            } else if (z10) {
                width = this.f9279a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f9279a - view.getWidth();
                width2 = this.f9279a;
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
            this.f9280b = i10;
            this.f9279a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f9271h = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f9271h = false;
            }
        }

        @Override // b1.c.AbstractC0088c
        public void j(int i10) {
            c cVar = SwipeDismissBehavior.this.f9269c;
            if (cVar != null) {
                cVar.b(i10);
            }
        }

        @Override // b1.c.AbstractC0088c
        public void k(View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f9276m;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f9277n;
            float fAbs = Math.abs(i10 - this.f9279a);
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
            this.f9280b = -1;
            int width = view.getWidth();
            if (n(view, f10)) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i11 = this.f9279a;
                    if (left < i11) {
                        i10 = this.f9279a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f9279a - width;
                }
                z10 = true;
            } else {
                i10 = this.f9279a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.f9268a.P(i10, view.getTop())) {
                view.postOnAnimation(new d(view, z10));
            } else {
                if (!z10 || (cVar = SwipeDismissBehavior.this.f9269c) == null) {
                    return;
                }
                cVar.a(view);
            }
        }

        @Override // b1.c.AbstractC0088c
        public boolean m(View view, int i10) {
            int i11 = this.f9280b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.F(view);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements v {
        b() {
        }

        @Override // r0.v
        public boolean a(View view, v.a aVar) {
            if (!SwipeDismissBehavior.this.F(view)) {
                return false;
            }
            boolean z10 = view.getLayoutDirection() == 1;
            int i10 = SwipeDismissBehavior.this.f9274k;
            y0.T(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f9269c;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface c {
        void a(View view);

        void b(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f9283a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f9284c;

        d(View view, boolean z10) {
            this.f9283a = view;
            this.f9284c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            b1.c cVar2 = SwipeDismissBehavior.this.f9268a;
            if (cVar2 != null && cVar2.n(true)) {
                this.f9283a.postOnAnimation(this);
            } else {
                if (!this.f9284c || (cVar = SwipeDismissBehavior.this.f9269c) == null) {
                    return;
                }
                cVar.a(this.f9283a);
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
        if (this.f9268a == null) {
            this.f9268a = this.f9273j ? b1.c.o(viewGroup, this.f9272i, this.f9278o) : b1.c.p(viewGroup, this.f9278o);
        }
    }

    static float J(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    private void O(View view) {
        y0.d0(view, 1048576);
        if (F(view)) {
            y0.f0(view, s.a.f17071y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f9268a == null) {
            return false;
        }
        if (this.f9271h && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f9268a.G(motionEvent);
        return true;
    }

    public boolean F(View view) {
        return true;
    }

    public void K(float f10) {
        this.f9277n = G(0.0f, f10, 1.0f);
    }

    public void L(c cVar) {
        this.f9269c = cVar;
    }

    public void M(float f10) {
        this.f9276m = G(0.0f, f10, 1.0f);
    }

    public void N(int i10) {
        this.f9274k = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zIsPointInChildBounds = this.f9270e;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zIsPointInChildBounds = coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f9270e = zIsPointInChildBounds;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f9270e = false;
        }
        if (zIsPointInChildBounds) {
            I(coordinatorLayout);
            if (!this.f9271h && this.f9268a.Q(motionEvent)) {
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
