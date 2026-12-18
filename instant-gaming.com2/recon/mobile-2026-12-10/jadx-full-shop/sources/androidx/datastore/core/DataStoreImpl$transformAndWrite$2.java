package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", l = {330, 331, 337}, m = "invokeSuspend")
final class DataStoreImpl$transformAndWrite$2 extends SuspendLambda implements m8.l {
    final /* synthetic */ kotlin.coroutines.d $callerContext;
    final /* synthetic */ m8.p $transform;
    Object L$0;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataStoreImpl$transformAndWrite$2(DataStoreImpl dataStoreImpl, kotlin.coroutines.d dVar, m8.p pVar, e8.c cVar) {
        super(1, cVar);
        this.this$0 = dataStoreImpl;
        this.$callerContext = dVar;
        this.$transform = pVar;
    }

    @Override // m8.l
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(e8.c cVar) {
        return ((DataStoreImpl$transformAndWrite$2) create(cVar)).invokeSuspend(z7.m.f18844a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(e8.c cVar) {
        return new DataStoreImpl$transformAndWrite$2(this.this$0, this.$callerContext, this.$transform, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        e eVar;
        DataStoreImpl dataStoreImpl;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            DataStoreImpl dataStoreImpl2 = this.this$0;
            this.label = 1;
            obj = dataStoreImpl2.y(true, this);
            if (obj != objF) {
            }
            return objF;
        }
        if (i10 == 1) {
            kotlin.d.b(obj);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = this.L$0;
                kotlin.d.b(obj);
                return obj2;
            }
            eVar = (e) this.L$0;
            kotlin.d.b(obj);
        }
        eVar.b();
        if (!kotlin.jvm.internal.j.a(eVar.c(), obj)) {
            dataStoreImpl = this.this$0;
            this.L$0 = obj;
            this.label = 3;
            if (dataStoreImpl.B(obj, true, this) == objF) {
                return objF;
            }
        }
        return obj;
        eVar = (e) obj;
        kotlin.coroutines.d dVar = this.$callerContext;
        DataStoreImpl$transformAndWrite$2$newData$1 dataStoreImpl$transformAndWrite$2$newData$1 = new DataStoreImpl$transformAndWrite$2$newData$1(this.$transform, eVar, null);
        this.L$0 = eVar;
        this.label = 2;
        obj = kotlinx.coroutines.g.g(dVar, dataStoreImpl$transformAndWrite$2$newData$1, this);
        if (obj != objF) {
            eVar.b();
            if (!kotlin.jvm.internal.j.a(eVar.c(), obj)) {
                dataStoreImpl = this.this$0;
                this.L$0 = obj;
                this.label = 3;
                if (dataStoreImpl.B(obj, true, this) == objF) {
                }
            }
            return obj;
        }
        return objF;
    }
}
