package c9;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import e8.c;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.f;
import kotlin.d;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a implements OnCompleteListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f6512a;

        a(l lVar) {
            this.f6512a = lVar;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task task) {
            Exception exception = task.getException();
            if (exception != null) {
                l lVar = this.f6512a;
                Result.a aVar = Result.f14944a;
                lVar.resumeWith(Result.b(d.a(exception)));
            } else {
                if (task.isCanceled()) {
                    l.a.a(this.f6512a, null, 1, null);
                    return;
                }
                l lVar2 = this.f6512a;
                Result.a aVar2 = Result.f14944a;
                lVar2.resumeWith(Result.b(task.getResult()));
            }
        }
    }

    /* JADX INFO: renamed from: c9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class C0099b implements m8.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CancellationTokenSource f6513a;

        C0099b(CancellationTokenSource cancellationTokenSource) {
            this.f6513a = cancellationTokenSource;
        }

        public final void a(Throwable th) {
            this.f6513a.cancel();
        }

        @Override // m8.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return m.f18844a;
        }
    }

    public static final Object a(Task task, c cVar) {
        return b(task, null, cVar);
    }

    private static final Object b(Task task, CancellationTokenSource cancellationTokenSource, c cVar) throws Exception {
        if (!task.isComplete()) {
            n nVar = new n(kotlin.coroutines.intrinsics.a.d(cVar), 1);
            nVar.E();
            task.addOnCompleteListener(c9.a.f6511a, new a(nVar));
            if (cancellationTokenSource != null) {
                nVar.l(new C0099b(cancellationTokenSource));
            }
            Object objY = nVar.y();
            if (objY == kotlin.coroutines.intrinsics.a.f()) {
                f.c(cVar);
            }
            return objY;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }
}
