package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f465b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m8.a f466c;

    public e0(boolean z10) {
        this.f464a = z10;
    }

    public final void a(c cancellable) {
        kotlin.jvm.internal.k.f(cancellable, "cancellable");
        this.f465b.add(cancellable);
    }

    public final m8.a b() {
        return this.f466c;
    }

    public abstract void d();

    public void e(b backEvent) {
        kotlin.jvm.internal.k.f(backEvent, "backEvent");
    }

    public void f(b backEvent) {
        kotlin.jvm.internal.k.f(backEvent, "backEvent");
    }

    public final boolean g() {
        return this.f464a;
    }

    public final void h() {
        Iterator it = this.f465b.iterator();
        while (it.hasNext()) {
            ((c) it.next()).cancel();
        }
    }

    public final void i(c cancellable) {
        kotlin.jvm.internal.k.f(cancellable, "cancellable");
        this.f465b.remove(cancellable);
    }

    public final void j(boolean z10) {
        this.f464a = z10;
        m8.a aVar = this.f466c;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void k(m8.a aVar) {
        this.f466c = aVar;
    }

    public void c() {
    }
}
