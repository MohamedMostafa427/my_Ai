package o3;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements u2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f15947b = new a();

    private a() {
    }

    public static a c() {
        return f15947b;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
    }
}
