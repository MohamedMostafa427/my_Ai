package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.l0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", l = {331}, m = "invokeSuspend")
final class DataStoreImpl$transformAndWrite$2$newData$1 extends SuspendLambda implements m8.p {
    final /* synthetic */ e $curData;
    final /* synthetic */ m8.p $transform;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataStoreImpl$transformAndWrite$2$newData$1(m8.p pVar, e eVar, e8.c cVar) {
        super(2, cVar);
        this.$transform = pVar;
        this.$curData = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        return new DataStoreImpl$transformAndWrite$2$newData$1(this.$transform, this.$curData, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
            return obj;
        }
        kotlin.d.b(obj);
        m8.p pVar = this.$transform;
        Object objC = this.$curData.c();
        this.label = 1;
        Object objInvoke = pVar.invoke(objC, this);
        return objInvoke == objF ? objF : objInvoke;
    }

    @Override // m8.p
    public final Object invoke(l0 l0Var, e8.c cVar) {
        return ((DataStoreImpl$transformAndWrite$2$newData$1) create(l0Var, cVar)).invokeSuspend(z7.m.f18828a);
    }
}
