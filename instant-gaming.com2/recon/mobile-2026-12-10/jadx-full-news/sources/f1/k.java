package f1;

import android.util.AndroidRuntimeException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends h {
    private l B;
    private float C;
    private boolean D;

    public k(Object obj, i iVar) {
        super(obj, iVar);
        this.B = null;
        this.C = Float.MAX_VALUE;
        this.D = false;
    }

    private void r() {
        l lVar = this.B;
        if (lVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dB = lVar.b();
        if (dB > this.f13272g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dB < this.f13273h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // f1.h
    public void l() {
        r();
        this.B.i(e());
        super.l();
    }

    @Override // f1.h
    boolean n(long j10) {
        if (this.D) {
            float f10 = this.C;
            if (f10 != Float.MAX_VALUE) {
                this.B.g(f10);
                this.C = Float.MAX_VALUE;
            }
            this.f13267b = this.B.b();
            this.f13266a = 0.0f;
            this.D = false;
            return true;
        }
        if (this.C != Float.MAX_VALUE) {
            long j11 = j10 / 2;
            h.o oVarJ = this.B.j(this.f13267b, this.f13266a, j11);
            this.B.g(this.C);
            this.C = Float.MAX_VALUE;
            h.o oVarJ2 = this.B.j(oVarJ.f13279a, oVarJ.f13280b, j11);
            this.f13267b = oVarJ2.f13279a;
            this.f13266a = oVarJ2.f13280b;
        } else {
            h.o oVarJ3 = this.B.j(this.f13267b, this.f13266a, j10);
            this.f13267b = oVarJ3.f13279a;
            this.f13266a = oVarJ3.f13280b;
        }
        float fMax = Math.max(this.f13267b, this.f13273h);
        this.f13267b = fMax;
        float fMin = Math.min(fMax, this.f13272g);
        this.f13267b = fMin;
        if (!q(fMin, this.f13266a)) {
            return false;
        }
        this.f13267b = this.B.b();
        this.f13266a = 0.0f;
        return true;
    }

    public void o(float f10) {
        if (f()) {
            this.C = f10;
            return;
        }
        if (this.B == null) {
            this.B = new l(f10);
        }
        this.B.g(f10);
        l();
    }

    public boolean p() {
        return this.B.f13283b > 0.0d;
    }

    boolean q(float f10, float f11) {
        return this.B.e(f10, f11);
    }

    public k s(l lVar) {
        this.B = lVar;
        return this;
    }

    public void t() {
        if (!p()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!c().j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f13271f) {
            this.D = true;
        }
    }

    @Override // f1.h
    void k(float f10) {
    }
}
