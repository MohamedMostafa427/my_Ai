package androidx.work.impl.constraints;

import android.net.NetworkRequest;
import android.os.Build;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.channels.q;
import kotlinx.coroutines.u1;
import m8.l;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1", f = "WorkConstraintsTracker.kt", l = {180}, m = "invokeSuspend")
final class NetworkRequestConstraintController$track$1 extends SuspendLambda implements p {
    final /* synthetic */ androidx.work.d $constraints;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NetworkRequestConstraintController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NetworkRequestConstraintController$track$1(androidx.work.d dVar, NetworkRequestConstraintController networkRequestConstraintController, e8.c cVar) {
        super(2, cVar);
        this.$constraints = dVar;
        this.this$0 = networkRequestConstraintController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m h(u1 u1Var, n nVar, b bVar) {
        u1.a.a(u1Var, null, 1, null);
        nVar.t(bVar);
        return m.f18828a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m i(m8.a aVar) {
        aVar.invoke();
        return m.f18828a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        NetworkRequestConstraintController$track$1 networkRequestConstraintController$track$1 = new NetworkRequestConstraintController$track$1(this.$constraints, this.this$0, cVar);
        networkRequestConstraintController$track$1.L$0 = obj;
        return networkRequestConstraintController$track$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            final n nVar = (n) this.L$0;
            NetworkRequest networkRequestD = this.$constraints.d();
            if (networkRequestD == null) {
                q.a.a(nVar.j(), null, 1, null);
                return m.f18828a;
            }
            final u1 u1VarD = kotlinx.coroutines.i.d(nVar, null, null, new NetworkRequestConstraintController$track$1$timeoutJob$1(this.this$0, nVar, null), 3, null);
            l lVar = new l() { // from class: androidx.work.impl.constraints.e
                @Override // m8.l
                public final Object invoke(Object obj2) {
                    return NetworkRequestConstraintController$track$1.h(u1VarD, nVar, (b) obj2);
                }
            };
            final m8.a aVarB = Build.VERSION.SDK_INT >= 30 ? k.f5648a.b(this.this$0.f5607a, networkRequestD, lVar) : d.f5636b.b(this.this$0.f5607a, networkRequestD, lVar);
            m8.a aVar = new m8.a() { // from class: androidx.work.impl.constraints.f
                @Override // m8.a
                public final Object invoke() {
                    return NetworkRequestConstraintController$track$1.i(aVarB);
                }
            };
            this.label = 1;
            if (ProduceKt.a(nVar, aVar, this) == objF) {
                return objF;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
        }
        return m.f18828a;
    }

    @Override // m8.p
    public final Object invoke(n nVar, e8.c cVar) {
        return ((NetworkRequestConstraintController$track$1) create(nVar, cVar)).invokeSuspend(m.f18828a);
    }
}
