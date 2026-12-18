package x4;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class q implements v4.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f18266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f18267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f18268c;

    q(Set set, p pVar, t tVar) {
        this.f18266a = set;
        this.f18267b = pVar;
        this.f18268c = tVar;
    }

    @Override // v4.i
    public v4.h a(String str, Class cls, v4.c cVar, v4.g gVar) {
        if (this.f18266a.contains(cVar)) {
            return new s(this.f18267b, str, cVar, gVar, this.f18268c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.f18266a));
    }
}
