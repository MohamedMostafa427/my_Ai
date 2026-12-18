package kotlinx.coroutines;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
/* synthetic */ class JobKt__JobKt$invokeOnCompletion$1 extends FunctionReferenceImpl implements m8.l {
    JobKt__JobKt$invokeOnCompletion$1(Object obj) {
        super(1, obj, x1.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
    }

    public final void d(Throwable th) {
        ((x1) this.receiver).x(th);
    }

    @Override // m8.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        d((Throwable) obj);
        return z7.m.f18828a;
    }
}
