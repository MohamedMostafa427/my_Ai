package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractFlow implements b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.b
    public final Object a(c cVar, e8.c cVar2) throws Throwable {
        AbstractFlow$collect$1 abstractFlow$collect$1;
        Throwable th;
        SafeCollector safeCollector;
        if (cVar2 instanceof AbstractFlow$collect$1) {
            abstractFlow$collect$1 = (AbstractFlow$collect$1) cVar2;
            int i10 = abstractFlow$collect$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                abstractFlow$collect$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                abstractFlow$collect$1 = new AbstractFlow$collect$1(this, cVar2);
            }
        } else {
            abstractFlow$collect$1 = new AbstractFlow$collect$1(this, cVar2);
        }
        Object obj = abstractFlow$collect$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = abstractFlow$collect$1.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            safeCollector = (SafeCollector) abstractFlow$collect$1.L$0;
            try {
                kotlin.d.b(obj);
                safeCollector.releaseIntercepted();
                return z7.m.f18828a;
            } catch (Throwable th2) {
                th = th2;
                safeCollector.releaseIntercepted();
                throw th;
            }
        }
        kotlin.d.b(obj);
        SafeCollector safeCollector2 = new SafeCollector(cVar, abstractFlow$collect$1.getContext());
        try {
            abstractFlow$collect$1.L$0 = safeCollector2;
            abstractFlow$collect$1.label = 1;
            if (d(safeCollector2, abstractFlow$collect$1) == objF) {
                return objF;
            }
            safeCollector = safeCollector2;
            safeCollector.releaseIntercepted();
            return z7.m.f18828a;
        } catch (Throwable th3) {
            th = th3;
            safeCollector = safeCollector2;
            safeCollector.releaseIntercepted();
            throw th;
        }
    }

    public abstract Object d(c cVar, e8.c cVar2);
}
