package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class FlowKt__LimitKt {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f15187a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m8.p f15188c;

        public a(b bVar, m8.p pVar) {
            this.f15187a = bVar;
            this.f15188c = pVar;
        }

        @Override // kotlinx.coroutines.flow.b
        public Object a(c cVar, e8.c cVar2) {
            Object objA = this.f15187a.a(new FlowKt__LimitKt$dropWhile$1$1(new Ref$BooleanRef(), cVar, this.f15188c), cVar2);
            return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18844a;
        }
    }

    public static final b a(b bVar, m8.p pVar) {
        return new a(bVar, pVar);
    }

    public static final b b(b bVar, m8.p pVar) {
        return new FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1(bVar, pVar);
    }
}
