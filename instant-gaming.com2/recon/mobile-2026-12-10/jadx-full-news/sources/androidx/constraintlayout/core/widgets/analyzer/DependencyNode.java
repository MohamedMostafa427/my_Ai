package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class DependencyNode implements z.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    WidgetRun f1621d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1624g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z.a f1618a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1619b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1620c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Type f1622e = Type.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f1625h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    e f1626i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1627j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List f1628k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List f1629l = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f1621d = widgetRun;
    }

    @Override // z.a
    public void a(z.a aVar) {
        Iterator it = this.f1629l.iterator();
        while (it.hasNext()) {
            if (!((DependencyNode) it.next()).f1627j) {
                return;
            }
        }
        this.f1620c = true;
        z.a aVar2 = this.f1618a;
        if (aVar2 != null) {
            aVar2.a(this);
        }
        if (this.f1619b) {
            this.f1621d.a(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i10 = 0;
        for (DependencyNode dependencyNode2 : this.f1629l) {
            if (!(dependencyNode2 instanceof e)) {
                i10++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i10 == 1 && dependencyNode.f1627j) {
            e eVar = this.f1626i;
            if (eVar != null) {
                if (!eVar.f1627j) {
                    return;
                } else {
                    this.f1623f = this.f1625h * eVar.f1624g;
                }
            }
            d(dependencyNode.f1624g + this.f1623f);
        }
        z.a aVar3 = this.f1618a;
        if (aVar3 != null) {
            aVar3.a(this);
        }
    }

    public void b(z.a aVar) {
        this.f1628k.add(aVar);
        if (this.f1627j) {
            aVar.a(aVar);
        }
    }

    public void c() {
        this.f1629l.clear();
        this.f1628k.clear();
        this.f1627j = false;
        this.f1624g = 0;
        this.f1620c = false;
        this.f1619b = false;
    }

    public void d(int i10) {
        if (this.f1627j) {
            return;
        }
        this.f1627j = true;
        this.f1624g = i10;
        for (z.a aVar : this.f1628k) {
            aVar.a(aVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1621d.f1640b.v());
        sb.append(":");
        sb.append(this.f1622e);
        sb.append("(");
        sb.append(this.f1627j ? Integer.valueOf(this.f1624g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f1629l.size());
        sb.append(":d=");
        sb.append(this.f1628k.size());
        sb.append(">");
        return sb.toString();
    }
}
