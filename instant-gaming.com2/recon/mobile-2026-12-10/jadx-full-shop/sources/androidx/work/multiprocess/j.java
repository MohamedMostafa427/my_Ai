package androidx.work.multiprocess;

import android.content.Context;
import androidx.work.impl.e1;
import androidx.work.impl.l1;
import androidx.work.impl.utils.q0;
import androidx.work.impl.utils.s0;
import androidx.work.multiprocess.parcelable.ParcelableForegroundRequestInfo;
import androidx.work.multiprocess.parcelable.ParcelableUpdateRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkContinuationImpl;
import androidx.work.multiprocess.parcelable.ParcelableWorkInfos;
import androidx.work.multiprocess.parcelable.ParcelableWorkQuery;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequests;
import androidx.work.w;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class j extends androidx.work.multiprocess.b.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static byte[] f5934i = new byte[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e1 f5935h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends androidx.work.multiprocess.d {
        a(Executor executor, androidx.work.multiprocess.c cVar, ListenableFuture listenableFuture) {
            super(executor, cVar, listenableFuture);
        }

        @Override // androidx.work.multiprocess.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(w.b.c cVar) {
            return j.f5934i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends androidx.work.multiprocess.d {
        b(Executor executor, androidx.work.multiprocess.c cVar, ListenableFuture listenableFuture) {
            super(executor, cVar, listenableFuture);
        }

        @Override // androidx.work.multiprocess.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(w.b.c cVar) {
            return j.f5934i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c extends androidx.work.multiprocess.d {
        c(Executor executor, androidx.work.multiprocess.c cVar, ListenableFuture listenableFuture) {
            super(executor, cVar, listenableFuture);
        }

        @Override // androidx.work.multiprocess.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(w.b.c cVar) {
            return j.f5934i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class d extends androidx.work.multiprocess.d {
        d(Executor executor, androidx.work.multiprocess.c cVar, ListenableFuture listenableFuture) {
            super(executor, cVar, listenableFuture);
        }

        @Override // androidx.work.multiprocess.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(w.b.c cVar) {
            return j.f5934i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class e extends androidx.work.multiprocess.d {
        e(Executor executor, androidx.work.multiprocess.c cVar, ListenableFuture listenableFuture) {
            super(executor, cVar, listenableFuture);
        }

        @Override // androidx.work.multiprocess.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(w.b.c cVar) {
            return j.f5934i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class f extends androidx.work.multiprocess.d {
        f(Executor executor, androidx.work.multiprocess.c cVar, ListenableFuture listenableFuture) {
            super(executor, cVar, listenableFuture);
        }

        @Override // androidx.work.multiprocess.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(w.b.c cVar) {
            return j.f5934i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class g extends androidx.work.multiprocess.d {
        g(Executor executor, androidx.work.multiprocess.c cVar, ListenableFuture listenableFuture) {
            super(executor, cVar, listenableFuture);
        }

        @Override // androidx.work.multiprocess.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(w.b.c cVar) {
            return j.f5934i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class h extends androidx.work.multiprocess.d {
        h(Executor executor, androidx.work.multiprocess.c cVar, ListenableFuture listenableFuture) {
            super(executor, cVar, listenableFuture);
        }

        @Override // androidx.work.multiprocess.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(List list) {
            return q2.a.a(new ParcelableWorkInfos(list));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class i extends androidx.work.multiprocess.d {
        i(Executor executor, androidx.work.multiprocess.c cVar, ListenableFuture listenableFuture) {
            super(executor, cVar, listenableFuture);
        }

        @Override // androidx.work.multiprocess.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(Void r10) {
            return j.f5934i;
        }
    }

    /* JADX INFO: renamed from: androidx.work.multiprocess.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class C0083j extends androidx.work.multiprocess.d {
        C0083j(Executor executor, androidx.work.multiprocess.c cVar, ListenableFuture listenableFuture) {
            super(executor, cVar, listenableFuture);
        }

        @Override // androidx.work.multiprocess.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(Void r10) {
            return j.f5934i;
        }
    }

    j(Context context) {
        this.f5935h = e1.o(context);
    }

    @Override // androidx.work.multiprocess.b
    public void A(byte[] bArr, androidx.work.multiprocess.c cVar) {
        try {
            new h(this.f5935h.v().c(), cVar, this.f5935h.u(((ParcelableWorkQuery) q2.a.b(bArr, ParcelableWorkQuery.CREATOR)).a())).a();
        } catch (Throwable th) {
            androidx.work.multiprocess.d.a.a(cVar, th);
        }
    }

    @Override // androidx.work.multiprocess.b
    public void N(String str, androidx.work.multiprocess.c cVar) {
        try {
            new d(this.f5935h.v().c(), cVar, this.f5935h.k(UUID.fromString(str)).getResult()).a();
        } catch (Throwable th) {
            androidx.work.multiprocess.d.a.a(cVar, th);
        }
    }

    @Override // androidx.work.multiprocess.b
    public void U(byte[] bArr, androidx.work.multiprocess.c cVar) {
        try {
            ParcelableForegroundRequestInfo parcelableForegroundRequestInfo = (ParcelableForegroundRequestInfo) q2.a.b(bArr, ParcelableForegroundRequestInfo.CREATOR);
            o2.b bVarV = this.f5935h.v();
            new C0083j(bVarV.c(), cVar, new q0(this.f5935h.t(), this.f5935h.q(), bVarV).a(this.f5935h.l(), UUID.fromString(parcelableForegroundRequestInfo.b()), parcelableForegroundRequestInfo.a())).a();
        } catch (Throwable th) {
            androidx.work.multiprocess.d.a.a(cVar, th);
        }
    }

    @Override // androidx.work.multiprocess.b
    public void Z(String str, byte[] bArr, androidx.work.multiprocess.c cVar) {
        try {
            new a(this.f5935h.v().c(), cVar, l1.e(this.f5935h, str, ((ParcelableWorkRequest) q2.a.b(bArr, ParcelableWorkRequest.CREATOR)).a()).getResult()).a();
        } catch (Throwable th) {
            androidx.work.multiprocess.d.a.a(cVar, th);
        }
    }

    @Override // androidx.work.multiprocess.b
    public void c0(String str, androidx.work.multiprocess.c cVar) {
        try {
            new e(this.f5935h.v().c(), cVar, this.f5935h.i(str).getResult()).a();
        } catch (Throwable th) {
            androidx.work.multiprocess.d.a.a(cVar, th);
        }
    }

    @Override // androidx.work.multiprocess.b
    public void f(String str, androidx.work.multiprocess.c cVar) {
        try {
            new f(this.f5935h.v().c(), cVar, this.f5935h.j(str).getResult()).a();
        } catch (Throwable th) {
            androidx.work.multiprocess.d.a.a(cVar, th);
        }
    }

    @Override // androidx.work.multiprocess.b
    public void i(byte[] bArr, androidx.work.multiprocess.c cVar) {
        try {
            new b(this.f5935h.v().c(), cVar, this.f5935h.b(((ParcelableWorkRequests) q2.a.b(bArr, ParcelableWorkRequests.CREATOR)).a()).getResult()).a();
        } catch (Throwable th) {
            androidx.work.multiprocess.d.a.a(cVar, th);
        }
    }

    @Override // androidx.work.multiprocess.b
    public void l(androidx.work.multiprocess.c cVar) {
        try {
            new g(this.f5935h.v().c(), cVar, this.f5935h.h().getResult()).a();
        } catch (Throwable th) {
            androidx.work.multiprocess.d.a.a(cVar, th);
        }
    }

    @Override // androidx.work.multiprocess.b
    public void l0(byte[] bArr, androidx.work.multiprocess.c cVar) {
        try {
            ParcelableUpdateRequest parcelableUpdateRequest = (ParcelableUpdateRequest) q2.a.b(bArr, ParcelableUpdateRequest.CREATOR);
            Context contextL = this.f5935h.l();
            o2.b bVarV = this.f5935h.v();
            new i(bVarV.c(), cVar, new s0(this.f5935h.t(), bVarV).b(contextL, UUID.fromString(parcelableUpdateRequest.b()), parcelableUpdateRequest.a())).a();
        } catch (Throwable th) {
            androidx.work.multiprocess.d.a.a(cVar, th);
        }
    }

    @Override // androidx.work.multiprocess.b
    public void p0(byte[] bArr, androidx.work.multiprocess.c cVar) {
        try {
            new c(this.f5935h.v().c(), cVar, ((ParcelableWorkContinuationImpl) q2.a.b(bArr, ParcelableWorkContinuationImpl.CREATOR)).b(this.f5935h).b().getResult()).a();
        } catch (Throwable th) {
            androidx.work.multiprocess.d.a.a(cVar, th);
        }
    }
}
