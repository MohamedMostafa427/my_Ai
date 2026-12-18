package w;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f17904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f17905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f17906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f17907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f17908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f17909f;

    public void a(float f10, float f11, int i10, int i11, float[] fArr) {
        float f12 = fArr[0];
        float f13 = fArr[1];
        float f14 = (f10 - 0.5f) * 2.0f;
        float f15 = (f11 - 0.5f) * 2.0f;
        float f16 = f12 + this.f17906c;
        float f17 = f13 + this.f17907d;
        float f18 = f16 + (this.f17904a * f14);
        float f19 = f17 + (this.f17905b * f15);
        float radians = (float) Math.toRadians(this.f17909f);
        float radians2 = (float) Math.toRadians(this.f17908e);
        double d10 = radians;
        double d11 = i11 * f15;
        float fSin = f18 + (((float) ((((double) ((-i10) * f14)) * Math.sin(d10)) - (Math.cos(d10) * d11))) * radians2);
        float fCos = f19 + (radians2 * ((float) ((((double) (i10 * f14)) * Math.cos(d10)) - (d11 * Math.sin(d10)))));
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    public void b() {
        this.f17908e = 0.0f;
        this.f17907d = 0.0f;
        this.f17906c = 0.0f;
        this.f17905b = 0.0f;
        this.f17904a = 0.0f;
    }

    public void c(e eVar, float f10) {
        if (eVar != null) {
            this.f17908e = eVar.b(f10);
        }
    }

    public void d(j jVar, float f10) {
        if (jVar != null) {
            this.f17908e = jVar.b(f10);
            this.f17909f = jVar.a(f10);
        }
    }

    public void e(e eVar, e eVar2, float f10) {
        if (eVar != null) {
            this.f17904a = eVar.b(f10);
        }
        if (eVar2 != null) {
            this.f17905b = eVar2.b(f10);
        }
    }

    public void f(j jVar, j jVar2, float f10) {
        if (jVar != null) {
            this.f17904a = jVar.b(f10);
        }
        if (jVar2 != null) {
            this.f17905b = jVar2.b(f10);
        }
    }

    public void g(e eVar, e eVar2, float f10) {
        if (eVar != null) {
            this.f17906c = eVar.b(f10);
        }
        if (eVar2 != null) {
            this.f17907d = eVar2.b(f10);
        }
    }

    public void h(j jVar, j jVar2, float f10) {
        if (jVar != null) {
            this.f17906c = jVar.b(f10);
        }
        if (jVar2 != null) {
            this.f17907d = jVar2.b(f10);
        }
    }
}
