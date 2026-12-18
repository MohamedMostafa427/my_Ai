package androidx.work.impl;

import com.karumi.dexter.R;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.work.impl.WorkerWrapper$launch$1", f = "WorkerWrapper.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "invokeSuspend")
final class WorkerWrapper$launch$1 extends SuspendLambda implements m8.p {
    int label;
    final /* synthetic */ WorkerWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkerWrapper$launch$1(WorkerWrapper workerWrapper, e8.c cVar) {
        super(2, cVar);
        this.this$0 = workerWrapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean d(WorkerWrapper.b bVar, WorkerWrapper workerWrapper) {
        boolean zU;
        if (bVar instanceof WorkerWrapper.b.C0077b) {
            zU = workerWrapper.r(((WorkerWrapper.b.C0077b) bVar).a());
        } else if (bVar instanceof WorkerWrapper.b.a) {
            workerWrapper.y(((WorkerWrapper.b.a) bVar).a());
            zU = false;
        } else {
            if (!(bVar instanceof WorkerWrapper.b.c)) {
                throw new NoWhenBranchMatchedException();
            }
            zU = workerWrapper.u(((WorkerWrapper.b.c) bVar).a());
        }
        return Boolean.valueOf(zU);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        return new WorkerWrapper$launch$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        final WorkerWrapper.b aVar;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                kotlin.d.b(obj);
                kotlinx.coroutines.y yVar = this.this$0.f5572o;
                WorkerWrapper$launch$1$resolution$1 workerWrapper$launch$1$resolution$1 = new WorkerWrapper$launch$1$resolution$1(this.this$0, null);
                this.label = 1;
                obj = kotlinx.coroutines.g.g(yVar, workerWrapper$launch$1$resolution$1, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
            aVar = (WorkerWrapper.b) obj;
        } catch (WorkerStoppedException e10) {
            aVar = new WorkerWrapper.b.c(e10.a());
        } catch (CancellationException unused) {
            aVar = new WorkerWrapper.b.a(null, 1, null);
        } catch (Throwable th) {
            androidx.work.t.e().d(q1.f5743a, "Unexpected error in WorkerWrapper", th);
            aVar = new WorkerWrapper.b.a(null, 1, null);
        }
        WorkDatabase workDatabase = this.this$0.f5567j;
        final WorkerWrapper workerWrapper = this.this$0;
        Object objN = workDatabase.N(new Callable() { // from class: androidx.work.impl.p1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return WorkerWrapper$launch$1.d(aVar, workerWrapper);
            }
        });
        kotlin.jvm.internal.j.e(objN, "runInTransaction(...)");
        return objN;
    }

    @Override // m8.p
    public final Object invoke(kotlinx.coroutines.l0 l0Var, e8.c cVar) {
        return ((WorkerWrapper$launch$1) create(l0Var, cVar)).invokeSuspend(z7.m.f18844a);
    }
}
