package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface c extends com.google.android.material.circularreveal.b.a {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b implements TypeEvaluator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TypeEvaluator f9573b = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f9574a = new e();

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e evaluate(float f10, e eVar, e eVar2) {
            this.f9574a.b(s5.a.f(eVar.f9577a, eVar2.f9577a, f10), s5.a.f(eVar.f9578b, eVar2.f9578b, f10), s5.a.f(eVar.f9579c, eVar2.f9579c, f10));
            return this.f9574a;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.circularreveal.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class C0127c extends Property {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property f9575a = new C0127c("circularReveal");

        private C0127c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e get(c cVar) {
            return cVar.getRevealInfo();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(c cVar, e eVar) {
            cVar.setRevealInfo(eVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class d extends Property {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property f9576a = new d("circularRevealScrimColor");

        private d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(c cVar) {
            return Integer.valueOf(cVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(c cVar, Integer num) {
            cVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f9577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f9578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f9579c;

        public boolean a() {
            return this.f9579c == Float.MAX_VALUE;
        }

        public void b(float f10, float f11, float f12) {
            this.f9577a = f10;
            this.f9578b = f11;
            this.f9579c = f12;
        }

        public void c(e eVar) {
            b(eVar.f9577a, eVar.f9578b, eVar.f9579c);
        }

        private e() {
        }

        public e(float f10, float f11, float f12) {
            this.f9577a = f10;
            this.f9578b = f11;
            this.f9579c = f12;
        }

        public e(e eVar) {
            this(eVar.f9577a, eVar.f9578b, eVar.f9579c);
        }
    }

    void buildCircularRevealCache();

    void destroyCircularRevealCache();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i10);

    void setRevealInfo(e eVar);
}
