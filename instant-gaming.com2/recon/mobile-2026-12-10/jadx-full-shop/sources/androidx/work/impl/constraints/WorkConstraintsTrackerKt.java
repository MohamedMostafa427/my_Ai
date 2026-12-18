package androidx.work.impl.constraints;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.work.t;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.u1;
import n2.m0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkConstraintsTrackerKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5607a;

    static {
        String strI = t.i("WorkConstraintsTracker");
        kotlin.jvm.internal.j.e(strI, "tagWithPrefix(...)");
        f5607a = strI;
    }

    public static final NetworkRequestConstraintController a(Context context) {
        kotlin.jvm.internal.j.f(context, "context");
        Object systemService = context.getSystemService("connectivity");
        kotlin.jvm.internal.j.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return new NetworkRequestConstraintController((ConnectivityManager) systemService, 0L, 2, null);
    }

    public static final u1 c(WorkConstraintsTracker workConstraintsTracker, m0 spec, h0 dispatcher, h listener) {
        kotlin.jvm.internal.j.f(workConstraintsTracker, "<this>");
        kotlin.jvm.internal.j.f(spec, "spec");
        kotlin.jvm.internal.j.f(dispatcher, "dispatcher");
        kotlin.jvm.internal.j.f(listener, "listener");
        return kotlinx.coroutines.i.d(kotlinx.coroutines.m0.a(dispatcher), null, null, new WorkConstraintsTrackerKt$listen$1(workConstraintsTracker, spec, listener, null), 3, null);
    }
}
