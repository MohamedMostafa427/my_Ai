package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import java.util.Arrays;
import k5.g;
import k5.i;
import k5.l;
import k5.m;
import q0.y0;
import r0.s;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends d implements ClockHandView.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ClockHandView f10599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Rect f10600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f10601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Rect f10602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final SparseArray f10603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final q0.a f10604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int[] f10605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float[] f10606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f10607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f10608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f10609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f10610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String[] f10611t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f10612u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ColorStateList f10613v;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.f(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f10599h.i()) - ClockFaceView.this.f10607p);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends q0.a {
        b() {
        }

        @Override // q0.a
        public void g(View view, s sVar) {
            super.g(view, sVar);
            int iIntValue = ((Integer) view.getTag(g.f14517p)).intValue();
            if (iIntValue > 0) {
                sVar.M0((View) ClockFaceView.this.f10603l.get(iIntValue - 1));
            }
            sVar.l0(s.f.a(0, 1, iIntValue, 1, false, view.isSelected()));
            sVar.j0(true);
            sVar.b(s.a.f17055i);
        }

        @Override // q0.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.j(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f10600i);
            float fCenterX = ClockFaceView.this.f10600i.centerX();
            float fCenterY = ClockFaceView.this.f10600i.centerY();
            ClockFaceView.this.f10599h.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f10599h.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k5.c.K);
    }

    private void n() {
        RectF rectFE = this.f10599h.e();
        TextView textViewP = p(rectFE);
        for (int i10 = 0; i10 < this.f10603l.size(); i10++) {
            TextView textView = (TextView) this.f10603l.get(i10);
            if (textView != null) {
                textView.setSelected(textView == textViewP);
                textView.getPaint().setShader(o(rectFE, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient o(RectF rectF, TextView textView) {
        textView.getHitRect(this.f10600i);
        this.f10601j.set(this.f10600i);
        textView.getLineBounds(0, this.f10602k);
        RectF rectF2 = this.f10601j;
        Rect rect = this.f10602k;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f10601j)) {
            return new RadialGradient(rectF.centerX() - this.f10601j.left, rectF.centerY() - this.f10601j.top, rectF.width() * 0.5f, this.f10605n, this.f10606o, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private TextView p(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.f10603l.size(); i10++) {
            TextView textView2 = (TextView) this.f10603l.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.f10600i);
                this.f10601j.set(this.f10600i);
                this.f10601j.union(rectF);
                float fWidth = this.f10601j.width() * this.f10601j.height();
                if (fWidth < f10) {
                    textView = textView2;
                    f10 = fWidth;
                }
            }
        }
        return textView;
    }

    private static float q(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    private void s(int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f10603l.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.f10611t.length, size); i11++) {
            TextView textView = (TextView) this.f10603l.get(i11);
            if (i11 >= this.f10611t.length) {
                removeView(textView);
                this.f10603l.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(i.f14555p, (ViewGroup) this, false);
                    this.f10603l.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.f10611t[i11]);
                textView.setTag(g.f14517p, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(g.f14507k, Integer.valueOf(i12));
                if (i12 > 1) {
                    z10 = true;
                }
                y0.j0(textView, this.f10604m);
                textView.setTextColor(this.f10613v);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.f10611t[i11]));
                }
            }
        }
        this.f10599h.q(z10);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void a(float f10, boolean z10) {
        if (Math.abs(this.f10612u - f10) > 0.001f) {
            this.f10612u = f10;
            n();
        }
    }

    @Override // com.google.android.material.timepicker.d
    public void f(int i10) {
        if (i10 != e()) {
            super.f(i10);
            this.f10599h.m(e());
        }
    }

    @Override // com.google.android.material.timepicker.d
    protected void h() {
        super.h();
        for (int i10 = 0; i10 < this.f10603l.size(); i10++) {
            ((TextView) this.f10603l.get(i10)).setVisibility(0);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        s.P0(accessibilityNodeInfo).k0(s.e.b(1, this.f10611t.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        n();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iQ = (int) (this.f10610s / q(this.f10608q / displayMetrics.heightPixels, this.f10609r / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iQ, 1073741824);
        setMeasuredDimension(iQ, iQ);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    public void r(String[] strArr, int i10) {
        this.f10611t = strArr;
        s(i10);
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10600i = new Rect();
        this.f10601j = new RectF();
        this.f10602k = new Rect();
        this.f10603l = new SparseArray();
        this.f10606o = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f14709h2, i10, l.U);
        Resources resources = getResources();
        ColorStateList colorStateListA = u5.c.a(context, typedArrayObtainStyledAttributes, m.f14731j2);
        this.f10613v = colorStateListA;
        LayoutInflater.from(context).inflate(i.f14556q, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(g.f14505j);
        this.f10599h = clockHandView;
        this.f10607p = resources.getDimensionPixelSize(k5.e.Y);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.f10605n = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = k.a.a(context, k5.d.f14408k).getDefaultColor();
        ColorStateList colorStateListA2 = u5.c.a(context, typedArrayObtainStyledAttributes, m.f14720i2);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(false);
        typedArrayObtainStyledAttributes.recycle();
        this.f10604m = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        r(strArr, 0);
        this.f10608q = resources.getDimensionPixelSize(k5.e.f14447m0);
        this.f10609r = resources.getDimensionPixelSize(k5.e.f14449n0);
        this.f10610s = resources.getDimensionPixelSize(k5.e.f14414a0);
    }
}
