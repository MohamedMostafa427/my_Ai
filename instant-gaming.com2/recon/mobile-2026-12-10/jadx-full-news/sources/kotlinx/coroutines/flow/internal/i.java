package kotlinx.coroutines.flow.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    public static final void a(AbortFlowException abortFlowException, Object obj) {
        if (abortFlowException.f15204a != obj) {
            throw abortFlowException;
        }
    }
}
