package androidx.window.layout;

import android.app.Activity;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WindowLayoutComponent f5344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReentrantLock f5345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f5346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f5347d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements Consumer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f5348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReentrantLock f5349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private x f5350c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Set f5351d;

        public a(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
            this.f5348a = activity;
            this.f5349b = new ReentrantLock();
            this.f5351d = new LinkedHashSet();
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(WindowLayoutInfo value) {
            kotlin.jvm.internal.j.f(value, "value");
            ReentrantLock reentrantLock = this.f5349b;
            reentrantLock.lock();
            try {
                this.f5350c = o.f5352a.b(this.f5348a, value);
                Iterator it = this.f5351d.iterator();
                while (it.hasNext()) {
                    ((p0.a) it.next()).accept(this.f5350c);
                }
                z7.m mVar = z7.m.f18844a;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void b(p0.a listener) {
            kotlin.jvm.internal.j.f(listener, "listener");
            ReentrantLock reentrantLock = this.f5349b;
            reentrantLock.lock();
            try {
                x xVar = this.f5350c;
                if (xVar != null) {
                    listener.accept(xVar);
                }
                this.f5351d.add(listener);
            } finally {
                reentrantLock.unlock();
            }
        }

        public final boolean c() {
            return this.f5351d.isEmpty();
        }

        public final void d(p0.a listener) {
            kotlin.jvm.internal.j.f(listener, "listener");
            ReentrantLock reentrantLock = this.f5349b;
            reentrantLock.lock();
            try {
                this.f5351d.remove(listener);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public n(WindowLayoutComponent component) {
        kotlin.jvm.internal.j.f(component, "component");
        this.f5344a = component;
        this.f5345b = new ReentrantLock();
        this.f5346c = new LinkedHashMap();
        this.f5347d = new LinkedHashMap();
    }

    @Override // androidx.window.layout.t
    public void a(Activity activity, Executor executor, p0.a callback) {
        z7.m mVar;
        kotlin.jvm.internal.j.f(activity, "activity");
        kotlin.jvm.internal.j.f(executor, "executor");
        kotlin.jvm.internal.j.f(callback, "callback");
        ReentrantLock reentrantLock = this.f5345b;
        reentrantLock.lock();
        try {
            a aVar = (a) this.f5346c.get(activity);
            if (aVar == null) {
                mVar = null;
            } else {
                aVar.b(callback);
                this.f5347d.put(callback, activity);
                mVar = z7.m.f18844a;
            }
            if (mVar == null) {
                a aVar2 = new a(activity);
                this.f5346c.put(activity, aVar2);
                this.f5347d.put(callback, activity);
                aVar2.b(callback);
                this.f5344a.addWindowLayoutInfoListener(activity, aVar2);
            }
            z7.m mVar2 = z7.m.f18844a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.window.layout.t
    public void b(p0.a callback) {
        kotlin.jvm.internal.j.f(callback, "callback");
        ReentrantLock reentrantLock = this.f5345b;
        reentrantLock.lock();
        try {
            Activity activity = (Activity) this.f5347d.get(callback);
            if (activity == null) {
                return;
            }
            a aVar = (a) this.f5346c.get(activity);
            if (aVar == null) {
                return;
            }
            aVar.d(callback);
            if (aVar.c()) {
                this.f5344a.removeWindowLayoutInfoListener(aVar);
            }
            z7.m mVar = z7.m.f18844a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
