package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m8.l f15218a = new m8.l() { // from class: kotlinx.coroutines.flow.g
        @Override // m8.l
        public final Object invoke(Object obj) {
            return i.d(obj);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m8.p f15219b = new m8.p() { // from class: kotlinx.coroutines.flow.h
        @Override // m8.p
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(i.c(obj, obj2));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(Object obj, Object obj2) {
        return kotlin.jvm.internal.j.a(obj, obj2);
    }

    public static final b e(b bVar) {
        return bVar instanceof q ? bVar : f(bVar, f15218a, f15219b);
    }

    private static final b f(b bVar, m8.l lVar, m8.p pVar) {
        if (bVar instanceof DistinctFlowImpl) {
            DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) bVar;
            if (distinctFlowImpl.f15172c == lVar && distinctFlowImpl.f15173e == pVar) {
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
