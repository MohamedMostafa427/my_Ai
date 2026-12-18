package androidx.work.impl.utils;

import android.content.Context;
import android.os.Build;
import java.util.concurrent.Executor;
import kotlinx.coroutines.n1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkForegroundKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5777a;

    static {
        String strI = androidx.work.t.i("WorkForegroundRunnable");
        kotlin.jvm.internal.k.e(strI, "tagWithPrefix(...)");
        f5777a = strI;
    }

    public static final Object b(Context context, n2.m0 m0Var, androidx.work.s sVar, androidx.work.j jVar, o2.b bVar, e8.c cVar) {
        if (!m0Var.f15723q || Build.VERSION.SDK_INT >= 31) {
            return z7.m.f18828a;
        }
        Executor executorB = bVar.b();
        kotlin.jvm.internal.k.e(executorB, "getMainThreadExecutor(...)");
        Object objG = kotlinx.coroutines.g.g(n1.b(executorB), new WorkForegroundKt$workForeground$2(sVar, m0Var, jVar, context, null), cVar);
        return objG == kotlin.coroutines.intrinsics.a.f() ? objG : z7.m.f18828a;
    }
}
