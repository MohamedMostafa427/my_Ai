package androidx.room;

import java.util.Set;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class InvalidationTracker$implementation$1 extends FunctionReferenceImpl implements m8.l {
    InvalidationTracker$implementation$1(Object obj) {
        super(1, obj, InvalidationTracker.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
    }

    public final void d(Set p10) {
        kotlin.jvm.internal.k.f(p10, "p0");
        ((InvalidationTracker) this.receiver).p(p10);
    }

    @Override // m8.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        d((Set) obj);
        return z7.m.f18828a;
    }
}
