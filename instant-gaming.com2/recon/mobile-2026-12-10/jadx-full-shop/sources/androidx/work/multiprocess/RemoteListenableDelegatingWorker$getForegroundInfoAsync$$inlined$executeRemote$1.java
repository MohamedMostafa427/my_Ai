package androidx.work.multiprocess;

import android.content.ComponentName;
import androidx.work.impl.q1;
import androidx.work.multiprocess.parcelable.ParcelableForegroundInfo;
import androidx.work.multiprocess.parcelable.ParcelableRemoteWorkRequest;
import androidx.work.t;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.l0;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.work.multiprocess.RemoteListenableDelegatingWorker$getForegroundInfoAsync$$inlined$executeRemote$1", f = "RemoteListenableDelegatingWorker.kt", l = {131}, m = "invokeSuspend")
public final class RemoteListenableDelegatingWorker$getForegroundInfoAsync$$inlined$executeRemote$1 extends SuspendLambda implements p {
    int label;
    final /* synthetic */ RemoteListenableDelegatingWorker this$0;
    final /* synthetic */ RemoteListenableDelegatingWorker this$0$inline_fun;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RemoteListenableDelegatingWorker f5900a;

        public a(RemoteListenableDelegatingWorker remoteListenableDelegatingWorker) {
            this.f5900a = remoteListenableDelegatingWorker;
        }

        @Override // androidx.work.multiprocess.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void a(androidx.work.multiprocess.a iListenableWorkerImpl, c callback) {
            kotlin.jvm.internal.j.f(iListenableWorkerImpl, "iListenableWorkerImpl");
            kotlin.jvm.internal.j.f(callback, "callback");
            String strG = this.f5900a.e().g("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
            if (strG == null) {
                throw new IllegalArgumentException("Need to specify a class name for the RemoteListenableWorker to delegate to.");
            }
            byte[] bArrA = q2.a.a(new ParcelableRemoteWorkRequest(strG, this.f5900a.f5897f));
            kotlin.jvm.internal.j.e(bArrA, "marshall(...)");
            iListenableWorkerImpl.a0(bArrA, callback);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteListenableDelegatingWorker$getForegroundInfoAsync$$inlined$executeRemote$1(RemoteListenableDelegatingWorker remoteListenableDelegatingWorker, e8.c cVar, RemoteListenableDelegatingWorker remoteListenableDelegatingWorker2) {
        super(2, cVar);
        this.this$0$inline_fun = remoteListenableDelegatingWorker;
        this.this$0 = remoteListenableDelegatingWorker2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        return new RemoteListenableDelegatingWorker$getForegroundInfoAsync$$inlined$executeRemote$1(this.this$0$inline_fun, cVar, this.this$0);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            String strG = this.this$0$inline_fun.e().g("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
            String strG2 = this.this$0$inline_fun.e().g("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
            if (strG == null) {
                throw new IllegalArgumentException("Need to specify a package name for the Remote Service.");
            }
            if (strG2 == null) {
                throw new IllegalArgumentException("Need to specify a class name for the Remote Service.");
            }
            this.this$0$inline_fun.f5899h = new ComponentName(strG, strG2);
            e eVarP = this.this$0$inline_fun.p();
            ComponentName componentName = this.this$0$inline_fun.f5899h;
            kotlin.jvm.internal.j.c(componentName);
            ListenableFuture listenableFutureA = eVarP.a(componentName, new a(this.this$0));
            kotlin.jvm.internal.j.e(listenableFutureA, "execute(...)");
            RemoteListenableDelegatingWorker remoteListenableDelegatingWorker = this.this$0$inline_fun;
            this.label = 1;
            obj = q1.d(listenableFutureA, remoteListenableDelegatingWorker, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
        }
        byte[] bArr = (byte[]) obj;
        kotlin.jvm.internal.j.c(bArr);
        Object objB = q2.a.b(bArr, ParcelableForegroundInfo.CREATOR);
        kotlin.jvm.internal.j.e(objB, "unmarshall(...)");
        androidx.work.i iVarA = ((ParcelableForegroundInfo) objB).a();
        t.e().a("RemoteListenableDelegatingWorker", "Cleaning up");
        this.this$0$inline_fun.p().e();
        return iVarA;
    }

    @Override // m8.p
    public final Object invoke(l0 l0Var, e8.c cVar) {
        return ((RemoteListenableDelegatingWorker$getForegroundInfoAsync$$inlined$executeRemote$1) create(l0Var, cVar)).invokeSuspend(m.f18844a);
    }
}
