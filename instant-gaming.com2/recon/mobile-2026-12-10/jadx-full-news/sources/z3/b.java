package z3;

import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.w0;
import com.facebook.z;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18768b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f18767a = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Set f18769c = new HashSet();

    private b() {
    }

    public static final void a() {
        if (m4.a.c(b.class)) {
            return;
        }
        try {
            f18767a.c();
            Set set = f18769c;
            if (set != null && !set.isEmpty()) {
                f18768b = true;
            }
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }

    public static final boolean b(String eventName) {
        if (m4.a.c(b.class)) {
            return false;
        }
        try {
            k.f(eventName, "eventName");
            if (f18768b) {
                return f18769c.contains(eventName);
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, b.class);
            return false;
        }
    }

    private final void c() {
        HashSet hashSetM;
        if (m4.a.c(this)) {
            return;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(z.n(), false);
            if (sVarV == null || (hashSetM = w0.m(sVarV.c())) == null) {
                return;
            }
            f18769c = hashSetM;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
