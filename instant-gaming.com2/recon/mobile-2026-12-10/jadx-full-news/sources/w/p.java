package w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f17889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f17890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f17891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f17892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f17893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f17894f;

    public void a(float f10, float f11, int i10, int i11, float[] fArr) {
        float f12 = fArr[0];
        float f13 = fArr[1];
        float f14 = (f10 - 0.5f) * 2.0f;
        float f15 = (f11 - 0.5f) * 2.0f;
        float f16 = f12 + this.f17891c;
        float f17 = f13 + this.f17892d;
        float f18 = f16 + (this.f17889a * f14);
        float f19 = f17 + (this.f17890b * f15);
        float radians = (float) Math.toRadians(this.f17894f);
        float radians2 = (float) Math.toRadians(this.f17893e);
        double d10 = radians;
        double d11 = i11 * f15;
        float fSin = f18 + (((float) ((((double) ((-i10) * f14)) * Math.sin(d10)) - (Math.cos(d10) * d11))) * radians2);
        float fCos = f19 + (radians2 * ((float) ((((double) (i10 * f14)) * Math.cos(d10)) - (d11 * Math.sin(d10)))));
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    public void b() {
        this.f17893e = 0.0f;
        this.f17892d = 0.0f;
        this.f17891c = 0.0f;
        this.f17890b = 0.0f;
        this.f17889a = 0.0f;
    }

    public void c(e eVar, float f10) {
        if (eVar != null) {
            this.f17893e = eVar.b(f10);
        }
    }

    public void d(j jVar, float f10) {
        if (jVar != null) {
            this.f17893e = jVar.b(f10);
            this.f17894f = jVar.a(f10);
        }
    }

    public void e(e eVar, e eVar2, float f10) {
        if (eVar != null) {
            this.f17889a = eVar.b(f10);
        }
        if (eVar2 != null) {
            this.f17890b = eVar2.b(f10);
        }
    }

    public void f(j jVar, j jVar2, float f10) {
        if (jVar != null) {
            this.f17889a = jVar.b(f10);
        }
        if (jVar2 != null) {
            this.f17890b = jVar2.b(f10);
        }
    }

    public void g(e eVar, e eVar2, float f10) {
        if (eVar != null) {
            this.f17891c = eVar.b(f10);
        }
        if (eVar2 != null) {
            this.f17892d = eVar2.b(f10);
        }
    }

    public void h(j jVar, j jVar2, float f10) {
        if (jVar != null) {
            this.f17891c = jVar.b(f10);
        }
        if (jVar2 != null) {
            this.f17892d = jVar2.b(f10);
        }
    }
}
