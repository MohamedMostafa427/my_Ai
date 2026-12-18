package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f1688h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    WidgetRun f1691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    WidgetRun f1692d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f1695g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1689a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1690b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f1693e = new ArrayList();

    k(WidgetRun widgetRun, int i10) {
        this.f1691c = null;
        this.f1692d = null;
        int i11 = f1688h;
        this.f1694f = i11;
        f1688h = i11 + 1;
        this.f1691c = widgetRun;
        this.f1692d = widgetRun;
        this.f1695g = i10;
    }

    private long c(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f1621d;
        if (widgetRun instanceof i) {
            return j10;
        }
        int size = dependencyNode.f1628k.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            z.a aVar = (z.a) dependencyNode.f1628k.get(i10);
            if (aVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) aVar;
                if (dependencyNode2.f1621d != widgetRun) {
                    jMin = Math.min(jMin, c(dependencyNode2, ((long) dependencyNode2.f1623f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f1647i) {
            return jMin;
        }
        long j11 = j10 - widgetRun.j();
        return Math.min(Math.min(jMin, c(widgetRun.f1646h, j11)), j11 - ((long) widgetRun.f1646h.f1623f));
    }

    private long d(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f1621d;
        if (widgetRun instanceof i) {
            return j10;
        }
        int size = dependencyNode.f1628k.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            z.a aVar = (z.a) dependencyNode.f1628k.get(i10);
            if (aVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) aVar;
                if (dependencyNode2.f1621d != widgetRun) {
                    jMax = Math.max(jMax, d(dependencyNode2, ((long) dependencyNode2.f1623f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f1646h) {
            return jMax;
        }
        long j11 = j10 + widgetRun.j();
        return Math.max(Math.max(jMax, d(widgetRun.f1647i, j11)), j11 - ((long) widgetRun.f1647i.f1623f));
    }

    public void a(WidgetRun widgetRun) {
        this.f1693e.add(widgetRun);
        this.f1692d = widgetRun;
    }

    public long b(androidx.constraintlayout.core.widgets.d dVar, int i10) {
        long j10;
        int i11;
        WidgetRun widgetRun = this.f1691c;
        if (widgetRun instanceof c) {
            if (((c) widgetRun).f1644f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(widgetRun instanceof j)) {
                return 0L;
            }
        } else if (!(widgetRun instanceof l)) {
            return 0L;
        }
        DependencyNode dependencyNode = (i10 == 0 ? dVar.f1567e : dVar.f1569f).f1646h;
        DependencyNode dependencyNode2 = (i10 == 0 ? dVar.f1567e : dVar.f1569f).f1647i;
        boolean zContains = widgetRun.f1646h.f1629l.contains(dependencyNode);
        boolean zContains2 = this.f1691c.f1647i.f1629l.contains(dependencyNode2);
        long j11 = this.f1691c.j();
        if (zContains && zContains2) {
            long jD = d(this.f1691c.f1646h, 0L);
            long jC = c(this.f1691c.f1647i, 0L);
            long j12 = jD - j11;
            WidgetRun widgetRun2 = this.f1691c;
            int i12 = widgetRun2.f1647i.f1623f;
            if (j12 >= (-i12)) {
                j12 += (long) i12;
            }
            int i13 = widgetRun2.f1646h.f1623f;
            long j13 = ((-jC) - j11) - ((long) i13);
            if (j13 >= i13) {
                j13 -= (long) i13;
            }
            float fS = widgetRun2.f1640b.s(i10);
            float f10 = fS > 0.0f ? (long) ((j13 / fS) + (j12 / (1.0f - fS))) : 0L;
            long j14 = ((long) ((f10 * fS) + 0.5f)) + j11 + ((long) ((f10 * (1.0f - fS)) + 0.5f));
            WidgetRun widgetRun3 = this.f1691c;
            j10 = ((long) widgetRun3.f1646h.f1623f) + j14;
            i11 = widgetRun3.f1647i.f1623f;
        } else {
            if (zContains) {
                DependencyNode dependencyNode3 = this.f1691c.f1646h;
                return Math.max(d(dependencyNode3, dependencyNode3.f1623f), ((long) this.f1691c.f1646h.f1623f) + j11);
            }
            if (zContains2) {
                DependencyNode dependencyNode4 = this.f1691c.f1647i;
                return Math.max(-c(dependencyNode4, dependencyNode4.f1623f), ((long) (-this.f1691c.f1647i.f1623f)) + j11);
            }
            WidgetRun widgetRun4 = this.f1691c;
            j10 = ((long) widgetRun4.f1646h.f1623f) + widgetRun4.j();
            i11 = this.f1691c.f1647i.f1623f;
        }
        return j10 - ((long) i11);
    }
}
