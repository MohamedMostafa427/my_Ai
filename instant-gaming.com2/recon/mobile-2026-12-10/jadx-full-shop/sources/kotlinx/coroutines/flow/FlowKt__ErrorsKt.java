package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.u1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class FlowKt__ErrorsKt {
    public static final b a(b bVar, m8.q qVar) {
        return new FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1(bVar, qVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object b(b bVar, c cVar, e8.c cVar2) throws Throwable {
        FlowKt__ErrorsKt$catchImpl$1 flowKt__ErrorsKt$catchImpl$1;
        Ref$ObjectRef ref$ObjectRef;
        if (cVar2 instanceof FlowKt__ErrorsKt$catchImpl$1) {
            flowKt__ErrorsKt$catchImpl$1 = (FlowKt__ErrorsKt$catchImpl$1) cVar2;
            int i10 = flowKt__ErrorsKt$catchImpl$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                flowKt__ErrorsKt$catchImpl$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(cVar2);
            }
        } else {
            flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(cVar2);
        }
        Object obj = flowKt__ErrorsKt$catchImpl$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = flowKt__ErrorsKt$catchImpl$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            try {
                c flowKt__ErrorsKt$catchImpl$2 = new FlowKt__ErrorsKt$catchImpl$2(cVar, ref$ObjectRef2);
                flowKt__ErrorsKt$catchImpl$1.L$0 = ref$ObjectRef2;
                flowKt__ErrorsKt$catchImpl$1.label = 1;
                if (bVar.a(flowKt__ErrorsKt$catchImpl$2, flowKt__ErrorsKt$catchImpl$1) == objF) {
                    return objF;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                ref$ObjectRef = ref$ObjectRef2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ErrorsKt$catchImpl$1.L$0;
            try {
                kotlin.d.b(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) ref$ObjectRef.element;
        if (d(th, th3) || c(th, flowKt__ErrorsKt$catchImpl$1.getContext())) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            z7.a.a(th3, th);
            throw th3;
        }
        z7.a.a(th, th3);
        throw th;
    }

    private static final boolean c(Throwable th, kotlin.coroutines.d dVar) {
        u1 u1Var = (u1) dVar.a(u1.f15361f);
        if (u1Var == null || !u1Var.isCancelled()) {
            return false;
        }
        return d(th, u1Var.p());
    }

    private static final boolean d(Throwable th, Throwable th2) {
        return th2 != null && kotlin.jvm.internal.j.a(th2, th);
    }

    public static final b e(b bVar, m8.r rVar) {
        return new FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1(bVar, rVar);
    }
}
