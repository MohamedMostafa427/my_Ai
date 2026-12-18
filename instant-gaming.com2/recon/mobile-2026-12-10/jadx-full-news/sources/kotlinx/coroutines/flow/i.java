package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m8.l f15202a = new m8.l() { // from class: kotlinx.coroutines.flow.g
        @Override // m8.l
        public final Object invoke(Object obj) {
            return i.d(obj);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m8.p f15203b = new m8.p() { // from class: kotlinx.coroutines.flow.h
        @Override // m8.p
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(i.c(obj, obj2));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(Object obj, Object obj2) {
        return kotlin.jvm.internal.k.a(obj, obj2);
    }

    public static final b e(b bVar) {
        return bVar instanceof q ? bVar : f(bVar, f15202a, f15203b);
    }

    private static final b f(b bVar, m8.l lVar, m8.p pVar) {
        if (bVar instanceof DistinctFlowImpl) {
            DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) bVar;
            if (distinctFlowImpl.f15156c == lVar && distinctFlowImpl.f15157e == pVar) {
                return bVar;
            }
        }
        return new DistinctFlowImpl(bVar, lVar, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj) {
        return obj;
    }
}
