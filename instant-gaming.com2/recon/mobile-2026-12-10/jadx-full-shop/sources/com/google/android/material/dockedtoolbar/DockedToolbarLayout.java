package com.google.android.material.dockedtoolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.o0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.z;
import g0.b;
import k5.c;
import k5.l;
import k5.m;
import q0.x1;
import x5.i;
import x5.o;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class DockedToolbarLayout extends FrameLayout {
    private static final int DEF_STYLE_RES = l.f14633t;
    private static final String TAG = "DockedToolbarLayout";
    private Boolean paddingBottomSystemWindowInsets;
    private Boolean paddingTopSystemWindowInsets;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements c0.d {
        a() {
        }

        @Override // com.google.android.material.internal.c0.d
        public x1 a(View view, x1 x1Var, c0.e eVar) {
            if (DockedToolbarLayout.this.paddingTopSystemWindowInsets != null && DockedToolbarLayout.this.paddingBottomSystemWindowInsets != null && !DockedToolbarLayout.this.paddingTopSystemWindowInsets.booleanValue() && !DockedToolbarLayout.this.paddingBottomSystemWindowInsets.booleanValue()) {
                return x1Var;
            }
            b bVarF = x1Var.f(x1.l.e() | x1.l.a() | x1.l.b());
            int i10 = bVarF.f13443d;
            int i11 = bVarF.f13441b;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i12 = (DockedToolbarLayout.this.hasGravity(layoutParams, 48) && DockedToolbarLayout.this.paddingTopSystemWindowInsets == null && DockedToolbarLayout.this.getFitsSystemWindows()) ? i11 : 0;
            int i13 = (DockedToolbarLayout.this.hasGravity(layoutParams, 80) && DockedToolbarLayout.this.paddingBottomSystemWindowInsets == null && DockedToolbarLayout.this.getFitsSystemWindows()) ? i10 : 0;
            if (DockedToolbarLayout.this.paddingBottomSystemWindowInsets != null) {
                if (!DockedToolbarLayout.this.paddingBottomSystemWindowInsets.booleanValue()) {
                    i10 = 0;
                }
                i13 = i10;
            }
            if (DockedToolbarLayout.this.paddingTopSystemWindowInsets != null) {
                if (!DockedToolbarLayout.this.paddingTopSystemWindowInsets.booleanValue()) {
                    i11 = 0;
                }
                i12 = i11;
            }
            eVar.f9950b += i12;
            eVar.f9952d += i13;
            eVar.a(view);
            return x1Var;
        }
    }

    public DockedToolbarLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasGravity(ViewGroup.LayoutParams layoutParams, int i10) {
        if (layoutParams instanceof CoordinatorLayout.f) {
            return (((CoordinatorLayout.f) layoutParams).f2680c & i10) == i10;
        }
        return (layoutParams instanceof FrameLayout.LayoutParams) && (((FrameLayout.LayoutParams) layoutParams).gravity & i10) == i10;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i11) != 1073741824) {
            int childCount = getChildCount();
            int iMax = Math.max(getMeasuredHeight(), getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom());
            for (int i12 = 0; i12 < childCount; i12++) {
                measureChild(getChildAt(i12), i10, View.MeasureSpec.makeMeasureSpec(iMax, 1073741824));
            }
            setMeasuredDimension(getMeasuredWidth(), iMax);
        }
    }

    public DockedToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f14397r);
    }

    public DockedToolbarLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, DEF_STYLE_RES);
    }

    public DockedToolbarLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(z5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        o0 o0VarJ = z.j(context2, attributeSet, m.Z2, i10, i11, new int[0]);
        int i12 = m.f14644a3;
        if (o0VarJ.s(i12)) {
            int iB = o0VarJ.b(i12, 0);
            i iVar = new i(o.e(context2, attributeSet, i10, i11).m());
            iVar.k0(ColorStateList.valueOf(iB));
            setBackground(iVar);
        }
        int i13 = m.f14668c3;
        if (o0VarJ.s(i13)) {
            this.paddingTopSystemWindowInsets = Boolean.valueOf(o0VarJ.a(i13, true));
        }
        int i14 = m.f14656b3;
        if (o0VarJ.s(i14)) {
            this.paddingBottomSystemWindowInsets = Boolean.valueOf(o0VarJ.a(i14, true));
        }
        c0.f(this, new a());
        setImportantForAccessibility(1);
        o0VarJ.x();
    }
}
