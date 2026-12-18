package y2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class g extends p3.h implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.a f18609e;

    public g(long j10) {
        super(j10);
    }

    @Override // y2.h
    public void a(int i10) {
        if (i10 >= 40) {
            b();
        } else if (i10 >= 20 || i10 == 15) {
            m(h() / 2);
        }
    }

    @Override // y2.h
    public /* bridge */ /* synthetic */ w2.c c(u2.b bVar) {
        return (w2.c) super.l(bVar);
    }

    @Override // y2.h
    public /* bridge */ /* synthetic */ w2.c d(u2.b bVar, w2.c cVar) {
        return (w2.c) super.k(bVar, cVar);
    }

    @Override // y2.h
    public void e(h.a aVar) {
        this.f18609e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p3.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(w2.c cVar) {
        return cVar == null ? super.i(null) : cVar.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p3.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(u2.b bVar, w2.c cVar) {
        h.a aVar = this.f18609e;
        if (aVar == null || cVar == null) {
            return;
        }
        aVar.c(cVar);
    }
}
