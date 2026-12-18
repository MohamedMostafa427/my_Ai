package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f1125a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1126c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1127e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final View f1128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f1129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Runnable f1130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1132l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int[] f1133m = new int[2];

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = d0.this.f1128h.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d0.this.e();
        }
    }

    public d0(View view) {
        this.f1128h = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1125a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1126c = tapTimeout;
        this.f1127e = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f1130j;
        if (runnable != null) {
            this.f1128h.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1129i;
        if (runnable2 != null) {
            this.f1128h.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        b0 b0Var;
        View view = this.f1128h;
        androidx.appcompat.view.menu.n nVarB = b();
        if (nVarB != null && nVarB.a() && (b0Var = (b0) nVarB.j()) != null && b0Var.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            i(view, motionEventObtainNoHistory);
            j(b0Var, motionEventObtainNoHistory);
            boolean zOnForwardedEvent = b0Var.onForwardedEvent(motionEventObtainNoHistory, this.f1132l);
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
        View view = this.f1128h;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1132l = motionEvent.getPointerId(0);
            if (this.f1129i == null) {
                this.f1129i = new a();
            }
            view.postDelayed(this.f1129i, this.f1126c);
            if (this.f1130j == null) {
                this.f1130j = new b();
            }
            view.postDelayed(this.f1130j, this.f1127e);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f1132l);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f1125a)) {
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
        int[] iArr = this.f1133m;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1133m;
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
        View view = this.f1128h;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f1131k = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f1131k;
        if (z11) {
            z10 = f(motionEvent) || !d();
        } else {
            z10 = g(motionEvent) && c();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1128h.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f1131k = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1131k = false;
        this.f1132l = -1;
        Runnable runnable = this.f1129i;
        if (runnable != null) {
            this.f1128h.removeCallbacks(runnable);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
