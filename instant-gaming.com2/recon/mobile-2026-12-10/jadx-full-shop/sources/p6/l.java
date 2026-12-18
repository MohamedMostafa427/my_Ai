package p6;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CopyOnWriteArrayList f16627a = new CopyOnWriteArrayList();

    public static k a(String str) throws GeneralSecurityException {
        for (k kVar : f16627a) {
            if (kVar.a(str)) {
                return kVar;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: " + str);
    }
}
