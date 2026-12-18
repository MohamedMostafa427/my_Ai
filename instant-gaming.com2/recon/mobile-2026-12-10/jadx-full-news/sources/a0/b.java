package a0;

import androidx.constraintlayout.motion.widget.n;
import w.k;
import w.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w.n f83a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f84b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f85c;

    public b() {
        w.n nVar = new w.n();
        this.f83a = nVar;
        this.f85c = nVar;
    }

    @Override // androidx.constraintlayout.motion.widget.n
    public float a() {
        return this.f85c.b();
    }

    public void b(float f10, float f11, float f12, float f13, float f14, float f15) {
        w.n nVar = this.f83a;
        this.f85c = nVar;
        nVar.d(f10, f11, f12, f13, f14, f15);
    }

    public boolean c() {
        return this.f85c.a();
    }

    public void d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        if (this.f84b == null) {
            this.f84b = new k();
        }
        k kVar = this.f84b;
        this.f85c = kVar;
        kVar.d(f10, f11, f12, f13, f14, f15, f16, i10);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        return this.f85c.getInterpolation(f10);
    }
}
