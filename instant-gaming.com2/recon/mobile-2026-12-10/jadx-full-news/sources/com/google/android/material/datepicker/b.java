package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f9662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f9663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final a f9664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final a f9665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final a f9666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final a f9667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final a f9668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Paint f9669h;

    b(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(u5.b.f(context, k5.c.H, MaterialCalendar.class.getCanonicalName()), k5.m.f14712h5);
        this.f9662a = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14756l5, 0));
        this.f9668g = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14734j5, 0));
        this.f9663b = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14745k5, 0));
        this.f9664c = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14767m5, 0));
        ColorStateList colorStateListA = u5.c.a(context, typedArrayObtainStyledAttributes, k5.m.f14778n5);
        this.f9665d = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14800p5, 0));
        this.f9666e = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14789o5, 0));
        this.f9667f = a.a(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14811q5, 0));
        Paint paint = new Paint();
        this.f9669h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
