package a0;

import androidx.constraintlayout.motion.widget.n;
import w.k;
import w.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w.n f79a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f80b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f81c;

    public b() {
        w.n nVar = new w.n();
        this.f79a = nVar;
        this.f81c = nVar;
    }

    @Override // androidx.constraintlayout.motion.widget.n
    public float a() {
        return this.f81c.b();
    }

    public void b(float f10, float f11, float f12, float f13, float f14, float f15) {
        w.n nVar = this.f79a;
        this.f81c = nVar;
        nVar.d(f10, f11, f12, f13, f14, f15);
    }

    public boolean c() {
        return this.f81c.a();
    }

    public void d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        if (this.f80b == null) {
            this.f80b = new k();
        }
        k kVar = this.f80b;
        this.f81c = kVar;
        kVar.d(f10, f11, f12, f13, f14, f15, f16, i10);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        return this.f81c.getInterpolation(f10);
    }
}
