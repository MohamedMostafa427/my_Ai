package x6;

import b7.e0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f18534a = new k().d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f18535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f18536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e0 f18537d;

    static {
        e0 e0VarR = e0.R();
        f18535b = e0VarR;
        f18536c = e0VarR;
        f18537d = e0VarR;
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
