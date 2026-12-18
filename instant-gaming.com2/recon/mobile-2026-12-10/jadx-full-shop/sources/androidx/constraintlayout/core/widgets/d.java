package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d extends y.c {
    private int Y0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    int f1718c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    int f1719d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    int f1720e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    int f1721f1;
    androidx.constraintlayout.core.widgets.analyzer.b W0 = new androidx.constraintlayout.core.widgets.analyzer.b(this);
    public androidx.constraintlayout.core.widgets.analyzer.d X0 = new androidx.constraintlayout.core.widgets.analyzer.d(this);
    protected androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0026b Z0 = null;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private boolean f1716a1 = false;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected androidx.constraintlayout.core.d f1717b1 = new androidx.constraintlayout.core.d();

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f1722g1 = 0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public int f1723h1 = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    c[] f1724i1 = new c[4];

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    c[] f1725j1 = new c[4];

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public boolean f1726k1 = false;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public boolean f1727l1 = false;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public boolean f1728m1 = false;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public int f1729n1 = 0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public int f1730o1 = 0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f1731p1 = 257;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public boolean f1732q1 = false;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private boolean f1733r1 = false;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private boolean f1734s1 = false;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    int f1735t1 = 0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private WeakReference f1736u1 = null;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private WeakReference f1737v1 = null;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private WeakReference f1738w1 = null;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private WeakReference f1739x1 = null;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    HashSet f1740y1 = new HashSet();

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.b.a f1741z1 = new androidx.constraintlayout.core.widgets.analyzer.b.a();

    private void C1(ConstraintWidget constraintWidget) {
        int i10 = this.f1722g1 + 1;
        c[] cVarArr = this.f1725j1;
        if (i10 >= cVarArr.length) {
            this.f1725j1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f1725j1[this.f1722g1] = new c(constraintWidget, 0, V1());
        this.f1722g1++;
    }

    private void F1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f1717b1.h(solverVariable, this.f1717b1.q(constraintAnchor), 0, 5);
    }

    private void G1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f1717b1.h(this.f1717b1.q(constraintAnchor), solverVariable, 0, 5);
    }

    private void H1(ConstraintWidget constraintWidget) {
        int i10 = this.f1723h1 + 1;
        c[] cVarArr = this.f1724i1;
        if (i10 >= cVarArr.length) {
            this.f1724i1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f1724i1[this.f1723h1] = new c(constraintWidget, 1, V1());
        this.f1723h1++;
    }

    public static boolean Y1(int i10, ConstraintWidget constraintWidget, androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0026b interfaceC0026b, androidx.constraintlayout.core.widgets.analyzer.b.a aVar, int i11) {
        int i12;
        int i13;
        if (interfaceC0026b == null) {
            return false;
        }
        if (constraintWidget.X() == 8 || (constraintWidget instanceof f) || (constraintWidget instanceof a)) {
            aVar.f1660e = 0;
            aVar.f1661f = 0;
            return false;
        }
        aVar.f1656a = constraintWidget.C();
        aVar.f1657b = constraintWidget.V();
        aVar.f1658c = constraintWidget.Y();
        aVar.f1659d = constraintWidget.z();
        aVar.f1664i = false;
        aVar.f1665j = i11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f1656a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z10 = dimensionBehaviour == dimensionBehaviour2;
        boolean z11 = aVar.f1657b == dimensionBehaviour2;
        boolean z12 = z10 && constraintWidget.f1565f0 > 0.0f;
        boolean z13 = z11 && constraintWidget.f1565f0 > 0.0f;
        if (z10 && constraintWidget.c0(0) && constraintWidget.f1598w == 0 && !z12) {
            aVar.f1656a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z11 && constraintWidget.f1600x == 0) {
                aVar.f1656a = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z10 = false;
        }
        if (z11 && constraintWidget.c0(1) && constraintWidget.f1600x == 0 && !z13) {
            aVar.f1657b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z10 && constraintWidget.f1598w == 0) {
                aVar.f1657b = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z11 = false;
        }
        if (constraintWidget.p0()) {
            aVar.f1656a = ConstraintWidget.DimensionBehaviour.FIXED;
            z10 = false;
        }
        if (constraintWidget.q0()) {
            aVar.f1657b = ConstraintWidget.DimensionBehaviour.FIXED;
            z11 = false;
        }
        if (z12) {
            if (constraintWidget.f1602y[0] == 4) {
                aVar.f1656a = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z11) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = aVar.f1657b;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour3 == dimensionBehaviour4) {
                    i13 = aVar.f1659d;
                } else {
                    aVar.f1656a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    interfaceC0026b.b(constraintWidget, aVar);
                    i13 = aVar.f1661f;
                }
                aVar.f1656a = dimensionBehaviour4;
                aVar.f1658c = (int) (constraintWidget.x() * i13);
            }
        }
        if (z13) {
            if (constraintWidget.f1602y[1] == 4) {
                aVar.f1657b = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z10) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = aVar.f1656a;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour5 == dimensionBehaviour6) {
                    i12 = aVar.f1658c;
                } else {
                    aVar.f1657b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    interfaceC0026b.b(constraintWidget, aVar);
                    i12 = aVar.f1660e;
                }
                aVar.f1657b = dimensionBehaviour6;
                if (constraintWidget.y() == -1) {
                    aVar.f1659d = (int) (i12 / constraintWidget.x());
                } else {
                    aVar.f1659d = (int) (constraintWidget.x() * i12);
                }
            }
        }
        interfaceC0026b.b(constraintWidget, aVar);
        constraintWidget.p1(aVar.f1660e);
        constraintWidget.Q0(aVar.f1661f);
        constraintWidget.P0(aVar.f1663h);
        constraintWidget.F0(aVar.f1662g);
        aVar.f1665j = androidx.constraintlayout.core.widgets.analyzer.b.a.f1653k;
        return aVar.f1664i;
    }

    private void a2() {
        this.f1722g1 = 0;
        this.f1723h1 = 0;
    }

    void A1(ConstraintWidget constraintWidget, int i10) {
        if (i10 == 0) {
            C1(constraintWidget);
        } else if (i10 == 1) {
            H1(constraintWidget);
        }
    }

    public boolean B1(androidx.constraintlayout.core.d dVar) {
        d dVar2;
        androidx.constraintlayout.core.d dVar3;
        boolean zZ1 = Z1(64);
        g(dVar, zZ1);
        int size = this.V0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.V0.get(i10);
            constraintWidget.X0(0, false);
            constraintWidget.X0(1, false);
            if (constraintWidget instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) this.V0.get(i11);
                if (constraintWidget2 instanceof a) {
                    ((a) constraintWidget2).D1();
                }
            }
        }
        this.f1740y1.clear();
        for (int i12 = 0; i12 < size; i12++) {
            ConstraintWidget constraintWidget3 = (ConstraintWidget) this.V0.get(i12);
            if (constraintWidget3.f()) {
                if (constraintWidget3 instanceof i) {
                    this.f1740y1.add(constraintWidget3);
                } else {
                    constraintWidget3.g(dVar, zZ1);
                }
            }
        }
        while (this.f1740y1.size() > 0) {
            int size2 = this.f1740y1.size();
            Iterator it = this.f1740y1.iterator();
            while (it.hasNext()) {
                i iVar = (i) ((ConstraintWidget) it.next());
                if (iVar.A1(this.f1740y1)) {
                    iVar.g(dVar, zZ1);
                    this.f1740y1.remove(iVar);
                    break;
                }
            }
            if (size2 == this.f1740y1.size()) {
                Iterator it2 = this.f1740y1.iterator();
                while (it2.hasNext()) {
                    ((ConstraintWidget) it2.next()).g(dVar, zZ1);
                }
                this.f1740y1.clear();
            }
        }
        if (androidx.constraintlayout.core.d.f1484s) {
            HashSet<ConstraintWidget> hashSet = new HashSet();
            for (int i13 = 0; i13 < size; i13++) {
                ConstraintWidget constraintWidget4 = (ConstraintWidget) this.V0.get(i13);
                if (!constraintWidget4.f()) {
                    hashSet.add(constraintWidget4);
                }
            }
            dVar2 = this;
            dVar3 = dVar;
            dVar2.e(this, dVar3, hashSet, C() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            for (ConstraintWidget constraintWidget5 : hashSet) {
                g.a(this, dVar3, constraintWidget5);
                constraintWidget5.g(dVar3, zZ1);
            }
        } else {
            dVar2 = this;
            dVar3 = dVar;
            for (int i14 = 0; i14 < size; i14++) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) dVar2.V0.get(i14);
                if (constraintWidget6 instanceof d) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget6.f1557b0;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget6.g(dVar3, zZ1);
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.U0(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.l1(dimensionBehaviour2);
                    }
                } else {
                    g.a(this, dVar3, constraintWidget6);
                    if (!constraintWidget6.f()) {
                        constraintWidget6.g(dVar3, zZ1);
                    }
                }
            }
        }
        if (dVar2.f1722g1 > 0) {
            b.b(this, dVar3, null, 0);
        }
        if (dVar2.f1723h1 > 0) {
            b.b(this, dVar3, null, 1);
        }
        return true;
    }

    public void D1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f1739x1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > ((ConstraintAnchor) this.f1739x1.get()).e()) {
            this.f1739x1 = new WeakReference(constraintAnchor);
        }
    }

    public void E1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f1737v1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > ((ConstraintAnchor) this.f1737v1.get()).e()) {
            this.f1737v1 = new WeakReference(constraintAnchor);
        }
    }

    void I1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f1738w1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > ((ConstraintAnchor) this.f1738w1.get()).e()) {
            this.f1738w1 = new WeakReference(constraintAnchor);
        }
    }

    void J1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f1736u1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > ((ConstraintAnchor) this.f1736u1.get()).e()) {
            this.f1736u1 = new WeakReference(constraintAnchor);
        }
    }

    public boolean K1(boolean z10) {
        return this.X0.f(z10);
    }

    public boolean L1(boolean z10) {
        return this.X0.g(z10);
    }

    public boolean M1(boolean z10, int i10) {
        return this.X0.h(z10, i10);
    }

    public void N1(v.a aVar) {
        this.f1717b1.v(aVar);
    }

    public androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0026b O1() {
        return this.Z0;
    }

    public int P1() {
        return this.f1731p1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void Q(StringBuilder sb) {
        sb.append(this.f1582o + ":{\n");
        sb.append("  actualWidth:" + this.f1561d0);
        sb.append("\n");
        sb.append("  actualHeight:" + this.f1563e0);
        sb.append("\n");
        ArrayList arrayListW1 = w1();
        int size = arrayListW1.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListW1.get(i10);
            i10++;
            ((ConstraintWidget) obj).Q(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    public androidx.constraintlayout.core.d Q1() {
        return this.f1717b1;
    }

    public boolean R1() {
        return false;
    }

    public void S1() {
        this.X0.j();
    }

    public void T1() {
        this.X0.k();
    }

    public boolean U1() {
        return this.f1734s1;
    }

    public boolean V1() {
        return this.f1716a1;
    }

    public boolean W1() {
        return this.f1733r1;
    }

    public long X1(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f1718c1 = i17;
        this.f1719d1 = i18;
        return this.W0.d(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    public boolean Z1(int i10) {
        return (this.f1731p1 & i10) == i10;
    }

    public void b2(androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0026b interfaceC0026b) {
        this.Z0 = interfaceC0026b;
        this.X0.n(interfaceC0026b);
    }

    public void c2(int i10) {
        this.f1731p1 = i10;
        androidx.constraintlayout.core.d.f1484s = Z1(UserVerificationMethods.USER_VERIFY_NONE);
    }

    public void d2(int i10) {
        this.Y0 = i10;
    }

    public void e2(boolean z10) {
        this.f1716a1 = z10;
    }

    public boolean f2(androidx.constraintlayout.core.d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean zZ1 = Z1(64);
        v1(dVar, zZ1);
        int size = this.V0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.V0.get(i10);
            constraintWidget.v1(dVar, zZ1);
            if (constraintWidget.e0()) {
                z10 = true;
            }
        }
        return z10;
    }

    public void g2() {
        this.W0.e(this);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void u1(boolean z10, boolean z11) {
        super.u1(z10, z11);
        int size = this.V0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((ConstraintWidget) this.V0.get(i10)).u1(z10, z11);
        }
    }

    @Override // y.c, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void v0() {
        this.f1717b1.E();
        this.f1718c1 = 0;
        this.f1720e1 = 0;
        this.f1719d1 = 0;
        this.f1721f1 = 0;
        this.f1732q1 = false;
        super.v0();
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0214  */
    /* JADX WARN: Code duplicated, block: B:122:0x021d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0226 A[LOOP:5: B:123:0x0224->B:124:0x0226, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:157:0x0308  */
    /* JADX WARN: Code duplicated, block: B:164:0x0329 A[PHI: r13 r19
      0x0329: PHI (r13v9 ??) = (r13v8 ??), (r13v11 ??), (r13v11 ??), (r13v11 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]
      0x0329: PHI (r19v4 ??) = (r19v3 ??), (r19v6 ??), (r19v6 ??), (r19v6 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:166:0x032d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0330  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // y.c
    public void x1() {
        int i10;
        int i11;
        boolean z10;
        int i12;
        ?? r18;
        char c10;
        ?? B1;
        int i13;
        ?? F2;
        ?? r19;
        int iMax;
        ?? r110;
        ?? r13;
        int iMax2;
        ?? r111;
        ?? r14;
        int i14;
        ?? r112;
        ?? r15;
        ?? r16;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ?? r10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        int i15 = 0;
        this.f1569h0 = 0;
        this.f1571i0 = 0;
        this.f1733r1 = false;
        this.f1734s1 = false;
        int size = this.V0.size();
        int iMax3 = Math.max(0, Y());
        int iMax4 = Math.max(0, z());
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.f1557b0;
        boolean z11 = true;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dimensionBehaviourArr[1];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
        if (this.Y0 == 0 && g.b(this.f1731p1, 1)) {
            androidx.constraintlayout.core.widgets.analyzer.f.h(this, O1());
            for (int i16 = 0; i16 < size; i16++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) this.V0.get(i16);
                if (constraintWidget.o0() && !(constraintWidget instanceof f) && !(constraintWidget instanceof a) && !(constraintWidget instanceof i) && !constraintWidget.n0()) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourW = constraintWidget.w(0);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourW2 = constraintWidget.w(1);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviourW != dimensionBehaviour6 || constraintWidget.f1598w == 1 || dimensionBehaviourW2 != dimensionBehaviour6 || constraintWidget.f1600x == 1) {
                        Y1(0, constraintWidget, this.Z0, new androidx.constraintlayout.core.widgets.analyzer.b.a(), androidx.constraintlayout.core.widgets.analyzer.b.a.f1653k);
                    }
                }
            }
        }
        char c11 = 2;
        if (size <= 2 || !((dimensionBehaviour5 == (dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour4 == dimensionBehaviour3) && g.b(this.f1731p1, 1024) && androidx.constraintlayout.core.widgets.analyzer.g.c(this, O1()))) {
            i10 = iMax4;
            i11 = iMax3;
            z10 = false;
        } else {
            if (dimensionBehaviour5 == dimensionBehaviour3) {
                if (iMax3 >= Y() || iMax3 <= 0) {
                    iMax3 = Y();
                } else {
                    p1(iMax3);
                    this.f1733r1 = true;
                }
            }
            if (dimensionBehaviour4 == dimensionBehaviour3) {
                if (iMax4 >= z() || iMax4 <= 0) {
                    iMax4 = z();
                } else {
                    Q0(iMax4);
                    this.f1734s1 = true;
                }
            }
            i10 = iMax4;
            i11 = iMax3;
            z10 = true;
        }
        boolean z12 = Z1(64) || Z1(128);
        androidx.constraintlayout.core.d dVar = this.f1717b1;
        dVar.f1499i = false;
        dVar.f1500j = false;
        if (this.f1731p1 != 0 && z12) {
            dVar.f1500j = true;
        }
        ArrayList arrayList = this.V0;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourC = C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z13 = dimensionBehaviourC == dimensionBehaviour7 || V() == dimensionBehaviour7;
        a2();
        for (int i17 = 0; i17 < size; i17++) {
            ConstraintWidget constraintWidget2 = (ConstraintWidget) this.V0.get(i17);
            if (constraintWidget2 instanceof y.c) {
                ((y.c) constraintWidget2).x1();
            }
        }
        boolean zZ1 = Z1(64);
        ?? r17 = z10;
        int i18 = 0;
        ?? r113 = 1;
        while (r113 != 0) {
            int i19 = i18 + 1;
            try {
                this.f1717b1.E();
                a2();
                o(this.f1717b1);
                int i20 = i15;
                while (i20 < size) {
                    i12 = i15;
                    try {
                        c10 = c11;
                        try {
                            ((ConstraintWidget) this.V0.get(i20)).o(this.f1717b1);
                            i20++;
                            i15 = i12;
                            c11 = c10;
                        } catch (Exception e10) {
                            e = e10;
                            r18 = z11;
                            B1 = r113;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            if (B1 != 0) {
                                F2 = f2(this.f1717b1, g.f1780a);
                            } else {
                                v1(this.f1717b1, zZ1);
                                for (i13 = i12; i13 < size; i13++) {
                                    ((ConstraintWidget) this.V0.get(i13)).v1(this.f1717b1, zZ1);
                                }
                                F2 = i12;
                            }
                            if (z13) {
                                r19 = F2 == true ? 1 : 0;
                            } else {
                                r19 = F2 == true ? 1 : 0;
                            }
                            iMax = Math.max(this.f1583o0, Y());
                            r13 = r17;
                            r110 = r19;
                            if (iMax > Y()) {
                                p1(iMax);
                                this.f1557b0[i12] = ConstraintWidget.DimensionBehaviour.FIXED;
                                ?? r114 = r18;
                                r110 = r114 == true ? 1 : 0;
                                r13 = r114;
                            }
                            iMax2 = Math.max(this.f1585p0, z());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > z()) {
                                Q0(iMax2);
                                this.f1557b0[r18] = ConstraintWidget.DimensionBehaviour.FIXED;
                                ?? r115 = r18;
                                r111 = r115 == true ? 1 : 0;
                                r14 = r115;
                            }
                            if (r14 == 0) {
                                dimensionBehaviour = this.f1557b0[i12];
                                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                if (dimensionBehaviour == dimensionBehaviour2) {
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                } else {
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                }
                                if (this.f1557b0[r10] == dimensionBehaviour2) {
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                } else {
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                }
                            } else {
                                i14 = 8;
                                r15 = r14;
                                r112 = r111;
                            }
                            if (i19 > i14) {
                                r16 = i12;
                            } else {
                                r16 = r112;
                            }
                            i18 = i19;
                            i15 = i12;
                            c11 = c10;
                            z11 = true;
                            r17 = r15;
                            r113 = r16;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        c10 = c11;
                    }
                }
                i12 = i15;
                c10 = c11;
                B1 = B1(this.f1717b1);
                WeakReference weakReference = this.f1736u1;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z11;
                } else {
                    boolean z14 = z11;
                    try {
                        G1((ConstraintAnchor) this.f1736u1.get(), this.f1717b1.q(this.R));
                        this.f1736u1 = null;
                        r18 = z14;
                    } catch (Exception e12) {
                        e = e12;
                        B1 = B1;
                        r18 = z14;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                    }
                }
                WeakReference weakReference2 = this.f1738w1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    F1((ConstraintAnchor) this.f1738w1.get(), this.f1717b1.q(this.T));
                    this.f1738w1 = null;
                }
                WeakReference weakReference3 = this.f1737v1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    G1((ConstraintAnchor) this.f1737v1.get(), this.f1717b1.q(this.Q));
                    this.f1737v1 = null;
                }
                WeakReference weakReference4 = this.f1739x1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    F1((ConstraintAnchor) this.f1739x1.get(), this.f1717b1.q(this.S));
                    this.f1739x1 = null;
                }
                if (B1 != 0) {
                    this.f1717b1.A();
                }
            } catch (Exception e13) {
                e = e13;
                i12 = i15;
                r18 = z11;
                c10 = c11;
                B1 = r113;
            }
            if (B1 != 0) {
                F2 = f2(this.f1717b1, g.f1780a);
            } else {
                v1(this.f1717b1, zZ1);
                while (i13 < size) {
                    ((ConstraintWidget) this.V0.get(i13)).v1(this.f1717b1, zZ1);
                }
                F2 = i12;
            }
            if (z13 || i19 >= 8 || !g.f1780a[c10]) {
                r19 = F2 == true ? 1 : 0;
            } else {
                int i21 = i12;
                int iMax5 = i21;
                int iMax6 = iMax5;
                ?? r11 = F2;
                while (i21 < size) {
                    ConstraintWidget constraintWidget3 = (ConstraintWidget) this.V0.get(i21);
                    iMax5 = Math.max(iMax5, constraintWidget3.f1569h0 + constraintWidget3.Y());
                    iMax6 = Math.max(iMax6, constraintWidget3.f1571i0 + constraintWidget3.z());
                    i21++;
                    r11 = r11 == true ? 1 : 0;
                }
                ?? r116 = r11;
                int iMax7 = Math.max(this.f1583o0, iMax5);
                int iMax8 = Math.max(this.f1585p0, iMax6);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                r17 = r17;
                r19 = r116;
                if (dimensionBehaviour5 == dimensionBehaviour8) {
                    r17 = r17;
                    r19 = r116;
                    if (Y() < iMax7) {
                        p1(iMax7);
                        this.f1557b0[i12] = dimensionBehaviour8;
                        ?? r117 = r18;
                        r19 = r117 == true ? 1 : 0;
                        r17 = r117;
                    }
                }
                if (dimensionBehaviour4 == dimensionBehaviour8 && z() < iMax8) {
                    Q0(iMax8);
                    this.f1557b0[r18] = dimensionBehaviour8;
                    r17 = r18;
                    r19 = r17 == true ? 1 : 0;
                }
            }
            iMax = Math.max(this.f1583o0, Y());
            r13 = r17;
            r110 = r19;
            if (iMax > Y()) {
                p1(iMax);
                this.f1557b0[i12] = ConstraintWidget.DimensionBehaviour.FIXED;
                ?? r118 = r18;
                r110 = r118 == true ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.f1585p0, z());
            r14 = r13;
            r111 = r110;
            if (iMax2 > z()) {
                Q0(iMax2);
                this.f1557b0[r18] = ConstraintWidget.DimensionBehaviour.FIXED;
                ?? r119 = r18;
                r111 = r119 == true ? 1 : 0;
                r14 = r119;
            }
            if (r14 == 0) {
                dimensionBehaviour = this.f1557b0[i12];
                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2 || i11 <= 0 || Y() <= i11) {
                    r10 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    ?? r12 = r18;
                    this.f1733r1 = r12;
                    this.f1557b0[i12] = ConstraintWidget.DimensionBehaviour.FIXED;
                    p1(i11);
                    boolean z15 = r12 == true ? 1 : 0;
                    r111 = z15 ? 1 : 0;
                    r10 = r12;
                    r14 = z15;
                }
                if (this.f1557b0[r10] == dimensionBehaviour2 || i10 <= 0 || z() <= i10) {
                    i14 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.f1734s1 = r10;
                    this.f1557b0[r10] = ConstraintWidget.DimensionBehaviour.FIXED;
                    Q0(i10);
                    i14 = 8;
                    r15 = 1;
                    r112 = 1;
                }
            } else {
                i14 = 8;
                r15 = r14;
                r112 = r111;
            }
            if (i19 > i14) {
                r16 = i12;
            } else {
                r16 = r112;
            }
            i18 = i19;
            i15 = i12;
            c11 = c10;
            z11 = true;
            r17 = r15;
            r113 = r16;
        }
        int i22 = i15;
        this.V0 = arrayList;
        if (r17 != 0) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = this.f1557b0;
            dimensionBehaviourArr2[i22] = dimensionBehaviour5;
            dimensionBehaviourArr2[1] = dimensionBehaviour4;
        }
        z0(this.f1717b1.w());
    }
}
