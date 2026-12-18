package kotlinx.coroutines;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        return z7.m.f18844a;
    }
}
