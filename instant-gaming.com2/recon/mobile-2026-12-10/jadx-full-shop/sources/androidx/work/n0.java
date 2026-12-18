package androidx.work;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {
    private static final s c(Context context, String str, WorkerParameters workerParameters) {
        try {
            Object objNewInstance = d(str).getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            kotlin.jvm.internal.j.c(objNewInstance);
            return (s) objNewInstance;
        } catch (Throwable th) {
            t.e().d(o0.f5986a, "Could not instantiate " + str, th);
            throw th;
        }
    }

    private static final Class d(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str).asSubclass(s.class);
            kotlin.jvm.internal.j.c(clsAsSubclass);
            return clsAsSubclass;
        } catch (Throwable th) {
            t.e().d(o0.f5986a, "Invalid class: " + str, th);
            throw th;
        }
    }

    public abstract s a(Context context, String str, WorkerParameters workerParameters);

    public final s b(Context appContext, String workerClassName, WorkerParameters workerParameters) {
        kotlin.jvm.internal.j.f(appContext, "appContext");
        kotlin.jvm.internal.j.f(workerClassName, "workerClassName");
        kotlin.jvm.internal.j.f(workerParameters, "workerParameters");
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
