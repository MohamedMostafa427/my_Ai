package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", l = {298, 300}, m = "invokeSuspend")
final class DataStoreImpl$readDataAndUpdateCache$3 extends SuspendLambda implements m8.l {
    Object L$0;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataStoreImpl$readDataAndUpdateCache$3(DataStoreImpl dataStoreImpl, e8.c cVar) {
        super(1, cVar);
        this.this$0 = dataStoreImpl;
    }

    @Override // m8.l
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(e8.c cVar) {
        return ((DataStoreImpl$readDataAndUpdateCache$3) create(cVar)).invokeSuspend(z7.m.f18844a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(e8.c cVar) {
        return new DataStoreImpl$readDataAndUpdateCache$3(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        v rVar;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                kotlin.d.b(obj);
                DataStoreImpl dataStoreImpl = this.this$0;
                this.label = 1;
                obj = dataStoreImpl.y(true, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) this.L$0;
                    kotlin.d.b(obj);
                    rVar = new r(th, ((Number) obj).intValue());
                    return z7.g.a(rVar, kotlin.coroutines.jvm.internal.a.a(true));
                }
                kotlin.d.b(obj);
            }
            rVar = (v) obj;
        } catch (Throwable th2) {
            m mVarR = this.this$0.r();
            this.L$0 = th2;
            this.label = 2;
            Object objB = mVarR.b(this);
            if (objB != objF) {
                th = th2;
                obj = objB;
            }
            return objF;
        }
        return z7.g.a(rVar, kotlin.coroutines.jvm.internal.a.a(true));
    }
}
