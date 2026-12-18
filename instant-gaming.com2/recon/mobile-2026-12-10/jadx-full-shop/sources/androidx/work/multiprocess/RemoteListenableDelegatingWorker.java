package androidx.work.multiprocess;

import android.content.ComponentName;
import android.content.Context;
import androidx.concurrent.futures.SuspendToFutureAdapter;
import androidx.work.WorkerParameters;
import androidx.work.impl.e1;
import androidx.work.multiprocess.parcelable.ParcelableInterruptRequest;
import androidx.work.s;
import com.google.common.util.concurrent.ListenableFuture;
import kotlinx.coroutines.h0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteListenableDelegatingWorker extends s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f5895i = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f5896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final WorkerParameters f5897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f5898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ComponentName f5899h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteListenableDelegatingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(workerParameters, "workerParameters");
        this.f5896e = context;
        this.f5897f = workerParameters;
        this.f5898g = new e(context, workerParameters.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(RemoteListenableDelegatingWorker remoteListenableDelegatingWorker, androidx.work.multiprocess.a iListenableWorkerImpl, c callback) {
        kotlin.jvm.internal.j.f(iListenableWorkerImpl, "iListenableWorkerImpl");
        kotlin.jvm.internal.j.f(callback, "callback");
        String string = remoteListenableDelegatingWorker.f5897f.d().toString();
        kotlin.jvm.internal.j.e(string, "toString(...)");
        byte[] bArrA = q2.a.a(new ParcelableInterruptRequest(string, remoteListenableDelegatingWorker.f()));
        kotlin.jvm.internal.j.e(bArrA, "marshall(...)");
        iListenableWorkerImpl.J(bArrA, callback);
        remoteListenableDelegatingWorker.f5898g.e();
    }

    @Override // androidx.work.s
    public ListenableFuture c() {
        e1 e1VarO = e1.o(this.f5896e.getApplicationContext());
        kotlin.jvm.internal.j.e(e1VarO, "getInstance(...)");
        h0 h0VarA = e1VarO.v().a();
        kotlin.jvm.internal.j.e(h0VarA, "getTaskCoroutineDispatcher(...)");
        return SuspendToFutureAdapter.c(SuspendToFutureAdapter.f1430a, h0VarA, false, new RemoteListenableDelegatingWorker$getForegroundInfoAsync$$inlined$executeRemote$1(this, null, this), 2, null);
    }

    @Override // androidx.work.s
    public void h() {
        super.h();
        ComponentName componentName = this.f5899h;
        if (componentName != null) {
            e eVar = this.f5898g;
            kotlin.jvm.internal.j.c(componentName);
            eVar.a(componentName, new f() { // from class: androidx.work.multiprocess.g
                @Override // androidx.work.multiprocess.f
                public final void a(Object obj, c cVar) {
                    RemoteListenableDelegatingWorker.q(this.f5933a, (a) obj, cVar);
                }
            });
        }
    }

    @Override // androidx.work.s
    public ListenableFuture j() {
        e1 e1VarO = e1.o(this.f5896e.getApplicationContext());
        kotlin.jvm.internal.j.e(e1VarO, "getInstance(...)");
        h0 h0VarA = e1VarO.v().a();
        kotlin.jvm.internal.j.e(h0VarA, "getTaskCoroutineDispatcher(...)");
        return SuspendToFutureAdapter.c(SuspendToFutureAdapter.f1430a, h0VarA, false, new RemoteListenableDelegatingWorker$startWork$$inlined$executeRemote$1(this, null, this), 2, null);
    }

    public final e p() {
        return this.f5898g;
    }
}
