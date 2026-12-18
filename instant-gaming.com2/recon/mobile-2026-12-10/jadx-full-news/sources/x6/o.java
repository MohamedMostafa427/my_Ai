package x6;

import b7.e0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f18518a = new k().d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f18519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f18520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e0 f18521d;

    static {
        e0 e0VarR = e0.R();
        f18519b = e0VarR;
        f18520c = e0VarR;
        f18521d = e0VarR;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() {
        b();
    }

    public static void b() {
        r.f();
        h.d();
        k.p(true);
        if (t6.a.a()) {
            return;
        }
        c.o(true);
    }
}
