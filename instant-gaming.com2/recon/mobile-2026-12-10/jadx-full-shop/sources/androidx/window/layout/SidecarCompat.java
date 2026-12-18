package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.window.core.Version;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class SidecarCompat implements m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f5315f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SidecarInterface f5316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SidecarAdapter f5317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f5318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f5319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m.a f5320e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class DistinctSidecarElementCallback implements SidecarInterface.SidecarCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SidecarAdapter f5321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SidecarInterface.SidecarCallback f5322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ReentrantLock f5323c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private SidecarDeviceState f5324d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final WeakHashMap f5325e;

        public DistinctSidecarElementCallback(SidecarAdapter sidecarAdapter, SidecarInterface.SidecarCallback callbackInterface) {
            kotlin.jvm.internal.j.f(sidecarAdapter, "sidecarAdapter");
            kotlin.jvm.internal.j.f(callbackInterface, "callbackInterface");
            this.f5321a = sidecarAdapter;
            this.f5322b = callbackInterface;
            this.f5323c = new ReentrantLock();
            this.f5325e = new WeakHashMap();
        }

        public void onDeviceStateChanged(SidecarDeviceState newDeviceState) {
            kotlin.jvm.internal.j.f(newDeviceState, "newDeviceState");
            ReentrantLock reentrantLock = this.f5323c;
            reentrantLock.lock();
            try {
                if (this.f5321a.a(this.f5324d, newDeviceState)) {
                    return;
                }
                this.f5324d = newDeviceState;
                this.f5322b.onDeviceStateChanged(newDeviceState);
                z7.m mVar = z7.m.f18844a;
            } finally {
                reentrantLock.unlock();
            }
        }

        public void onWindowLayoutChanged(IBinder token, SidecarWindowLayoutInfo newLayout) {
            kotlin.jvm.internal.j.f(token, "token");
            kotlin.jvm.internal.j.f(newLayout, "newLayout");
            synchronized (this.f5323c) {
                if (this.f5321a.d((SidecarWindowLayoutInfo) this.f5325e.get(token), newLayout)) {
                    return;
                }
                this.f5322b.onWindowLayoutChanged(token, newLayout);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class TranslatingCallback implements SidecarInterface.SidecarCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SidecarCompat f5326a;

        public TranslatingCallback(SidecarCompat this$0) {
            kotlin.jvm.internal.j.f(this$0, "this$0");
            this.f5326a = this$0;
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onDeviceStateChanged(SidecarDeviceState newDeviceState) {
            SidecarInterface sidecarInterfaceG;
            kotlin.jvm.internal.j.f(newDeviceState, "newDeviceState");
            Collection<Activity> collectionValues = this.f5326a.f5318c.values();
            SidecarCompat sidecarCompat = this.f5326a;
            for (Activity activity : collectionValues) {
                IBinder iBinderA = SidecarCompat.f5315f.a(activity);
                SidecarWindowLayoutInfo windowLayoutInfo = null;
                if (iBinderA != null && (sidecarInterfaceG = sidecarCompat.g()) != null) {
                    windowLayoutInfo = sidecarInterfaceG.getWindowLayoutInfo(iBinderA);
                }
                m.a aVar = sidecarCompat.f5320e;
                if (aVar != null) {
                    aVar.a(activity, sidecarCompat.f5317b.e(windowLayoutInfo, newDeviceState));
                }
            }
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onWindowLayoutChanged(IBinder windowToken, SidecarWindowLayoutInfo newLayout) {
            kotlin.jvm.internal.j.f(windowToken, "windowToken");
            kotlin.jvm.internal.j.f(newLayout, "newLayout");
            Activity activity = (Activity) this.f5326a.f5318c.get(windowToken);
            if (activity == null) {
                return;
            }
            SidecarAdapter sidecarAdapter = this.f5326a.f5317b;
            SidecarInterface sidecarInterfaceG = this.f5326a.g();
            SidecarDeviceState deviceState = sidecarInterfaceG == null ? null : sidecarInterfaceG.getDeviceState();
            if (deviceState == null) {
                deviceState = new SidecarDeviceState();
            }
            x xVarE = sidecarAdapter.e(newLayout, deviceState);
            m.a aVar = this.f5326a.f5320e;
            if (aVar == null) {
                return;
            }
            aVar.a(activity, xVarE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final IBinder a(Activity activity) {
            Window window;
            WindowManager.LayoutParams attributes;
            if (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
                return null;
            }
            return attributes.token;
        }

        public final SidecarInterface b(Context context) {
            kotlin.jvm.internal.j.f(context, "context");
            return SidecarProvider.getSidecarImpl(context.getApplicationContext());
        }

        public final Version c() {
            try {
                String apiVersion = SidecarProvider.getApiVersion();
                if (TextUtils.isEmpty(apiVersion)) {
                    return null;
                }
                return Version.f5277j.b(apiVersion);
            } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
                return null;
            }
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m.a f5327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReentrantLock f5328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WeakHashMap f5329c;

        public b(m.a callbackInterface) {
            kotlin.jvm.internal.j.f(callbackInterface, "callbackInterface");
            this.f5327a = callbackInterface;
            this.f5328b = new ReentrantLock();
            this.f5329c = new WeakHashMap();
        }

        @Override // androidx.window.layout.m.a
        public void a(Activity activity, x newLayout) {
            kotlin.jvm.internal.j.f(activity, "activity");
            kotlin.jvm.internal.j.f(newLayout, "newLayout");
            ReentrantLock reentrantLock = this.f5328b;
            reentrantLock.lock();
            try {
                if (kotlin.jvm.internal.j.a(newLayout, (x) this.f5329c.get(activity))) {
                    reentrantLock.unlock();
                    return;
                }
                reentrantLock.unlock();
                this.f5327a.a(activity, newLayout);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SidecarCompat f5330a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WeakReference f5331c;

        public c(SidecarCompat sidecarCompat, Activity activity) {
            kotlin.jvm.internal.j.f(sidecarCompat, "sidecarCompat");
            kotlin.jvm.internal.j.f(activity, "activity");
            this.f5330a = sidecarCompat;
            this.f5331c = new WeakReference(activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            kotlin.jvm.internal.j.f(view, "view");
            view.removeOnAttachStateChangeListener(this);
            Activity activity = (Activity) this.f5331c.get();
            IBinder iBinderA = SidecarCompat.f5315f.a(activity);
            if (activity == null || iBinderA == null) {
                return;
            }
            this.f5330a.i(iBinderA, activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            kotlin.jvm.internal.j.f(view, "view");
        }
    }

    public SidecarCompat(SidecarInterface sidecarInterface, SidecarAdapter sidecarAdapter) {
        kotlin.jvm.internal.j.f(sidecarAdapter, "sidecarAdapter");
        this.f5316a = sidecarInterface;
        this.f5317b = sidecarAdapter;
        this.f5318c = new LinkedHashMap();
        this.f5319d = new LinkedHashMap();
    }

    private final void j(Activity activity) {
        if (this.f5319d.get(activity) == null) {
            d dVar = new d(activity);
            this.f5319d.put(activity, dVar);
            activity.registerComponentCallbacks(dVar);
        }
    }

    private final void k(Activity activity) {
        activity.unregisterComponentCallbacks((ComponentCallbacks) this.f5319d.get(activity));
        this.f5319d.remove(activity);
    }

    @Override // androidx.window.layout.m
    public void a(Activity activity) {
        kotlin.jvm.internal.j.f(activity, "activity");
        IBinder iBinderA = f5315f.a(activity);
        if (iBinderA != null) {
            i(iBinderA, activity);
        } else {
            activity.getWindow().getDecorView().addOnAttachStateChangeListener(new c(this, activity));
        }
    }

    @Override // androidx.window.layout.m
    public void b(m.a extensionCallback) {
        kotlin.jvm.internal.j.f(extensionCallback, "extensionCallback");
        this.f5320e = new b(extensionCallback);
        SidecarInterface sidecarInterface = this.f5316a;
        if (sidecarInterface == null) {
            return;
        }
        sidecarInterface.setSidecarCallback(new DistinctSidecarElementCallback(this.f5317b, new TranslatingCallback(this)));
    }

    @Override // androidx.window.layout.m
    public void c(Activity activity) {
        SidecarInterface sidecarInterface;
        kotlin.jvm.internal.j.f(activity, "activity");
        IBinder iBinderA = f5315f.a(activity);
        if (iBinderA == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.f5316a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(iBinderA);
        }
        k(activity);
        boolean z10 = this.f5318c.size() == 1;
        this.f5318c.remove(iBinderA);
        if (!z10 || (sidecarInterface = this.f5316a) == null) {
            return;
        }
        sidecarInterface.onDeviceStateListenersChanged(true);
    }

    public final SidecarInterface g() {
        return this.f5316a;
    }

    public final x h(Activity activity) {
        kotlin.jvm.internal.j.f(activity, "activity");
        IBinder iBinderA = f5315f.a(activity);
        if (iBinderA == null) {
            return new x(kotlin.collections.k.l());
        }
        SidecarInterface sidecarInterface = this.f5316a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface == null ? null : sidecarInterface.getWindowLayoutInfo(iBinderA);
        SidecarAdapter sidecarAdapter = this.f5317b;
        SidecarInterface sidecarInterface2 = this.f5316a;
        SidecarDeviceState deviceState = sidecarInterface2 != null ? sidecarInterface2.getDeviceState() : null;
        if (deviceState == null) {
            deviceState = new SidecarDeviceState();
        }
        return sidecarAdapter.e(windowLayoutInfo, deviceState);
    }

    public final void i(IBinder windowToken, Activity activity) {
        SidecarInterface sidecarInterface;
        kotlin.jvm.internal.j.f(windowToken, "windowToken");
        kotlin.jvm.internal.j.f(activity, "activity");
        this.f5318c.put(windowToken, activity);
        SidecarInterface sidecarInterface2 = this.f5316a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(windowToken);
        }
        if (this.f5318c.size() == 1 && (sidecarInterface = this.f5316a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        m.a aVar = this.f5320e;
        if (aVar != null) {
            aVar.a(activity, h(activity));
        }
        j(activity);
    }

    public boolean l() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        try {
            SidecarInterface sidecarInterface = this.f5316a;
            Method method = (sidecarInterface == null || (cls = sidecarInterface.getClass()) == null) ? null : cls.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            Class<?> returnType = method == null ? null : method.getReturnType();
            Class cls5 = Void.TYPE;
            if (!kotlin.jvm.internal.j.a(returnType, cls5)) {
                throw new NoSuchMethodException(kotlin.jvm.internal.j.n("Illegal return type for 'setSidecarCallback': ", returnType));
            }
            SidecarInterface sidecarInterface2 = this.f5316a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.getDeviceState();
            }
            SidecarInterface sidecarInterface3 = this.f5316a;
            if (sidecarInterface3 != null) {
                sidecarInterface3.onDeviceStateListenersChanged(true);
            }
            SidecarInterface sidecarInterface4 = this.f5316a;
            Method method2 = (sidecarInterface4 == null || (cls2 = sidecarInterface4.getClass()) == null) ? null : cls2.getMethod("getWindowLayoutInfo", IBinder.class);
            Class<?> returnType2 = method2 == null ? null : method2.getReturnType();
            if (!kotlin.jvm.internal.j.a(returnType2, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException(kotlin.jvm.internal.j.n("Illegal return type for 'getWindowLayoutInfo': ", returnType2));
            }
            SidecarInterface sidecarInterface5 = this.f5316a;
            Method method3 = (sidecarInterface5 == null || (cls3 = sidecarInterface5.getClass()) == null) ? null : cls3.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
            Class<?> returnType3 = method3 == null ? null : method3.getReturnType();
            if (!kotlin.jvm.internal.j.a(returnType3, cls5)) {
                throw new NoSuchMethodException(kotlin.jvm.internal.j.n("Illegal return type for 'onWindowLayoutChangeListenerAdded': ", returnType3));
            }
            SidecarInterface sidecarInterface6 = this.f5316a;
            Method method4 = (sidecarInterface6 == null || (cls4 = sidecarInterface6.getClass()) == null) ? null : cls4.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
            Class<?> returnType4 = method4 == null ? null : method4.getReturnType();
            if (!kotlin.jvm.internal.j.a(returnType4, cls5)) {
                throw new NoSuchMethodException(kotlin.jvm.internal.j.n("Illegal return type for 'onWindowLayoutChangeListenerRemoved': ", returnType4));
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                if (objInvoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                if (((Integer) objInvoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            kotlin.jvm.internal.j.e(rect, "displayFeature.rect");
            sidecarDisplayFeature.setRect(rect);
            sidecarDisplayFeature.getType();
            sidecarDisplayFeature.setType(1);
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = new SidecarWindowLayoutInfo();
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
                return true;
            } catch (NoSuchFieldError unused2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(sidecarDisplayFeature);
                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, arrayList);
                Object objInvoke2 = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                if (objInvoke2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                }
                if (kotlin.jvm.internal.j.a(arrayList, (List) objInvoke2)) {
                    return true;
                }
                throw new Exception("Invalid display feature getter/setter");
            }
        } catch (Throwable unused3) {
            return false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SidecarCompat(Context context) {
        this(f5315f.b(context), new SidecarAdapter(null, 1, null));
        kotlin.jvm.internal.j.f(context, "context");
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class d implements ComponentCallbacks {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f5333c;

        d(Activity activity) {
            this.f5333c = activity;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
            kotlin.jvm.internal.j.f(newConfig, "newConfig");
            m.a aVar = SidecarCompat.this.f5320e;
            if (aVar == null) {
                return;
            }
            Activity activity = this.f5333c;
            aVar.a(activity, SidecarCompat.this.h(activity));
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    }
}
