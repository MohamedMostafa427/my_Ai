package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class t extends k {
    int S;
    ArrayList Q = new ArrayList();
    private boolean R = true;
    boolean T = false;
    private int U = 0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f5073a;

        a(k kVar) {
            this.f5073a = kVar;
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
            this.f5073a.c0();
            kVar.Y(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        t f5075a;

        b(t tVar) {
            this.f5075a = tVar;
        }

        @Override // androidx.transition.q, androidx.transition.k.g
        public void a(k kVar) {
            t tVar = this.f5075a;
            if (tVar.T) {
                return;
            }
            tVar.j0();
            this.f5075a.T = true;
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
            t tVar = this.f5075a;
            int i10 = tVar.S - 1;
            tVar.S = i10;
            if (i10 == 0) {
                tVar.T = false;
                tVar.r();
            }
            kVar.Y(this);
        }
    }

    private void o0(k kVar) {
        this.Q.add(kVar);
        kVar.f5030v = this;
    }

    private void x0() {
        b bVar = new b(this);
        ArrayList arrayList = this.Q;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((k) obj).d(bVar);
        }
        this.S = this.Q.size();
    }

    @Override // androidx.transition.k
    public void W(View view) {
        super.W(view);
        int size = this.Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((k) this.Q.get(i10)).W(view);
        }
    }

    @Override // androidx.transition.k
    public void a0(View view) {
        super.a0(view);
        int size = this.Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((k) this.Q.get(i10)).a0(view);
        }
    }

    @Override // androidx.transition.k
    protected void c0() {
        if (this.Q.isEmpty()) {
            j0();
            r();
            return;
        }
        x0();
        int i10 = 0;
        if (this.R) {
            ArrayList arrayList = this.Q;
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((k) obj).c0();
            }
            return;
        }
        for (int i11 = 1; i11 < this.Q.size(); i11++) {
            ((k) this.Q.get(i11 - 1)).d(new a((k) this.Q.get(i11)));
        }
        k kVar = (k) this.Q.get(0);
        if (kVar != null) {
            kVar.c0();
        }
    }

    @Override // androidx.transition.k
    protected void cancel() {
        super.cancel();
        int size = this.Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((k) this.Q.get(i10)).cancel();
        }
    }

    @Override // androidx.transition.k
    public void e0(k.f fVar) {
        super.e0(fVar);
        this.U |= 8;
        int size = this.Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((k) this.Q.get(i10)).e0(fVar);
        }
    }

    @Override // androidx.transition.k
    public void g0(g gVar) {
        super.g0(gVar);
        this.U |= 4;
        if (this.Q != null) {
            for (int i10 = 0; i10 < this.Q.size(); i10++) {
                ((k) this.Q.get(i10)).g0(gVar);
            }
        }
    }

    @Override // androidx.transition.k
    public void h0(s sVar) {
        super.h0(sVar);
        this.U |= 2;
        int size = this.Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((k) this.Q.get(i10)).h0(sVar);
        }
    }

    @Override // androidx.transition.k
    public void i(v vVar) {
        if (N(vVar.f5078b)) {
            ArrayList arrayList = this.Q;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                k kVar = (k) obj;
                if (kVar.N(vVar.f5078b)) {
                    kVar.i(vVar);
                    vVar.f5079c.add(kVar);
                }
            }
        }
    }

    @Override // androidx.transition.k
    void k(v vVar) {
        super.k(vVar);
        int size = this.Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((k) this.Q.get(i10)).k(vVar);
        }
    }

    @Override // androidx.transition.k
    String k0(String str) {
        String strK0 = super.k0(str);
        for (int i10 = 0; i10 < this.Q.size(); i10++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strK0);
            sb.append("\n");
            sb.append(((k) this.Q.get(i10)).k0(str + "  "));
            strK0 = sb.toString();
        }
        return strK0;
    }

    @Override // androidx.transition.k
    public void l(v vVar) {
        if (N(vVar.f5078b)) {
            ArrayList arrayList = this.Q;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                k kVar = (k) obj;
                if (kVar.N(vVar.f5078b)) {
                    kVar.l(vVar);
                    vVar.f5079c.add(kVar);
                }
            }
        }
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public t d(k.g gVar) {
        return (t) super.d(gVar);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public t e(View view) {
        for (int i10 = 0; i10 < this.Q.size(); i10++) {
            ((k) this.Q.get(i10)).e(view);
        }
        return (t) super.e(view);
    }

    public t n0(k kVar) {
        o0(kVar);
        long j10 = this.f5015e;
        if (j10 >= 0) {
            kVar.d0(j10);
        }
        if ((this.U & 1) != 0) {
            kVar.f0(y());
        }
        if ((this.U & 2) != 0) {
            C();
            kVar.h0(null);
        }
        if ((this.U & 4) != 0) {
            kVar.g0(B());
        }
        if ((this.U & 8) != 0) {
            kVar.e0(x());
        }
        return this;
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public k clone() {
        t tVar = (t) super.clone();
        tVar.Q = new ArrayList();
        int size = this.Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            tVar.o0(((k) this.Q.get(i10)).clone());
        }
        return tVar;
    }

    public k p0(int i10) {
        if (i10 < 0 || i10 >= this.Q.size()) {
            return null;
        }
        return (k) this.Q.get(i10);
    }

    @Override // androidx.transition.k
    void q(ViewGroup viewGroup, w wVar, w wVar2, ArrayList arrayList, ArrayList arrayList2) {
        long jF = F();
        int size = this.Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = (k) this.Q.get(i10);
            if (jF > 0 && (this.R || i10 == 0)) {
                long jF2 = kVar.F();
                if (jF2 > 0) {
                    kVar.i0(jF2 + jF);
                } else {
                    kVar.i0(jF);
                }
            }
            kVar.q(viewGroup, wVar, wVar2, arrayList, arrayList2);
        }
    }

    public int q0() {
        return this.Q.size();
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public t Y(k.g gVar) {
        return (t) super.Y(gVar);
    }

    @Override // androidx.transition.k
    public k s(View view, boolean z10) {
        for (int i10 = 0; i10 < this.Q.size(); i10++) {
            ((k) this.Q.get(i10)).s(view, z10);
        }
        return super.s(view, z10);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public t Z(View view) {
        for (int i10 = 0; i10 < this.Q.size(); i10++) {
            ((k) this.Q.get(i10)).Z(view);
        }
        return (t) super.Z(view);
    }

    @Override // androidx.transition.k
    public k t(Class cls, boolean z10) {
        for (int i10 = 0; i10 < this.Q.size(); i10++) {
            ((k) this.Q.get(i10)).t(cls, z10);
        }
        return super.t(cls, z10);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public t d0(long j10) {
        ArrayList arrayList;
        super.d0(j10);
        if (this.f5015e >= 0 && (arrayList = this.Q) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((k) this.Q.get(i10)).d0(j10);
            }
        }
        return this;
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public t f0(TimeInterpolator timeInterpolator) {
        this.U |= 1;
        ArrayList arrayList = this.Q;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((k) this.Q.get(i10)).f0(timeInterpolator);
            }
        }
        return (t) super.f0(timeInterpolator);
    }

    public t v0(int i10) {
        if (i10 == 0) {
            this.R = true;
            return this;
        }
        if (i10 == 1) {
            this.R = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
    }

    @Override // androidx.transition.k
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public t i0(long j10) {
        return (t) super.i0(j10);
    }
}
