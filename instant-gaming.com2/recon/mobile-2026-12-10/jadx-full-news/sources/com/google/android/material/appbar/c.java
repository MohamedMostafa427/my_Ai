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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class c extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Runnable f9158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    OverScroller f9159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9163m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private VelocityTracker f9164n;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CoordinatorLayout f9165a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f9166c;

        a(CoordinatorLayout coordinatorLayout, View view) {
            this.f9165a = coordinatorLayout;
            this.f9166c = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f9166c == null || (overScroller = c.this.f9159i) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                c.this.N(this.f9165a, this.f9166c);
                return;
            }
            c cVar = c.this;
            cVar.P(this.f9165a, this.f9166c, cVar.f9159i.getCurrY());
            this.f9166c.postOnAnimation(this);
        }
    }

    public c() {
        this.f9161k = -1;
        this.f9163m = -1;
    }

    private void I() {
        if (this.f9164n == null) {
            this.f9164n = VelocityTracker.obtain();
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
            VelocityTracker velocityTracker3 = this.f9164n;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f9164n.computeCurrentVelocity(1000);
                J(coordinatorLayout, view, -L(view), 0, this.f9164n.getYVelocity(this.f9161k));
                z10 = true;
            }
            this.f9160j = false;
            this.f9161k = -1;
            velocityTracker = this.f9164n;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f9164n = null;
            }
            velocityTracker2 = this.f9164n;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f9160j) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f9161k);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int i10 = this.f9162l - y10;
            this.f9162l = y10;
            O(coordinatorLayout, view, i10, K(view), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f9161k = motionEvent.getPointerId(i11);
                this.f9162l = (int) (motionEvent.getY(i11) + 0.5f);
            }
        }
        z10 = false;
        velocityTracker2 = this.f9164n;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f9160j || z10;
        z10 = false;
        this.f9160j = false;
        this.f9161k = -1;
        velocityTracker = this.f9164n;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f9164n = null;
        }
        velocityTracker2 = this.f9164n;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f9160j) {
        }
    }

    abstract boolean H(View view);

    final boolean J(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, float f10) {
        Runnable runnable = this.f9158h;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f9158h = null;
        }
        if (this.f9159i == null) {
            this.f9159i = new OverScroller(view.getContext());
        }
        this.f9159i.fling(0, E(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.f9159i.computeScrollOffset()) {
            N(coordinatorLayout, view);
            return false;
        }
        a aVar = new a(coordinatorLayout, view);
        this.f9158h = aVar;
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
        if (this.f9163m < 0) {
            this.f9163m = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f9160j) {
            int i10 = this.f9161k;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f9162l) > this.f9163m) {
                this.f9162l = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f9161k = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = H(view) && coordinatorLayout.isPointInChildBounds(view, x10, y11);
            this.f9160j = z10;
            if (z10) {
                this.f9162l = y11;
                this.f9161k = motionEvent.getPointerId(0);
                I();
                OverScroller overScroller = this.f9159i;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f9159i.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f9164n;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9161k = -1;
        this.f9163m = -1;
    }
}
