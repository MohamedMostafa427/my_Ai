package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class FlowKt__EmittersKt {
    public static final void b(c cVar) {
        if (cVar instanceof t) {
            throw ((t) cVar).f15241a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(c cVar, m8.q qVar, Throwable th, e8.c cVar2) throws Throwable {
        FlowKt__EmittersKt$invokeSafely$1 flowKt__EmittersKt$invokeSafely$1;
        if (cVar2 instanceof FlowKt__EmittersKt$invokeSafely$1) {
            flowKt__EmittersKt$invokeSafely$1 = (FlowKt__EmittersKt$invokeSafely$1) cVar2;
            int i10 = flowKt__EmittersKt$invokeSafely$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                flowKt__EmittersKt$invokeSafely$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(cVar2);
            }
        } else {
            flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(cVar2);
        }
        Object obj = flowKt__EmittersKt$invokeSafely$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = flowKt__EmittersKt$invokeSafely$1.label;
        try {
            if (i11 == 0) {
                kotlin.d.b(obj);
                flowKt__EmittersKt$invokeSafely$1.L$0 = th;
                flowKt__EmittersKt$invokeSafely$1.label = 1;
                if (qVar.invoke(cVar, th, flowKt__EmittersKt$invokeSafely$1) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) flowKt__EmittersKt$invokeSafely$1.L$0;
                kotlin.d.b(obj);
            }
            return z7.m.f18828a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                z7.a.a(th2, th);
            }
            throw th2;
        }
    }

    public static final b d(b bVar, m8.q qVar) {
        return new FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(bVar, qVar);
    }

    public static final b e(b bVar, m8.p pVar) {
        return new FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1(pVar, bVar);
    }
}
