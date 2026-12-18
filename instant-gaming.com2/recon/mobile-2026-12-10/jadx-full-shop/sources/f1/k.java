package f1;

import android.util.AndroidRuntimeException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        if (dB > this.f13289g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dB < this.f13290h) {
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
            this.f13284b = this.B.b();
            this.f13283a = 0.0f;
            this.D = false;
            return true;
        }
        if (this.C != Float.MAX_VALUE) {
            long j11 = j10 / 2;
            h.o oVarJ = this.B.j(this.f13284b, this.f13283a, j11);
            this.B.g(this.C);
            this.C = Float.MAX_VALUE;
            h.o oVarJ2 = this.B.j(oVarJ.f13296a, oVarJ.f13297b, j11);
            this.f13284b = oVarJ2.f13296a;
            this.f13283a = oVarJ2.f13297b;
        } else {
            h.o oVarJ3 = this.B.j(this.f13284b, this.f13283a, j10);
            this.f13284b = oVarJ3.f13296a;
            this.f13283a = oVarJ3.f13297b;
        }
        float fMax = Math.max(this.f13284b, this.f13290h);
        this.f13284b = fMax;
        float fMin = Math.min(fMax, this.f13289g);
        this.f13284b = fMin;
        if (!q(fMin, this.f13283a)) {
            return false;
        }
        this.f13284b = this.B.b();
        this.f13283a = 0.0f;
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
        return this.B.f13300b > 0.0d;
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
        if (this.f13288f) {
            this.D = true;
        }
    }

    @Override // f1.h
    void k(float f10) {
    }
}
