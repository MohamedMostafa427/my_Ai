package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class e extends DependencyNode {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1677m;

    e(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof j) {
            this.f1617e = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f1617e = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.DependencyNode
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
}
