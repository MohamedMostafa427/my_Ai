package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class q2 extends x1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15295k = AtomicIntegerFieldUpdater.newUpdater(q2.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Thread f15296i = Thread.currentThread();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a1 f15297j;

    private final Void B(int i10) {
        throw new IllegalStateException(("Illegal state " + i10).toString());
    }

    public final void C(u1 u1Var) {
        int i10;
        this.f15297j = JobKt__JobKt.i(u1Var, false, this, 1, null);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15295k;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2 || i10 == 3) {
                    return;
                }
                B(i10);
                throw new KotlinNothingValueException();
            }
        } while (!f15295k.compareAndSet(this, i10, 0));
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return true;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15295k;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    return;
                }
                B(i10);
                throw new KotlinNothingValueException();
            }
        } while (!f15295k.compareAndSet(this, i10, 2));
        this.f15296i.interrupt();
        f15295k.set(this, 3);
    }

    public final void z() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15295k;
        while (true) {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        B(i10);
                        throw new KotlinNothingValueException();
                    }
                }
            } else if (f15295k.compareAndSet(this, i10, 1)) {
                a1 a1Var = this.f15297j;
                if (a1Var != null) {
                    a1Var.d();
                    return;
                }
                return;
            }
        }
    }
}
