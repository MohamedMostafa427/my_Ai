package o2;

import android.os.Handler;
import android.os.Looper;
import androidx.work.impl.utils.i0;
import java.util.concurrent.Executor;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.n1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0 f15942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f15943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Handler f15944c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f15945d = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            c.this.f15944c.post(runnable);
        }
    }

    public c(Executor executor) {
        i0 i0Var = new i0(executor);
        this.f15942a = i0Var;
        this.f15943b = n1.b(i0Var);
    }

    @Override // o2.b
    public h0 a() {
        return this.f15943b;
    }

    @Override // o2.b
    public Executor b() {
        return this.f15945d;
    }

    @Override // o2.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public i0 c() {
        return this.f15942a;
    }
}
