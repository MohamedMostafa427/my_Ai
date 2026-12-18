package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f1130a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1131c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1132e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final View f1133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f1134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Runnable f1135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1137l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int[] f1138m = new int[2];

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = d0.this.f1133h.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d0.this.e();
        }
    }

    public d0(View view) {
        this.f1133h = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1130a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1131c = tapTimeout;
        this.f1132e = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f1135j;
        if (runnable != null) {
            this.f1133h.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1134i;
        if (runnable2 != null) {
            this.f1133h.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        b0 b0Var;
        View view = this.f1133h;
        androidx.appcompat.view.menu.n nVarB = b();
        if (nVarB != null && nVarB.a() && (b0Var = (b0) nVarB.j()) != null && b0Var.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            i(view, motionEventObtainNoHistory);
            j(b0Var, motionEventObtainNoHistory);
            boolean zOnForwardedEvent = b0Var.onForwardedEvent(motionEventObtainNoHistory, this.f1137l);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zOnForwardedEvent && z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f1133h;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1137l = motionEvent.getPointerId(0);
            if (this.f1134i == null) {
                this.f1134i = new a();
            }
            view.postDelayed(this.f1134i, this.f1131c);
            if (this.f1135j == null) {
                this.f1135j = new b();
            }
            view.postDelayed(this.f1135j, this.f1132e);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f1137l);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f1130a)) {
                a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            a();
        }
        return false;
    }

    private static boolean h(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1138m;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1138m;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    public abstract androidx.appcompat.view.menu.n b();

    protected abstract boolean c();

    protected boolean d() {
        androidx.appcompat.view.menu.n nVarB = b();
        if (nVarB == null || !nVarB.a()) {
            return true;
        }
        nVarB.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f1133h;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f1136k = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f1136k;
        if (z11) {
            z10 = f(motionEvent) || !d();
        } else {
            z10 = g(motionEvent) && c();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1133h.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f1136k = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1136k = false;
        this.f1137l = -1;
        Runnable runnable = this.f1134i;
        if (runnable != null) {
            this.f1133h.removeCallbacks(runnable);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
