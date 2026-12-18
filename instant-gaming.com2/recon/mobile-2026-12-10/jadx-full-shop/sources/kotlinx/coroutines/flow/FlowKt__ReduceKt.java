package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.w1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class FlowKt__ReduceKt {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef f15196a;

        public a(Ref$ObjectRef ref$ObjectRef) {
            this.f15196a = ref$ObjectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.flow.c
        public Object emit(Object obj, e8.c cVar) {
            this.f15196a.element = obj;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef f15197a;

        public b(Ref$ObjectRef ref$ObjectRef) {
            this.f15197a = ref$ObjectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.flow.c
        public Object emit(Object obj, e8.c cVar) {
            this.f15197a.element = obj;
            throw new AbortFlowException(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, x8.a0] */
    public static final Object a(kotlinx.coroutines.flow.b bVar, e8.c cVar) throws Throwable {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e10;
        c cVar2;
        if (cVar instanceof FlowKt__ReduceKt$first$1) {
            flowKt__ReduceKt$first$1 = (FlowKt__ReduceKt$first$1) cVar;
            int i10 = flowKt__ReduceKt$first$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                flowKt__ReduceKt$first$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(cVar);
            }
        } else {
            flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(cVar);
        }
        Object obj = flowKt__ReduceKt$first$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = flowKt__ReduceKt$first$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = kotlinx.coroutines.flow.internal.m.f15242a;
            c aVar = new a(ref$ObjectRef2);
            try {
                flowKt__ReduceKt$first$1.L$0 = ref$ObjectRef2;
                flowKt__ReduceKt$first$1.L$1 = aVar;
                flowKt__ReduceKt$first$1.label = 1;
                if (bVar.a(aVar, flowKt__ReduceKt$first$1) == objF) {
                    return objF;
                }
                ref$ObjectRef = ref$ObjectRef2;
            } catch (AbortFlowException e11) {
                ref$ObjectRef = ref$ObjectRef2;
                e10 = e11;
                cVar2 = aVar;
                kotlinx.coroutines.flow.internal.i.a(e10, cVar2);
                w1.e(flowKt__ReduceKt$first$1.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar2 = (a) flowKt__ReduceKt$first$1.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$first$1.L$0;
            try {
                kotlin.d.b(obj);
            } catch (AbortFlowException e12) {
                e10 = e12;
                kotlinx.coroutines.flow.internal.i.a(e10, cVar2);
                w1.e(flowKt__ReduceKt$first$1.getContext());
            }
        }
        T t10 = ref$ObjectRef.element;
        if (t10 != kotlinx.coroutines.flow.internal.m.f15242a) {
            return t10;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(kotlinx.coroutines.flow.b bVar, e8.c cVar) throws Throwable {
        FlowKt__ReduceKt$firstOrNull$1 flowKt__ReduceKt$firstOrNull$1;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e10;
        c cVar2;
        if (cVar instanceof FlowKt__ReduceKt$firstOrNull$1) {
            flowKt__ReduceKt$firstOrNull$1 = (FlowKt__ReduceKt$firstOrNull$1) cVar;
            int i10 = flowKt__ReduceKt$firstOrNull$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                flowKt__ReduceKt$firstOrNull$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                flowKt__ReduceKt$firstOrNull$1 = new FlowKt__ReduceKt$firstOrNull$1(cVar);
            }
        } else {
            flowKt__ReduceKt$firstOrNull$1 = new FlowKt__ReduceKt$firstOrNull$1(cVar);
        }
        Object obj = flowKt__ReduceKt$firstOrNull$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = flowKt__ReduceKt$firstOrNull$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            c bVar2 = new b(ref$ObjectRef2);
            try {
                flowKt__ReduceKt$firstOrNull$1.L$0 = ref$ObjectRef2;
                flowKt__ReduceKt$firstOrNull$1.L$1 = bVar2;
                flowKt__ReduceKt$firstOrNull$1.label = 1;
                if (bVar.a(bVar2, flowKt__ReduceKt$firstOrNull$1) == objF) {
                    return objF;
                }
                ref$ObjectRef = ref$ObjectRef2;
            } catch (AbortFlowException e11) {
                ref$ObjectRef = ref$ObjectRef2;
                e10 = e11;
                cVar2 = bVar2;
                kotlinx.coroutines.flow.internal.i.a(e10, cVar2);
                w1.e(flowKt__ReduceKt$firstOrNull$1.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar2 = (b) flowKt__ReduceKt$firstOrNull$1.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$firstOrNull$1.L$0;
            try {
                kotlin.d.b(obj);
            } catch (AbortFlowException e12) {
                e10 = e12;
                kotlinx.coroutines.flow.internal.i.a(e10, cVar2);
                w1.e(flowKt__ReduceKt$firstOrNull$1.getContext());
            }
        }
        return ref$ObjectRef.element;
    }
}
