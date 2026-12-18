package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.n0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class LockFreeLinkedListNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15266a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15267c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15268e = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    private final LockFreeLinkedListNode i() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Object obj;
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode2 = (LockFreeLinkedListNode) f15267c.get(this);
            lockFreeLinkedListNode = lockFreeLinkedListNode2;
            while (true) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = null;
                while (true) {
                    obj = f15266a.get(lockFreeLinkedListNode);
                    if (obj == this) {
                        if (lockFreeLinkedListNode2 != lockFreeLinkedListNode && !androidx.concurrent.futures.a.a(f15267c, this, lockFreeLinkedListNode2, lockFreeLinkedListNode)) {
                            break;
                        }
                        break;
                    }
                    if (r()) {
                        return null;
                    }
                    if (!(obj instanceof b)) {
                        j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        lockFreeLinkedListNode3 = lockFreeLinkedListNode;
                        lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
                    } else {
                        if (lockFreeLinkedListNode3 != null) {
                            break;
                        }
                        lockFreeLinkedListNode = (LockFreeLinkedListNode) f15267c.get(lockFreeLinkedListNode);
                    }
                }
                if (!androidx.concurrent.futures.a.a(f15266a, lockFreeLinkedListNode3, lockFreeLinkedListNode, ((b) obj).f15270a)) {
                    break;
                }
                lockFreeLinkedListNode = lockFreeLinkedListNode3;
            }
        }
        return lockFreeLinkedListNode;
    }

    private final LockFreeLinkedListNode j(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.r()) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) f15267c.get(lockFreeLinkedListNode);
        }
        return lockFreeLinkedListNode;
    }

    private final void k(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15267c;
        do {
            lockFreeLinkedListNode2 = (LockFreeLinkedListNode) atomicReferenceFieldUpdater.get(lockFreeLinkedListNode);
            if (l() != lockFreeLinkedListNode) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(f15267c, lockFreeLinkedListNode, lockFreeLinkedListNode2, this));
        if (r()) {
            lockFreeLinkedListNode.i();
        }
    }

    private final b u() {
        b bVar = (b) f15268e.get(this);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        f15268e.set(this, bVar2);
        return bVar2;
    }

    public final boolean e(LockFreeLinkedListNode lockFreeLinkedListNode, int i10) {
        LockFreeLinkedListNode lockFreeLinkedListNodeN;
        do {
            lockFreeLinkedListNodeN = n();
            if (lockFreeLinkedListNodeN instanceof a) {
                return (((a) lockFreeLinkedListNodeN).f15269h & i10) == 0 && lockFreeLinkedListNodeN.e(lockFreeLinkedListNode, i10);
            }
        } while (!lockFreeLinkedListNodeN.f(lockFreeLinkedListNode, this));
        return true;
    }

    public final boolean f(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2) {
        f15267c.set(lockFreeLinkedListNode, this);
        f15266a.set(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        if (!androidx.concurrent.futures.a.a(f15266a, this, lockFreeLinkedListNode2, lockFreeLinkedListNode)) {
            return false;
        }
        lockFreeLinkedListNode.k(lockFreeLinkedListNode2);
        return true;
    }

    public final boolean g(LockFreeLinkedListNode lockFreeLinkedListNode) {
        f15267c.set(lockFreeLinkedListNode, this);
        f15266a.set(lockFreeLinkedListNode, this);
        while (l() == this) {
            if (androidx.concurrent.futures.a.a(f15266a, this, this, lockFreeLinkedListNode)) {
                lockFreeLinkedListNode.k(this);
                return true;
            }
        }
        return false;
    }

    public final void h(int i10) {
        e(new a(i10), i10);
    }

    public final Object l() {
        return f15266a.get(this);
    }

    public final LockFreeLinkedListNode m() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Object objL = l();
        b bVar = objL instanceof b ? (b) objL : null;
        if (bVar != null && (lockFreeLinkedListNode = bVar.f15270a) != null) {
            return lockFreeLinkedListNode;
        }
        j.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (LockFreeLinkedListNode) objL;
    }

    public final LockFreeLinkedListNode n() {
        LockFreeLinkedListNode lockFreeLinkedListNodeI = i();
        return lockFreeLinkedListNodeI == null ? j((LockFreeLinkedListNode) f15267c.get(this)) : lockFreeLinkedListNodeI;
    }

    public boolean r() {
        return l() instanceof b;
    }

    public boolean s() {
        return t() == null;
    }

    public final LockFreeLinkedListNode t() {
        Object objL;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        do {
            objL = l();
            if (objL instanceof b) {
                return ((b) objL).f15270a;
            }
            if (objL == this) {
                return (LockFreeLinkedListNode) objL;
            }
            j.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            lockFreeLinkedListNode = (LockFreeLinkedListNode) objL;
        } while (!androidx.concurrent.futures.a.a(f15266a, this, objL, lockFreeLinkedListNode.u()));
        lockFreeLinkedListNode.i();
        return null;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode.toString.1
            @Override // s8.g
            public Object get() {
                return n0.a(this.receiver);
            }
        } + '@' + n0.b(this);
    }
}
