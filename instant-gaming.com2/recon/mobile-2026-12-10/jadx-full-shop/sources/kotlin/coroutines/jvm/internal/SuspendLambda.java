package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SuspendLambda extends ContinuationImpl implements kotlin.jvm.internal.h {
    private final int arity;

    public SuspendLambda(int i10, e8.c cVar) {
        super(cVar);
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strG = l.g(this);
        j.e(strG, "renderLambdaToString(...)");
        return strG;
    }
}
