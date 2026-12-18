package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final b a(b bVar, int i10, BufferOverflow bufferOverflow) {
        return f.a(bVar, i10, bufferOverflow);
    }

    public static final b c(m8.p pVar) {
        return e.a(pVar);
    }

    public static final b d(b bVar, m8.q qVar) {
        return FlowKt__ErrorsKt.a(bVar, qVar);
    }

    public static final Object e(b bVar, c cVar, e8.c cVar2) {
        return FlowKt__ErrorsKt.b(bVar, cVar, cVar2);
    }

    public static final b f(m8.p pVar) {
        return e.b(pVar);
    }

    public static final Object g(b bVar, e8.c cVar) {
        return FlowKt__CollectKt.a(bVar, cVar);
    }

    public static final b h(b bVar) {
        return f.c(bVar);
    }

    public static final b i(b bVar) {
        return i.e(bVar);
    }

    public static final b j(b bVar, m8.p pVar) {
        return FlowKt__LimitKt.a(bVar, pVar);
    }

    public static final Object k(c cVar, kotlinx.coroutines.channels.p pVar, e8.c cVar2) {
        return FlowKt__ChannelsKt.b(cVar, pVar, cVar2);
    }

    public static final Object l(c cVar, b bVar, e8.c cVar2) {
        return FlowKt__CollectKt.b(cVar, bVar, cVar2);
    }

    public static final void m(c cVar) {
        FlowKt__EmittersKt.b(cVar);
    }

    public static final Object n(b bVar, e8.c cVar) {
        return FlowKt__ReduceKt.a(bVar, cVar);
    }

    public static final Object o(b bVar, e8.c cVar) {
        return FlowKt__ReduceKt.b(bVar, cVar);
    }

    public static final b p(m8.p pVar) {
        return e.c(pVar);
    }

    public static final u1 q(b bVar, l0 l0Var) {
        return FlowKt__CollectKt.c(bVar, l0Var);
    }

    public static final b r(Iterable iterable) {
        return j.a(iterable);
    }

    public static final b s(b... bVarArr) {
        return j.b(bVarArr);
    }

    public static final b t(b bVar, m8.q qVar) {
        return FlowKt__EmittersKt.d(bVar, qVar);
    }

    public static final b u(b bVar, m8.p pVar) {
        return FlowKt__TransformKt.a(bVar, pVar);
    }

    public static final b v(b bVar, m8.p pVar) {
        return FlowKt__EmittersKt.e(bVar, pVar);
    }

    public static final b w(b bVar, m8.r rVar) {
        return FlowKt__ErrorsKt.e(bVar, rVar);
    }

    public static final b x(b bVar, m8.p pVar) {
        return FlowKt__LimitKt.b(bVar, pVar);
    }
}
