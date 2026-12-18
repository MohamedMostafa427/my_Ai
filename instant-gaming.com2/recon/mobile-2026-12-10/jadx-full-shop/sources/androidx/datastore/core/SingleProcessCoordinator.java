package androidx.datastore.core;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class SingleProcessCoordinator implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b9.a f2998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f2999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlinx.coroutines.flow.b f3000d;

    public SingleProcessCoordinator(String filePath) {
        kotlin.jvm.internal.j.f(filePath, "filePath");
        this.f2997a = filePath;
        this.f2998b = b9.d.b(false, 1, null);
        this.f2999c = new b(0);
        this.f3000d = kotlinx.coroutines.flow.d.p(new SingleProcessCoordinator$updateNotifications$1(null));
    }

    @Override // androidx.datastore.core.m
    public Object a(e8.c cVar) {
        return kotlin.coroutines.jvm.internal.a.b(this.f2999c.d());
    }

    @Override // androidx.datastore.core.m
    public Object b(e8.c cVar) {
        return kotlin.coroutines.jvm.internal.a.b(this.f2999c.b());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.m
    public Object c(m8.l lVar, e8.c cVar) throws Throwable {
        SingleProcessCoordinator$lock$1 singleProcessCoordinator$lock$1;
        b9.a aVar;
        Throwable th;
        b9.a aVar2;
        if (cVar instanceof SingleProcessCoordinator$lock$1) {
            singleProcessCoordinator$lock$1 = (SingleProcessCoordinator$lock$1) cVar;
            int i10 = singleProcessCoordinator$lock$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                singleProcessCoordinator$lock$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                singleProcessCoordinator$lock$1 = new SingleProcessCoordinator$lock$1(this, cVar);
            }
        } else {
            singleProcessCoordinator$lock$1 = new SingleProcessCoordinator$lock$1(this, cVar);
        }
        Object obj = singleProcessCoordinator$lock$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = singleProcessCoordinator$lock$1.label;
        try {
            if (i11 == 0) {
                kotlin.d.b(obj);
                aVar = this.f2998b;
                singleProcessCoordinator$lock$1.L$0 = lVar;
                singleProcessCoordinator$lock$1.L$1 = aVar;
                singleProcessCoordinator$lock$1.label = 1;
                if (aVar.f(null, singleProcessCoordinator$lock$1) != objF) {
                }
                return objF;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (b9.a) singleProcessCoordinator$lock$1.L$0;
                try {
                    kotlin.d.b(obj);
                    aVar2.e(null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.e(null);
                    throw th;
                }
            }
            b9.a aVar3 = (b9.a) singleProcessCoordinator$lock$1.L$1;
            m8.l lVar2 = (m8.l) singleProcessCoordinator$lock$1.L$0;
            kotlin.d.b(obj);
            aVar = aVar3;
            lVar = lVar2;
            singleProcessCoordinator$lock$1.L$0 = aVar;
            singleProcessCoordinator$lock$1.L$1 = null;
            singleProcessCoordinator$lock$1.label = 2;
            Object objInvoke = lVar.invoke(singleProcessCoordinator$lock$1);
            if (objInvoke != objF) {
                b9.a aVar4 = aVar;
                obj = objInvoke;
                aVar2 = aVar4;
                aVar2.e(null);
                return obj;
            }
            return objF;
        } catch (Throwable th3) {
            b9.a aVar5 = aVar;
            th = th3;
            aVar2 = aVar5;
            aVar2.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.m
    public Object d(m8.p pVar, e8.c cVar) throws Throwable {
        SingleProcessCoordinator$tryLock$1 singleProcessCoordinator$tryLock$1;
        b9.a aVar;
        Throwable th;
        boolean z10;
        if (cVar instanceof SingleProcessCoordinator$tryLock$1) {
            singleProcessCoordinator$tryLock$1 = (SingleProcessCoordinator$tryLock$1) cVar;
            int i10 = singleProcessCoordinator$tryLock$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                singleProcessCoordinator$tryLock$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                singleProcessCoordinator$tryLock$1 = new SingleProcessCoordinator$tryLock$1(this, cVar);
            }
        } else {
            singleProcessCoordinator$tryLock$1 = new SingleProcessCoordinator$tryLock$1(this, cVar);
        }
        Object obj = singleProcessCoordinator$tryLock$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = singleProcessCoordinator$tryLock$1.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = singleProcessCoordinator$tryLock$1.Z$0;
            aVar = (b9.a) singleProcessCoordinator$tryLock$1.L$0;
            try {
                kotlin.d.b(obj);
                if (z10) {
                    aVar.e(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z10) {
                    aVar.e(null);
                }
                throw th;
            }
        }
        kotlin.d.b(obj);
        b9.a aVar2 = this.f2998b;
        boolean zB = aVar2.b(null);
        try {
            Object objA = kotlin.coroutines.jvm.internal.a.a(zB);
            singleProcessCoordinator$tryLock$1.L$0 = aVar2;
            singleProcessCoordinator$tryLock$1.Z$0 = zB;
            singleProcessCoordinator$tryLock$1.label = 1;
            Object objInvoke = pVar.invoke(objA, singleProcessCoordinator$tryLock$1);
            if (objInvoke == objF) {
                return objF;
            }
            aVar = aVar2;
            obj = objInvoke;
            z10 = zB;
            if (z10) {
                aVar.e(null);
            }
            return obj;
        } catch (Throwable th3) {
            aVar = aVar2;
            th = th3;
            z10 = zB;
            if (z10) {
                aVar.e(null);
            }
            throw th;
        }
    }

    @Override // androidx.datastore.core.m
    public kotlinx.coroutines.flow.b e() {
        return this.f3000d;
    }
}
