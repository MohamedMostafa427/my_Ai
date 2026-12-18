package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.List;
import q0.h0;
import q0.u2;
import q0.x1;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f9943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f9944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f9945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f9946d;

        a(boolean z10, boolean z11, boolean z12, d dVar) {
            this.f9943a = z10;
            this.f9944b = z11;
            this.f9945c = z12;
            this.f9946d = dVar;
        }

        @Override // com.google.android.material.internal.c0.d
        public x1 a(View view, x1 x1Var, e eVar) {
            if (this.f9943a) {
                eVar.f9952d += x1Var.i();
            }
            boolean zN = c0.n(view);
            if (this.f9944b) {
                if (zN) {
                    eVar.f9951c += x1Var.j();
                } else {
                    eVar.f9949a += x1Var.j();
                }
            }
            if (this.f9945c) {
                if (zN) {
                    eVar.f9949a += x1Var.k();
                } else {
                    eVar.f9951c += x1Var.k();
                }
            }
            eVar.a(view);
            d dVar = this.f9946d;
            return dVar != null ? dVar.a(view, x1Var, eVar) : x1Var;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f9947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f9948b;

        b(d dVar, e eVar) {
            this.f9947a = dVar;
            this.f9948b = eVar;
        }

        @Override // q0.h0
        public x1 a(View view, x1 x1Var) {
            return this.f9947a.a(view, x1Var, new e(this.f9948b));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface d {
        x1 a(View view, x1 x1Var, e eVar);
    }

    public static Rect b(View view, View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i12 = i10 - iArr2[0];
        int i13 = i11 - iArr2[1];
        return new Rect(i12, i13, view2.getWidth() + i12, view2.getHeight() + i13);
    }

    public static Rect c(View view) {
        return d(view, 0);
    }

    public static Rect d(View view, int i10) {
        return new Rect(view.getLeft(), view.getTop() + i10, view.getRight(), view.getBottom() + i10);
    }

    public static void e(View view, AttributeSet attributeSet, int i10, int i11, d dVar) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, k5.m.S3, i10, i11);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(k5.m.T3, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(k5.m.U3, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(k5.m.V3, false);
        typedArrayObtainStyledAttributes.recycle();
        f(view, new a(z10, z11, z12, dVar));
    }

    public static void f(View view, d dVar) {
        y0.u0(view, new b(dVar, new e(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        p(view);
    }

    public static float g(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static Integer h(View view) {
        ColorStateList colorStateListG = com.google.android.material.drawable.d.g(view.getBackground());
        if (colorStateListG != null) {
            return Integer.valueOf(colorStateListG.getDefaultColor());
        }
        return null;
    }

    public static List i(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                arrayList.add(viewGroup.getChildAt(i10));
            }
        }
        return arrayList;
    }

    public static ViewGroup j(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    private static InputMethodManager k(View view) {
        return (InputMethodManager) d0.a.k(view.getContext(), InputMethodManager.class);
    }

    public static float l(View view) {
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ((View) parent).getElevation();
        }
        return elevation;
    }

    public static void m(View view, boolean z10) {
        u2 u2VarI;
        if (z10 && (u2VarI = y0.I(view)) != null) {
            u2VarI.a(x1.l.b());
            return;
        }
        InputMethodManager inputMethodManagerK = k(view);
        if (inputMethodManagerK != null) {
            inputMethodManagerK.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean n(View view) {
        return view.getLayoutDirection() == 1;
    }

    public static PorterDuff.Mode o(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void p(View view) {
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new c());
        }
    }

    public static void q(final View view, final boolean z10) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.b0
            @Override // java.lang.Runnable
            public final void run() {
                c0.s(view, z10);
            }
        });
    }

    public static void r(View view, Rect rect) {
        view.setLeft(rect.left);
        view.setTop(rect.top);
        view.setRight(rect.right);
        view.setBottom(rect.bottom);
    }

    public static void s(View view, boolean z10) {
        u2 u2VarI;
        if (!z10 || (u2VarI = y0.I(view)) == null) {
            k(view).showSoftInput(view, 1);
        } else {
            u2VarI.d(x1.l.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9951c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9952d;

        public e(int i10, int i11, int i12, int i13) {
            this.f9949a = i10;
            this.f9950b = i11;
            this.f9951c = i12;
            this.f9952d = i13;
        }

        public void a(View view) {
            view.setPaddingRelative(this.f9949a, this.f9950b, this.f9951c, this.f9952d);
        }

        public e(e eVar) {
            this.f9949a = eVar.f9949a;
            this.f9950b = eVar.f9950b;
            this.f9951c = eVar.f9951c;
            this.f9952d = eVar.f9952d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            view.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
