package androidx.work.multiprocess;

import android.os.IInterface;
import androidx.concurrent.futures.ListenableFutureKt;
import androidx.work.t;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.l0;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.work.multiprocess.RemoteExecuteKt$execute$1", f = "RemoteExecute.kt", l = {43, 50}, m = "invokeSuspend")
final class RemoteExecuteKt$execute$1 extends SuspendLambda implements p {
    final /* synthetic */ f $dispatcher;
    final /* synthetic */ ListenableFuture $iInterface;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteExecuteKt$execute$1(ListenableFuture listenableFuture, f fVar, e8.c cVar) {
        super(2, cVar);
        this.$iInterface = listenableFuture;
        this.$dispatcher = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        return new RemoteExecuteKt$execute$1(this.$iInterface, this.$dispatcher, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                kotlin.d.b(obj);
                ListenableFuture listenableFuture = this.$iInterface;
                this.label = 1;
                obj = ListenableFutureKt.a(listenableFuture, this);
                if (obj == objF) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
                return obj;
            }
            kotlin.d.b(obj);
            IInterface iInterface = (IInterface) obj;
            f fVar = this.$dispatcher;
            this.label = 2;
            Object objB = RemoteExecuteKt.b(iInterface, fVar, this);
            return objB == objF ? objF : objB;
        } catch (Throwable th) {
            if (!(th instanceof CancellationException)) {
                t.e().d(e.f5926e, "Unable to bind to service", th);
            }
            throw th;
        }
    }

    @Override // m8.p
    public final Object invoke(l0 l0Var, e8.c cVar) {
        return ((RemoteExecuteKt$execute$1) create(l0Var, cVar)).invokeSuspend(m.f18844a);
    }
}
