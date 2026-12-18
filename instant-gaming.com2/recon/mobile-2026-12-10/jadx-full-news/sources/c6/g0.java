package c6;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f6396a;

    g0() {
        this.f6396a = null;
    }

    protected abstract void a();

    final TaskCompletionSource b() {
        return this.f6396a;
    }

    public final void c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f6396a;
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
        this.f6396a = taskCompletionSource;
    }
}
