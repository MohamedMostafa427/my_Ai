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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class n implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WindowLayoutComponent f5349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReentrantLock f5350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f5351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f5352d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a implements Consumer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f5353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReentrantLock f5354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private x f5355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Set f5356d;

        public a(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            this.f5353a = activity;
            this.f5354b = new ReentrantLock();
            this.f5356d = new LinkedHashSet();
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(WindowLayoutInfo value) {
            kotlin.jvm.internal.k.f(value, "value");
            ReentrantLock reentrantLock = this.f5354b;
            reentrantLock.lock();
            try {
                this.f5355c = o.f5357a.b(this.f5353a, value);
                Iterator it = this.f5356d.iterator();
                while (it.hasNext()) {
                    ((p0.a) it.next()).accept(this.f5355c);
                }
                z7.m mVar = z7.m.f18828a;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void b(p0.a listener) {
            kotlin.jvm.internal.k.f(listener, "listener");
            ReentrantLock reentrantLock = this.f5354b;
            reentrantLock.lock();
            try {
                x xVar = this.f5355c;
                if (xVar != null) {
                    listener.accept(xVar);
                }
                this.f5356d.add(listener);
            } finally {
                reentrantLock.unlock();
            }
        }

        public final boolean c() {
            return this.f5356d.isEmpty();
        }

        public final void d(p0.a listener) {
            kotlin.jvm.internal.k.f(listener, "listener");
            ReentrantLock reentrantLock = this.f5354b;
            reentrantLock.lock();
            try {
                this.f5356d.remove(listener);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public n(WindowLayoutComponent component) {
        kotlin.jvm.internal.k.f(component, "component");
        this.f5349a = component;
        this.f5350b = new ReentrantLock();
        this.f5351c = new LinkedHashMap();
        this.f5352d = new LinkedHashMap();
    }

    @Override // androidx.window.layout.t
    public void a(Activity activity, Executor executor, p0.a callback) {
        z7.m mVar;
        kotlin.jvm.internal.k.f(activity, "activity");
        kotlin.jvm.internal.k.f(executor, "executor");
        kotlin.jvm.internal.k.f(callback, "callback");
        ReentrantLock reentrantLock = this.f5350b;
        reentrantLock.lock();
        try {
            a aVar = (a) this.f5351c.get(activity);
            if (aVar == null) {
                mVar = null;
            } else {
                aVar.b(callback);
                this.f5352d.put(callback, activity);
                mVar = z7.m.f18828a;
            }
            if (mVar == null) {
                a aVar2 = new a(activity);
                this.f5351c.put(activity, aVar2);
                this.f5352d.put(callback, activity);
                aVar2.b(callback);
                this.f5349a.addWindowLayoutInfoListener(activity, aVar2);
            }
            z7.m mVar2 = z7.m.f18828a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.window.layout.t
    public void b(p0.a callback) {
        kotlin.jvm.internal.k.f(callback, "callback");
        ReentrantLock reentrantLock = this.f5350b;
        reentrantLock.lock();
        try {
            Activity activity = (Activity) this.f5352d.get(callback);
            if (activity == null) {
                return;
            }
            a aVar = (a) this.f5351c.get(activity);
            if (aVar == null) {
                return;
            }
            aVar.d(callback);
            if (aVar.c()) {
                this.f5349a.removeWindowLayoutInfoListener(aVar);
            }
            z7.m mVar = z7.m.f18828a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
