package b1;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Interpolator f6066x = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6068b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f6070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f6071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f6072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f6073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f6074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f6075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f6076j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6077k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f6078l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6079m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6080n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6081o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f6082p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6083q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private OverScroller f6084r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC0088c f6085s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f6086t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6087u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ViewGroup f6088v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6069c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f6089w = new b();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.L(0);
        }
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0088c abstractC0088c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0088c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f6088v = viewGroup;
        this.f6085s = abstractC0088c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f6082p = i10;
        this.f6081o = i10;
        this.f6068b = viewConfiguration.getScaledTouchSlop();
        this.f6079m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f6080n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6084r = new OverScroller(context, f6066x);
    }

    private boolean E(int i10) {
        return D(i10);
    }

    private void H() {
        this.f6078l.computeCurrentVelocity(1000, this.f6079m);
        q(h(this.f6078l.getXVelocity(this.f6069c), this.f6080n, this.f6079m), h(this.f6078l.getYVelocity(this.f6069c), this.f6080n, this.f6079m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [b1.c$c] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void I(float f10, float f11, int i10) {
        boolean zD = d(f10, f11, i10, 1);
        ?? r10 = zD;
        if (d(f11, f10, i10, 4)) {
            r10 = (zD ? 1 : 0) | 4;
        }
        ?? r11 = r10;
        if (d(f10, f11, i10, 2)) {
            r11 = (r10 == true ? 1 : 0) | 2;
        }
        ?? r12 = r11;
        if (d(f11, f10, i10, 8)) {
            r12 = (r11 == true ? 1 : 0) | 8;
        }
        if (r12 != 0) {
            int[] iArr = this.f6075i;
            iArr[i10] = (iArr[i10] | r12) == true ? 1 : 0;
            this.f6085s.f(r12, i10);
        }
    }

    private void J(float f10, float f11, int i10) {
        t(i10);
        float[] fArr = this.f6070d;
        this.f6072f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f6071e;
        this.f6073g[i10] = f11;
        fArr2[i10] = f11;
        this.f6074h[i10] = z((int) f10, (int) f11);
        this.f6077k |= 1 << i10;
    }

    private void K(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (E(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f6072f[pointerId] = x10;
                this.f6073g[pointerId] = y10;
            }
        }
    }

    private boolean d(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f6074h[i10] & i11) == i11 && (this.f6083q & i11) != 0 && (this.f6076j[i10] & i11) != i11 && (this.f6075i[i10] & i11) != i11) {
            int i12 = this.f6068b;
            if (fAbs > i12 || fAbs2 > i12) {
                if (fAbs < fAbs2 * 0.5f && this.f6085s.g(i11)) {
                    int[] iArr = this.f6076j;
                    iArr[i10] = iArr[i10] | i11;
                    return false;
                }
                if ((this.f6075i[i10] & i11) == 0 && fAbs > this.f6068b) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean g(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.f6085s.d(view) > 0;
        boolean z11 = this.f6085s.e(view) > 0;
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i10 = this.f6068b;
            return f12 > ((float) (i10 * i10));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f6068b);
        }
        return z11 && Math.abs(f11) > ((float) this.f6068b);
    }

    private float h(float f10, float f11, float f12) {
        float fAbs = Math.abs(f10);
        if (fAbs < f11) {
            return 0.0f;
        }
        if (fAbs > f12) {
            return f10 > 0.0f ? f12 : -f12;
        }
        return f10;
    }

    private int i(int i10, int i11, int i12) {
        int iAbs = Math.abs(i10);
        if (iAbs < i11) {
            return 0;
        }
        if (iAbs > i12) {
            return i10 > 0 ? i12 : -i12;
        }
        return i10;
    }

    private void j() {
        float[] fArr = this.f6070d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f6071e, 0.0f);
        Arrays.fill(this.f6072f, 0.0f);
        Arrays.fill(this.f6073g, 0.0f);
        Arrays.fill(this.f6074h, 0);
        Arrays.fill(this.f6075i, 0);
        Arrays.fill(this.f6076j, 0);
        this.f6077k = 0;
    }

    private void k(int i10) {
        if (this.f6070d == null || !D(i10)) {
            return;
        }
        this.f6070d[i10] = 0.0f;
        this.f6071e[i10] = 0.0f;
        this.f6072f[i10] = 0.0f;
        this.f6073g[i10] = 0.0f;
        this.f6074h[i10] = 0;
        this.f6075i[i10] = 0;
        this.f6076j[i10] = 0;
        this.f6077k = (~(1 << i10)) & this.f6077k;
    }

    private int l(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f6088v.getWidth();
        float f10 = width / 2;
        float fR = f10 + (r(Math.min(1.0f, Math.abs(i10) / width)) * f10);
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fR / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    private int m(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int i14 = i(i12, (int) this.f6080n, (int) this.f6079m);
        int i15 = i(i13, (int) this.f6080n, (int) this.f6079m);
        int iAbs = Math.abs(i10);
        int iAbs2 = Math.abs(i11);
        int iAbs3 = Math.abs(i14);
        int iAbs4 = Math.abs(i15);
        int i16 = iAbs3 + iAbs4;
        int i17 = iAbs + iAbs2;
        if (i14 != 0) {
            f10 = iAbs3;
            f11 = i16;
        } else {
            f10 = iAbs;
            f11 = i17;
        }
        float f14 = f10 / f11;
        if (i15 != 0) {
            f12 = iAbs4;
            f13 = i16;
        } else {
            f12 = iAbs2;
            f13 = i17;
        }
        return (int) ((l(i10, i14, this.f6085s.d(view)) * f14) + (l(i11, i15, this.f6085s.e(view)) * (f12 / f13)));
    }

    public static c o(ViewGroup viewGroup, float f10, AbstractC0088c abstractC0088c) {
        c cVarP = p(viewGroup, abstractC0088c);
        cVarP.f6068b = (int) (cVarP.f6068b * (1.0f / f10));
        return cVarP;
    }

    public static c p(ViewGroup viewGroup, AbstractC0088c abstractC0088c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0088c);
    }

    private void q(float f10, float f11) {
        this.f6087u = true;
        this.f6085s.l(this.f6086t, f10, f11);
        this.f6087u = false;
        if (this.f6067a == 1) {
            L(0);
        }
    }

    private float r(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    private void s(int i10, int i11, int i12, int i13) {
        int left = this.f6086t.getLeft();
        int top = this.f6086t.getTop();
        if (i12 != 0) {
            i10 = this.f6085s.a(this.f6086t, i10, i12);
            y0.T(this.f6086t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f6085s.b(this.f6086t, i11, i13);
            y0.U(this.f6086t, i11 - top);
        }
        int i15 = i11;
        if (i12 == 0 && i13 == 0) {
            return;
        }
        this.f6085s.k(this.f6086t, i14, i15, i14 - left, i15 - top);
    }

    private void t(int i10) {
        float[] fArr = this.f6070d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f6071e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f6072f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f6073g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f6074h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f6075i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f6076j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f6070d = fArr2;
            this.f6071e = fArr3;
            this.f6072f = fArr4;
            this.f6073g = fArr5;
            this.f6074h = iArr;
            this.f6075i = iArr2;
            this.f6076j = iArr3;
        }
    }

    private boolean v(int i10, int i11, int i12, int i13) {
        int left = this.f6086t.getLeft();
        int top = this.f6086t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f6084r.abortAnimation();
            L(0);
            return false;
        }
        this.f6084r.startScroll(left, top, i14, i15, m(this.f6086t, i14, i15, i12, i13));
        L(2);
        return true;
    }

    private int z(int i10, int i11) {
        int i12 = i10 < this.f6088v.getLeft() + this.f6081o ? 1 : 0;
        if (i11 < this.f6088v.getTop() + this.f6081o) {
            i12 |= 4;
        }
        if (i10 > this.f6088v.getRight() - this.f6081o) {
            i12 |= 2;
        }
        return i11 > this.f6088v.getBottom() - this.f6081o ? i12 | 8 : i12;
    }

    public int A() {
        return this.f6068b;
    }

    public int B() {
        return this.f6067a;
    }

    public boolean C(int i10, int i11) {
        return F(this.f6086t, i10, i11);
    }

    public boolean D(int i10) {
        return ((1 << i10) & this.f6077k) != 0;
    }

    public boolean F(View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    public void G(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f6078l == null) {
            this.f6078l = VelocityTracker.obtain();
        }
        this.f6078l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewU = u((int) x10, (int) y10);
            J(x10, y10, pointerId);
            S(viewU, pointerId);
            int i12 = this.f6074h[pointerId];
            int i13 = this.f6083q;
            if ((i12 & i13) != 0) {
                this.f6085s.h(i12 & i13, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f6067a == 1) {
                H();
            }
            b();
            return;
        }
        if (actionMasked == 2) {
            if (this.f6067a == 1) {
                if (E(this.f6069c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f6069c);
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f6072f;
                    int i14 = this.f6069c;
                    int i15 = (int) (x11 - fArr[i14]);
                    int i16 = (int) (y11 - this.f6073g[i14]);
                    s(this.f6086t.getLeft() + i15, this.f6086t.getTop() + i16, i15, i16);
                    K(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i11 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i11);
                if (E(pointerId2)) {
                    float x12 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x12 - this.f6070d[pointerId2];
                    float f11 = y12 - this.f6071e[pointerId2];
                    I(f10, f11, pointerId2);
                    if (this.f6067a != 1) {
                        View viewU2 = u((int) x12, (int) y12);
                        if (g(viewU2, f10, f11) && S(viewU2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i11++;
            }
            K(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f6067a == 1) {
                q(0.0f, 0.0f);
            }
            b();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x13 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            J(x13, y13, pointerId3);
            if (this.f6067a != 0) {
                if (C((int) x13, (int) y13)) {
                    S(this.f6086t, pointerId3);
                    return;
                }
                return;
            } else {
                S(u((int) x13, (int) y13), pointerId3);
                int i17 = this.f6074h[pointerId3];
                int i18 = this.f6083q;
                if ((i17 & i18) != 0) {
                    this.f6085s.h(i17 & i18, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f6067a == 1 && pointerId4 == this.f6069c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.f6069c) {
                    View viewU3 = u((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view = this.f6086t;
                    if (viewU3 == view && S(view, pointerId5)) {
                        i10 = this.f6069c;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                H();
            }
        }
        k(pointerId4);
    }

    void L(int i10) {
        this.f6088v.removeCallbacks(this.f6089w);
        if (this.f6067a != i10) {
            this.f6067a = i10;
            this.f6085s.j(i10);
            if (this.f6067a == 0) {
                this.f6086t = null;
            }
        }
    }

    public void M(int i10) {
        this.f6081o = i10;
    }

    public void N(int i10) {
        this.f6083q = i10;
    }

    public void O(float f10) {
        this.f6080n = f10;
    }

    public boolean P(int i10, int i11) {
        if (this.f6087u) {
            return v(i10, i11, (int) this.f6078l.getXVelocity(this.f6069c), (int) this.f6078l.getYVelocity(this.f6069c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    public boolean Q(MotionEvent motionEvent) {
        View viewU;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f6078l == null) {
            this.f6078l = VelocityTracker.obtain();
        }
        this.f6078l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            J(x10, y10, pointerId);
            View viewU2 = u((int) x10, (int) y10);
            if (viewU2 == this.f6086t && this.f6067a == 2) {
                S(viewU2, pointerId);
            }
            int i10 = this.f6074h[pointerId];
            int i11 = this.f6083q;
            if ((i10 & i11) != 0) {
                this.f6085s.h(i10 & i11, pointerId);
            }
        } else if (actionMasked == 1) {
            b();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                b();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                J(x11, y11, pointerId2);
                int i12 = this.f6067a;
                if (i12 == 0) {
                    int i13 = this.f6074h[pointerId2];
                    int i14 = this.f6083q;
                    if ((i13 & i14) != 0) {
                        this.f6085s.h(i13 & i14, pointerId2);
                    }
                } else if (i12 == 2 && (viewU = u((int) x11, (int) y11)) == this.f6086t) {
                    S(viewU, pointerId2);
                }
            } else if (actionMasked == 6) {
                k(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f6070d != null && this.f6071e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i15 = 0; i15 < pointerCount; i15++) {
                int pointerId3 = motionEvent.getPointerId(i15);
                if (E(pointerId3)) {
                    float x12 = motionEvent.getX(i15);
                    float y12 = motionEvent.getY(i15);
                    float f10 = x12 - this.f6070d[pointerId3];
                    float f11 = y12 - this.f6071e[pointerId3];
                    View viewU3 = u((int) x12, (int) y12);
                    boolean z10 = viewU3 != null && g(viewU3, f10, f11);
                    if (!z10) {
                        I(f10, f11, pointerId3);
                        if (this.f6067a != 1) {
                            break;
                        }
                    } else {
                        int left = viewU3.getLeft();
                        int i16 = (int) f10;
                        int iA = this.f6085s.a(viewU3, left + i16, i16);
                        int top = viewU3.getTop();
                        int i17 = (int) f11;
                        int iB = this.f6085s.b(viewU3, top + i17, i17);
                        int iD = this.f6085s.d(viewU3);
                        int iE = this.f6085s.e(viewU3);
                        if ((iD == 0 || (iD > 0 && iA == left)) && (iE == 0 || (iE > 0 && iB == top))) {
                            break;
                        }
                        I(f10, f11, pointerId3);
                        if (this.f6067a != 1 || (z10 && S(viewU3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            K(motionEvent);
        }
        return this.f6067a == 1;
    }

    public boolean R(View view, int i10, int i11) {
        this.f6086t = view;
        this.f6069c = -1;
        boolean zV = v(i10, i11, 0, 0);
        if (!zV && this.f6067a == 0 && this.f6086t != null) {
            this.f6086t = null;
        }
        return zV;
    }

    boolean S(View view, int i10) {
        if (view == this.f6086t && this.f6069c == i10) {
            return true;
        }
        if (view == null || !this.f6085s.m(view, i10)) {
            return false;
        }
        this.f6069c = i10;
        c(view, i10);
        return true;
    }

    public void a() {
        b();
        if (this.f6067a == 2) {
            int currX = this.f6084r.getCurrX();
            int currY = this.f6084r.getCurrY();
            this.f6084r.abortAnimation();
            int currX2 = this.f6084r.getCurrX();
            int currY2 = this.f6084r.getCurrY();
            this.f6085s.k(this.f6086t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        L(0);
    }

    public void b() {
        this.f6069c = -1;
        j();
        VelocityTracker velocityTracker = this.f6078l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6078l = null;
        }
    }

    public void c(View view, int i10) {
        if (view.getParent() == this.f6088v) {
            this.f6086t = view;
            this.f6069c = i10;
            this.f6085s.i(view, i10);
            L(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f6088v + ")");
    }

    public boolean e(int i10) {
        int length = this.f6070d.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (f(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean f(int i10, int i11) {
        if (!D(i11)) {
            return false;
        }
        boolean z10 = (i10 & 1) == 1;
        boolean z11 = (i10 & 2) == 2;
        float f10 = this.f6072f[i11] - this.f6070d[i11];
        float f11 = this.f6073g[i11] - this.f6071e[i11];
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i12 = this.f6068b;
            return f12 > ((float) (i12 * i12));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f6068b);
        }
        return z11 && Math.abs(f11) > ((float) this.f6068b);
    }

    public boolean n(boolean z10) {
        if (this.f6067a == 2) {
            boolean zComputeScrollOffset = this.f6084r.computeScrollOffset();
            int currX = this.f6084r.getCurrX();
            int currY = this.f6084r.getCurrY();
            int left = currX - this.f6086t.getLeft();
            int top = currY - this.f6086t.getTop();
            if (left != 0) {
                y0.T(this.f6086t, left);
            }
            if (top != 0) {
                y0.U(this.f6086t, top);
            }
            if (left != 0 || top != 0) {
                this.f6085s.k(this.f6086t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f6084r.getFinalX() && currY == this.f6084r.getFinalY()) {
                this.f6084r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z10) {
                    this.f6088v.post(this.f6089w);
                } else {
                    L(0);
                }
            }
        }
        return this.f6067a == 2;
    }

    public View u(int i10, int i11) {
        for (int childCount = this.f6088v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f6088v.getChildAt(this.f6085s.c(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public View w() {
        return this.f6086t;
    }

    public int x() {
        return this.f6082p;
    }

    public int y() {
        return this.f6081o;
    }

    /* JADX INFO: renamed from: b1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class AbstractC0088c {
        public abstract int a(View view, int i10, int i11);

        public abstract int b(View view, int i10, int i11);

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public boolean g(int i10) {
            return false;
        }

        public abstract void j(int i10);

        public abstract void k(View view, int i10, int i11, int i12, int i13);

        public abstract void l(View view, float f10, float f11);

        public abstract boolean m(View view, int i10);

        public int c(int i10) {
            return i10;
        }

        public void f(int i10, int i11) {
        }

        public void h(int i10, int i11) {
        }

        public void i(View view, int i10) {
        }
    }
}
