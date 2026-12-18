package d7;

import p6.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f13066a;

    private b(a aVar) {
        this.f13066a = aVar;
    }

    public static b a(byte[] bArr, p pVar) {
        if (pVar != null) {
            return new b(a.a(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    public int b() {
        return this.f13066a.c();
    }
}
