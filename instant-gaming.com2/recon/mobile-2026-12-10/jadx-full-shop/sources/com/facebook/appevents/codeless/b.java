package com.facebook.appevents.codeless;

import a4.i;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import com.facebook.FacebookException;
import com.facebook.appevents.codeless.internal.EventBinding;
import com.facebook.appevents.codeless.internal.PathComponent;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.j0;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f7518f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f7519g = b.class.getCanonicalName();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static b f7520h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f7521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f7522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f7523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashSet f7524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f7525e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        public final synchronized b a() {
            b bVarB;
            try {
                if (b.b() == null) {
                    b.d(new b(null));
                }
                bVarB = b.b();
                j.d(bVarB, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
            } catch (Throwable th) {
                throw th;
            }
            return bVarB;
        }

        public final Bundle b(EventBinding eventBinding, View rootView, View hostView) {
            EventBinding eventBinding2;
            View view;
            List<C0109b> listA;
            j.f(rootView, "rootView");
            j.f(hostView, "hostView");
            Bundle bundle = new Bundle();
            if (eventBinding != null) {
                for (u3.a aVar : eventBinding.c()) {
                    if (aVar.d().length() > 0) {
                        bundle.putString(aVar.a(), aVar.d());
                    } else if (aVar.b().size() > 0) {
                        if (j.a(aVar.c(), "relative")) {
                            c.a aVar2 = c.f7528j;
                            List listB = aVar.b();
                            String simpleName = hostView.getClass().getSimpleName();
                            j.e(simpleName, "hostView.javaClass.simpleName");
                            EventBinding eventBinding3 = eventBinding;
                            listA = aVar2.a(eventBinding3, hostView, listB, 0, -1, simpleName);
                            eventBinding2 = eventBinding3;
                            view = rootView;
                        } else {
                            eventBinding2 = eventBinding;
                            c.a aVar3 = c.f7528j;
                            List listB2 = aVar.b();
                            String simpleName2 = rootView.getClass().getSimpleName();
                            j.e(simpleName2, "rootView.javaClass.simpleName");
                            view = rootView;
                            listA = aVar3.a(eventBinding2, view, listB2, 0, -1, simpleName2);
                        }
                        for (C0109b c0109b : listA) {
                            if (c0109b.a() != null) {
                                String strK = u3.d.k(c0109b.a());
                                if (strK.length() > 0) {
                                    bundle.putString(aVar.a(), strK);
                                    break;
                                }
                            }
                        }
                        eventBinding = eventBinding2;
                        rootView = view;
                    }
                }
            }
            return bundle;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.appevents.codeless.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0109b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f7526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f7527b;

        public C0109b(View view, String viewMapKey) {
            j.f(view, "view");
            j.f(viewMapKey, "viewMapKey");
            this.f7526a = new WeakReference(view);
            this.f7527b = viewMapKey;
        }

        public final View a() {
            WeakReference weakReference = this.f7526a;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        public final String b() {
            return this.f7527b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f7528j = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f7529a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f7530c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Handler f7531e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final HashSet f7532h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f7533i;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(f fVar) {
                this();
            }

            private final List b(ViewGroup viewGroup) {
                ArrayList arrayList = new ArrayList();
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View child = viewGroup.getChildAt(i10);
                    if (child.getVisibility() == 0) {
                        j.e(child, "child");
                        arrayList.add(child);
                    }
                }
                return arrayList;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
            
                if (kotlin.jvm.internal.j.a(r10.getClass().getSimpleName(), (java.lang.String) r12.get(r12.size() - 1)) == false) goto L15;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private final boolean c(android.view.View r10, com.facebook.appevents.codeless.internal.PathComponent r11, int r12) {
                /*
                    Method dump skipped, instruction units count: 320
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.codeless.b.c.a.c(android.view.View, com.facebook.appevents.codeless.internal.PathComponent, int):boolean");
            }

            public final List a(EventBinding eventBinding, View view, List path, int i10, int i11, String mapKey) {
                EventBinding eventBinding2;
                List list;
                a aVar;
                j.f(path, "path");
                j.f(mapKey, "mapKey");
                String str = mapKey + '.' + i11;
                ArrayList arrayList = new ArrayList();
                if (view != null) {
                    if (i10 >= path.size()) {
                        arrayList.add(new C0109b(view, str));
                        eventBinding2 = eventBinding;
                        list = path;
                        aVar = this;
                    } else {
                        PathComponent pathComponent = (PathComponent) path.get(i10);
                        if (j.a(pathComponent.a(), "..")) {
                            ViewParent parent = view.getParent();
                            if (parent instanceof ViewGroup) {
                                List listB = b((ViewGroup) parent);
                                int size = listB.size();
                                int i12 = 0;
                                while (i12 < size) {
                                    EventBinding eventBinding3 = eventBinding;
                                    List list2 = path;
                                    arrayList.addAll(a(eventBinding3, (View) listB.get(i12), list2, i10 + 1, i12, str));
                                    i12++;
                                    eventBinding = eventBinding3;
                                    path = list2;
                                }
                            }
                        } else {
                            eventBinding2 = eventBinding;
                            list = path;
                            aVar = this;
                            if (j.a(pathComponent.a(), ".")) {
                                arrayList.add(new C0109b(view, str));
                                return arrayList;
                            }
                            if (c(view, pathComponent, i11)) {
                                if (i10 == list.size() - 1) {
                                    arrayList.add(new C0109b(view, str));
                                }
                            }
                        }
                    }
                    if (view instanceof ViewGroup) {
                        List listB2 = b((ViewGroup) view);
                        int size2 = listB2.size();
                        int i13 = 0;
                        while (i13 < size2) {
                            arrayList.addAll(aVar.a(eventBinding2, (View) listB2.get(i13), list, i10 + 1, i13, str));
                            i13++;
                            aVar = this;
                        }
                    }
                }
                return arrayList;
            }

            private a() {
            }
        }

        public c(View view, Handler handler, HashSet listenerSet, String activityName) {
            j.f(handler, "handler");
            j.f(listenerSet, "listenerSet");
            j.f(activityName, "activityName");
            this.f7529a = new WeakReference(view);
            this.f7531e = handler;
            this.f7532h = listenerSet;
            this.f7533i = activityName;
            handler.postDelayed(this, 200L);
        }

        private final void a(C0109b c0109b, View view, EventBinding eventBinding) {
            if (eventBinding == null) {
                return;
            }
            try {
                View viewA = c0109b.a();
                if (viewA == null) {
                    return;
                }
                View viewA2 = u3.d.a(viewA);
                if (viewA2 != null && u3.d.f17622a.p(viewA, viewA2)) {
                    d(c0109b, view, eventBinding);
                    return;
                }
                String name = viewA.getClass().getName();
                j.e(name, "view.javaClass.name");
                if (kotlin.text.f.L(name, "com.facebook.react", false, 2, null)) {
                    return;
                }
                if (!(viewA instanceof AdapterView)) {
                    b(c0109b, view, eventBinding);
                } else if (viewA instanceof ListView) {
                    c(c0109b, view, eventBinding);
                }
            } catch (Exception e10) {
                y0.k0(b.c(), e10);
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        private final void b(C0109b c0109b, View view, EventBinding eventBinding) {
            boolean z10;
            View viewA = c0109b.a();
            if (viewA == null) {
                return;
            }
            String strB = c0109b.b();
            View.OnClickListener onClickListenerG = u3.d.g(viewA);
            if (onClickListenerG instanceof CodelessLoggingEventListener.a) {
                j.d(onClickListenerG, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener");
                if (((CodelessLoggingEventListener.a) onClickListenerG).a()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (this.f7532h.contains(strB) || z10) {
                return;
            }
            viewA.setOnClickListener(CodelessLoggingEventListener.b(eventBinding, view, viewA));
            this.f7532h.add(strB);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        private final void c(C0109b c0109b, View view, EventBinding eventBinding) {
            boolean z10;
            AdapterView adapterView = (AdapterView) c0109b.a();
            if (adapterView == null) {
                return;
            }
            String strB = c0109b.b();
            AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
            if (onItemClickListener instanceof CodelessLoggingEventListener.AutoLoggingOnItemClickListener) {
                j.d(onItemClickListener, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener");
                if (((CodelessLoggingEventListener.AutoLoggingOnItemClickListener) onItemClickListener).getSupportCodelessLogging()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (this.f7532h.contains(strB) || z10) {
                return;
            }
            adapterView.setOnItemClickListener(CodelessLoggingEventListener.c(eventBinding, view, adapterView));
            this.f7532h.add(strB);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        private final void d(C0109b c0109b, View view, EventBinding eventBinding) {
            boolean z10;
            View viewA = c0109b.a();
            if (viewA == null) {
                return;
            }
            String strB = c0109b.b();
            View.OnTouchListener onTouchListenerH = u3.d.h(viewA);
            if (onTouchListenerH instanceof com.facebook.appevents.codeless.c.a) {
                j.d(onTouchListenerH, "null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener");
                if (((com.facebook.appevents.codeless.c.a) onTouchListenerH).a()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (this.f7532h.contains(strB) || z10) {
                return;
            }
            viewA.setOnTouchListener(com.facebook.appevents.codeless.c.a(eventBinding, view, viewA));
            this.f7532h.add(strB);
        }

        private final void e(EventBinding eventBinding, View view) {
            if (eventBinding == null || view == null) {
                return;
            }
            String strA = eventBinding.a();
            if (strA == null || strA.length() == 0 || j.a(eventBinding.a(), this.f7533i)) {
                List listD = eventBinding.d();
                if (listD.size() > 25) {
                    return;
                }
                Iterator it = f7528j.a(eventBinding, view, listD, 0, -1, this.f7533i).iterator();
                while (it.hasNext()) {
                    a((C0109b) it.next(), view, eventBinding);
                }
            }
        }

        private final void f() {
            List list = this.f7530c;
            if (list == null || this.f7529a.get() == null) {
                return;
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                e((EventBinding) list.get(i10), (View) this.f7529a.get());
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            f();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            f();
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            if (m4.a.c(this)) {
                return;
            }
            try {
                if (m4.a.c(this)) {
                    return;
                }
                try {
                    s sVarF = FetchedAppSettingsManager.f(z.n());
                    if (sVarF != null && sVarF.d()) {
                        List listB = EventBinding.f7542j.b(sVarF.i());
                        this.f7530c = listB;
                        if (listB != null && (view = (View) this.f7529a.get()) != null) {
                            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.addOnGlobalLayoutListener(this);
                                viewTreeObserver.addOnScrollChangedListener(this);
                            }
                            f();
                        }
                    }
                } catch (Throwable th) {
                    m4.a.b(th, this);
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
            }
        }
    }

    public /* synthetic */ b(f fVar) {
        this();
    }

    public static final /* synthetic */ b b() {
        if (m4.a.c(b.class)) {
            return null;
        }
        try {
            return f7520h;
        } catch (Throwable th) {
            m4.a.b(th, b.class);
            return null;
        }
    }

    public static final /* synthetic */ String c() {
        if (m4.a.c(b.class)) {
            return null;
        }
        try {
            return f7519g;
        } catch (Throwable th) {
            m4.a.b(th, b.class);
            return null;
        }
    }

    public static final /* synthetic */ void d(b bVar) {
        if (m4.a.c(b.class)) {
            return;
        }
        try {
            f7520h = bVar;
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }

    private final void g() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            for (Activity activity : this.f7522b) {
                View viewD = i.d(activity);
                String activityName = activity.getClass().getSimpleName();
                Handler handler = this.f7521a;
                HashSet hashSet = this.f7524d;
                j.e(activityName, "activityName");
                this.f7523c.add(new c(viewD, handler, hashSet, activityName));
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void i() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                g();
            } else {
                this.f7521a.post(new Runnable() { // from class: t3.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.facebook.appevents.codeless.b.j(this.f17479a);
                    }
                });
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(b this$0) {
        if (m4.a.c(b.class)) {
            return;
        }
        try {
            j.f(this$0, "this$0");
            this$0.g();
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }

    public final void e(Activity activity) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j.f(activity, "activity");
            if (j0.b()) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't add activity to CodelessMatcher on non-UI thread");
            }
            this.f7522b.add(activity);
            this.f7524d.clear();
            HashSet hashSet = (HashSet) this.f7525e.get(Integer.valueOf(activity.hashCode()));
            if (hashSet != null) {
                this.f7524d = hashSet;
            }
            i();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void f(Activity activity) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j.f(activity, "activity");
            this.f7525e.remove(Integer.valueOf(activity.hashCode()));
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void h(Activity activity) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j.f(activity, "activity");
            if (j0.b()) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't remove activity from CodelessMatcher on non-UI thread");
            }
            this.f7522b.remove(activity);
            this.f7523c.clear();
            Object objClone = this.f7524d.clone();
            j.d(objClone, "null cannot be cast to non-null type java.util.HashSet<kotlin.String>{ kotlin.collections.TypeAliasesKt.HashSet<kotlin.String> }");
            this.f7525e.put(Integer.valueOf(activity.hashCode()), (HashSet) objClone);
            this.f7524d.clear();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private b() {
        this.f7521a = new Handler(Looper.getMainLooper());
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        j.e(setNewSetFromMap, "newSetFromMap(WeakHashMap())");
        this.f7522b = setNewSetFromMap;
        this.f7523c = new LinkedHashSet();
        this.f7524d = new HashSet();
        this.f7525e = new HashMap();
    }
}
