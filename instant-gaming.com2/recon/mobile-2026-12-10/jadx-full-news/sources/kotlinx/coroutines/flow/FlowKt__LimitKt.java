package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class FlowKt__LimitKt {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f15171a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m8.p f15172c;

        public a(b bVar, m8.p pVar) {
            this.f15171a = bVar;
            this.f15172c = pVar;
        }

        @Override // kotlinx.coroutines.flow.b
        public Object a(c cVar, e8.c cVar2) {
            Object objA = this.f15171a.a(new FlowKt__LimitKt$dropWhile$1$1(new Ref$BooleanRef(), cVar, this.f15172c), cVar2);
            return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18828a;
        }
    }

    public static final b a(b bVar, m8.p pVar) {
        return new a(bVar, pVar);
    }

    public static final b b(b bVar, m8.p pVar) {
        return new FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1(bVar, pVar);
    }
}
