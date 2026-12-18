package x4;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class q implements v4.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f18250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f18251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f18252c;

    q(Set set, p pVar, t tVar) {
        this.f18250a = set;
        this.f18251b = pVar;
        this.f18252c = tVar;
    }

    @Override // v4.i
    public v4.h a(String str, Class cls, v4.c cVar, v4.g gVar) {
        if (this.f18250a.contains(cVar)) {
            return new s(this.f18251b, str, cVar, gVar, this.f18252c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.f18250a));
    }
}
