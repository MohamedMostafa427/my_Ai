package androidx.work;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {
    private static final s c(Context context, String str, WorkerParameters workerParameters) {
        try {
            Object objNewInstance = d(str).getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            kotlin.jvm.internal.k.c(objNewInstance);
            return (s) objNewInstance;
        } catch (Throwable th) {
            t.e().d(o0.f5991a, "Could not instantiate " + str, th);
            throw th;
        }
    }

    private static final Class d(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str).asSubclass(s.class);
            kotlin.jvm.internal.k.c(clsAsSubclass);
            return clsAsSubclass;
        } catch (Throwable th) {
            t.e().d(o0.f5991a, "Invalid class: " + str, th);
            throw th;
        }
    }

    public abstract s a(Context context, String str, WorkerParameters workerParameters);

    public final s b(Context appContext, String workerClassName, WorkerParameters workerParameters) {
        kotlin.jvm.internal.k.f(appContext, "appContext");
        kotlin.jvm.internal.k.f(workerClassName, "workerClassName");
        kotlin.jvm.internal.k.f(workerParameters, "workerParameters");
        s sVarA = a(appContext, workerClassName, workerParameters);
        if (sVarA == null) {
            sVarA = c(appContext, workerClassName, workerParameters);
        }
        if (!sVarA.g()) {
            return sVarA;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + workerClassName + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
