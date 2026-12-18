package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f9676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f9677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final a f9678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final a f9679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final a f9680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final a f9681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final a f9682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Paint f9683h;

    b(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(u5.b.f(context, k5.c.H, MaterialCalendar.class.getCanonicalName()), k5.m.f14729h5);
        this.f9676a = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14773l5, 0));
        this.f9682g = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14751j5, 0));
        this.f9677b = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14762k5, 0));
        this.f9678c = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14784m5, 0));
        ColorStateList colorStateListA = u5.c.a(context, typedArrayObtainStyledAttributes, k5.m.f14795n5);
        this.f9679d = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14817p5, 0));
        this.f9680e = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14806o5, 0));
        this.f9681f = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14828q5, 0));
        Paint paint = new Paint();
        this.f9683h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
