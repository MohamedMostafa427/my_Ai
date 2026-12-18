package androidx.work.multiprocess;

import android.os.IBinder;
import android.os.IInterface;
import androidx.concurrent.futures.SuspendToFutureAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.t;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.n1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RemoteExecuteKt {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends c.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e8.c f5893h;

        a(e8.c cVar) {
            this.f5893h = cVar;
        }

        @Override // androidx.work.multiprocess.c
        public void V(byte[] response) {
            kotlin.jvm.internal.j.f(response, "response");
            this.f5893h.resumeWith(Result.b(response));
        }

        @Override // androidx.work.multiprocess.c
        public void z(String str) {
            e8.c cVar = this.f5893h;
            Result.a aVar = Result.f14944a;
            cVar.resumeWith(Result.b(kotlin.d.a(new RuntimeException(str))));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e8.c f5894a;

        b(e8.c cVar) {
            this.f5894a = cVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            e8.c cVar = this.f5894a;
            Result.a aVar = Result.f14944a;
            cVar.resumeWith(Result.b(kotlin.d.a(new RuntimeException("Binder died"))));
        }
    }

    public static final ListenableFuture a(Executor executor, ListenableFuture iInterface, f dispatcher) {
        kotlin.jvm.internal.j.f(executor, "executor");
        kotlin.jvm.internal.j.f(iInterface, "iInterface");
        kotlin.jvm.internal.j.f(dispatcher, "dispatcher");
        return SuspendToFutureAdapter.f1430a.b(n1.b(executor).f(JobKt__JobKt.b(null, 1, null)), false, new RemoteExecuteKt$execute$1(iInterface, dispatcher, null));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a1 A[Catch: all -> 0x00ad, TryCatch #2 {all -> 0x00ad, blocks: (B:33:0x009d, B:35:0x00a1, B:38:0x00af), top: B:47:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, android.os.IBinder$DeathRecipient, androidx.work.multiprocess.RemoteExecuteKt$b] */
    public static final Object b(IInterface iInterface, f fVar, e8.c cVar) {
        RemoteExecuteKt$execute$2 remoteExecuteKt$execute$2;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        IBinder iBinder;
        if (cVar instanceof RemoteExecuteKt$execute$2) {
            remoteExecuteKt$execute$2 = (RemoteExecuteKt$execute$2) cVar;
            int i10 = remoteExecuteKt$execute$2.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                remoteExecuteKt$execute$2.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                remoteExecuteKt$execute$2 = new RemoteExecuteKt$execute$2(cVar);
            }
        } else {
            remoteExecuteKt$execute$2 = new RemoteExecuteKt$execute$2(cVar);
        }
        Object obj = remoteExecuteKt$execute$2.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = remoteExecuteKt$execute$2.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            IBinder iBinderAsBinder = iInterface.asBinder();
            try {
                remoteExecuteKt$execute$2.L$0 = iInterface;
                remoteExecuteKt$execute$2.L$1 = fVar;
                remoteExecuteKt$execute$2.L$2 = ref$ObjectRef2;
                remoteExecuteKt$execute$2.L$3 = iBinderAsBinder;
                remoteExecuteKt$execute$2.label = 1;
                e8.f fVar2 = new e8.f(kotlin.coroutines.intrinsics.a.d(remoteExecuteKt$execute$2));
                ?? bVar = new b(fVar2);
                ref$ObjectRef2.element = bVar;
                iBinderAsBinder.linkToDeath(bVar, 0);
                fVar.a(iInterface, new a(fVar2));
                Object objA = fVar2.a();
                if (objA == kotlin.coroutines.intrinsics.a.f()) {
                    kotlin.coroutines.jvm.internal.f.c(remoteExecuteKt$execute$2);
                }
                if (objA == objF) {
                    return objF;
                }
                ref$ObjectRef = ref$ObjectRef2;
                obj = objA;
                iBinder = iBinderAsBinder;
            } catch (Throwable th2) {
                ref$ObjectRef = ref$ObjectRef2;
                th = th2;
                iBinder = iBinderAsBinder;
                if (!(th instanceof CancellationException)) {
                    t.e().d(e.f5926e, "Unable to execute", th);
                }
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iBinder = (IBinder) remoteExecuteKt$execute$2.L$3;
            ref$ObjectRef = (Ref$ObjectRef) remoteExecuteKt$execute$2.L$2;
            try {
                kotlin.d.b(obj);
                iBinder = iBinder;
            } catch (Throwable th3) {
                th = th3;
                try {
                    if (!(th instanceof CancellationException)) {
                        t.e().d(e.f5926e, "Unable to execute", th);
                    }
                    throw th;
                } catch (Throwable th4) {
                    IBinder.DeathRecipient deathRecipient = (IBinder.DeathRecipient) ref$ObjectRef.element;
                    if (deathRecipient != null) {
                        kotlin.jvm.internal.j.c(iBinder);
                        c(iBinder, deathRecipient);
                    }
                    throw th4;
                }
            }
        }
        byte[] bArr = (byte[]) obj;
        IBinder.DeathRecipient deathRecipient2 = (IBinder.DeathRecipient) ref$ObjectRef.element;
        if (deathRecipient2 != null) {
            kotlin.jvm.internal.j.c(iBinder);
            c(iBinder, deathRecipient2);
        }
        return bArr;
    }

    private static final void c(IBinder iBinder, IBinder.DeathRecipient deathRecipient) {
        try {
            iBinder.unlinkToDeath(deathRecipient, 0);
        } catch (NoSuchElementException unused) {
        }
    }
}
