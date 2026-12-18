package com.ortiz.touchview;

import android.widget.ImageView;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f13023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f13024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f13025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView.ScaleType f13026d;

    public e(float f10, float f11, float f12, ImageView.ScaleType scaleType) {
        this.f13023a = f10;
        this.f13024b = f11;
        this.f13025c = f12;
        this.f13026d = scaleType;
    }

    public final float a() {
        return this.f13024b;
    }

    public final float b() {
        return this.f13025c;
    }

    public final float c() {
        return this.f13023a;
    }

    public final ImageView.ScaleType d() {
        return this.f13026d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return j.a(Float.valueOf(this.f13023a), Float.valueOf(eVar.f13023a)) && j.a(Float.valueOf(this.f13024b), Float.valueOf(eVar.f13024b)) && j.a(Float.valueOf(this.f13025c), Float.valueOf(eVar.f13025c)) && this.f13026d == eVar.f13026d;
    }

    public int hashCode() {
        int iHashCode = ((((Float.hashCode(this.f13023a) * 31) + Float.hashCode(this.f13024b)) * 31) + Float.hashCode(this.f13025c)) * 31;
        ImageView.ScaleType scaleType = this.f13026d;
        return iHashCode + (scaleType == null ? 0 : scaleType.hashCode());
    }

    public String toString() {
        return "ZoomVariables(scale=" + this.f13023a + ", focusX=" + this.f13024b + ", focusY=" + this.f13025c + ", scaleType=" + this.f13026d + ')';
    }
}
