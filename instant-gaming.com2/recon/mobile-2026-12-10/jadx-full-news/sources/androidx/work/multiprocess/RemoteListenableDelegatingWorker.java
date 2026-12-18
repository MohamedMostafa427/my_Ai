package androidx.work.multiprocess;

import android.content.ComponentName;
import android.content.Context;
import androidx.concurrent.futures.SuspendToFutureAdapter;
import androidx.work.WorkerParameters;
import androidx.work.impl.e1;
import androidx.work.multiprocess.parcelable.ParcelableInterruptRequest;
import androidx.work.s;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.h0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteListenableDelegatingWorker extends s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f5900i = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f5901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final WorkerParameters f5902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f5903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ComponentName f5904h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        k.f(context, "context");
        k.f(workerParameters, "workerParameters");
        this.f5901e = context;
        this.f5902f = workerParameters;
        this.f5903g = new e(context, workerParameters.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(RemoteListenableDelegatingWorker remoteListenableDelegatingWorker, androidx.work.multiprocess.a iListenableWorkerImpl, c callback) {
        k.f(iListenableWorkerImpl, "iListenableWorkerImpl");
        k.f(callback, "callback");
        String string = remoteListenableDelegatingWorker.f5902f.d().toString();
        k.e(string, "toString(...)");
        byte[] bArrA = q2.a.a(new ParcelableInterruptRequest(string, remoteListenableDelegatingWorker.f()));
        k.e(bArrA, "marshall(...)");
        iListenableWorkerImpl.J(bArrA, callback);
        remoteListenableDelegatingWorker.f5903g.e();
    }

    @Override // androidx.work.s
    public ListenableFuture c() {
        e1 e1VarO = e1.o(this.f5901e.getApplicationContext());
        k.e(e1VarO, "getInstance(...)");
        h0 h0VarA = e1VarO.v().a();
        k.e(h0VarA, "getTaskCoroutineDispatcher(...)");
        return SuspendToFutureAdapter.c(SuspendToFutureAdapter.f1435a, h0VarA, false, new RemoteListenableDelegatingWorker$getForegroundInfoAsync$$inlined$executeRemote$1(this, null, this), 2, null);
    }

    @Override // androidx.work.s
    public void h() {
        super.h();
        ComponentName componentName = this.f5904h;
        if (componentName != null) {
            e eVar = this.f5903g;
            k.c(componentName);
            eVar.a(componentName, new f() { // from class: androidx.work.multiprocess.g
                @Override // androidx.work.multiprocess.f
                public final void a(Object obj, c cVar) {
                    RemoteListenableDelegatingWorker.q(this.f5938a, (a) obj, cVar);
                }
            });
        }
    }

    @Override // androidx.work.s
    public ListenableFuture j() {
        e1 e1VarO = e1.o(this.f5901e.getApplicationContext());
        k.e(e1VarO, "getInstance(...)");
        h0 h0VarA = e1VarO.v().a();
        k.e(h0VarA, "getTaskCoroutineDispatcher(...)");
        return SuspendToFutureAdapter.c(SuspendToFutureAdapter.f1435a, h0VarA, false, new RemoteListenableDelegatingWorker$startWork$$inlined$executeRemote$1(this, null, this), 2, null);
    }

    public final e p() {
        return this.f5903g;
    }
}
