package x8;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f18563b = AtomicIntegerFieldUpdater.newUpdater(l0.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m0[] f18564a;

    private final m0[] g() {
        m0[] m0VarArr = this.f18564a;
        if (m0VarArr == null) {
            m0[] m0VarArr2 = new m0[4];
            this.f18564a = m0VarArr2;
            return m0VarArr2;
        }
        if (c() < m0VarArr.length) {
            return m0VarArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(m0VarArr, c() * 2);
        kotlin.jvm.internal.k.e(objArrCopyOf, "copyOf(...)");
        m0[] m0VarArr3 = (m0[]) objArrCopyOf;
        this.f18564a = m0VarArr3;
        return m0VarArr3;
    }

    private final void k(int i10) {
        f18563b.set(this, i10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    private final void l(int i10) {
        while (true) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            if (i12 >= c()) {
                return;
            }
            m0[] m0VarArr = this.f18564a;
            kotlin.jvm.internal.k.c(m0VarArr);
            int i13 = i11 + 2;
            if (i13 < c()) {
                m0 m0Var = m0VarArr[i13];
                kotlin.jvm.internal.k.c(m0Var);
                m0 m0Var2 = m0VarArr[i12];
                kotlin.jvm.internal.k.c(m0Var2);
                if (((Comparable) m0Var).compareTo(m0Var2) >= 0) {
                    i13 = i12;
                }
            } else {
                i13 = i12;
            }
            m0 m0Var3 = m0VarArr[i10];
            kotlin.jvm.internal.k.c(m0Var3);
            m0 m0Var4 = m0VarArr[i13];
            kotlin.jvm.internal.k.c(m0Var4);
            if (((Comparable) m0Var3).compareTo(m0Var4) <= 0) {
                return;
            }
            n(i10, i13);
            i10 = i13;
        }
    }

    private final void m(int i10) {
        while (i10 > 0) {
            m0[] m0VarArr = this.f18564a;
            kotlin.jvm.internal.k.c(m0VarArr);
            int i11 = (i10 - 1) / 2;
            m0 m0Var = m0VarArr[i11];
            kotlin.jvm.internal.k.c(m0Var);
            m0 m0Var2 = m0VarArr[i10];
            kotlin.jvm.internal.k.c(m0Var2);
            if (((Comparable) m0Var).compareTo(m0Var2) <= 0) {
                return;
            }
            n(i10, i11);
            i10 = i11;
        }
    }

    private final void n(int i10, int i11) {
        m0[] m0VarArr = this.f18564a;
        kotlin.jvm.internal.k.c(m0VarArr);
        m0 m0Var = m0VarArr[i11];
        kotlin.jvm.internal.k.c(m0Var);
        m0 m0Var2 = m0VarArr[i10];
        kotlin.jvm.internal.k.c(m0Var2);
        m0VarArr[i10] = m0Var;
        m0VarArr[i11] = m0Var2;
        m0Var.setIndex(i10);
        m0Var2.setIndex(i11);
    }

    public final void a(m0 m0Var) {
        m0Var.c(this);
        m0[] m0VarArrG = g();
        int iC = c();
        k(iC + 1);
        m0VarArrG[iC] = m0Var;
        m0Var.setIndex(iC);
        m(iC);
    }

    public final m0 b() {
        m0[] m0VarArr = this.f18564a;
        if (m0VarArr != null) {
            return m0VarArr[0];
        }
        return null;
    }

    public final int c() {
        return f18563b.get(this);
    }

    public final boolean e() {
        return c() == 0;
    }

    public final m0 f() {
        m0 m0VarB;
        synchronized (this) {
            m0VarB = b();
        }
        return m0VarB;
    }

    public final boolean h(m0 m0Var) {
        boolean z10;
        synchronized (this) {
            if (m0Var.b() == null) {
                z10 = false;
            } else {
                i(m0Var.getIndex());
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    public final m0 i(int i10) {
        m0[] m0VarArr = this.f18564a;
        kotlin.jvm.internal.k.c(m0VarArr);
        k(c() - 1);
        if (i10 < c()) {
            n(i10, c());
            int i11 = (i10 - 1) / 2;
            if (i10 > 0) {
                m0 m0Var = m0VarArr[i10];
                kotlin.jvm.internal.k.c(m0Var);
                m0 m0Var2 = m0VarArr[i11];
                kotlin.jvm.internal.k.c(m0Var2);
                if (((Comparable) m0Var).compareTo(m0Var2) < 0) {
                    n(i10, i11);
                    m(i11);
                } else {
                    l(i10);
                }
            } else {
                l(i10);
            }
        }
        m0 m0Var3 = m0VarArr[c()];
        kotlin.jvm.internal.k.c(m0Var3);
        m0Var3.c(null);
        m0Var3.setIndex(-1);
        m0VarArr[c()] = null;
        return m0Var3;
    }

    public final m0 j() {
        m0 m0VarI;
        synchronized (this) {
            m0VarI = c() > 0 ? i(0) : null;
        }
        return m0VarI;
    }
}
