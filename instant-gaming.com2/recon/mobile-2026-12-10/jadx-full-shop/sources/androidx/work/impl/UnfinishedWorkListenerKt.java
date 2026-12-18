package androidx.work.impl;

import android.content.Context;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class UnfinishedWorkListenerKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f5546b;

    static {
        String strI = androidx.work.t.i("UnfinishedWorkListener");
        kotlin.jvm.internal.j.e(strI, "tagWithPrefix(...)");
        f5545a = strI;
        f5546b = TimeUnit.HOURS.toMillis(1L);
    }

    public static final void c(kotlinx.coroutines.l0 l0Var, Context appContext, androidx.work.b configuration, WorkDatabase db) {
        kotlin.jvm.internal.j.f(l0Var, "<this>");
        kotlin.jvm.internal.j.f(appContext, "appContext");
        kotlin.jvm.internal.j.f(configuration, "configuration");
        kotlin.jvm.internal.j.f(db, "db");
        if (androidx.work.impl.utils.g0.b(appContext, configuration)) {
            kotlinx.coroutines.flow.d.q(kotlinx.coroutines.flow.d.u(kotlinx.coroutines.flow.d.i(kotlinx.coroutines.flow.d.h(kotlinx.coroutines.flow.d.w(db.X().e(), new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1(null)))), new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$2(appContext, null)), l0Var);
        }
    }
}
