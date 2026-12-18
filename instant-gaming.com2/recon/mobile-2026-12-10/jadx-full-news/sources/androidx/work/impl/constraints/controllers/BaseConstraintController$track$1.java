package androidx.work.impl.constraints.controllers;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.n;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.work.impl.constraints.controllers.BaseConstraintController$track$1", f = "ContraintControllers.kt", l = {63}, m = "invokeSuspend")
final class BaseConstraintController$track$1 extends SuspendLambda implements p {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BaseConstraintController this$0;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements androidx.work.impl.constraints.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseConstraintController f5621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f5622b;

        a(BaseConstraintController baseConstraintController, n nVar) {
            this.f5621a = baseConstraintController;
            this.f5622b = nVar;
        }

        @Override // androidx.work.impl.constraints.a
        public void a(Object obj) {
            this.f5622b.j().t(this.f5621a.e(obj) ? new androidx.work.impl.constraints.b.C0078b(this.f5621a.d()) : androidx.work.impl.constraints.b.a.f5615a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseConstraintController$track$1(BaseConstraintController baseConstraintController, e8.c cVar) {
        super(2, cVar);
        this.this$0 = baseConstraintController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m d(BaseConstraintController baseConstraintController, a aVar) {
        baseConstraintController.f5620a.g(aVar);
        return m.f18828a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        BaseConstraintController$track$1 baseConstraintController$track$1 = new BaseConstraintController$track$1(this.this$0, cVar);
        baseConstraintController$track$1.L$0 = obj;
        return baseConstraintController$track$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            n nVar = (n) this.L$0;
            final a aVar = new a(this.this$0, nVar);
            this.this$0.f5620a.c(aVar);
            final BaseConstraintController baseConstraintController = this.this$0;
            m8.a aVar2 = new m8.a() { // from class: androidx.work.impl.constraints.controllers.a
                @Override // m8.a
                public final Object invoke() {
                    return BaseConstraintController$track$1.d(baseConstraintController, aVar);
                }
            };
            this.label = 1;
            if (ProduceKt.a(nVar, aVar2, this) == objF) {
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
        return ((BaseConstraintController$track$1) create(nVar, cVar)).invokeSuspend(m.f18828a);
    }
}
