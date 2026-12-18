package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.n0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class LockFreeLinkedListNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15250a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15251c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15252e = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    private final LockFreeLinkedListNode i() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Object obj;
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode2 = (LockFreeLinkedListNode) f15251c.get(this);
            lockFreeLinkedListNode = lockFreeLinkedListNode2;
            while (true) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = null;
                while (true) {
                    obj = f15250a.get(lockFreeLinkedListNode);
                    if (obj == this) {
                        if (lockFreeLinkedListNode2 != lockFreeLinkedListNode && !androidx.concurrent.futures.a.a(f15251c, this, lockFreeLinkedListNode2, lockFreeLinkedListNode)) {
                            break;
                        }
                        break;
                    }
                    if (r()) {
                        return null;
                    }
                    if (!(obj instanceof b)) {
                        k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        lockFreeLinkedListNode3 = lockFreeLinkedListNode;
                        lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
                    } else {
                        if (lockFreeLinkedListNode3 != null) {
                            break;
                        }
                        lockFreeLinkedListNode = (LockFreeLinkedListNode) f15251c.get(lockFreeLinkedListNode);
                    }
                }
                if (!androidx.concurrent.futures.a.a(f15250a, lockFreeLinkedListNode3, lockFreeLinkedListNode, ((b) obj).f15254a)) {
                    break;
                }
                lockFreeLinkedListNode = lockFreeLinkedListNode3;
            }
        }
        return lockFreeLinkedListNode;
    }

    private final LockFreeLinkedListNode j(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.r()) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) f15251c.get(lockFreeLinkedListNode);
        }
        return lockFreeLinkedListNode;
    }

    private final void k(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15251c;
        do {
            lockFreeLinkedListNode2 = (LockFreeLinkedListNode) atomicReferenceFieldUpdater.get(lockFreeLinkedListNode);
            if (l() != lockFreeLinkedListNode) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(f15251c, lockFreeLinkedListNode, lockFreeLinkedListNode2, this));
        if (r()) {
            lockFreeLinkedListNode.i();
        }
    }

    private final b u() {
        b bVar = (b) f15252e.get(this);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        f15252e.set(this, bVar2);
        return bVar2;
    }

    public final boolean e(LockFreeLinkedListNode lockFreeLinkedListNode, int i10) {
        LockFreeLinkedListNode lockFreeLinkedListNodeN;
        do {
            lockFreeLinkedListNodeN = n();
            if (lockFreeLinkedListNodeN instanceof a) {
                return (((a) lockFreeLinkedListNodeN).f15253h & i10) == 0 && lockFreeLinkedListNodeN.e(lockFreeLinkedListNode, i10);
            }
        } while (!lockFreeLinkedListNodeN.f(lockFreeLinkedListNode, this));
        return true;
    }

    public final boolean f(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2) {
        f15251c.set(lockFreeLinkedListNode, this);
        f15250a.set(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        if (!androidx.concurrent.futures.a.a(f15250a, this, lockFreeLinkedListNode2, lockFreeLinkedListNode)) {
            return false;
        }
        lockFreeLinkedListNode.k(lockFreeLinkedListNode2);
        return true;
    }

    public final boolean g(LockFreeLinkedListNode lockFreeLinkedListNode) {
        f15251c.set(lockFreeLinkedListNode, this);
        f15250a.set(lockFreeLinkedListNode, this);
        while (l() == this) {
            if (androidx.concurrent.futures.a.a(f15250a, this, this, lockFreeLinkedListNode)) {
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
        return f15250a.get(this);
    }

    public final LockFreeLinkedListNode m() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Object objL = l();
        b bVar = objL instanceof b ? (b) objL : null;
        if (bVar != null && (lockFreeLinkedListNode = bVar.f15254a) != null) {
            return lockFreeLinkedListNode;
        }
        k.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (LockFreeLinkedListNode) objL;
    }

    public final LockFreeLinkedListNode n() {
        LockFreeLinkedListNode lockFreeLinkedListNodeI = i();
        return lockFreeLinkedListNodeI == null ? j((LockFreeLinkedListNode) f15251c.get(this)) : lockFreeLinkedListNodeI;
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
                return ((b) objL).f15254a;
            }
            if (objL == this) {
                return (LockFreeLinkedListNode) objL;
            }
            k.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            lockFreeLinkedListNode = (LockFreeLinkedListNode) objL;
        } while (!androidx.concurrent.futures.a.a(f15250a, this, objL, lockFreeLinkedListNode.u()));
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
