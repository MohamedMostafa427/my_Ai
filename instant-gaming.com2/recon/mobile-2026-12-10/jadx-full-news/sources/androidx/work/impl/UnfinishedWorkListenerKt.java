package androidx.work.impl;

import android.content.Context;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class UnfinishedWorkListenerKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f5551b;

    static {
        String strI = androidx.work.t.i("UnfinishedWorkListener");
        kotlin.jvm.internal.k.e(strI, "tagWithPrefix(...)");
        f5550a = strI;
        f5551b = TimeUnit.HOURS.toMillis(1L);
    }

    public static final void c(kotlinx.coroutines.l0 l0Var, Context appContext, androidx.work.b configuration, WorkDatabase db) {
        kotlin.jvm.internal.k.f(l0Var, "<this>");
        kotlin.jvm.internal.k.f(appContext, "appContext");
        kotlin.jvm.internal.k.f(configuration, "configuration");
        kotlin.jvm.internal.k.f(db, "db");
        if (androidx.work.impl.utils.g0.b(appContext, configuration)) {
            kotlinx.coroutines.flow.d.q(kotlinx.coroutines.flow.d.u(kotlinx.coroutines.flow.d.i(kotlinx.coroutines.flow.d.h(kotlinx.coroutines.flow.d.w(db.X().e(), new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1(null)))), new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$2(appContext, null)), l0Var);
        }
    }
}
