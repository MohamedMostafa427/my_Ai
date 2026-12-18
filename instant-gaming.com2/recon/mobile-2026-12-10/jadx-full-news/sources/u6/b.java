package u6;

import b7.e0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f17643a = new a().d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f17644b = e0.R();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f17645c = e0.R();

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
