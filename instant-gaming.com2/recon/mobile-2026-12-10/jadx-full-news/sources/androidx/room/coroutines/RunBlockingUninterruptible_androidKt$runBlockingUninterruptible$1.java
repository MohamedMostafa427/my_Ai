package androidx.room.coroutines;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.o1;
import kotlinx.coroutines.v;
import kotlinx.coroutines.x;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1", f = "RunBlockingUninterruptible.android.kt", l = {}, m = "invokeSuspend")
final class RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1 extends SuspendLambda implements p {
    final /* synthetic */ p $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    @kotlin.coroutines.jvm.internal.d(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1", f = "RunBlockingUninterruptible.android.kt", l = {52}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p {
        final /* synthetic */ p $block;
        final /* synthetic */ v $deferred;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(v vVar, p pVar, e8.c cVar) {
            super(2, cVar);
            this.$deferred = vVar;
            this.$block = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e8.c create(Object obj, e8.c cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$deferred, this.$block, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            v vVar;
            Object objB;
            Object objF = kotlin.coroutines.intrinsics.a.f();
            int i10 = this.label;
            if (i10 == 0) {
                kotlin.d.b(obj);
                l0 l0Var = (l0) this.L$0;
                v vVar2 = this.$deferred;
                p pVar = this.$block;
                try {
                    Result.a aVar = Result.f14927a;
                    this.L$0 = vVar2;
                    this.label = 1;
                    obj = pVar.invoke(l0Var, this);
                    if (obj == objF) {
                        return objF;
                    }
                    vVar = vVar2;
                } catch (Throwable th) {
                    th = th;
                    vVar = vVar2;
                    Result.a aVar2 = Result.f14927a;
                    objB = Result.b(kotlin.d.a(th));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vVar = (v) this.L$0;
                try {
                    kotlin.d.b(obj);
                } catch (Throwable th2) {
                    th = th2;
                    Result.a aVar3 = Result.f14927a;
                    objB = Result.b(kotlin.d.a(th));
                }
            }
            objB = Result.b(obj);
            x.c(vVar, objB);
            return m.f18828a;
        }

        @Override // m8.p
        public final Object invoke(l0 l0Var, e8.c cVar) {
            return ((AnonymousClass1) create(l0Var, cVar)).invokeSuspend(m.f18828a);
        }
    }

    /* JADX INFO: renamed from: androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    @kotlin.coroutines.jvm.internal.d(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2", f = "RunBlockingUninterruptible.android.kt", l = {58}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements p {
        final /* synthetic */ v $deferred;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(v vVar, e8.c cVar) {
            super(2, cVar);
            this.$deferred = vVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e8.c create(Object obj, e8.c cVar) {
            return new AnonymousClass2(this.$deferred, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = kotlin.coroutines.intrinsics.a.f();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
                return obj;
            }
            kotlin.d.b(obj);
            v vVar = this.$deferred;
            this.label = 1;
            Object objF2 = vVar.F(this);
            return objF2 == objF ? objF : objF2;
        }

        @Override // m8.p
        public final Object invoke(l0 l0Var, e8.c cVar) {
            return ((AnonymousClass2) create(l0Var, cVar)).invokeSuspend(m.f18828a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1(p pVar, e8.c cVar) {
        super(2, cVar);
        this.$block = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1 runBlockingUninterruptible_androidKt$runBlockingUninterruptible$1 = new RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1(this.$block, cVar);
        runBlockingUninterruptible_androidKt$runBlockingUninterruptible$1.L$0 = obj;
        return runBlockingUninterruptible_androidKt$runBlockingUninterruptible$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.f();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.d.b(obj);
        kotlin.coroutines.d.b bVarA = ((l0) this.L$0).q().a(kotlin.coroutines.c.f14981b);
        k.c(bVarA);
        kotlin.coroutines.c cVar = (kotlin.coroutines.c) bVarA;
        v vVarB = x.b(null, 1, null);
        kotlinx.coroutines.g.c(o1.f15272a, cVar, CoroutineStart.UNDISPATCHED, new AnonymousClass1(vVarB, this.$block, null));
        while (!vVarB.i0()) {
            try {
                return kotlinx.coroutines.g.e(cVar, new AnonymousClass2(vVarB, null));
            } catch (InterruptedException unused) {
            }
        }
        return vVarB.e();
    }

    @Override // m8.p
    public final Object invoke(l0 l0Var, e8.c cVar) {
        return ((RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1) create(l0Var, cVar)).invokeSuspend(m.f18828a);
    }
}
