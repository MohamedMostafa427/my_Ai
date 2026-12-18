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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InvalidationTracker f4489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f4490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlinx.coroutines.l0 f4491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f4492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private i f4494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final kotlinx.coroutines.flow.k f4495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f4496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final h f4497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ServiceConnection f4498k;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
            kotlin.jvm.internal.k.f(tables, "tables");
            if (MultiInstanceInvalidationClient.this.f4492e.get()) {
                return;
            }
            try {
                i iVar = MultiInstanceInvalidationClient.this.f4494g;
                if (iVar != null) {
                    iVar.d0(MultiInstanceInvalidationClient.this.f4493f, (String[]) tables.toArray(new String[0]));
                }
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            kotlin.jvm.internal.k.f(name, "name");
            kotlin.jvm.internal.k.f(service, "service");
            MultiInstanceInvalidationClient.this.f4494g = i.a.q0(service);
            MultiInstanceInvalidationClient.this.j();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            kotlin.jvm.internal.k.f(name, "name");
            MultiInstanceInvalidationClient.this.f4494g = null;
        }
    }

    public MultiInstanceInvalidationClient(Context context, String name, InvalidationTracker invalidationTracker) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(name, "name");
        kotlin.jvm.internal.k.f(invalidationTracker, "invalidationTracker");
        this.f4488a = name;
        this.f4489b = invalidationTracker;
        this.f4490c = context.getApplicationContext();
        this.f4491d = invalidationTracker.l().t();
        this.f4492e = new AtomicBoolean(true);
        this.f4495h = kotlinx.coroutines.flow.o.a(0, 0, BufferOverflow.SUSPEND);
        this.f4496i = new a(invalidationTracker.m());
        this.f4497j = new h.a() { // from class: androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1
            @Override // androidx.room.h
            public void k(String[] tables) {
                kotlin.jvm.internal.k.f(tables, "tables");
                kotlinx.coroutines.i.d(this.f4505h.f4491d, null, null, new MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1(tables, this.f4505h, null), 3, null);
            }
        };
        this.f4498k = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        try {
            i iVar = this.f4494g;
            if (iVar != null) {
                this.f4493f = iVar.q(this.f4497j, this.f4488a);
            }
        } catch (RemoteException unused) {
        }
    }

    public final kotlinx.coroutines.flow.b h(final String[] resolvedTableNames) {
        kotlin.jvm.internal.k.f(resolvedTableNames, "resolvedTableNames");
        final kotlinx.coroutines.flow.k kVar = this.f4495h;
        return new kotlinx.coroutines.flow.b() { // from class: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            public static final class AnonymousClass2 implements kotlinx.coroutines.flow.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.flow.c f4503a;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ String[] f4504c;

                /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
                    this.f4503a = cVar;
                    this.f4504c = strArr;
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
                        kotlinx.coroutines.flow.c cVar2 = this.f4503a;
                        Set set = (Set) obj;
                        Set setB = kotlin.collections.c0.b();
                        for (String str : this.f4504c) {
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
                    return z7.m.f18828a;
                }
            }

            @Override // kotlinx.coroutines.flow.b
            public Object a(kotlinx.coroutines.flow.c cVar, e8.c cVar2) {
                Object objA = kVar.a(new AnonymousClass2(cVar, resolvedTableNames), cVar2);
                return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18828a;
            }
        };
    }

    public final InvalidationTracker i() {
        return this.f4489b;
    }

    public final void k(Intent serviceIntent) {
        kotlin.jvm.internal.k.f(serviceIntent, "serviceIntent");
        if (this.f4492e.compareAndSet(true, false)) {
            this.f4490c.bindService(serviceIntent, this.f4498k, 1);
            this.f4489b.i(this.f4496i);
        }
    }

    public final void l() {
        if (this.f4492e.compareAndSet(false, true)) {
            this.f4489b.w(this.f4496i);
            try {
                i iVar = this.f4494g;
                if (iVar != null) {
                    iVar.j0(this.f4497j, this.f4493f);
                }
            } catch (RemoteException unused) {
            }
            this.f4490c.unbindService(this.f4498k);
        }
    }
}
