package kotlinx.coroutines.flow.internal;

import x8.w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class g extends w {
    public g(kotlin.coroutines.d dVar, e8.c cVar) {
        super(dVar, cVar);
    }

    @Override // kotlinx.coroutines.y1
    public boolean O(Throwable th) {
        if (th instanceof ChildCancelledException) {
            return true;
        }
        return J(th);
    }
}
