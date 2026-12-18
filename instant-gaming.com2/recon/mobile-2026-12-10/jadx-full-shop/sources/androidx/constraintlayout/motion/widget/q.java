package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class q {
    private static final float[][] G = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    private static final float[][] H = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f2082r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f2083s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final MotionLayout f2084t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2065a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2066b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2067c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2068d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2069e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2070f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f2071g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f2072h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f2073i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f2074j = 0.5f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2075k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f2076l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f2077m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f2078n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2079o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float[] f2080p = new float[2];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f2081q = new int[2];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f2085u = 4.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f2086v = 1.2f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f2087w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f2088x = 1.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f2089y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f2090z = 10.0f;
    private float A = 10.0f;
    private float B = 1.0f;
    private float C = Float.NaN;
    private float D = Float.NaN;
    private int E = 0;
    private int F = 0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    q(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f2084t = motionLayout;
        c(context, Xml.asAttributeSet(xmlPullParser));
    }

    private void b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index == androidx.constraintlayout.widget.e.wa) {
                this.f2068d = typedArray.getResourceId(index, this.f2068d);
            } else if (index == androidx.constraintlayout.widget.e.xa) {
                int i11 = typedArray.getInt(index, this.f2065a);
                this.f2065a = i11;
                float[] fArr = G[i11];
                this.f2072h = fArr[0];
                this.f2071g = fArr[1];
            } else if (index == androidx.constraintlayout.widget.e.ha) {
                int i12 = typedArray.getInt(index, this.f2066b);
                this.f2066b = i12;
                float[][] fArr2 = H;
                if (i12 < fArr2.length) {
                    float[] fArr3 = fArr2[i12];
                    this.f2077m = fArr3[0];
                    this.f2078n = fArr3[1];
                } else {
                    this.f2078n = Float.NaN;
                    this.f2077m = Float.NaN;
                    this.f2076l = true;
                }
            } else if (index == androidx.constraintlayout.widget.e.ma) {
                this.f2085u = typedArray.getFloat(index, this.f2085u);
            } else if (index == androidx.constraintlayout.widget.e.la) {
                this.f2086v = typedArray.getFloat(index, this.f2086v);
            } else if (index == androidx.constraintlayout.widget.e.na) {
                this.f2087w = typedArray.getBoolean(index, this.f2087w);
            } else if (index == androidx.constraintlayout.widget.e.ia) {
                this.f2088x = typedArray.getFloat(index, this.f2088x);
            } else if (index == androidx.constraintlayout.widget.e.ja) {
                this.f2090z = typedArray.getFloat(index, this.f2090z);
            } else if (index == androidx.constraintlayout.widget.e.ya) {
                this.f2069e = typedArray.getResourceId(index, this.f2069e);
            } else if (index == androidx.constraintlayout.widget.e.pa) {
                this.f2067c = typedArray.getInt(index, this.f2067c);
            } else if (index == androidx.constraintlayout.widget.e.oa) {
                this.f2089y = typedArray.getInteger(index, 0);
            } else if (index == androidx.constraintlayout.widget.e.ka) {
                this.f2070f = typedArray.getResourceId(index, 0);
            } else if (index == androidx.constraintlayout.widget.e.qa) {
                this.f2075k = typedArray.getResourceId(index, this.f2075k);
            } else if (index == androidx.constraintlayout.widget.e.sa) {
                this.A = typedArray.getFloat(index, this.A);
            } else if (index == androidx.constraintlayout.widget.e.ta) {
                this.B = typedArray.getFloat(index, this.B);
            } else if (index == androidx.constraintlayout.widget.e.ua) {
                this.C = typedArray.getFloat(index, this.C);
            } else if (index == androidx.constraintlayout.widget.e.va) {
                this.D = typedArray.getFloat(index, this.D);
            } else if (index == androidx.constraintlayout.widget.e.ra) {
                this.E = typedArray.getInt(index, this.E);
            } else if (index == androidx.constraintlayout.widget.e.ga) {
                this.F = typedArray.getInt(index, this.F);
            }
        }
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.f2438fa);
        b(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    void A() {
        View viewFindViewById;
        int i10 = this.f2068d;
        if (i10 != -1) {
            viewFindViewById = this.f2084t.findViewById(i10);
            if (viewFindViewById == null) {
                androidx.constraintlayout.motion.widget.a.c(this.f2084t.getContext(), this.f2068d);
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new a());
            nestedScrollView.setOnScrollChangeListener(new b());
        }
    }

    float a(float f10, float f11) {
        return (f10 * this.f2077m) + (f11 * this.f2078n);
    }

    public int d() {
        return this.F;
    }

    public int e() {
        return this.f2089y;
    }

    RectF f(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f2070f;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    float g() {
        return this.f2086v;
    }

    public float h() {
        return this.f2085u;
    }

    boolean i() {
        return this.f2087w;
    }

    float j(float f10, float f11) {
        this.f2084t.getAnchorDpDt(this.f2068d, this.f2084t.getProgress(), this.f2072h, this.f2071g, this.f2080p);
        float f12 = this.f2077m;
        if (f12 != 0.0f) {
            float[] fArr = this.f2080p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f10 * f12) / fArr[0];
        }
        float[] fArr2 = this.f2080p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f11 * this.f2078n) / fArr2[1];
    }

    public int k() {
        return this.E;
    }

    public float l() {
        return this.A;
    }

    public float m() {
        return this.B;
    }

    public float n() {
        return this.C;
    }

    public float o() {
        return this.D;
    }

    RectF p(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f2069e;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    int q() {
        return this.f2069e;
    }

    boolean r() {
        return this.f2079o;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    void s(MotionEvent motionEvent, MotionLayout.h hVar, int i10, p pVar) {
        char c10;
        int i11;
        char c11;
        float f10;
        char c12;
        if (this.f2076l) {
            t(motionEvent, hVar, i10, pVar);
            return;
        }
        hVar.b(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2082r = motionEvent.getRawX();
            this.f2083s = motionEvent.getRawY();
            this.f2079o = false;
            return;
        }
        if (action == 1) {
            this.f2079o = false;
            hVar.e(1000);
            float fD = hVar.d();
            float fC = hVar.c();
            float progress = this.f2084t.getProgress();
            int i12 = this.f2068d;
            if (i12 != -1) {
                this.f2084t.getAnchorDpDt(i12, progress, this.f2072h, this.f2071g, this.f2080p);
                c10 = 0;
            } else {
                float fMin = Math.min(this.f2084t.getWidth(), this.f2084t.getHeight());
                float[] fArr = this.f2080p;
                fArr[1] = this.f2078n * fMin;
                c10 = 0;
                fArr[0] = fMin * this.f2077m;
            }
            float f11 = this.f2077m;
            float[] fArr2 = this.f2080p;
            float fAbs = f11 != 0.0f ? fD / fArr2[c10] : fC / fArr2[1];
            float f12 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + progress : progress;
            if (f12 == 0.0f || f12 == 1.0f || (i11 = this.f2067c) == 3) {
                if (0.0f >= f12 || 1.0f <= f12) {
                    this.f2084t.setState(MotionLayout.TransitionState.FINISHED);
                    return;
                }
                return;
            }
            float f13 = ((double) f12) < 0.5d ? 0.0f : 1.0f;
            if (i11 == 6) {
                if (progress + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f13 = 1.0f;
            }
            if (this.f2067c == 7) {
                if (progress + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f13 = 0.0f;
            }
            this.f2084t.touchAnimateTo(this.f2067c, f13, fAbs);
            if (0.0f >= progress || 1.0f <= progress) {
                this.f2084t.setState(MotionLayout.TransitionState.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f2083s;
        float rawX = motionEvent.getRawX() - this.f2082r;
        if (Math.abs((this.f2077m * rawX) + (this.f2078n * rawY)) > this.f2090z || this.f2079o) {
            float progress2 = this.f2084t.getProgress();
            if (!this.f2079o) {
                this.f2079o = true;
                this.f2084t.setProgress(progress2);
            }
            int i13 = this.f2068d;
            if (i13 != -1) {
                c11 = 1;
                c12 = 0;
                f10 = progress2;
                this.f2084t.getAnchorDpDt(i13, f10, this.f2072h, this.f2071g, this.f2080p);
            } else {
                c11 = 1;
                f10 = progress2;
                c12 = 0;
                float fMin2 = Math.min(this.f2084t.getWidth(), this.f2084t.getHeight());
                float[] fArr3 = this.f2080p;
                fArr3[1] = this.f2078n * fMin2;
                fArr3[0] = fMin2 * this.f2077m;
            }
            float f14 = this.f2077m;
            float[] fArr4 = this.f2080p;
            if (Math.abs(((f14 * fArr4[c12]) + (this.f2078n * fArr4[c11])) * this.f2088x) < 0.01d) {
                float[] fArr5 = this.f2080p;
                fArr5[c12] = 0.01f;
                fArr5[c11] = 0.01f;
            }
            float fMax = Math.max(Math.min(f10 + (this.f2077m != 0.0f ? rawX / this.f2080p[c12] : rawY / this.f2080p[c11]), 1.0f), 0.0f);
            if (this.f2067c == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.f2067c == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float progress3 = this.f2084t.getProgress();
            if (fMax != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.f2084t.endTrigger(progress3 == 0.0f ? c11 : c12);
                }
                this.f2084t.setProgress(fMax);
                hVar.e(1000);
                this.f2084t.mLastVelocity = this.f2077m != 0.0f ? hVar.d() / this.f2080p[c12] : hVar.c() / this.f2080p[c11];
            } else {
                this.f2084t.mLastVelocity = 0.0f;
            }
            this.f2082r = motionEvent.getRawX();
            this.f2083s = motionEvent.getRawY();
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x026f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0289  */
    /* JADX WARN: Code duplicated, block: B:63:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x02b4  */
    void t(MotionEvent motionEvent, MotionLayout.h hVar, int i10, p pVar) {
        float left;
        float f10;
        int top;
        int bottom;
        int i11;
        float degrees;
        float f11;
        int i12;
        float f12;
        hVar.b(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2082r = motionEvent.getRawX();
            this.f2083s = motionEvent.getRawY();
            this.f2079o = false;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            motionEvent.getRawY();
            motionEvent.getRawX();
            float width = this.f2084t.getWidth() / 2.0f;
            float height = this.f2084t.getHeight() / 2.0f;
            int i13 = this.f2075k;
            if (i13 != -1) {
                View viewFindViewById = this.f2084t.findViewById(i13);
                this.f2084t.getLocationOnScreen(this.f2081q);
                float left2 = this.f2081q[0] + ((viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f);
                height = ((viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f) + this.f2081q[1];
                width = left2;
            } else {
                int i14 = this.f2068d;
                if (i14 != -1) {
                    View viewFindViewById2 = this.f2084t.findViewById(this.f2084t.getMotionController(i14).h());
                    if (viewFindViewById2 != null) {
                        this.f2084t.getLocationOnScreen(this.f2081q);
                        width = this.f2081q[0] + ((viewFindViewById2.getLeft() + viewFindViewById2.getRight()) / 2.0f);
                        height = this.f2081q[1] + ((viewFindViewById2.getTop() + viewFindViewById2.getBottom()) / 2.0f);
                    }
                }
            }
            float rawX = motionEvent.getRawX() - width;
            float rawY = motionEvent.getRawY() - height;
            double dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
            float fAtan2 = (float) (((dAtan2 - Math.atan2(this.f2083s - height, this.f2082r - width)) * 180.0d) / 3.141592653589793d);
            if (fAtan2 > 330.0f) {
                fAtan2 -= 360.0f;
            } else if (fAtan2 < -330.0f) {
                fAtan2 += 360.0f;
            }
            if (Math.abs(fAtan2) > 0.01d || this.f2079o) {
                float progress = this.f2084t.getProgress();
                if (!this.f2079o) {
                    this.f2079o = true;
                    this.f2084t.setProgress(progress);
                }
                int i15 = this.f2068d;
                if (i15 != -1) {
                    f12 = progress;
                    this.f2084t.getAnchorDpDt(i15, f12, this.f2072h, this.f2071g, this.f2080p);
                    float[] fArr = this.f2080p;
                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                } else {
                    f12 = progress;
                    this.f2080p[1] = 360.0f;
                }
                float fMax = Math.max(Math.min(f12 + ((fAtan2 * this.f2088x) / this.f2080p[1]), 1.0f), 0.0f);
                float progress2 = this.f2084t.getProgress();
                if (fMax != progress2) {
                    if (progress2 == 0.0f || progress2 == 1.0f) {
                        this.f2084t.endTrigger(progress2 == 0.0f);
                    }
                    this.f2084t.setProgress(fMax);
                    hVar.e(1000);
                    float fD = hVar.d();
                    double dC = hVar.c();
                    double d10 = fD;
                    this.f2084t.mLastVelocity = (float) Math.toDegrees((float) ((Math.hypot(dC, d10) * Math.sin(Math.atan2(dC, d10) - dAtan2)) / Math.hypot(rawX, rawY)));
                } else {
                    this.f2084t.mLastVelocity = 0.0f;
                }
                this.f2082r = motionEvent.getRawX();
                this.f2083s = motionEvent.getRawY();
                return;
            }
            return;
        }
        this.f2079o = false;
        hVar.e(16);
        float fD2 = hVar.d();
        float fC = hVar.c();
        float progress3 = this.f2084t.getProgress();
        float width2 = this.f2084t.getWidth() / 2.0f;
        float height2 = this.f2084t.getHeight() / 2.0f;
        int i16 = this.f2075k;
        if (i16 == -1) {
            int i17 = this.f2068d;
            if (i17 != -1) {
                View viewFindViewById3 = this.f2084t.findViewById(this.f2084t.getMotionController(i17).h());
                this.f2084t.getLocationOnScreen(this.f2081q);
                left = this.f2081q[0] + ((viewFindViewById3.getLeft() + viewFindViewById3.getRight()) / 2.0f);
                f10 = this.f2081q[1];
                top = viewFindViewById3.getTop();
                bottom = viewFindViewById3.getBottom();
            }
            float rawX2 = motionEvent.getRawX() - width2;
            float rawY2 = motionEvent.getRawY() - height2;
            double degrees2 = Math.toDegrees(Math.atan2(rawY2, rawX2));
            i11 = this.f2068d;
            if (i11 != -1) {
                this.f2084t.getAnchorDpDt(i11, progress3, this.f2072h, this.f2071g, this.f2080p);
                float[] fArr2 = this.f2080p;
                fArr2[1] = (float) Math.toDegrees(fArr2[1]);
            } else {
                this.f2080p[1] = 360.0f;
            }
            degrees = ((float) (Math.toDegrees(Math.atan2(fC + rawY2, fD2 + rawX2)) - degrees2)) * 62.5f;
            if (Float.isNaN(degrees)) {
                f11 = progress3;
            } else {
                f11 = (((degrees * 3.0f) * this.f2088x) / this.f2080p[1]) + progress3;
            }
            if (f11 != 0.0f || f11 == 1.0f || (i12 = this.f2067c) == 3) {
                if (0.0f < f11 || 1.0f <= f11) {
                    this.f2084t.setState(MotionLayout.TransitionState.FINISHED);
                }
                return;
            }
            float fAbs = (degrees * this.f2088x) / this.f2080p[1];
            float f13 = ((double) f11) < 0.5d ? 0.0f : 1.0f;
            if (i12 == 6) {
                if (progress3 + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f13 = 1.0f;
            }
            if (this.f2067c == 7) {
                if (progress3 + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f13 = 0.0f;
            }
            this.f2084t.touchAnimateTo(this.f2067c, f13, fAbs * 3.0f);
            if (0.0f >= progress3 || 1.0f <= progress3) {
                this.f2084t.setState(MotionLayout.TransitionState.FINISHED);
                return;
            }
            return;
        }
        View viewFindViewById4 = this.f2084t.findViewById(i16);
        this.f2084t.getLocationOnScreen(this.f2081q);
        left = this.f2081q[0] + ((viewFindViewById4.getLeft() + viewFindViewById4.getRight()) / 2.0f);
        f10 = this.f2081q[1];
        top = viewFindViewById4.getTop();
        bottom = viewFindViewById4.getBottom();
        float f14 = left;
        height2 = ((top + bottom) / 2.0f) + f10;
        width2 = f14;
        float rawX3 = motionEvent.getRawX() - width2;
        float rawY3 = motionEvent.getRawY() - height2;
        double degrees3 = Math.toDegrees(Math.atan2(rawY3, rawX3));
        i11 = this.f2068d;
        if (i11 != -1) {
            this.f2084t.getAnchorDpDt(i11, progress3, this.f2072h, this.f2071g, this.f2080p);
            float[] fArr3 = this.f2080p;
            fArr3[1] = (float) Math.toDegrees(fArr3[1]);
        } else {
            this.f2080p[1] = 360.0f;
        }
        degrees = ((float) (Math.toDegrees(Math.atan2(fC + rawY3, fD2 + rawX3)) - degrees3)) * 62.5f;
        if (Float.isNaN(degrees)) {
            f11 = (((degrees * 3.0f) * this.f2088x) / this.f2080p[1]) + progress3;
        } else {
            f11 = progress3;
        }
        if (f11 != 0.0f) {
        }
        if (0.0f < f11) {
        }
        this.f2084t.setState(MotionLayout.TransitionState.FINISHED);
    }

    public String toString() {
        if (Float.isNaN(this.f2077m)) {
            return "rotation";
        }
        return this.f2077m + " , " + this.f2078n;
    }

    void u(float f10, float f11) {
        float progress = this.f2084t.getProgress();
        if (!this.f2079o) {
            this.f2079o = true;
            this.f2084t.setProgress(progress);
        }
        this.f2084t.getAnchorDpDt(this.f2068d, progress, this.f2072h, this.f2071g, this.f2080p);
        float f12 = this.f2077m;
        float[] fArr = this.f2080p;
        if (Math.abs((f12 * fArr[0]) + (this.f2078n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f2080p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f13 = this.f2077m;
        float fMax = Math.max(Math.min(progress + (f13 != 0.0f ? (f10 * f13) / this.f2080p[0] : (f11 * this.f2078n) / this.f2080p[1]), 1.0f), 0.0f);
        if (fMax != this.f2084t.getProgress()) {
            this.f2084t.setProgress(fMax);
        }
    }

    void v(float f10, float f11) {
        int i10;
        this.f2079o = false;
        float progress = this.f2084t.getProgress();
        this.f2084t.getAnchorDpDt(this.f2068d, progress, this.f2072h, this.f2071g, this.f2080p);
        float f12 = this.f2077m;
        float[] fArr = this.f2080p;
        float f13 = f12 != 0.0f ? (f10 * f12) / fArr[0] : (f11 * this.f2078n) / fArr[1];
        if (!Float.isNaN(f13)) {
            progress += f13 / 3.0f;
        }
        if (progress == 0.0f || progress == 1.0f || (i10 = this.f2067c) == 3) {
            return;
        }
        this.f2084t.touchAnimateTo(i10, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f13);
    }

    void w(float f10, float f11) {
        this.f2082r = f10;
        this.f2083s = f11;
    }

    public void x(boolean z10) {
        if (z10) {
            float[][] fArr = H;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = G;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = H;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = G;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = G[this.f2065a];
        this.f2072h = fArr5[0];
        this.f2071g = fArr5[1];
        int i10 = this.f2066b;
        float[][] fArr6 = H;
        if (i10 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i10];
        this.f2077m = fArr7[0];
        this.f2078n = fArr7[1];
    }

    public void y(int i10) {
        this.f2067c = i10;
    }

    void z(float f10, float f11) {
        this.f2082r = f10;
        this.f2083s = f11;
        this.f2079o = false;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements NestedScrollView.e {
        b() {
        }

        @Override // androidx.core.widget.NestedScrollView.e
        public void a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
        }
    }
}
