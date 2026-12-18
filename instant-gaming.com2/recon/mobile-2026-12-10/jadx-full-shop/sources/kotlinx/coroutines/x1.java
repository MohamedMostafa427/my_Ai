package kotlinx.coroutines;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x1 extends LockFreeLinkedListNode implements a1, q1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public y1 f15368h;

    @Override // kotlinx.coroutines.q1
    public boolean b() {
        return true;
    }

    @Override // kotlinx.coroutines.q1
    public d2 c() {
        return null;
    }

    @Override // kotlinx.coroutines.a1
    public void d() {
        v().F0(this);
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return n0.a(this) + '@' + n0.b(this) + "[job@" + n0.b(v()) + ']';
    }

    public final y1 v() {
        y1 y1Var = this.f15368h;
        if (y1Var != null) {
            return y1Var;
        }
        kotlin.jvm.internal.j.u("job");
        return null;
    }

    public abstract boolean w();

    public abstract void x(Throwable th);

    public final void y(y1 y1Var) {
        this.f15368h = y1Var;
    }
}
