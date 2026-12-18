package p6;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p f16612a = new p();

    private p() {
    }

    static p a() {
        return f16612a;
    }

    public static p b(p pVar) throws GeneralSecurityException {
        if (pVar != null) {
            return pVar;
        }
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
