package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.window.core.Version;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile r f5370d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f5372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f5373b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f5369c = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ReentrantLock f5371e = new ReentrantLock();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final r a(Context context) {
            kotlin.jvm.internal.j.f(context, "context");
            if (r.f5370d == null) {
                ReentrantLock reentrantLock = r.f5371e;
                reentrantLock.lock();
                try {
                    if (r.f5370d == null) {
                        r.f5370d = new r(r.f5369c.b(context));
                    }
                    z7.m mVar = z7.m.f18844a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            r rVar = r.f5370d;
            kotlin.jvm.internal.j.c(rVar);
            return rVar;
        }

        public final m b(Context context) {
            kotlin.jvm.internal.j.f(context, "context");
            try {
                if (c(SidecarCompat.f5315f.c())) {
                    SidecarCompat sidecarCompat = new SidecarCompat(context);
                    if (sidecarCompat.l()) {
                        return sidecarCompat;
                    }
                    return null;
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        public final boolean c(Version version) {
            return version != null && version.compareTo(Version.f5277j.a()) >= 0;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class b implements m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f5374a;

        public b(r this$0) {
            kotlin.jvm.internal.j.f(this$0, "this$0");
            this.f5374a = this$0;
        }

        @Override // androidx.window.layout.m.a
        public void a(Activity activity, x newLayout) {
            kotlin.jvm.internal.j.f(activity, "activity");
            kotlin.jvm.internal.j.f(newLayout, "newLayout");
            for (c cVar : this.f5374a.h()) {
                if (kotlin.jvm.internal.j.a(cVar.d(), activity)) {
                    cVar.b(newLayout);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f5375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f5376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p0.a f5377c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private x f5378d;

        public c(Activity activity, Executor executor, p0.a callback) {
            kotlin.jvm.internal.j.f(activity, "activity");
            kotlin.jvm.internal.j.f(executor, "executor");
            kotlin.jvm.internal.j.f(callback, "callback");
            this.f5375a = activity;
            this.f5376b = executor;
            this.f5377c = callback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(c this$0, x newLayoutInfo) {
            kotlin.jvm.internal.j.f(this$0, "this$0");
            kotlin.jvm.internal.j.f(newLayoutInfo, "$newLayoutInfo");
            this$0.f5377c.accept(newLayoutInfo);
        }

        public final void b(final x newLayoutInfo) {
            kotlin.jvm.internal.j.f(newLayoutInfo, "newLayoutInfo");
            this.f5378d = newLayoutInfo;
            this.f5376b.execute(new Runnable() { // from class: androidx.window.layout.s
                @Override // java.lang.Runnable
                public final void run() {
                    r.c.c(this.f5379a, newLayoutInfo);
                }
            });
        }

        public final Activity d() {
            return this.f5375a;
        }

        public final p0.a e() {
            return this.f5377c;
        }

        public final x f() {
            return this.f5378d;
        }
    }

    public r(m mVar) {
        this.f5372a = mVar;
        m mVar2 = this.f5372a;
        if (mVar2 == null) {
            return;
        }
        mVar2.b(new b(this));
    }

    private final void f(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5373b;
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.j.a(((c) it.next()).d(), activity)) {
                    return;
                }
            }
        }
        m mVar = this.f5372a;
        if (mVar == null) {
            return;
        }
        mVar.c(activity);
    }

    private final boolean i(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5373b;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.j.a(((c) it.next()).d(), activity)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.window.layout.t
    public void a(Activity activity, Executor executor, p0.a callback) {
        x xVarF;
        Object next;
        kotlin.jvm.internal.j.f(activity, "activity");
        kotlin.jvm.internal.j.f(executor, "executor");
        kotlin.jvm.internal.j.f(callback, "callback");
        ReentrantLock reentrantLock = f5371e;
        reentrantLock.lock();
        try {
            m mVarG = g();
            if (mVarG == null) {
                callback.accept(new x(kotlin.collections.k.l()));
                return;
            }
            boolean zI = i(activity);
            c cVar = new c(activity, executor, callback);
            h().add(cVar);
            if (zI) {
                Iterator it = h().iterator();
                do {
                    xVarF = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!kotlin.jvm.internal.j.a(activity, ((c) next).d()));
                c cVar2 = (c) next;
                if (cVar2 != null) {
                    xVarF = cVar2.f();
                }
                if (xVarF != null) {
                    cVar.b(xVarF);
                }
            } else {
                mVarG.a(activity);
            }
            z7.m mVar = z7.m.f18844a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.window.layout.t
    public void b(p0.a callback) {
        kotlin.jvm.internal.j.f(callback, "callback");
        synchronized (f5371e) {
            try {
                if (g() == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (c callbackWrapper : h()) {
                    if (callbackWrapper.e() == callback) {
                        kotlin.jvm.internal.j.e(callbackWrapper, "callbackWrapper");
                        arrayList.add(callbackWrapper);
                    }
                }
                h().removeAll(arrayList);
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    f(((c) obj).d());
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final m g() {
        return this.f5372a;
    }

    public final CopyOnWriteArrayList h() {
        return this.f5373b;
    }
}
