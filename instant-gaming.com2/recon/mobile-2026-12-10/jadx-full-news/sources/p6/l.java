package p6;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CopyOnWriteArrayList f16611a = new CopyOnWriteArrayList();

    public static k a(String str) throws GeneralSecurityException {
        for (k kVar : f16611a) {
            if (kVar.a(str)) {
                return kVar;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: " + str);
    }
}
