package kotlinx.coroutines.channels;

import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class m extends e implements n {
    public m(kotlin.coroutines.d dVar, d dVar2) {
        super(dVar, dVar2, true, true);
    }

    @Override // kotlinx.coroutines.a
    protected void S0(Throwable th, boolean z10) {
        if (W0().o(th) || z10) {
            return;
        }
        j0.a(getContext(), th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.a
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public void T0(z7.m mVar) {
        q.a.a(W0(), null, 1, null);
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.y1, kotlinx.coroutines.u1
    public boolean b() {
        return super.b();
    }

    @Override // kotlinx.coroutines.channels.n
    public /* bridge */ /* synthetic */ q j() {
        return V0();
    }
}
