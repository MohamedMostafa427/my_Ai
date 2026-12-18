package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f460b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m8.a f461c;

    public e0(boolean z10) {
        this.f459a = z10;
    }

    public final void a(c cancellable) {
        kotlin.jvm.internal.j.f(cancellable, "cancellable");
        this.f460b.add(cancellable);
    }

    public final m8.a b() {
        return this.f461c;
    }

    public abstract void d();

    public void e(b backEvent) {
        kotlin.jvm.internal.j.f(backEvent, "backEvent");
    }

    public void f(b backEvent) {
        kotlin.jvm.internal.j.f(backEvent, "backEvent");
    }

    public final boolean g() {
        return this.f459a;
    }

    public final void h() {
        Iterator it = this.f460b.iterator();
        while (it.hasNext()) {
            ((c) it.next()).cancel();
        }
    }

    public final void i(c cancellable) {
        kotlin.jvm.internal.j.f(cancellable, "cancellable");
        this.f460b.remove(cancellable);
    }

    public final void j(boolean z10) {
        this.f459a = z10;
        m8.a aVar = this.f461c;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void k(m8.a aVar) {
        this.f461c = aVar;
    }

    public void c() {
    }
}
