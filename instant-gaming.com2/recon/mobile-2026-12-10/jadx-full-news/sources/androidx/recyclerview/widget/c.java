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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c extends m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f4328s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f4329h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f4330i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f4331j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList f4332k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList f4333l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ArrayList f4334m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ArrayList f4335n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList f4336o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f4337p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f4338q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList f4339r = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f4340a;

        a(ArrayList arrayList) {
            this.f4340a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f4340a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                j jVar = (j) obj;
                c.this.S(jVar.f4374a, jVar.f4375b, jVar.f4376c, jVar.f4377d, jVar.f4378e);
            }
            this.f4340a.clear();
            c.this.f4334m.remove(this.f4340a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f4342a;

        b(ArrayList arrayList) {
            this.f4342a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f4342a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                c.this.R((i) obj);
            }
            this.f4342a.clear();
            c.this.f4335n.remove(this.f4342a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class RunnableC0053c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f4344a;

        RunnableC0053c(ArrayList arrayList) {
            this.f4344a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f4344a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                c.this.Q((RecyclerView.c0) obj);
            }
            this.f4344a.clear();
            c.this.f4333l.remove(this.f4344a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.c0 f4346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4348c;

        d(RecyclerView.c0 c0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f4346a = c0Var;
            this.f4347b = viewPropertyAnimator;
            this.f4348c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4347b.setListener(null);
            this.f4348c.setAlpha(1.0f);
            c.this.G(this.f4346a);
            c.this.f4338q.remove(this.f4346a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.H(this.f4346a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.c0 f4350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4352c;

        e(RecyclerView.c0 c0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f4350a = c0Var;
            this.f4351b = view;
            this.f4352c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4351b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4352c.setListener(null);
            c.this.A(this.f4350a);
            c.this.f4336o.remove(this.f4350a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.B(this.f4350a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.c0 f4354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4356c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f4357d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4358e;

        f(RecyclerView.c0 c0Var, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f4354a = c0Var;
            this.f4355b = i10;
            this.f4356c = view;
            this.f4357d = i11;
            this.f4358e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f4355b != 0) {
                this.f4356c.setTranslationX(0.0f);
            }
            if (this.f4357d != 0) {
                this.f4356c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4358e.setListener(null);
            c.this.E(this.f4354a);
            c.this.f4337p.remove(this.f4354a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.F(this.f4354a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f4360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4362c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f4360a = iVar;
            this.f4361b = viewPropertyAnimator;
            this.f4362c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4361b.setListener(null);
            this.f4362c.setAlpha(1.0f);
            this.f4362c.setTranslationX(0.0f);
            this.f4362c.setTranslationY(0.0f);
            c.this.C(this.f4360a.f4368a, true);
            c.this.f4339r.remove(this.f4360a.f4368a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f4360a.f4368a, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f4364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4366c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f4364a = iVar;
            this.f4365b = viewPropertyAnimator;
            this.f4366c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4365b.setListener(null);
            this.f4366c.setAlpha(1.0f);
            this.f4366c.setTranslationX(0.0f);
            this.f4366c.setTranslationY(0.0f);
            c.this.C(this.f4364a.f4369b, false);
            c.this.f4339r.remove(this.f4364a.f4369b);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f4364a.f4369b, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.c0 f4374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4378e;

        j(RecyclerView.c0 c0Var, int i10, int i11, int i12, int i13) {
            this.f4374a = c0Var;
            this.f4375b = i10;
            this.f4376c = i11;
            this.f4377d = i12;
            this.f4378e = i13;
        }
    }

    private void T(RecyclerView.c0 c0Var) {
        View view = c0Var.f4162a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f4338q.add(c0Var);
        viewPropertyAnimatorAnimate.setDuration(o()).alpha(0.0f).setListener(new d(c0Var, viewPropertyAnimatorAnimate, view)).start();
    }

    private void W(List list, RecyclerView.c0 c0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (Y(iVar, c0Var) && iVar.f4368a == null && iVar.f4369b == null) {
                list.remove(iVar);
            }
        }
    }

    private void X(i iVar) {
        RecyclerView.c0 c0Var = iVar.f4368a;
        if (c0Var != null) {
            Y(iVar, c0Var);
        }
        RecyclerView.c0 c0Var2 = iVar.f4369b;
        if (c0Var2 != null) {
            Y(iVar, c0Var2);
        }
    }

    private boolean Y(i iVar, RecyclerView.c0 c0Var) {
        boolean z10 = false;
        if (iVar.f4369b == c0Var) {
            iVar.f4369b = null;
        } else {
            if (iVar.f4368a != c0Var) {
                return false;
            }
            iVar.f4368a = null;
            z10 = true;
        }
        c0Var.f4162a.setAlpha(1.0f);
        c0Var.f4162a.setTranslationX(0.0f);
        c0Var.f4162a.setTranslationY(0.0f);
        C(c0Var, z10);
        return true;
    }

    private void Z(RecyclerView.c0 c0Var) {
        if (f4328s == null) {
            f4328s = new ValueAnimator().getInterpolator();
        }
        c0Var.f4162a.animate().setInterpolator(f4328s);
        j(c0Var);
    }

    void Q(RecyclerView.c0 c0Var) {
        View view = c0Var.f4162a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f4336o.add(c0Var);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(l()).setListener(new e(c0Var, view, viewPropertyAnimatorAnimate)).start();
    }

    void R(i iVar) {
        RecyclerView.c0 c0Var = iVar.f4368a;
        View view = c0Var == null ? null : c0Var.f4162a;
        RecyclerView.c0 c0Var2 = iVar.f4369b;
        View view2 = c0Var2 != null ? c0Var2.f4162a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f4339r.add(iVar.f4368a);
            duration.translationX(iVar.f4372e - iVar.f4370c);
            duration.translationY(iVar.f4373f - iVar.f4371d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f4339r.add(iVar.f4369b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    void S(RecyclerView.c0 c0Var, int i10, int i11, int i12, int i13) {
        View view = c0Var.f4162a;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f4337p.add(c0Var);
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new f(c0Var, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    void U(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.c0) list.get(size)).f4162a.animate().cancel();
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
        View view = c0Var.f4162a;
        view.animate().cancel();
        int size = this.f4331j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) this.f4331j.get(size)).f4374a == c0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(c0Var);
                this.f4331j.remove(size);
            }
        }
        W(this.f4332k, c0Var);
        if (this.f4329h.remove(c0Var)) {
            view.setAlpha(1.0f);
            G(c0Var);
        }
        if (this.f4330i.remove(c0Var)) {
            view.setAlpha(1.0f);
            A(c0Var);
        }
        for (int size2 = this.f4335n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f4335n.get(size2);
            W(arrayList, c0Var);
            if (arrayList.isEmpty()) {
                this.f4335n.remove(size2);
            }
        }
        for (int size3 = this.f4334m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f4334m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (((j) arrayList2.get(size4)).f4374a == c0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(c0Var);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f4334m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f4333l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f4333l.get(size5);
            if (arrayList3.remove(c0Var)) {
                view.setAlpha(1.0f);
                A(c0Var);
                if (arrayList3.isEmpty()) {
                    this.f4333l.remove(size5);
                }
            }
        }
        this.f4338q.remove(c0Var);
        this.f4336o.remove(c0Var);
        this.f4339r.remove(c0Var);
        this.f4337p.remove(c0Var);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void k() {
        int size = this.f4331j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) this.f4331j.get(size);
            View view = jVar.f4374a.f4162a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f4374a);
            this.f4331j.remove(size);
        }
        for (int size2 = this.f4329h.size() - 1; size2 >= 0; size2--) {
            G((RecyclerView.c0) this.f4329h.get(size2));
            this.f4329h.remove(size2);
        }
        int size3 = this.f4330i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.c0 c0Var = (RecyclerView.c0) this.f4330i.get(size3);
            c0Var.f4162a.setAlpha(1.0f);
            A(c0Var);
            this.f4330i.remove(size3);
        }
        for (int size4 = this.f4332k.size() - 1; size4 >= 0; size4--) {
            X((i) this.f4332k.get(size4));
        }
        this.f4332k.clear();
        if (p()) {
            for (int size5 = this.f4334m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f4334m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.f4374a.f4162a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f4374a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f4334m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f4333l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f4333l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.c0 c0Var2 = (RecyclerView.c0) arrayList2.get(size8);
                    c0Var2.f4162a.setAlpha(1.0f);
                    A(c0Var2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f4333l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f4335n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f4335n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    X((i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f4335n.remove(arrayList3);
                    }
                }
            }
            U(this.f4338q);
            U(this.f4337p);
            U(this.f4336o);
            U(this.f4339r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean p() {
        return (this.f4330i.isEmpty() && this.f4332k.isEmpty() && this.f4331j.isEmpty() && this.f4329h.isEmpty() && this.f4337p.isEmpty() && this.f4338q.isEmpty() && this.f4336o.isEmpty() && this.f4339r.isEmpty() && this.f4334m.isEmpty() && this.f4333l.isEmpty() && this.f4335n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void u() {
        boolean zIsEmpty = this.f4329h.isEmpty();
        boolean zIsEmpty2 = this.f4331j.isEmpty();
        boolean zIsEmpty3 = this.f4332k.isEmpty();
        boolean zIsEmpty4 = this.f4330i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        ArrayList arrayList = this.f4329h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            T((RecyclerView.c0) obj);
        }
        this.f4329h.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f4331j);
            this.f4334m.add(arrayList2);
            this.f4331j.clear();
            a aVar = new a(arrayList2);
            if (zIsEmpty) {
                aVar.run();
            } else {
                y0.c0(((j) arrayList2.get(0)).f4374a.f4162a, aVar, o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(this.f4332k);
            this.f4335n.add(arrayList3);
            this.f4332k.clear();
            b bVar = new b(arrayList3);
            if (zIsEmpty) {
                bVar.run();
            } else {
                y0.c0(((i) arrayList3.get(0)).f4368a.f4162a, bVar, o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(this.f4330i);
        this.f4333l.add(arrayList4);
        this.f4330i.clear();
        RunnableC0053c runnableC0053c = new RunnableC0053c(arrayList4);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            runnableC0053c.run();
        } else {
            y0.c0(((RecyclerView.c0) arrayList4.get(0)).f4162a, runnableC0053c, (!zIsEmpty ? o() : 0L) + Math.max(!zIsEmpty2 ? n() : 0L, zIsEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.m
    public boolean w(RecyclerView.c0 c0Var) {
        Z(c0Var);
        c0Var.f4162a.setAlpha(0.0f);
        this.f4330i.add(c0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean x(RecyclerView.c0 c0Var, RecyclerView.c0 c0Var2, int i10, int i11, int i12, int i13) {
        if (c0Var == c0Var2) {
            return y(c0Var, i10, i11, i12, i13);
        }
        float translationX = c0Var.f4162a.getTranslationX();
        float translationY = c0Var.f4162a.getTranslationY();
        float alpha = c0Var.f4162a.getAlpha();
        Z(c0Var);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        c0Var.f4162a.setTranslationX(translationX);
        c0Var.f4162a.setTranslationY(translationY);
        c0Var.f4162a.setAlpha(alpha);
        if (c0Var2 != null) {
            Z(c0Var2);
            c0Var2.f4162a.setTranslationX(-i14);
            c0Var2.f4162a.setTranslationY(-i15);
            c0Var2.f4162a.setAlpha(0.0f);
        }
        this.f4332k.add(new i(c0Var, c0Var2, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean y(RecyclerView.c0 c0Var, int i10, int i11, int i12, int i13) {
        View view = c0Var.f4162a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) c0Var.f4162a.getTranslationY());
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
        this.f4331j.add(new j(c0Var, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean z(RecyclerView.c0 c0Var) {
        Z(c0Var);
        this.f4329h.add(c0Var);
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.c0 f4368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.c0 f4369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4371d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4372e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f4373f;

        private i(RecyclerView.c0 c0Var, RecyclerView.c0 c0Var2) {
            this.f4368a = c0Var;
            this.f4369b = c0Var2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f4368a + ", newHolder=" + this.f4369b + ", fromX=" + this.f4370c + ", fromY=" + this.f4371d + ", toX=" + this.f4372e + ", toY=" + this.f4373f + '}';
        }

        i(RecyclerView.c0 c0Var, RecyclerView.c0 c0Var2, int i10, int i11, int i12, int i13) {
            this(c0Var, c0Var2);
            this.f4370c = i10;
            this.f4371d = i11;
            this.f4372e = i12;
            this.f4373f = i13;
        }
    }
}
