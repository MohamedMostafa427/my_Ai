package androidx.room;

import java.util.Set;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class InvalidationTracker$implementation$1 extends FunctionReferenceImpl implements m8.l {
    InvalidationTracker$implementation$1(Object obj) {
        super(1, obj, InvalidationTracker.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
    }

    public final void d(Set p10) {
        kotlin.jvm.internal.j.f(p10, "p0");
        ((InvalidationTracker) this.receiver).p(p10);
    }

    @Override // m8.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        d((Set) obj);
        return z7.m.f18844a;
    }
}
