package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class e extends androidx.fragment.app.k0 {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f4993a;

        a(Rect rect) {
            this.f4993a = rect;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f4998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f4999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f5000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f5001d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f5002e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f5003f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f4998a = obj;
            this.f4999b = arrayList;
            this.f5000c = obj2;
            this.f5001d = arrayList2;
            this.f5002e = obj3;
            this.f5003f = arrayList3;
        }

        @Override // androidx.transition.q, androidx.transition.k.g
        public void a(k kVar) {
            Object obj = this.f4998a;
            if (obj != null) {
                e.this.x(obj, this.f4999b, null);
            }
            Object obj2 = this.f5000c;
            if (obj2 != null) {
                e.this.x(obj2, this.f5001d, null);
            }
            Object obj3 = this.f5002e;
            if (obj3 != null) {
                e.this.x(obj3, this.f5003f, null);
            }
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
            kVar.Y(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0069e extends k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f5007a;

        C0069e(Rect rect) {
            this.f5007a = rect;
        }
    }

    public static /* synthetic */ void v(Runnable runnable, k kVar, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            kVar.cancel();
            runnable2.run();
        }
    }

    private static boolean w(k kVar) {
        return (androidx.fragment.app.k0.i(kVar.G()) && androidx.fragment.app.k0.i(kVar.H()) && androidx.fragment.app.k0.i(kVar.I())) ? false : true;
    }

    @Override // androidx.fragment.app.k0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((k) obj).e(view);
        }
    }

    @Override // androidx.fragment.app.k0
    public void b(Object obj, ArrayList arrayList) {
        k kVar = (k) obj;
        if (kVar == null) {
            return;
        }
        int i10 = 0;
        if (kVar instanceof t) {
            t tVar = (t) kVar;
            int iQ0 = tVar.q0();
            while (i10 < iQ0) {
                b(tVar.p0(i10), arrayList);
                i10++;
            }
            return;
        }
        if (w(kVar) || !androidx.fragment.app.k0.i(kVar.J())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            kVar.e((View) arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.k0
    public void c(ViewGroup viewGroup, Object obj) {
        r.a(viewGroup, (k) obj);
    }

    @Override // androidx.fragment.app.k0
    public boolean e(Object obj) {
        return obj instanceof k;
    }

    @Override // androidx.fragment.app.k0
    public Object f(Object obj) {
        if (obj != null) {
            return ((k) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.k0
    public Object j(Object obj, Object obj2, Object obj3) {
        k kVarV0 = (k) obj;
        k kVar = (k) obj2;
        k kVar2 = (k) obj3;
        if (kVarV0 != null && kVar != null) {
            kVarV0 = new t().n0(kVarV0).n0(kVar).v0(1);
        } else if (kVarV0 == null) {
            kVarV0 = kVar != null ? kVar : null;
        }
        if (kVar2 == null) {
            return kVarV0;
        }
        t tVar = new t();
        if (kVarV0 != null) {
            tVar.n0(kVarV0);
        }
        tVar.n0(kVar2);
        return tVar;
    }

    @Override // androidx.fragment.app.k0
    public Object k(Object obj, Object obj2, Object obj3) {
        t tVar = new t();
        if (obj != null) {
            tVar.n0((k) obj);
        }
        if (obj2 != null) {
            tVar.n0((k) obj2);
        }
        if (obj3 != null) {
            tVar.n0((k) obj3);
        }
        return tVar;
    }

    @Override // androidx.fragment.app.k0
    public void m(Object obj, View view, ArrayList arrayList) {
        ((k) obj).d(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.k0
    public void n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((k) obj).d(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.k0
    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((k) obj).e0(new C0069e(rect));
        }
    }

    @Override // androidx.fragment.app.k0
    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((k) obj).e0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.k0
    public void q(Fragment fragment, Object obj, l0.e eVar, Runnable runnable) {
        y(fragment, obj, eVar, null, runnable);
    }

    @Override // androidx.fragment.app.k0
    public void s(Object obj, View view, ArrayList arrayList) {
        t tVar = (t) obj;
        List listJ = tVar.J();
        listJ.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.fragment.app.k0.d(listJ, (View) arrayList.get(i10));
        }
        listJ.add(view);
        arrayList.add(view);
        b(tVar, arrayList);
    }

    @Override // androidx.fragment.app.k0
    public void t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        t tVar = (t) obj;
        if (tVar != null) {
            tVar.J().clear();
            tVar.J().addAll(arrayList2);
            x(tVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.k0
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        t tVar = new t();
        tVar.n0((k) obj);
        return tVar;
    }

    public void x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        k kVar = (k) obj;
        int i10 = 0;
        if (kVar instanceof t) {
            t tVar = (t) kVar;
            int iQ0 = tVar.q0();
            while (i10 < iQ0) {
                x(tVar.p0(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (w(kVar)) {
            return;
        }
        List listJ = kVar.J();
        if (listJ.size() == arrayList.size() && listJ.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                kVar.e((View) arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                kVar.Z((View) arrayList.get(size2));
            }
        }
    }

    public void y(Fragment fragment, Object obj, l0.e eVar, final Runnable runnable, final Runnable runnable2) {
        final k kVar = (k) obj;
        eVar.b(new l0.e.a() { // from class: androidx.transition.d
            @Override // l0.e.a
            public final void onCancel() {
                e.v(runnable, kVar, runnable2);
            }
        });
        kVar.d(new d(runnable2));
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements k.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f4996b;

        b(View view, ArrayList arrayList) {
            this.f4995a = view;
            this.f4996b = arrayList;
        }

        @Override // androidx.transition.k.g
        public void a(k kVar) {
            kVar.Y(this);
            kVar.d(this);
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
            kVar.Y(this);
            this.f4995a.setVisibility(8);
            int size = this.f4996b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f4996b.get(i10)).setVisibility(0);
            }
        }

        @Override // androidx.transition.k.g
        public void b(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void e(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void g(k kVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d implements k.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f5005a;

        d(Runnable runnable) {
            this.f5005a = runnable;
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
            this.f5005a.run();
        }

        @Override // androidx.transition.k.g
        public void a(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void b(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void e(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void g(k kVar) {
        }
    }
}
