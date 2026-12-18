package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import l5.h;
import p0.g;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExtendedFloatingActionButton f9795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f9796c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.floatingactionbutton.a f9797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f9798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f9799f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(l5.a.a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.originalTextCsl.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.f9795b.originalTextCsl.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f10) {
            int colorForState = extendedFloatingActionButton.originalTextCsl.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.f9795b.originalTextCsl.getDefaultColor());
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (l5.a.a(0.0f, Color.alpha(colorForState) / 255.0f, f10.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f10.floatValue() == 1.0f) {
                extendedFloatingActionButton.silentlyUpdateTextColor(extendedFloatingActionButton.originalTextCsl);
            } else {
                extendedFloatingActionButton.silentlyUpdateTextColor(colorStateListValueOf);
            }
        }
    }

    b(ExtendedFloatingActionButton extendedFloatingActionButton, com.google.android.material.floatingactionbutton.a aVar) {
        this.f9795b = extendedFloatingActionButton;
        this.f9794a = extendedFloatingActionButton.getContext();
        this.f9797d = aVar;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void a() {
        this.f9797d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public h d() {
        return this.f9799f;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final void f(Animator.AnimatorListener animatorListener) {
        this.f9796c.remove(animatorListener);
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final void g(Animator.AnimatorListener animatorListener) {
        this.f9796c.add(animatorListener);
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void h() {
        this.f9797d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final void i(h hVar) {
        this.f9799f = hVar;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public AnimatorSet j() {
        return n(o());
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final List k() {
        return this.f9796c;
    }

    AnimatorSet n(h hVar) {
        ArrayList arrayList = new ArrayList();
        if (hVar.j("opacity")) {
            arrayList.add(hVar.f("opacity", this.f9795b, View.ALPHA));
        }
        if (hVar.j("scale")) {
            arrayList.add(hVar.f("scale", this.f9795b, View.SCALE_Y));
            arrayList.add(hVar.f("scale", this.f9795b, View.SCALE_X));
        }
        if (hVar.j("width")) {
            arrayList.add(hVar.f("width", this.f9795b, ExtendedFloatingActionButton.WIDTH));
        }
        if (hVar.j("height")) {
            arrayList.add(hVar.f("height", this.f9795b, ExtendedFloatingActionButton.HEIGHT));
        }
        if (hVar.j("paddingStart")) {
            arrayList.add(hVar.f("paddingStart", this.f9795b, ExtendedFloatingActionButton.PADDING_START));
        }
        if (hVar.j("paddingEnd")) {
            arrayList.add(hVar.f("paddingEnd", this.f9795b, ExtendedFloatingActionButton.PADDING_END));
        }
        if (hVar.j("labelOpacity")) {
            arrayList.add(hVar.f("labelOpacity", this.f9795b, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        l5.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final h o() {
        h hVar = this.f9799f;
        if (hVar != null) {
            return hVar;
        }
        if (this.f9798e == null) {
            this.f9798e = h.d(this.f9794a, b());
        }
        return (h) g.g(this.f9798e);
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void onAnimationStart(Animator animator) {
        this.f9797d.c(animator);
    }
}
