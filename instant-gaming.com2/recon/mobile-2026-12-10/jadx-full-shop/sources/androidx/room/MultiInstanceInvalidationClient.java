package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InvalidationTracker f4484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f4485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlinx.coroutines.l0 f4486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f4487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private i f4489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final kotlinx.coroutines.flow.k f4490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f4491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final h f4492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ServiceConnection f4493k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends InvalidationTracker.b {
        a(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.InvalidationTracker.b
        public boolean b() {
            return true;
        }

        @Override // androidx.room.InvalidationTracker.b
        public void c(Set tables) {
            kotlin.jvm.internal.j.f(tables, "tables");
            if (MultiInstanceInvalidationClient.this.f4487e.get()) {
                return;
            }
            try {
                i iVar = MultiInstanceInvalidationClient.this.f4489g;
                if (iVar != null) {
                    iVar.d0(MultiInstanceInvalidationClient.this.f4488f, (String[]) tables.toArray(new String[0]));
                }
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(service, "service");
            MultiInstanceInvalidationClient.this.f4489g = i.a.q0(service);
            MultiInstanceInvalidationClient.this.j();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            kotlin.jvm.internal.j.f(name, "name");
            MultiInstanceInvalidationClient.this.f4489g = null;
        }
    }

    public MultiInstanceInvalidationClient(Context context, String name, InvalidationTracker invalidationTracker) {
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(name, "name");
        kotlin.jvm.internal.j.f(invalidationTracker, "invalidationTracker");
        this.f4483a = name;
        this.f4484b = invalidationTracker;
        this.f4485c = context.getApplicationContext();
        this.f4486d = invalidationTracker.l().t();
        this.f4487e = new AtomicBoolean(true);
        this.f4490h = kotlinx.coroutines.flow.o.a(0, 0, BufferOverflow.SUSPEND);
        this.f4491i = new a(invalidationTracker.m());
        this.f4492j = new h.a() { // from class: androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1
            @Override // androidx.room.h
            public void k(String[] tables) {
                kotlin.jvm.internal.j.f(tables, "tables");
                kotlinx.coroutines.i.d(this.f4500h.f4486d, null, null, new MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1(tables, this.f4500h, null), 3, null);
            }
        };
        this.f4493k = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        try {
            i iVar = this.f4489g;
            if (iVar != null) {
                this.f4488f = iVar.q(this.f4492j, this.f4483a);
            }
        } catch (RemoteException unused) {
        }
    }

    public final kotlinx.coroutines.flow.b h(final String[] resolvedTableNames) {
        kotlin.jvm.internal.j.f(resolvedTableNames, "resolvedTableNames");
        final kotlinx.coroutines.flow.k kVar = this.f4490h;
        return new kotlinx.coroutines.flow.b() { // from class: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
            public static final class AnonymousClass2 implements kotlinx.coroutines.flow.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.flow.c f4498a;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ String[] f4499c;

                /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
                @kotlin.coroutines.jvm.internal.d(c = "androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2", f = "MultiInstanceInvalidationClient.android.kt", l = {239}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(e8.c cVar) {
                        super(cVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= RecyclerView.UNDEFINED_DURATION;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(kotlinx.coroutines.flow.c cVar, String[] strArr) {
                    this.f4498a = cVar;
                    this.f4499c = strArr;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.c
                public final Object emit(Object obj, e8.c cVar) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i10 = anonymousClass1.label;
                        if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                            anonymousClass1.label = i10 - RecyclerView.UNDEFINED_DURATION;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = kotlin.coroutines.intrinsics.a.f();
                    int i11 = anonymousClass1.label;
                    if (i11 == 0) {
                        kotlin.d.b(obj2);
                        kotlinx.coroutines.flow.c cVar2 = this.f4498a;
                        Set set = (Set) obj;
                        Set setB = kotlin.collections.c0.b();
                        for (String str : this.f4499c) {
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                if (kotlin.text.f.A(str, (String) it.next(), true)) {
                                    setB.add(str);
                                }
                            }
                        }
                        Set setA = kotlin.collections.c0.a(setB);
                        if (setA.isEmpty()) {
                            setA = null;
                        }
                        if (setA != null) {
                            anonymousClass1.label = 1;
                            if (cVar2.emit(setA, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.d.b(obj2);
                    }
                    return z7.m.f18844a;
                }
            }

            @Override // kotlinx.coroutines.flow.b
            public Object a(kotlinx.coroutines.flow.c cVar, e8.c cVar2) {
                Object objA = kVar.a(new AnonymousClass2(cVar, resolvedTableNames), cVar2);
                return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18844a;
            }
        };
    }

    public final InvalidationTracker i() {
        return this.f4484b;
    }

    public final void k(Intent serviceIntent) {
        kotlin.jvm.internal.j.f(serviceIntent, "serviceIntent");
        if (this.f4487e.compareAndSet(true, false)) {
            this.f4485c.bindService(serviceIntent, this.f4493k, 1);
            this.f4484b.i(this.f4491i);
        }
    }

    public final void l() {
        if (this.f4487e.compareAndSet(false, true)) {
            this.f4484b.w(this.f4491i);
            try {
                i iVar = this.f4489g;
                if (iVar != null) {
                    iVar.j0(this.f4492j, this.f4488f);
                }
            } catch (RemoteException unused) {
            }
            this.f4485c.unbindService(this.f4493k);
        }
    }
}
