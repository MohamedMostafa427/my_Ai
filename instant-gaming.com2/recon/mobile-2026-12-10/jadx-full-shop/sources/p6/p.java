package p6;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p f16628a = new p();

    private p() {
    }

    static p a() {
        return f16628a;
    }

    public static p b(p pVar) throws GeneralSecurityException {
        if (pVar != null) {
            return pVar;
        }
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
