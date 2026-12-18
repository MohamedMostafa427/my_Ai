package kotlinx.coroutines.channels;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
/* synthetic */ class BufferedChannel$bindCancellationFunResult$1 extends FunctionReferenceImpl implements m8.q {
    BufferedChannel$bindCancellationFunResult$1(Object obj) {
        super(3, obj, BufferedChannel.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    public final void d(Throwable th, Object obj, kotlin.coroutines.d dVar) {
        ((BufferedChannel) this.receiver).E0(th, obj, dVar);
    }

    @Override // m8.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        d((Throwable) obj, ((h) obj2).k(), (kotlin.coroutines.d) obj3);
        return z7.m.f18844a;
    }
}
