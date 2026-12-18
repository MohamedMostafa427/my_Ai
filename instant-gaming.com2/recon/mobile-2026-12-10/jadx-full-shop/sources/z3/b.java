package z3;

import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.z;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18784b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f18783a = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Set f18785c = new HashSet();

    private b() {
    }

    public static final void a() {
        if (m4.a.c(b.class)) {
            return;
        }
        try {
            f18783a.c();
            Set set = f18785c;
            if (set != null && !set.isEmpty()) {
                f18784b = true;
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
            j.f(eventName, "eventName");
            if (f18784b) {
                return f18785c.contains(eventName);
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
            if (sVarV == null || (hashSetM = y0.m(sVarV.c())) == null) {
                return;
            }
            f18785c = hashSetM;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
