package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f1683h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    WidgetRun f1686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    WidgetRun f1687d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f1690g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1684a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1685b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f1688e = new ArrayList();

    k(WidgetRun widgetRun, int i10) {
        this.f1686c = null;
        this.f1687d = null;
        int i11 = f1683h;
        this.f1689f = i11;
        f1683h = i11 + 1;
        this.f1686c = widgetRun;
        this.f1687d = widgetRun;
        this.f1690g = i10;
    }

    private long c(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f1616d;
        if (widgetRun instanceof i) {
            return j10;
        }
        int size = dependencyNode.f1623k.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            z.a aVar = (z.a) dependencyNode.f1623k.get(i10);
            if (aVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) aVar;
                if (dependencyNode2.f1616d != widgetRun) {
                    jMin = Math.min(jMin, c(dependencyNode2, ((long) dependencyNode2.f1618f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f1642i) {
            return jMin;
        }
        long j11 = j10 - widgetRun.j();
        return Math.min(Math.min(jMin, c(widgetRun.f1641h, j11)), j11 - ((long) widgetRun.f1641h.f1618f));
    }

    private long d(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f1616d;
        if (widgetRun instanceof i) {
            return j10;
        }
        int size = dependencyNode.f1623k.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            z.a aVar = (z.a) dependencyNode.f1623k.get(i10);
            if (aVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) aVar;
                if (dependencyNode2.f1616d != widgetRun) {
                    jMax = Math.max(jMax, d(dependencyNode2, ((long) dependencyNode2.f1618f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f1641h) {
            return jMax;
        }
        long j11 = j10 + widgetRun.j();
        return Math.max(Math.max(jMax, d(widgetRun.f1642i, j11)), j11 - ((long) widgetRun.f1642i.f1618f));
    }

    public void a(WidgetRun widgetRun) {
        this.f1688e.add(widgetRun);
        this.f1687d = widgetRun;
    }

    public long b(androidx.constraintlayout.core.widgets.d dVar, int i10) {
        long j10;
        int i11;
        WidgetRun widgetRun = this.f1686c;
        if (widgetRun instanceof c) {
            if (((c) widgetRun).f1639f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(widgetRun instanceof j)) {
                return 0L;
            }
        } else if (!(widgetRun instanceof l)) {
            return 0L;
        }
        DependencyNode dependencyNode = (i10 == 0 ? dVar.f1562e : dVar.f1564f).f1641h;
        DependencyNode dependencyNode2 = (i10 == 0 ? dVar.f1562e : dVar.f1564f).f1642i;
        boolean zContains = widgetRun.f1641h.f1624l.contains(dependencyNode);
        boolean zContains2 = this.f1686c.f1642i.f1624l.contains(dependencyNode2);
        long j11 = this.f1686c.j();
        if (zContains && zContains2) {
            long jD = d(this.f1686c.f1641h, 0L);
            long jC = c(this.f1686c.f1642i, 0L);
            long j12 = jD - j11;
            WidgetRun widgetRun2 = this.f1686c;
            int i12 = widgetRun2.f1642i.f1618f;
            if (j12 >= (-i12)) {
                j12 += (long) i12;
            }
            int i13 = widgetRun2.f1641h.f1618f;
            long j13 = ((-jC) - j11) - ((long) i13);
            if (j13 >= i13) {
                j13 -= (long) i13;
            }
            float fS = widgetRun2.f1635b.s(i10);
            float f10 = fS > 0.0f ? (long) ((j13 / fS) + (j12 / (1.0f - fS))) : 0L;
            long j14 = ((long) ((f10 * fS) + 0.5f)) + j11 + ((long) ((f10 * (1.0f - fS)) + 0.5f));
            WidgetRun widgetRun3 = this.f1686c;
            j10 = ((long) widgetRun3.f1641h.f1618f) + j14;
            i11 = widgetRun3.f1642i.f1618f;
        } else {
            if (zContains) {
                DependencyNode dependencyNode3 = this.f1686c.f1641h;
                return Math.max(d(dependencyNode3, dependencyNode3.f1618f), ((long) this.f1686c.f1641h.f1618f) + j11);
            }
            if (zContains2) {
                DependencyNode dependencyNode4 = this.f1686c.f1642i;
                return Math.max(-c(dependencyNode4, dependencyNode4.f1618f), ((long) (-this.f1686c.f1642i.f1618f)) + j11);
            }
            WidgetRun widgetRun4 = this.f1686c;
            j10 = ((long) widgetRun4.f1641h.f1618f) + widgetRun4.j();
            i11 = this.f1686c.f1642i.f1618f;
        }
        return j10 - ((long) i11);
    }
}
