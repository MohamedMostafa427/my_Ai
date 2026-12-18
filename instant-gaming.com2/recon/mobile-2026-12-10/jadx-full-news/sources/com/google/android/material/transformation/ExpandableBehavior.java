package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10661a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f10662a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10663c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r5.a f10664e;

        a(View view, int i10, r5.a aVar) {
            this.f10662a = view;
            this.f10663c = i10;
            this.f10664e = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f10662a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f10661a == this.f10663c) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                r5.a aVar = this.f10664e;
                expandableBehavior.H((View) aVar, this.f10662a, aVar.isExpanded(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f10661a = 0;
    }

    private boolean F(boolean z10) {
        if (!z10) {
            return this.f10661a == 1;
        }
        int i10 = this.f10661a;
        return i10 == 0 || i10 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected r5.a G(CoordinatorLayout coordinatorLayout, View view) {
        List<View> dependencies = coordinatorLayout.getDependencies(view);
        int size = dependencies.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = dependencies.get(i10);
            if (e(coordinatorLayout, view, view2)) {
                return (r5.a) view2;
            }
        }
        return null;
    }

    protected abstract boolean H(View view, View view2, boolean z10, boolean z11);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean e(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        r5.a aVar = (r5.a) view2;
        if (!F(aVar.isExpanded())) {
            return false;
        }
        this.f10661a = aVar.isExpanded() ? 1 : 2;
        return H((View) aVar, view, aVar.isExpanded(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        r5.a aVarG;
        if (view.isLaidOut() || (aVarG = G(coordinatorLayout, view)) == null || !F(aVarG.isExpanded())) {
            return false;
        }
        int i11 = aVarG.isExpanded() ? 1 : 2;
        this.f10661a = i11;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i11, aVarG));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10661a = 0;
    }
}
