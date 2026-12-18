package androidx.room;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Set;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ObservedTableVersions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlinx.coroutines.flow.l f4516a;

    public ObservedTableVersions(int i10) {
        this.f4516a = kotlinx.coroutines.flow.r.a(new int[i10]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kotlinx.coroutines.flow.c cVar, e8.c cVar2) throws Throwable {
        ObservedTableVersions$collect$1 observedTableVersions$collect$1;
        if (cVar2 instanceof ObservedTableVersions$collect$1) {
            observedTableVersions$collect$1 = (ObservedTableVersions$collect$1) cVar2;
            int i10 = observedTableVersions$collect$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                observedTableVersions$collect$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                observedTableVersions$collect$1 = new ObservedTableVersions$collect$1(this, cVar2);
            }
        } else {
            observedTableVersions$collect$1 = new ObservedTableVersions$collect$1(this, cVar2);
        }
        Object obj = observedTableVersions$collect$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = observedTableVersions$collect$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            kotlinx.coroutines.flow.l lVar = this.f4516a;
            observedTableVersions$collect$1.label = 1;
            if (lVar.a(cVar, observedTableVersions$collect$1) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(Set tableIds) {
        Object value;
        int[] iArr;
        kotlin.jvm.internal.j.f(tableIds, "tableIds");
        if (tableIds.isEmpty()) {
            return;
        }
        kotlinx.coroutines.flow.l lVar = this.f4516a;
        do {
            value = lVar.getValue();
            int[] iArr2 = (int[]) value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = tableIds.contains(Integer.valueOf(i10)) ? iArr2[i10] + 1 : iArr2[i10];
            }
        } while (!lVar.b(value, iArr));
    }
}
