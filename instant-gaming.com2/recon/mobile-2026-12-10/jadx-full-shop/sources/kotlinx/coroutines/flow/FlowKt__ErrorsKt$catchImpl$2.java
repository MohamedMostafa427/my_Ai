package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class FlowKt__ErrorsKt$catchImpl$2 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f15183a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Ref$ObjectRef f15184c;

    FlowKt__ErrorsKt$catchImpl$2(c cVar, Ref$ObjectRef ref$ObjectRef) {
        this.f15183a = cVar;
        this.f15184c = ref$ObjectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Throwable] */
    @Override // kotlinx.coroutines.flow.c
    public final Object emit(Object obj, e8.c cVar) throws Throwable {
        FlowKt__ErrorsKt$catchImpl$2$emit$1 flowKt__ErrorsKt$catchImpl$2$emit$1;
        FlowKt__ErrorsKt$catchImpl$2 flowKt__ErrorsKt$catchImpl$2;
        if (cVar instanceof FlowKt__ErrorsKt$catchImpl$2$emit$1) {
            flowKt__ErrorsKt$catchImpl$2$emit$1 = (FlowKt__ErrorsKt$catchImpl$2$emit$1) cVar;
            int i10 = flowKt__ErrorsKt$catchImpl$2$emit$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                flowKt__ErrorsKt$catchImpl$2$emit$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                flowKt__ErrorsKt$catchImpl$2$emit$1 = new FlowKt__ErrorsKt$catchImpl$2$emit$1(this, cVar);
            }
        } else {
            flowKt__ErrorsKt$catchImpl$2$emit$1 = new FlowKt__ErrorsKt$catchImpl$2$emit$1(this, cVar);
        }
        Object obj2 = flowKt__ErrorsKt$catchImpl$2$emit$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = flowKt__ErrorsKt$catchImpl$2$emit$1.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__ErrorsKt$catchImpl$2 = (FlowKt__ErrorsKt$catchImpl$2) flowKt__ErrorsKt$catchImpl$2$emit$1.L$0;
            try {
                kotlin.d.b(obj2);
                return z7.m.f18844a;
            } catch (Throwable th) {
                th = th;
                flowKt__ErrorsKt$catchImpl$2.f15184c.element = th;
                throw th;
            }
        }
        kotlin.d.b(obj2);
        try {
            c cVar2 = this.f15183a;
            flowKt__ErrorsKt$catchImpl$2$emit$1.L$0 = this;
            flowKt__ErrorsKt$catchImpl$2$emit$1.label = 1;
            if (cVar2.emit(obj, flowKt__ErrorsKt$catchImpl$2$emit$1) == objF) {
                return objF;
            }
            return z7.m.f18844a;
        } catch (Throwable th2) {
            th = th2;
            flowKt__ErrorsKt$catchImpl$2 = this;
            flowKt__ErrorsKt$catchImpl$2.f15184c.element = th;
            throw th;
        }
    }
}
