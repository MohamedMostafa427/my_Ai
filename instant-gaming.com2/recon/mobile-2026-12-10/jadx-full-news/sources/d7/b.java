package d7;

import p6.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f13049a;

    private b(a aVar) {
        this.f13049a = aVar;
    }

    public static b a(byte[] bArr, p pVar) {
        if (pVar != null) {
            return new b(a.a(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    public int b() {
        return this.f13049a.c();
    }
}
