package com.google.android.material.floatingtoolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.o0;
import com.google.android.material.internal.z;
import g0.b;
import k5.c;
import k5.l;
import k5.m;
import q0.h0;
import q0.x1;
import q0.y0;
import x5.i;
import x5.o;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class FloatingToolbarLayout extends FrameLayout {
    private static final int DEF_STYLE_RES = l.f14634u;
    private static final String TAG = "FloatingToolbarLayout";
    private int bottomMarginWindowInset;
    private int leftMarginWindowInset;
    private boolean marginBottomSystemWindowInsets;
    private boolean marginLeftSystemWindowInsets;
    private boolean marginRightSystemWindowInsets;
    private boolean marginTopSystemWindowInsets;
    private Rect originalMargins;
    private int rightMarginWindowInset;
    private int topMarginWindowInset;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements h0 {
        a() {
        }

        @Override // q0.h0
        public x1 a(View view, x1 x1Var) {
            if (!FloatingToolbarLayout.this.marginLeftSystemWindowInsets && !FloatingToolbarLayout.this.marginRightSystemWindowInsets && !FloatingToolbarLayout.this.marginTopSystemWindowInsets && !FloatingToolbarLayout.this.marginBottomSystemWindowInsets) {
                return x1Var;
            }
            b bVarF = x1Var.f(x1.l.e() | x1.l.a() | x1.l.b());
            FloatingToolbarLayout.this.bottomMarginWindowInset = bVarF.f13443d;
            FloatingToolbarLayout.this.topMarginWindowInset = bVarF.f13441b;
            FloatingToolbarLayout.this.rightMarginWindowInset = bVarF.f13442c;
            FloatingToolbarLayout.this.leftMarginWindowInset = bVarF.f13440a;
            FloatingToolbarLayout.this.updateMargins();
            return x1Var;
        }
    }

    public FloatingToolbarLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMargins() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Rect rect = this.originalMargins;
        if (rect == null) {
            return;
        }
        int i10 = rect.left + (this.marginLeftSystemWindowInsets ? this.leftMarginWindowInset : 0);
        int i11 = rect.right + (this.marginRightSystemWindowInsets ? this.rightMarginWindowInset : 0);
        int i12 = rect.top + (this.marginTopSystemWindowInsets ? this.topMarginWindowInset : 0);
        int i13 = rect.bottom + (this.marginBottomSystemWindowInsets ? this.bottomMarginWindowInset : 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.bottomMargin == i13 && marginLayoutParams.leftMargin == i10 && marginLayoutParams.rightMargin == i11 && marginLayoutParams.topMargin == i12) {
            return;
        }
        marginLayoutParams.bottomMargin = i13;
        marginLayoutParams.leftMargin = i10;
        marginLayoutParams.rightMargin = i11;
        marginLayoutParams.topMargin = i12;
        requestLayout();
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            this.originalMargins = null;
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.originalMargins = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        updateMargins();
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f14409x);
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, DEF_STYLE_RES);
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(z5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        o0 o0VarJ = z.j(context2, attributeSet, m.F3, i10, i11, new int[0]);
        int i12 = m.G3;
        if (o0VarJ.s(i12)) {
            int iB = o0VarJ.b(i12, 0);
            i iVar = new i(o.e(context2, attributeSet, i10, i11).m());
            iVar.k0(ColorStateList.valueOf(iB));
            setBackground(iVar);
        }
        this.marginLeftSystemWindowInsets = o0VarJ.a(m.I3, true);
        this.marginTopSystemWindowInsets = o0VarJ.a(m.K3, false);
        this.marginRightSystemWindowInsets = o0VarJ.a(m.J3, true);
        this.marginBottomSystemWindowInsets = o0VarJ.a(m.H3, true);
        y0.u0(this, new a());
        o0VarJ.x();
    }
}
