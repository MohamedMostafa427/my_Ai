package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class e extends DependencyNode {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1682m;

    e(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof j) {
            this.f1622e = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f1622e = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.DependencyNode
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
}
