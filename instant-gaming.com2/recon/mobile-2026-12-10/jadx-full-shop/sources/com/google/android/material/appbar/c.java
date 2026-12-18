package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class c extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Runnable f9172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    OverScroller f9173i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9174j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9175k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9176l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9177m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private VelocityTracker f9178n;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CoordinatorLayout f9179a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f9180c;

        a(CoordinatorLayout coordinatorLayout, View view) {
            this.f9179a = coordinatorLayout;
            this.f9180c = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f9180c == null || (overScroller = c.this.f9173i) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                c.this.N(this.f9179a, this.f9180c);
                return;
            }
            c cVar = c.this;
            cVar.P(this.f9179a, this.f9180c, cVar.f9173i.getCurrY());
            this.f9180c.postOnAnimation(this);
        }
    }

    public c() {
        this.f9175k = -1;
        this.f9177m = -1;
    }

    private void I() {
        if (this.f9178n == null) {
            this.f9178n = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f9178n;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f9178n.computeCurrentVelocity(1000);
                J(coordinatorLayout, view, -L(view), 0, this.f9178n.getYVelocity(this.f9175k));
                z10 = true;
            }
            this.f9174j = false;
            this.f9175k = -1;
            velocityTracker = this.f9178n;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f9178n = null;
            }
            velocityTracker2 = this.f9178n;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f9174j) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f9175k);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int i10 = this.f9176l - y10;
            this.f9176l = y10;
            O(coordinatorLayout, view, i10, K(view), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f9175k = motionEvent.getPointerId(i11);
                this.f9176l = (int) (motionEvent.getY(i11) + 0.5f);
            }
        }
        z10 = false;
        velocityTracker2 = this.f9178n;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f9174j || z10;
        z10 = false;
        this.f9174j = false;
        this.f9175k = -1;
        velocityTracker = this.f9178n;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f9178n = null;
        }
        velocityTracker2 = this.f9178n;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f9174j) {
        }
    }

    abstract boolean H(View view);

    final boolean J(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, float f10) {
        Runnable runnable = this.f9172h;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f9172h = null;
        }
        if (this.f9173i == null) {
            this.f9173i = new OverScroller(view.getContext());
        }
        this.f9173i.fling(0, E(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.f9173i.computeScrollOffset()) {
            N(coordinatorLayout, view);
            return false;
        }
        a aVar = new a(coordinatorLayout, view);
        this.f9172h = aVar;
        view.postOnAnimation(aVar);
        return true;
    }

    abstract int K(View view);

    abstract int L(View view);

    abstract int M();

    abstract void N(CoordinatorLayout coordinatorLayout, View view);

    final int O(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        return Q(coordinatorLayout, view, M() - i10, i11, i12);
    }

    int P(CoordinatorLayout coordinatorLayout, View view, int i10) {
        return Q(coordinatorLayout, view, i10, RecyclerView.UNDEFINED_DURATION, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    abstract int Q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f9177m < 0) {
            this.f9177m = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f9174j) {
            int i10 = this.f9175k;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f9176l) > this.f9177m) {
                this.f9176l = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f9175k = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = H(view) && coordinatorLayout.isPointInChildBounds(view, x10, y11);
            this.f9174j = z10;
            if (z10) {
                this.f9176l = y11;
                this.f9175k = motionEvent.getPointerId(0);
                I();
                OverScroller overScroller = this.f9173i;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f9173i.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f9178n;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9175k = -1;
        this.f9177m = -1;
    }
}
