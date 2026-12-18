package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class DistinctFlowImpl$collect$2 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ DistinctFlowImpl f15174a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Ref$ObjectRef f15175c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ c f15176e;

    DistinctFlowImpl$collect$2(DistinctFlowImpl distinctFlowImpl, Ref$ObjectRef ref$ObjectRef, c cVar) {
        this.f15174a = distinctFlowImpl;
        this.f15175c = ref$ObjectRef;
        this.f15176e = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlinx.coroutines.flow.c
    public final Object emit(Object obj, e8.c cVar) throws Throwable {
        DistinctFlowImpl$collect$2$emit$1 distinctFlowImpl$collect$2$emit$1;
        if (cVar instanceof DistinctFlowImpl$collect$2$emit$1) {
            distinctFlowImpl$collect$2$emit$1 = (DistinctFlowImpl$collect$2$emit$1) cVar;
            int i10 = distinctFlowImpl$collect$2$emit$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                distinctFlowImpl$collect$2$emit$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, cVar);
            }
        } else {
            distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, cVar);
        }
        Object obj2 = distinctFlowImpl$collect$2$emit$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = distinctFlowImpl$collect$2$emit$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj2);
            ?? Invoke = this.f15174a.f15172c.invoke(obj);
            T t10 = this.f15175c.element;
            if (t10 != kotlinx.coroutines.flow.internal.m.f15242a && ((Boolean) this.f15174a.f15173e.invoke(t10, Invoke)).booleanValue()) {
                return z7.m.f18844a;
            }
            this.f15175c.element = Invoke;
            c cVar2 = this.f15176e;
            distinctFlowImpl$collect$2$emit$1.label = 1;
            if (cVar2.emit(obj, distinctFlowImpl$collect$2$emit$1) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj2);
        }
        return z7.m.f18844a;
    }
}
