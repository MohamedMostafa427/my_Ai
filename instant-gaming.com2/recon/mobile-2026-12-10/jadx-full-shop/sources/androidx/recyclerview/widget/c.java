package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c extends m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f4323s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f4324h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f4325i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f4326j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList f4327k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList f4328l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ArrayList f4329m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ArrayList f4330n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList f4331o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f4332p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f4333q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList f4334r = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f4335a;

        a(ArrayList arrayList) {
            this.f4335a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f4335a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                j jVar = (j) obj;
                c.this.S(jVar.f4369a, jVar.f4370b, jVar.f4371c, jVar.f4372d, jVar.f4373e);
            }
            this.f4335a.clear();
            c.this.f4329m.remove(this.f4335a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f4337a;

        b(ArrayList arrayList) {
            this.f4337a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f4337a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                c.this.R((i) obj);
            }
            this.f4337a.clear();
            c.this.f4330n.remove(this.f4337a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class RunnableC0053c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f4339a;

        RunnableC0053c(ArrayList arrayList) {
            this.f4339a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f4339a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                c.this.Q((RecyclerView.c0) obj);
            }
            this.f4339a.clear();
            c.this.f4328l.remove(this.f4339a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.c0 f4341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4343c;

        d(RecyclerView.c0 c0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f4341a = c0Var;
            this.f4342b = viewPropertyAnimator;
            this.f4343c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4342b.setListener(null);
            this.f4343c.setAlpha(1.0f);
            c.this.G(this.f4341a);
            c.this.f4333q.remove(this.f4341a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.H(this.f4341a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.c0 f4345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4347c;

        e(RecyclerView.c0 c0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f4345a = c0Var;
            this.f4346b = view;
            this.f4347c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4346b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4347c.setListener(null);
            c.this.A(this.f4345a);
            c.this.f4331o.remove(this.f4345a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.B(this.f4345a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.c0 f4349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4351c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f4352d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4353e;

        f(RecyclerView.c0 c0Var, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f4349a = c0Var;
            this.f4350b = i10;
            this.f4351c = view;
            this.f4352d = i11;
            this.f4353e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f4350b != 0) {
                this.f4351c.setTranslationX(0.0f);
            }
            if (this.f4352d != 0) {
                this.f4351c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4353e.setListener(null);
            c.this.E(this.f4349a);
            c.this.f4332p.remove(this.f4349a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.F(this.f4349a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f4355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4357c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f4355a = iVar;
            this.f4356b = viewPropertyAnimator;
            this.f4357c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4356b.setListener(null);
            this.f4357c.setAlpha(1.0f);
            this.f4357c.setTranslationX(0.0f);
            this.f4357c.setTranslationY(0.0f);
            c.this.C(this.f4355a.f4363a, true);
            c.this.f4334r.remove(this.f4355a.f4363a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f4355a.f4363a, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f4359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4361c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f4359a = iVar;
            this.f4360b = viewPropertyAnimator;
            this.f4361c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4360b.setListener(null);
            this.f4361c.setAlpha(1.0f);
            this.f4361c.setTranslationX(0.0f);
            this.f4361c.setTranslationY(0.0f);
            c.this.C(this.f4359a.f4364b, false);
            c.this.f4334r.remove(this.f4359a.f4364b);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f4359a.f4364b, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.c0 f4369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4372d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4373e;

        j(RecyclerView.c0 c0Var, int i10, int i11, int i12, int i13) {
            this.f4369a = c0Var;
            this.f4370b = i10;
            this.f4371c = i11;
            this.f4372d = i12;
            this.f4373e = i13;
        }
    }

    private void T(RecyclerView.c0 c0Var) {
        View view = c0Var.f4157a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f4333q.add(c0Var);
        viewPropertyAnimatorAnimate.setDuration(o()).alpha(0.0f).setListener(new d(c0Var, viewPropertyAnimatorAnimate, view)).start();
    }

    private void W(List list, RecyclerView.c0 c0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (Y(iVar, c0Var) && iVar.f4363a == null && iVar.f4364b == null) {
                list.remove(iVar);
            }
        }
    }

    private void X(i iVar) {
        RecyclerView.c0 c0Var = iVar.f4363a;
        if (c0Var != null) {
            Y(iVar, c0Var);
        }
        RecyclerView.c0 c0Var2 = iVar.f4364b;
        if (c0Var2 != null) {
            Y(iVar, c0Var2);
        }
    }

    private boolean Y(i iVar, RecyclerView.c0 c0Var) {
        boolean z10 = false;
        if (iVar.f4364b == c0Var) {
            iVar.f4364b = null;
        } else {
            if (iVar.f4363a != c0Var) {
                return false;
            }
            iVar.f4363a = null;
            z10 = true;
        }
        c0Var.f4157a.setAlpha(1.0f);
        c0Var.f4157a.setTranslationX(0.0f);
        c0Var.f4157a.setTranslationY(0.0f);
        C(c0Var, z10);
        return true;
    }

    private void Z(RecyclerView.c0 c0Var) {
        if (f4323s == null) {
            f4323s = new ValueAnimator().getInterpolator();
        }
        c0Var.f4157a.animate().setInterpolator(f4323s);
        j(c0Var);
    }

    void Q(RecyclerView.c0 c0Var) {
        View view = c0Var.f4157a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f4331o.add(c0Var);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(l()).setListener(new e(c0Var, view, viewPropertyAnimatorAnimate)).start();
    }

    void R(i iVar) {
        RecyclerView.c0 c0Var = iVar.f4363a;
        View view = c0Var == null ? null : c0Var.f4157a;
        RecyclerView.c0 c0Var2 = iVar.f4364b;
        View view2 = c0Var2 != null ? c0Var2.f4157a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f4334r.add(iVar.f4363a);
            duration.translationX(iVar.f4367e - iVar.f4365c);
            duration.translationY(iVar.f4368f - iVar.f4366d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f4334r.add(iVar.f4364b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    void S(RecyclerView.c0 c0Var, int i10, int i11, int i12, int i13) {
        View view = c0Var.f4157a;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f4332p.add(c0Var);
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new f(c0Var, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    void U(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.c0) list.get(size)).f4157a.animate().cancel();
        }
    }

    void V() {
        if (p()) {
            return;
        }
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean g(RecyclerView.c0 c0Var, List list) {
        return !list.isEmpty() || super.g(c0Var, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void j(RecyclerView.c0 c0Var) {
        View view = c0Var.f4157a;
        view.animate().cancel();
        int size = this.f4326j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) this.f4326j.get(size)).f4369a == c0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(c0Var);
                this.f4326j.remove(size);
            }
        }
        W(this.f4327k, c0Var);
        if (this.f4324h.remove(c0Var)) {
            view.setAlpha(1.0f);
            G(c0Var);
        }
        if (this.f4325i.remove(c0Var)) {
            view.setAlpha(1.0f);
            A(c0Var);
        }
        for (int size2 = this.f4330n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f4330n.get(size2);
            W(arrayList, c0Var);
            if (arrayList.isEmpty()) {
                this.f4330n.remove(size2);
            }
        }
        for (int size3 = this.f4329m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f4329m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (((j) arrayList2.get(size4)).f4369a == c0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(c0Var);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f4329m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f4328l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f4328l.get(size5);
            if (arrayList3.remove(c0Var)) {
                view.setAlpha(1.0f);
                A(c0Var);
                if (arrayList3.isEmpty()) {
                    this.f4328l.remove(size5);
                }
            }
        }
        this.f4333q.remove(c0Var);
        this.f4331o.remove(c0Var);
        this.f4334r.remove(c0Var);
        this.f4332p.remove(c0Var);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void k() {
        int size = this.f4326j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) this.f4326j.get(size);
            View view = jVar.f4369a.f4157a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f4369a);
            this.f4326j.remove(size);
        }
        for (int size2 = this.f4324h.size() - 1; size2 >= 0; size2--) {
            G((RecyclerView.c0) this.f4324h.get(size2));
            this.f4324h.remove(size2);
        }
        int size3 = this.f4325i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.c0 c0Var = (RecyclerView.c0) this.f4325i.get(size3);
            c0Var.f4157a.setAlpha(1.0f);
            A(c0Var);
            this.f4325i.remove(size3);
        }
        for (int size4 = this.f4327k.size() - 1; size4 >= 0; size4--) {
            X((i) this.f4327k.get(size4));
        }
        this.f4327k.clear();
        if (p()) {
            for (int size5 = this.f4329m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f4329m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.f4369a.f4157a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f4369a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f4329m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f4328l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f4328l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.c0 c0Var2 = (RecyclerView.c0) arrayList2.get(size8);
                    c0Var2.f4157a.setAlpha(1.0f);
                    A(c0Var2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f4328l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f4330n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f4330n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    X((i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f4330n.remove(arrayList3);
                    }
                }
            }
            U(this.f4333q);
            U(this.f4332p);
            U(this.f4331o);
            U(this.f4334r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean p() {
        return (this.f4325i.isEmpty() && this.f4327k.isEmpty() && this.f4326j.isEmpty() && this.f4324h.isEmpty() && this.f4332p.isEmpty() && this.f4333q.isEmpty() && this.f4331o.isEmpty() && this.f4334r.isEmpty() && this.f4329m.isEmpty() && this.f4328l.isEmpty() && this.f4330n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void u() {
        boolean zIsEmpty = this.f4324h.isEmpty();
        boolean zIsEmpty2 = this.f4326j.isEmpty();
        boolean zIsEmpty3 = this.f4327k.isEmpty();
        boolean zIsEmpty4 = this.f4325i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        ArrayList arrayList = this.f4324h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            T((RecyclerView.c0) obj);
        }
        this.f4324h.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f4326j);
            this.f4329m.add(arrayList2);
            this.f4326j.clear();
            a aVar = new a(arrayList2);
            if (zIsEmpty) {
                aVar.run();
            } else {
                y0.c0(((j) arrayList2.get(0)).f4369a.f4157a, aVar, o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(this.f4327k);
            this.f4330n.add(arrayList3);
            this.f4327k.clear();
            b bVar = new b(arrayList3);
            if (zIsEmpty) {
                bVar.run();
            } else {
                y0.c0(((i) arrayList3.get(0)).f4363a.f4157a, bVar, o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(this.f4325i);
        this.f4328l.add(arrayList4);
        this.f4325i.clear();
        RunnableC0053c runnableC0053c = new RunnableC0053c(arrayList4);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            runnableC0053c.run();
        } else {
            y0.c0(((RecyclerView.c0) arrayList4.get(0)).f4157a, runnableC0053c, (!zIsEmpty ? o() : 0L) + Math.max(!zIsEmpty2 ? n() : 0L, zIsEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.m
    public boolean w(RecyclerView.c0 c0Var) {
        Z(c0Var);
        c0Var.f4157a.setAlpha(0.0f);
        this.f4325i.add(c0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean x(RecyclerView.c0 c0Var, RecyclerView.c0 c0Var2, int i10, int i11, int i12, int i13) {
        if (c0Var == c0Var2) {
            return y(c0Var, i10, i11, i12, i13);
        }
        float translationX = c0Var.f4157a.getTranslationX();
        float translationY = c0Var.f4157a.getTranslationY();
        float alpha = c0Var.f4157a.getAlpha();
        Z(c0Var);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        c0Var.f4157a.setTranslationX(translationX);
        c0Var.f4157a.setTranslationY(translationY);
        c0Var.f4157a.setAlpha(alpha);
        if (c0Var2 != null) {
            Z(c0Var2);
            c0Var2.f4157a.setTranslationX(-i14);
            c0Var2.f4157a.setTranslationY(-i15);
            c0Var2.f4157a.setAlpha(0.0f);
        }
        this.f4327k.add(new i(c0Var, c0Var2, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean y(RecyclerView.c0 c0Var, int i10, int i11, int i12, int i13) {
        View view = c0Var.f4157a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) c0Var.f4157a.getTranslationY());
        Z(c0Var);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            E(c0Var);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f4326j.add(new j(c0Var, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean z(RecyclerView.c0 c0Var) {
        Z(c0Var);
        this.f4324h.add(c0Var);
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.c0 f4363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.c0 f4364b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4365c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4366d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4367e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f4368f;

        private i(RecyclerView.c0 c0Var, RecyclerView.c0 c0Var2) {
            this.f4363a = c0Var;
            this.f4364b = c0Var2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f4363a + ", newHolder=" + this.f4364b + ", fromX=" + this.f4365c + ", fromY=" + this.f4366d + ", toX=" + this.f4367e + ", toY=" + this.f4368f + '}';
        }

        i(RecyclerView.c0 c0Var, RecyclerView.c0 c0Var2, int i10, int i11, int i12, int i13) {
            this(c0Var, c0Var2);
            this.f4365c = i10;
            this.f4366d = i11;
            this.f4367e = i12;
            this.f4368f = i13;
        }
    }
}
