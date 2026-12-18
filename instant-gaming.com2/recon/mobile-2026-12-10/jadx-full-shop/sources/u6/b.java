package u6;

import b7.e0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f17658a = new a().d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f17659b = e0.R();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f17660c = e0.R();

    static {
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() {
        c.e();
        if (t6.a.a()) {
            return;
        }
        a.m(true);
    }
}
