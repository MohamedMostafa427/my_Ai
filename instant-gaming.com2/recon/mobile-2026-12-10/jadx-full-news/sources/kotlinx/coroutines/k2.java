package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
class k2 extends a {
    public k2(kotlin.coroutines.d dVar, boolean z10) {
        super(dVar, true, z10);
    }

    @Override // kotlinx.coroutines.y1
    protected boolean l0(Throwable th) {
        j0.a(getContext(), th);
        return true;
    }
}
