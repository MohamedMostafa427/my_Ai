package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k5.g;
import k5.m;
import x5.i;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class d extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f10657a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10658c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f10659e;

    public d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(k5.i.f14557r, this);
        setBackground(c());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f14913z8, i10, 0);
        this.f10658c = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.A8, 0);
        this.f10657a = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f10656a.h();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }

    private void b(List list, androidx.constraintlayout.widget.b bVar, int i10) {
        Iterator it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            bVar.s(((View) it.next()).getId(), g.f14491c, i10, size);
            size += 360.0f / list.size();
        }
    }

    private Drawable c() {
        i iVar = new i();
        this.f10659e = iVar;
        iVar.h0(new x5.m(0.5f));
        this.f10659e.k0(ColorStateList.valueOf(-1));
        return this.f10659e;
    }

    private static boolean g(View view) {
        return "skip".equals(view.getTag());
    }

    private void i() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f10657a);
            handler.post(this.f10657a);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        i();
    }

    int d(int i10) {
        return i10 == 2 ? Math.round(this.f10658c * 0.66f) : this.f10658c;
    }

    public int e() {
        return this.f10658c;
    }

    public void f(int i10) {
        this.f10658c = i10;
        h();
    }

    protected void h() {
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.p(this);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != g.f14491c && !g(childAt)) {
                int i11 = (Integer) childAt.getTag(g.f14507k);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!map.containsKey(i11)) {
                    map.put(i11, new ArrayList());
                }
                ((List) map.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            b((List) entry.getValue(), bVar, d(((Integer) entry.getKey()).intValue()));
        }
        bVar.i(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        i();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f10659e.k0(ColorStateList.valueOf(i10));
    }
}
