package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class DependencyNode implements z.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    WidgetRun f1616d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1619g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z.a f1613a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1614b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1615c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Type f1617e = Type.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f1620h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    e f1621i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1622j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List f1623k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List f1624l = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f1616d = widgetRun;
    }

    @Override // z.a
    public void a(z.a aVar) {
        Iterator it = this.f1624l.iterator();
        while (it.hasNext()) {
            if (!((DependencyNode) it.next()).f1622j) {
                return;
            }
        }
        this.f1615c = true;
        z.a aVar2 = this.f1613a;
        if (aVar2 != null) {
            aVar2.a(this);
        }
        if (this.f1614b) {
            this.f1616d.a(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i10 = 0;
        for (DependencyNode dependencyNode2 : this.f1624l) {
            if (!(dependencyNode2 instanceof e)) {
                i10++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i10 == 1 && dependencyNode.f1622j) {
            e eVar = this.f1621i;
            if (eVar != null) {
                if (!eVar.f1622j) {
                    return;
                } else {
                    this.f1618f = this.f1620h * eVar.f1619g;
                }
            }
            d(dependencyNode.f1619g + this.f1618f);
        }
        z.a aVar3 = this.f1613a;
        if (aVar3 != null) {
            aVar3.a(this);
        }
    }

    public void b(z.a aVar) {
        this.f1623k.add(aVar);
        if (this.f1622j) {
            aVar.a(aVar);
        }
    }

    public void c() {
        this.f1624l.clear();
        this.f1623k.clear();
        this.f1622j = false;
        this.f1619g = 0;
        this.f1615c = false;
        this.f1614b = false;
    }

    public void d(int i10) {
        if (this.f1622j) {
            return;
        }
        this.f1622j = true;
        this.f1619g = i10;
        for (z.a aVar : this.f1623k) {
            aVar.a(aVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1616d.f1635b.v());
        sb.append(":");
        sb.append(this.f1617e);
        sb.append("(");
        sb.append(this.f1622j ? Integer.valueOf(this.f1619g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f1624l.size());
        sb.append(":d=");
        sb.append(this.f1623k.size());
        sb.append(">");
        return sb.toString();
    }
}
