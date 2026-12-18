package com.ortiz.touchview;

import android.widget.ImageView;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f13006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f13007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f13008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView.ScaleType f13009d;

    public e(float f10, float f11, float f12, ImageView.ScaleType scaleType) {
        this.f13006a = f10;
        this.f13007b = f11;
        this.f13008c = f12;
        this.f13009d = scaleType;
    }

    public final float a() {
        return this.f13007b;
    }

    public final float b() {
        return this.f13008c;
    }

    public final float c() {
        return this.f13006a;
    }

    public final ImageView.ScaleType d() {
        return this.f13009d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return k.a(Float.valueOf(this.f13006a), Float.valueOf(eVar.f13006a)) && k.a(Float.valueOf(this.f13007b), Float.valueOf(eVar.f13007b)) && k.a(Float.valueOf(this.f13008c), Float.valueOf(eVar.f13008c)) && this.f13009d == eVar.f13009d;
    }

    public int hashCode() {
        int iHashCode = ((((Float.hashCode(this.f13006a) * 31) + Float.hashCode(this.f13007b)) * 31) + Float.hashCode(this.f13008c)) * 31;
        ImageView.ScaleType scaleType = this.f13009d;
        return iHashCode + (scaleType == null ? 0 : scaleType.hashCode());
    }

    public String toString() {
        return "ZoomVariables(scale=" + this.f13006a + ", focusX=" + this.f13007b + ", focusY=" + this.f13008c + ", scaleType=" + this.f13009d + ')';
    }
}
