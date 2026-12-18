package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k implements Cloneable {
    private static final Animator[] M = new Animator[0];
    private static final int[] N = {2, 1, 3, 4};
    private static final androidx.transition.g O = new a();
    private static ThreadLocal P = new ThreadLocal();
    private f J;
    private androidx.collection.a K;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ArrayList f5032x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ArrayList f5033y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private g[] f5034z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5013a = getClass().getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f5014c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f5015e = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TimeInterpolator f5016h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList f5017i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    ArrayList f5018j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList f5019k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList f5020l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList f5021m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList f5022n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList f5023o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ArrayList f5024p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList f5025q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ArrayList f5026r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList f5027s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private w f5028t = new w();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private w f5029u = new w();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    t f5030v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int[] f5031w = N;
    boolean A = false;
    ArrayList B = new ArrayList();
    private Animator[] C = M;
    int D = 0;
    private boolean E = false;
    boolean F = false;
    private k G = null;
    private ArrayList H = null;
    ArrayList I = new ArrayList();
    private androidx.transition.g L = O;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends androidx.transition.g {
        a() {
        }

        @Override // androidx.transition.g
        public Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.collection.a f5035a;

        b(androidx.collection.a aVar) {
            this.f5035a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5035a.remove(animator);
            k.this.B.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            k.this.B.add(animator);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            k.this.r();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f5038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f5039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        v f5040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        WindowId f5041d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        k f5042e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Animator f5043f;

        d(View view, String str, k kVar, WindowId windowId, v vVar, Animator animator) {
            this.f5038a = view;
            this.f5039b = str;
            this.f5040c = vVar;
            this.f5041d = windowId;
            this.f5042e = kVar;
            this.f5043f = animator;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class e {
        static ArrayList a(ArrayList arrayList, Object obj) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.contains(obj)) {
                arrayList.add(obj);
            }
            return arrayList;
        }

        static ArrayList b(ArrayList arrayList, Object obj) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(obj);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class f {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface g {
        void a(k kVar);

        void b(k kVar);

        default void c(k kVar, boolean z10) {
            d(kVar);
        }

        void d(k kVar);

        void e(k kVar);

        default void f(k kVar, boolean z10) {
            a(kVar);
        }

        void g(k kVar);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f5044a = new h() { // from class: androidx.transition.l
            @Override // androidx.transition.k.h
            public final void a(k.g gVar, k kVar, boolean z10) {
                gVar.f(kVar, z10);
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f5045b = new h() { // from class: androidx.transition.m
            @Override // androidx.transition.k.h
            public final void a(k.g gVar, k kVar, boolean z10) {
                gVar.c(kVar, z10);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h f5046c = new h() { // from class: androidx.transition.n
            @Override // androidx.transition.k.h
            public final void a(k.g gVar, k kVar, boolean z10) {
                gVar.e(kVar);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final h f5047d = new h() { // from class: androidx.transition.o
            @Override // androidx.transition.k.h
            public final void a(k.g gVar, k kVar, boolean z10) {
                gVar.b(kVar);
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final h f5048e = new h() { // from class: androidx.transition.p
            @Override // androidx.transition.k.h
            public final void a(k.g gVar, k kVar, boolean z10) {
                gVar.g(kVar);
            }
        };

        void a(g gVar, k kVar, boolean z10);
    }

    private static androidx.collection.a E() {
        androidx.collection.a aVar = (androidx.collection.a) P.get();
        if (aVar != null) {
            return aVar;
        }
        androidx.collection.a aVar2 = new androidx.collection.a();
        P.set(aVar2);
        return aVar2;
    }

    private static boolean O(v vVar, v vVar2, String str) {
        Object obj = vVar.f5077a.get(str);
        Object obj2 = vVar2.f5077a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void P(androidx.collection.a aVar, androidx.collection.a aVar2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) sparseArray.valueAt(i10);
            if (view2 != null && N(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && N(view)) {
                v vVar = (v) aVar.get(view2);
                v vVar2 = (v) aVar2.get(view);
                if (vVar != null && vVar2 != null) {
                    this.f5032x.add(vVar);
                    this.f5033y.add(vVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void Q(androidx.collection.a aVar, androidx.collection.a aVar2) {
        v vVar;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View view = (View) aVar.g(size);
            if (view != null && N(view) && (vVar = (v) aVar2.remove(view)) != null && N(vVar.f5078b)) {
                this.f5032x.add((v) aVar.i(size));
                this.f5033y.add(vVar);
            }
        }
    }

    private void R(androidx.collection.a aVar, androidx.collection.a aVar2, androidx.collection.l lVar, androidx.collection.l lVar2) {
        View view;
        int iL = lVar.l();
        for (int i10 = 0; i10 < iL; i10++) {
            View view2 = (View) lVar.m(i10);
            if (view2 != null && N(view2) && (view = (View) lVar2.f(lVar.h(i10))) != null && N(view)) {
                v vVar = (v) aVar.get(view2);
                v vVar2 = (v) aVar2.get(view);
                if (vVar != null && vVar2 != null) {
                    this.f5032x.add(vVar);
                    this.f5033y.add(vVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void S(androidx.collection.a aVar, androidx.collection.a aVar2, androidx.collection.a aVar3, androidx.collection.a aVar4) {
        View view;
        int size = aVar3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) aVar3.k(i10);
            if (view2 != null && N(view2) && (view = (View) aVar4.get(aVar3.g(i10))) != null && N(view)) {
                v vVar = (v) aVar.get(view2);
                v vVar2 = (v) aVar2.get(view);
                if (vVar != null && vVar2 != null) {
                    this.f5032x.add(vVar);
                    this.f5033y.add(vVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void T(w wVar, w wVar2) {
        androidx.collection.a aVar = new androidx.collection.a(wVar.f5080a);
        androidx.collection.a aVar2 = new androidx.collection.a(wVar2.f5080a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f5031w;
            if (i10 >= iArr.length) {
                f(aVar, aVar2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                Q(aVar, aVar2);
            } else if (i11 == 2) {
                S(aVar, aVar2, wVar.f5083d, wVar2.f5083d);
            } else if (i11 == 3) {
                P(aVar, aVar2, wVar.f5081b, wVar2.f5081b);
            } else if (i11 == 4) {
                R(aVar, aVar2, wVar.f5082c, wVar2.f5082c);
            }
            i10++;
        }
    }

    private void U(k kVar, h hVar, boolean z10) {
        k kVar2 = this.G;
        if (kVar2 != null) {
            kVar2.U(kVar, hVar, z10);
        }
        ArrayList arrayList = this.H;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.H.size();
        g[] gVarArr = this.f5034z;
        if (gVarArr == null) {
            gVarArr = new g[size];
        }
        this.f5034z = null;
        g[] gVarArr2 = (g[]) this.H.toArray(gVarArr);
        for (int i10 = 0; i10 < size; i10++) {
            hVar.a(gVarArr2[i10], kVar, z10);
            gVarArr2[i10] = null;
        }
        this.f5034z = gVarArr2;
    }

    private void b0(Animator animator, androidx.collection.a aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            h(animator);
        }
    }

    private void f(androidx.collection.a aVar, androidx.collection.a aVar2) {
        for (int i10 = 0; i10 < aVar.size(); i10++) {
            v vVar = (v) aVar.k(i10);
            if (N(vVar.f5078b)) {
                this.f5032x.add(vVar);
                this.f5033y.add(null);
            }
        }
        for (int i11 = 0; i11 < aVar2.size(); i11++) {
            v vVar2 = (v) aVar2.k(i11);
            if (N(vVar2.f5078b)) {
                this.f5033y.add(vVar2);
                this.f5032x.add(null);
            }
        }
    }

    private static void g(w wVar, View view, v vVar) {
        wVar.f5080a.put(view, vVar);
        int id = view.getId();
        if (id >= 0) {
            if (wVar.f5081b.indexOfKey(id) >= 0) {
                wVar.f5081b.put(id, null);
            } else {
                wVar.f5081b.put(id, view);
            }
        }
        String strG = y0.G(view);
        if (strG != null) {
            if (wVar.f5083d.containsKey(strG)) {
                wVar.f5083d.put(strG, null);
            } else {
                wVar.f5083d.put(strG, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (wVar.f5082c.g(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    wVar.f5082c.i(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) wVar.f5082c.f(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    wVar.f5082c.i(itemIdAtPosition, null);
                }
            }
        }
    }

    private void j(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.f5021m;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.f5022n;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.f5023o;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (((Class) this.f5023o.get(i10)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    v vVar = new v(view);
                    if (z10) {
                        l(vVar);
                    } else {
                        i(vVar);
                    }
                    vVar.f5079c.add(this);
                    k(vVar);
                    if (z10) {
                        g(this.f5028t, view, vVar);
                    } else {
                        g(this.f5029u, view, vVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.f5025q;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList arrayList5 = this.f5026r;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.f5027s;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (((Class) this.f5027s.get(i11)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                j(viewGroup.getChildAt(i12), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    private ArrayList u(ArrayList arrayList, Class cls, boolean z10) {
        if (cls != null) {
            return z10 ? e.a(arrayList, cls) : e.b(arrayList, cls);
        }
        return arrayList;
    }

    private ArrayList v(ArrayList arrayList, View view, boolean z10) {
        if (view != null) {
            return z10 ? e.a(arrayList, view) : e.b(arrayList, view);
        }
        return arrayList;
    }

    public String A() {
        return this.f5013a;
    }

    public androidx.transition.g B() {
        return this.L;
    }

    public s C() {
        return null;
    }

    public final k D() {
        t tVar = this.f5030v;
        return tVar != null ? tVar.D() : this;
    }

    public long F() {
        return this.f5014c;
    }

    public List G() {
        return this.f5017i;
    }

    public List H() {
        return this.f5019k;
    }

    public List I() {
        return this.f5020l;
    }

    public List J() {
        return this.f5018j;
    }

    public String[] K() {
        return null;
    }

    public v L(View view, boolean z10) {
        t tVar = this.f5030v;
        if (tVar != null) {
            return tVar.L(view, z10);
        }
        return (v) (z10 ? this.f5028t : this.f5029u).f5080a.get(view);
    }

    public boolean M(v vVar, v vVar2) {
        if (vVar != null && vVar2 != null) {
            String[] strArrK = K();
            if (strArrK != null) {
                for (String str : strArrK) {
                    if (O(vVar, vVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = vVar.f5077a.keySet().iterator();
                while (it.hasNext()) {
                    if (O(vVar, vVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean N(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.f5021m;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.f5022n;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f5023o;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((Class) this.f5023o.get(i10)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f5024p != null && y0.G(view) != null && this.f5024p.contains(y0.G(view))) {
            return false;
        }
        if ((this.f5017i.size() == 0 && this.f5018j.size() == 0 && (((arrayList = this.f5020l) == null || arrayList.isEmpty()) && ((arrayList2 = this.f5019k) == null || arrayList2.isEmpty()))) || this.f5017i.contains(Integer.valueOf(id)) || this.f5018j.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f5019k;
        if (arrayList6 != null && arrayList6.contains(y0.G(view))) {
            return true;
        }
        if (this.f5020l != null) {
            for (int i11 = 0; i11 < this.f5020l.size(); i11++) {
                if (((Class) this.f5020l.get(i11)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    void V(h hVar, boolean z10) {
        U(this, hVar, z10);
    }

    public void W(View view) {
        if (this.F) {
            return;
        }
        int size = this.B.size();
        Animator[] animatorArr = (Animator[]) this.B.toArray(this.C);
        this.C = M;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.C = animatorArr;
        V(h.f5047d, false);
        this.E = true;
    }

    void X(ViewGroup viewGroup) {
        d dVar;
        this.f5032x = new ArrayList();
        this.f5033y = new ArrayList();
        T(this.f5028t, this.f5029u);
        androidx.collection.a aVarE = E();
        int size = aVarE.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = (Animator) aVarE.g(i10);
            if (animator != null && (dVar = (d) aVarE.get(animator)) != null && dVar.f5038a != null && windowId.equals(dVar.f5041d)) {
                v vVar = dVar.f5040c;
                View view = dVar.f5038a;
                v vVarL = L(view, true);
                v vVarZ = z(view, true);
                if (vVarL == null && vVarZ == null) {
                    vVarZ = (v) this.f5029u.f5080a.get(view);
                }
                if ((vVarL != null || vVarZ != null) && dVar.f5042e.M(vVar, vVarZ)) {
                    dVar.f5042e.D().getClass();
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        aVarE.remove(animator);
                    }
                }
            }
        }
        q(viewGroup, this.f5028t, this.f5029u, this.f5032x, this.f5033y);
        c0();
    }

    public k Y(g gVar) {
        k kVar;
        ArrayList arrayList = this.H;
        if (arrayList != null) {
            if (!arrayList.remove(gVar) && (kVar = this.G) != null) {
                kVar.Y(gVar);
            }
            if (this.H.size() == 0) {
                this.H = null;
            }
        }
        return this;
    }

    public k Z(View view) {
        this.f5018j.remove(view);
        return this;
    }

    public void a0(View view) {
        if (this.E) {
            if (!this.F) {
                int size = this.B.size();
                Animator[] animatorArr = (Animator[]) this.B.toArray(this.C);
                this.C = M;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.C = animatorArr;
                V(h.f5048e, false);
            }
            this.E = false;
        }
    }

    protected void c0() {
        j0();
        androidx.collection.a aVarE = E();
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Animator animator = (Animator) obj;
            if (aVarE.containsKey(animator)) {
                j0();
                b0(animator, aVarE);
            }
        }
        this.I.clear();
        r();
    }

    protected void cancel() {
        int size = this.B.size();
        Animator[] animatorArr = (Animator[]) this.B.toArray(this.C);
        this.C = M;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.C = animatorArr;
        V(h.f5046c, false);
    }

    public k d(g gVar) {
        if (this.H == null) {
            this.H = new ArrayList();
        }
        this.H.add(gVar);
        return this;
    }

    public k d0(long j10) {
        this.f5015e = j10;
        return this;
    }

    public k e(View view) {
        this.f5018j.add(view);
        return this;
    }

    public void e0(f fVar) {
        this.J = fVar;
    }

    public k f0(TimeInterpolator timeInterpolator) {
        this.f5016h = timeInterpolator;
        return this;
    }

    public void g0(androidx.transition.g gVar) {
        if (gVar == null) {
            this.L = O;
        } else {
            this.L = gVar;
        }
    }

    protected void h(Animator animator) {
        if (animator == null) {
            r();
            return;
        }
        if (w() >= 0) {
            animator.setDuration(w());
        }
        if (F() >= 0) {
            animator.setStartDelay(F() + animator.getStartDelay());
        }
        if (y() != null) {
            animator.setInterpolator(y());
        }
        animator.addListener(new c());
        animator.start();
    }

    public abstract void i(v vVar);

    public k i0(long j10) {
        this.f5014c = j10;
        return this;
    }

    protected void j0() {
        if (this.D == 0) {
            V(h.f5044a, false);
            this.F = false;
        }
        this.D++;
    }

    String k0(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f5015e != -1) {
            sb.append("dur(");
            sb.append(this.f5015e);
            sb.append(") ");
        }
        if (this.f5014c != -1) {
            sb.append("dly(");
            sb.append(this.f5014c);
            sb.append(") ");
        }
        if (this.f5016h != null) {
            sb.append("interp(");
            sb.append(this.f5016h);
            sb.append(") ");
        }
        if (this.f5017i.size() > 0 || this.f5018j.size() > 0) {
            sb.append("tgts(");
            if (this.f5017i.size() > 0) {
                for (int i10 = 0; i10 < this.f5017i.size(); i10++) {
                    if (i10 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f5017i.get(i10));
                }
            }
            if (this.f5018j.size() > 0) {
                for (int i11 = 0; i11 < this.f5018j.size(); i11++) {
                    if (i11 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f5018j.get(i11));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public abstract void l(v vVar);

    void m(ViewGroup viewGroup, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        androidx.collection.a aVar;
        n(z10);
        if ((this.f5017i.size() > 0 || this.f5018j.size() > 0) && (((arrayList = this.f5019k) == null || arrayList.isEmpty()) && ((arrayList2 = this.f5020l) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f5017i.size(); i10++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.f5017i.get(i10)).intValue());
                if (viewFindViewById != null) {
                    v vVar = new v(viewFindViewById);
                    if (z10) {
                        l(vVar);
                    } else {
                        i(vVar);
                    }
                    vVar.f5079c.add(this);
                    k(vVar);
                    if (z10) {
                        g(this.f5028t, viewFindViewById, vVar);
                    } else {
                        g(this.f5029u, viewFindViewById, vVar);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f5018j.size(); i11++) {
                View view = (View) this.f5018j.get(i11);
                v vVar2 = new v(view);
                if (z10) {
                    l(vVar2);
                } else {
                    i(vVar2);
                }
                vVar2.f5079c.add(this);
                k(vVar2);
                if (z10) {
                    g(this.f5028t, view, vVar2);
                } else {
                    g(this.f5029u, view, vVar2);
                }
            }
        } else {
            j(viewGroup, z10);
        }
        if (z10 || (aVar = this.K) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add((View) this.f5028t.f5083d.remove((String) this.K.g(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.f5028t.f5083d.put((String) this.K.k(i13), view2);
            }
        }
    }

    void n(boolean z10) {
        if (z10) {
            this.f5028t.f5080a.clear();
            this.f5028t.f5081b.clear();
            this.f5028t.f5082c.d();
        } else {
            this.f5029u.f5080a.clear();
            this.f5029u.f5081b.clear();
            this.f5029u.f5082c.d();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: o */
    public k clone() {
        try {
            k kVar = (k) super.clone();
            kVar.I = new ArrayList();
            kVar.f5028t = new w();
            kVar.f5029u = new w();
            kVar.f5032x = null;
            kVar.f5033y = null;
            kVar.G = this;
            kVar.H = null;
            return kVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Animator p(ViewGroup viewGroup, v vVar, v vVar2) {
        return null;
    }

    void q(ViewGroup viewGroup, w wVar, w wVar2, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        Animator animator;
        v vVar;
        View view2;
        Animator animator2;
        androidx.collection.a aVarE = E();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        D().getClass();
        for (int i10 = 0; i10 < size; i10++) {
            v vVar2 = (v) arrayList.get(i10);
            v vVar3 = (v) arrayList2.get(i10);
            if (vVar2 != null && !vVar2.f5079c.contains(this)) {
                vVar2 = null;
            }
            if (vVar3 != null && !vVar3.f5079c.contains(this)) {
                vVar3 = null;
            }
            if ((vVar2 != null || vVar3 != null) && (vVar2 == null || vVar3 == null || M(vVar2, vVar3))) {
                Animator animatorP = p(viewGroup, vVar2, vVar3);
                if (animatorP != null) {
                    if (vVar3 != null) {
                        View view3 = vVar3.f5078b;
                        String[] strArrK = K();
                        if (strArrK != null && strArrK.length > 0) {
                            vVar = new v(view3);
                            v vVar4 = (v) wVar2.f5080a.get(view3);
                            if (vVar4 != null) {
                                int i11 = 0;
                                while (i11 < strArrK.length) {
                                    Map map = vVar.f5077a;
                                    String[] strArr = strArrK;
                                    String str = strArr[i11];
                                    map.put(str, vVar4.f5077a.get(str));
                                    i11++;
                                    strArrK = strArr;
                                }
                            }
                            int size2 = aVarE.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size2) {
                                    view2 = view3;
                                    animator2 = animatorP;
                                    break;
                                }
                                d dVar = (d) aVarE.get((Animator) aVarE.g(i12));
                                if (dVar.f5040c != null && dVar.f5038a == view3) {
                                    view2 = view3;
                                    if (dVar.f5039b.equals(A()) && dVar.f5040c.equals(vVar)) {
                                        animator2 = null;
                                        break;
                                    }
                                } else {
                                    view2 = view3;
                                }
                                i12++;
                                view3 = view2;
                            }
                        } else {
                            view2 = view3;
                            animator2 = animatorP;
                            vVar = null;
                        }
                        animator = animator2;
                        view = view2;
                    } else {
                        view = vVar2.f5078b;
                        animator = animatorP;
                        vVar = null;
                    }
                    if (animator != null) {
                        aVarE.put(animator, new d(view, A(), this, viewGroup.getWindowId(), vVar, animator));
                        this.I.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                d dVar2 = (d) aVarE.get((Animator) this.I.get(sparseIntArray.keyAt(i13)));
                dVar2.f5043f.setStartDelay((((long) sparseIntArray.valueAt(i13)) - Long.MAX_VALUE) + dVar2.f5043f.getStartDelay());
            }
        }
    }

    protected void r() {
        int i10 = this.D - 1;
        this.D = i10;
        if (i10 == 0) {
            V(h.f5045b, false);
            for (int i11 = 0; i11 < this.f5028t.f5082c.l(); i11++) {
                View view = (View) this.f5028t.f5082c.m(i11);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.f5029u.f5082c.l(); i12++) {
                View view2 = (View) this.f5029u.f5082c.m(i12);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.F = true;
        }
    }

    public k s(View view, boolean z10) {
        this.f5022n = v(this.f5022n, view, z10);
        return this;
    }

    public k t(Class cls, boolean z10) {
        this.f5023o = u(this.f5023o, cls, z10);
        return this;
    }

    public String toString() {
        return k0("");
    }

    public long w() {
        return this.f5015e;
    }

    public f x() {
        return this.J;
    }

    public TimeInterpolator y() {
        return this.f5016h;
    }

    v z(View view, boolean z10) {
        t tVar = this.f5030v;
        if (tVar != null) {
            return tVar.z(view, z10);
        }
        ArrayList arrayList = z10 ? this.f5032x : this.f5033y;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            v vVar = (v) arrayList.get(i10);
            if (vVar == null) {
                return null;
            }
            if (vVar.f5078b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (v) (z10 ? this.f5033y : this.f5032x).get(i10);
        }
        return null;
    }

    public void h0(s sVar) {
    }

    void k(v vVar) {
    }
}
