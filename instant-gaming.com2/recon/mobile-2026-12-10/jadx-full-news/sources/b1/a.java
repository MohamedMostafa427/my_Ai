package b1;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.u;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.List;
import q0.y0;
import r0.s;
import r0.t;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends q0.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Rect f6048n = new Rect(Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER, RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final b1.b.a f6049o = new C0086a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final b1.b.InterfaceC0087b f6050p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AccessibilityManager f6055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f6056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f6057j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f6051d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f6052e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f6053f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f6054g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f6058k = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f6059l = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6060m = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: b1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0086a implements b1.b.a {
        C0086a() {
        }

        @Override // b1.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(s sVar, Rect rect) {
            sVar.k(rect);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements b1.b.InterfaceC0087b {
        b() {
        }

        @Override // b1.b.InterfaceC0087b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public s a(u uVar, int i10) {
            return (s) uVar.l(i10);
        }

        @Override // b1.b.InterfaceC0087b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(u uVar) {
            return uVar.k();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class c extends t {
        c() {
        }

        @Override // r0.t
        public s b(int i10) {
            return s.X(a.this.J(i10));
        }

        @Override // r0.t
        public s d(int i10) {
            int i11 = i10 == 2 ? a.this.f6058k : a.this.f6059l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i11);
        }

        @Override // r0.t
        public boolean f(int i10, int i11, Bundle bundle) {
            return a.this.R(i10, i11, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f6056i = view;
        this.f6055h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (y0.x(view) == 0) {
            y0.q0(view, 1);
        }
    }

    private static Rect D(View view, int i10, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i10 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i10 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean G(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f6056i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f6056i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int H(int i10) {
        if (i10 == 19) {
            return 33;
        }
        if (i10 != 21) {
            return i10 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean I(int i10, Rect rect) {
        s sVar;
        u uVarY = y();
        int i11 = this.f6059l;
        int i12 = RecyclerView.UNDEFINED_DURATION;
        s sVar2 = i11 == Integer.MIN_VALUE ? null : (s) uVarY.g(i11);
        if (i10 == 1 || i10 == 2) {
            sVar = (s) b1.b.d(uVarY, f6050p, f6049o, sVar2, i10, y0.z(this.f6056i) == 1, false);
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i13 = this.f6059l;
            if (i13 != Integer.MIN_VALUE) {
                z(i13, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f6056i, i10, rect2);
            }
            sVar = (s) b1.b.c(uVarY, f6050p, f6049o, sVar2, rect2, i10);
        }
        if (sVar != null) {
            i12 = uVarY.i(uVarY.h(sVar));
        }
        return V(i12);
    }

    private boolean S(int i10, int i11, Bundle bundle) {
        if (i11 == 1) {
            return V(i10);
        }
        if (i11 == 2) {
            return o(i10);
        }
        if (i11 != 64) {
            return i11 != 128 ? L(i10, i11, bundle) : n(i10);
        }
        return U(i10);
    }

    private boolean T(int i10, Bundle bundle) {
        return y0.Y(this.f6056i, i10, bundle);
    }

    private boolean U(int i10) {
        int i11;
        if (!this.f6055h.isEnabled() || !this.f6055h.isTouchExplorationEnabled() || (i11 = this.f6058k) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            n(i11);
        }
        this.f6058k = i10;
        this.f6056i.invalidate();
        W(i10, 32768);
        return true;
    }

    private void X(int i10) {
        int i11 = this.f6060m;
        if (i11 == i10) {
            return;
        }
        this.f6060m = i10;
        W(i10, 128);
        W(i11, UserVerificationMethods.USER_VERIFY_HANDPRINT);
    }

    private boolean n(int i10) {
        if (this.f6058k != i10) {
            return false;
        }
        this.f6058k = RecyclerView.UNDEFINED_DURATION;
        this.f6056i.invalidate();
        W(i10, 65536);
        return true;
    }

    private boolean p() {
        int i10 = this.f6059l;
        return i10 != Integer.MIN_VALUE && L(i10, 16, null);
    }

    private AccessibilityEvent q(int i10, int i11) {
        return i10 != -1 ? r(i10, i11) : s(i11);
    }

    private AccessibilityEvent r(int i10, int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        s sVarJ = J(i10);
        accessibilityEventObtain.getText().add(sVarJ.y());
        accessibilityEventObtain.setContentDescription(sVarJ.r());
        accessibilityEventObtain.setScrollable(sVarJ.Q());
        accessibilityEventObtain.setPassword(sVarJ.P());
        accessibilityEventObtain.setEnabled(sVarJ.J());
        accessibilityEventObtain.setChecked(sVarJ.G());
        N(i10, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(sVarJ.o());
        r0.u.c(accessibilityEventObtain, this.f6056i, i10);
        accessibilityEventObtain.setPackageName(this.f6056i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent s(int i10) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        this.f6056i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private s t(int i10) {
        s sVarV = s.V();
        sVarV.o0(true);
        sVarV.q0(true);
        sVarV.i0("android.view.View");
        Rect rect = f6048n;
        sVarV.d0(rect);
        sVarV.e0(rect);
        sVarV.A0(this.f6056i);
        P(i10, sVarV);
        if (sVarV.y() == null && sVarV.r() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        sVarV.k(this.f6052e);
        if (this.f6052e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int i11 = sVarV.i();
        if ((i11 & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((i11 & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        sVarV.y0(this.f6056i.getContext().getPackageName());
        sVarV.J0(this.f6056i, i10);
        if (this.f6058k == i10) {
            sVarV.b0(true);
            sVarV.a(128);
        } else {
            sVarV.b0(false);
            sVarV.a(64);
        }
        boolean z10 = this.f6059l == i10;
        if (z10) {
            sVarV.a(2);
        } else if (sVarV.K()) {
            sVarV.a(1);
        }
        sVarV.r0(z10);
        this.f6056i.getLocationOnScreen(this.f6054g);
        sVarV.l(this.f6051d);
        if (this.f6051d.equals(rect)) {
            sVarV.k(this.f6051d);
            if (sVarV.f17049b != -1) {
                s sVarV2 = s.V();
                for (int i12 = sVarV.f17049b; i12 != -1; i12 = sVarV2.f17049b) {
                    sVarV2.B0(this.f6056i, -1);
                    sVarV2.d0(f6048n);
                    P(i12, sVarV2);
                    sVarV2.k(this.f6052e);
                    Rect rect2 = this.f6051d;
                    Rect rect3 = this.f6052e;
                    rect2.offset(rect3.left, rect3.top);
                }
                sVarV2.Z();
            }
            this.f6051d.offset(this.f6054g[0] - this.f6056i.getScrollX(), this.f6054g[1] - this.f6056i.getScrollY());
        }
        if (this.f6056i.getLocalVisibleRect(this.f6053f)) {
            this.f6053f.offset(this.f6054g[0] - this.f6056i.getScrollX(), this.f6054g[1] - this.f6056i.getScrollY());
            if (this.f6051d.intersect(this.f6053f)) {
                sVarV.e0(this.f6051d);
                if (G(this.f6051d)) {
                    sVarV.N0(true);
                }
            }
        }
        return sVarV;
    }

    private s u() {
        s sVarW = s.W(this.f6056i);
        y0.W(this.f6056i, sVarW);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (sVarW.n() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            sVarW.d(this.f6056i, ((Integer) arrayList.get(i10)).intValue());
        }
        return sVarW;
    }

    private u y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        u uVar = new u();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            uVar.j(((Integer) arrayList.get(i10)).intValue(), t(((Integer) arrayList.get(i10)).intValue()));
        }
        return uVar;
    }

    private void z(int i10, Rect rect) {
        J(i10).k(rect);
    }

    public final int A() {
        return this.f6059l;
    }

    protected abstract int B(float f10, float f11);

    protected abstract void C(List list);

    public final void E(int i10) {
        F(i10, 0);
    }

    public final void F(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f6055h.isEnabled() || (parent = this.f6056i.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventQ = q(i10, 2048);
        r0.b.b(accessibilityEventQ, i11);
        parent.requestSendAccessibilityEvent(this.f6056i, accessibilityEventQ);
    }

    s J(int i10) {
        return i10 == -1 ? u() : t(i10);
    }

    public final void K(boolean z10, int i10, Rect rect) {
        int i11 = this.f6059l;
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (z10) {
            I(i10, rect);
        }
    }

    protected abstract boolean L(int i10, int i11, Bundle bundle);

    protected abstract void P(int i10, s sVar);

    boolean R(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? S(i10, i11, bundle) : T(i11, bundle);
    }

    public final boolean V(int i10) {
        int i11;
        if ((!this.f6056i.isFocused() && !this.f6056i.requestFocus()) || (i11 = this.f6059l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f6059l = i10;
        Q(i10, true);
        W(i10, 8);
        return true;
    }

    public final boolean W(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f6055h.isEnabled() || (parent = this.f6056i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f6056i, q(i10, i11));
    }

    @Override // q0.a
    public t b(View view) {
        if (this.f6057j == null) {
            this.f6057j = new c();
        }
        return this.f6057j;
    }

    @Override // q0.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        M(accessibilityEvent);
    }

    @Override // q0.a
    public void g(View view, s sVar) {
        super.g(view, sVar);
        O(sVar);
    }

    public final boolean o(int i10) {
        if (this.f6059l != i10) {
            return false;
        }
        this.f6059l = RecyclerView.UNDEFINED_DURATION;
        Q(i10, false);
        W(i10, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (this.f6055h.isEnabled() && this.f6055h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f6060m == Integer.MIN_VALUE) {
                    return false;
                }
                X(RecyclerView.UNDEFINED_DURATION);
                return true;
            }
            int iB = B(motionEvent.getX(), motionEvent.getY());
            X(iB);
            if (iB != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public final boolean w(KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int iH = H(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i10 < repeatCount && I(iH, null)) {
                                    i10++;
                                    z10 = true;
                                }
                                return z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                p();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    p();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return I(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return I(1, null);
                }
            }
        }
        return false;
    }

    public final int x() {
        return this.f6058k;
    }

    protected void M(AccessibilityEvent accessibilityEvent) {
    }

    protected void O(s sVar) {
    }

    protected void N(int i10, AccessibilityEvent accessibilityEvent) {
    }

    protected void Q(int i10, boolean z10) {
    }
}
