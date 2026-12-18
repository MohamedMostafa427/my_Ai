package c6;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f6409a;

    g0() {
        this.f6409a = null;
    }

    protected abstract void a();

    final TaskCompletionSource b() {
        return this.f6409a;
    }

    public final void c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f6409a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e10) {
            c(e10);
        }
    }

    public g0(TaskCompletionSource taskCompletionSource) {
        this.f6409a = taskCompletionSource;
    }
}
