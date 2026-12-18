package kotlinx.coroutines.channels;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.u1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ProduceKt {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a implements m8.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.l f15129a;

        a(kotlinx.coroutines.l lVar) {
            this.f15129a = lVar;
        }

        public final void a(Throwable th) {
            kotlinx.coroutines.l lVar = this.f15129a;
            Result.a aVar = Result.f14944a;
            lVar.resumeWith(Result.b(z7.m.f18844a));
        }

        @Override // m8.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return z7.m.f18844a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(n nVar, m8.a aVar, e8.c cVar) throws Throwable {
        ProduceKt$awaitClose$1 produceKt$awaitClose$1;
        if (cVar instanceof ProduceKt$awaitClose$1) {
            produceKt$awaitClose$1 = (ProduceKt$awaitClose$1) cVar;
            int i10 = produceKt$awaitClose$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                produceKt$awaitClose$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(cVar);
            }
        } else {
            produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(cVar);
        }
        Object obj = produceKt$awaitClose$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = produceKt$awaitClose$1.label;
        try {
            if (i11 == 0) {
                kotlin.d.b(obj);
                if (produceKt$awaitClose$1.getContext().a(u1.f15361f) != nVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                produceKt$awaitClose$1.L$0 = nVar;
                produceKt$awaitClose$1.L$1 = aVar;
                produceKt$awaitClose$1.label = 1;
                kotlinx.coroutines.n nVar2 = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.a.d(produceKt$awaitClose$1), 1);
                nVar2.E();
                nVar.u(new a(nVar2));
                Object objY = nVar2.y();
                if (objY == kotlin.coroutines.intrinsics.a.f()) {
                    kotlin.coroutines.jvm.internal.f.c(produceKt$awaitClose$1);
                }
                if (objY == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (m8.a) produceKt$awaitClose$1.L$1;
                kotlin.d.b(obj);
            }
            aVar.invoke();
            return z7.m.f18844a;
        } catch (Throwable th) {
            aVar.invoke();
            throw th;
        }
    }

    public static final p b(l0 l0Var, kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, m8.l lVar, m8.p pVar) {
        m mVar = new m(f0.k(l0Var, dVar), g.b(i10, bufferOverflow, null, 4, null));
        if (lVar != null) {
            mVar.n(lVar);
        }
        mVar.U0(coroutineStart, mVar, pVar);
        return mVar;
    }

    public static final p c(l0 l0Var, kotlin.coroutines.d dVar, int i10, m8.p pVar) {
        return b(l0Var, dVar, i10, BufferOverflow.SUSPEND, CoroutineStart.DEFAULT, null, pVar);
    }

    public static /* synthetic */ p d(l0 l0Var, kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, m8.l lVar, m8.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            dVar = EmptyCoroutineContext.f14994a;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i11 & 8) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        if ((i11 & 16) != 0) {
            lVar = null;
        }
        m8.l lVar2 = lVar;
        return b(l0Var, dVar, i10, bufferOverflow, coroutineStart, lVar2, pVar);
    }
}
