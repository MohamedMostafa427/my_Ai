package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static k f5071a = new androidx.transition.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal f5072b = new ThreadLocal();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static ArrayList f5073c = new ArrayList();

    public static void a(ViewGroup viewGroup, k kVar) {
        if (f5073c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f5073c.add(viewGroup);
        if (kVar == null) {
            kVar = f5071a;
        }
        k kVarClone = kVar.clone();
        d(viewGroup, kVarClone);
        j.b(viewGroup, null);
        c(viewGroup, kVarClone);
    }

    static androidx.collection.a b() {
        androidx.collection.a aVar;
        WeakReference weakReference = (WeakReference) f5072b.get();
        if (weakReference != null && (aVar = (androidx.collection.a) weakReference.get()) != null) {
            return aVar;
        }
        androidx.collection.a aVar2 = new androidx.collection.a();
        f5072b.set(new WeakReference(aVar2));
        return aVar2;
    }

    private static void c(ViewGroup viewGroup, k kVar) {
        if (kVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(kVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(ViewGroup viewGroup, k kVar) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((k) obj).W(viewGroup);
            }
        }
        if (kVar != null) {
            kVar.m(viewGroup, true);
        }
        j.a(viewGroup);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        k f5074a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ViewGroup f5075c;

        /* JADX INFO: renamed from: androidx.transition.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class C0070a extends q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.collection.a f5076a;

            C0070a(androidx.collection.a aVar) {
                this.f5076a = aVar;
            }

            @Override // androidx.transition.k.g
            public void d(k kVar) {
                ((ArrayList) this.f5076a.get(a.this.f5075c)).remove(kVar);
                kVar.Y(this);
            }
        }

        a(k kVar, ViewGroup viewGroup) {
            this.f5074a = kVar;
            this.f5075c = viewGroup;
        }

        private void a() {
            this.f5075c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f5075c.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!r.f5073c.remove(this.f5075c)) {
                return true;
            }
            androidx.collection.a aVarB = r.b();
            ArrayList arrayList = (ArrayList) aVarB.get(this.f5075c);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                aVarB.put(this.f5075c, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f5074a);
            this.f5074a.d(new C0070a(aVarB));
            int i10 = 0;
            this.f5074a.m(this.f5075c, false);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    ((k) obj).a0(this.f5075c);
                }
            }
            this.f5074a.X(this.f5075c);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            r.f5073c.remove(this.f5075c);
            ArrayList arrayList = (ArrayList) r.b().get(this.f5075c);
            if (arrayList != null && arrayList.size() > 0) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((k) obj).a0(this.f5075c);
                }
            }
            this.f5074a.n(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
