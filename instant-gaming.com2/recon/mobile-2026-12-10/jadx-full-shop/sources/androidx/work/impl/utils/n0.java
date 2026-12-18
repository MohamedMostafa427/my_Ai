package androidx.work.impl.utils;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5838a;

    static {
        String strI = androidx.work.t.i("WakeLocks");
        kotlin.jvm.internal.j.e(strI, "tagWithPrefix(...)");
        f5838a = strI;
    }

    public static final PowerManager.WakeLock a(Context context, String tag) {
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(tag, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        kotlin.jvm.internal.j.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String str = "WorkManager: " + tag;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, str);
        o0 o0Var = o0.f5839a;
        synchronized (o0Var) {
        }
        kotlin.jvm.internal.j.c(wakeLockNewWakeLock);
        return wakeLockNewWakeLock;
    }
}
