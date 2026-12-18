package androidx.work.impl.utils;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5843a;

    static {
        String strI = androidx.work.t.i("WakeLocks");
        kotlin.jvm.internal.k.e(strI, "tagWithPrefix(...)");
        f5843a = strI;
    }

    public static final PowerManager.WakeLock a(Context context, String tag) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(tag, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String str = "WorkManager: " + tag;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, str);
        o0 o0Var = o0.f5844a;
        synchronized (o0Var) {
        }
        kotlin.jvm.internal.k.c(wakeLockNewWakeLock);
        return wakeLockNewWakeLock;
    }
}
