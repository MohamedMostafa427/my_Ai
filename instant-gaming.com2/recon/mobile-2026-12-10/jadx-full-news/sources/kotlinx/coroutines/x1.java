package kotlinx.coroutines;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x1 extends LockFreeLinkedListNode implements a1, q1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public y1 f15352h;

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
        y1 y1Var = this.f15352h;
        if (y1Var != null) {
            return y1Var;
        }
        kotlin.jvm.internal.k.u("job");
        return null;
    }

    public abstract boolean w();

    public abstract void x(Throwable th);

    public final void y(y1 y1Var) {
        this.f15352h = y1Var;
    }
}
