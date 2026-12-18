package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animator f10277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Animator f10278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10280g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f10274a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f10275b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f10276c = new LinkedHashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10281h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Animator f10282i = null;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g.this.k(new com.google.android.material.search.c());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f10284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Animator f10285b;

        b(View view, Animator animator) {
            this.f10284a = view;
            this.f10285b = animator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f10284a.setVisibility(8);
            this.f10285b.start();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g.this.f10282i = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SearchBar f10288a;

        d(SearchBar searchBar) {
            this.f10288a = searchBar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g.this.f10279f = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f10288a.setVisibility(4);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g.this.f10282i = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SearchBar f10291a;

        f(SearchBar searchBar) {
            this.f10291a = searchBar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f10291a.setVisibility(0);
            g.this.f10280g = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f10291a.stopOnLoadAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.google.android.material.search.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface InterfaceC0133g {
        void a(SearchBar.b bVar);
    }

    g() {
    }

    public static /* synthetic */ void b(g gVar, SearchBar searchBar, View view, AppBarLayout appBarLayout, boolean z10) {
        gVar.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(gVar.t(searchBar, view), gVar.o(searchBar, view, appBarLayout));
        animatorSet.addListener(gVar.new c());
        Iterator it = gVar.f10275b.iterator();
        while (it.hasNext()) {
            animatorSet.addListener((AnimatorListenerAdapter) it.next());
        }
        if (z10) {
            animatorSet.setDuration(0L);
        }
        animatorSet.start();
        gVar.f10282i = animatorSet;
    }

    public static /* synthetic */ void c(x5.i iVar, View view, ValueAnimator valueAnimator) {
        iVar.l0(1.0f - valueAnimator.getAnimatedFraction());
        view.setBackground(iVar);
        view.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(InterfaceC0133g interfaceC0133g) {
        Iterator it = this.f10274a.iterator();
        while (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            interfaceC0133g.a(null);
        }
    }

    private Animator l(SearchBar searchBar, View view, AppBarLayout appBarLayout) {
        return p(searchBar, view, appBarLayout).n(250L).d(new f(searchBar)).g();
    }

    private Animator m(View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.f(view));
        TimeInterpolator timeInterpolator = l5.a.f15474a;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f10281h ? 250L : 0L);
        valueAnimatorOfFloat.setStartDelay(this.f10281h ? 500L : 0L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.p.f(view));
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(250L);
        valueAnimatorOfFloat2.setStartDelay(750L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        return animatorSet;
    }

    private List n(View view) {
        boolean zN = com.google.android.material.internal.c0.n(view);
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if ((!zN && (childAt instanceof ActionMenuView)) || (zN && !(childAt instanceof ActionMenuView))) {
                    arrayList.add(childAt);
                }
            }
        }
        return arrayList;
    }

    private Animator o(SearchBar searchBar, View view, AppBarLayout appBarLayout) {
        return p(searchBar, view, appBarLayout).n(300L).d(new d(searchBar)).i();
    }

    private com.google.android.material.internal.g p(SearchBar searchBar, View view, AppBarLayout appBarLayout) {
        return new com.google.android.material.internal.g(searchBar, view).l(q(searchBar, view)).m(appBarLayout != null ? appBarLayout.getTop() : 0).c(n(view));
    }

    private ValueAnimator.AnimatorUpdateListener q(SearchBar searchBar, final View view) {
        final x5.i iVarR = x5.i.r(view.getContext());
        iVarR.g0(searchBar.getCornerSize());
        iVarR.j0(searchBar.getElevation());
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.c(iVarR, view, valueAnimator);
            }
        };
    }

    private List r(SearchBar searchBar) {
        List listI = com.google.android.material.internal.c0.i(searchBar);
        if (searchBar.getCenterView() != null) {
            listI.remove(searchBar.getCenterView());
        }
        return listI;
    }

    private Animator s(SearchBar searchBar) {
        List listR = r(searchBar);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.e(listR));
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.setInterpolator(l5.a.f15474a);
        return valueAnimatorOfFloat;
    }

    private Animator t(SearchBar searchBar, final View view) {
        List listR = r(searchBar);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.e(listR));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.setAlpha(0.0f);
            }
        });
        valueAnimatorOfFloat.setDuration(75L);
        valueAnimatorOfFloat.setInterpolator(l5.a.f15474a);
        return valueAnimatorOfFloat;
    }

    private Animator u(View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.f(view));
        valueAnimatorOfFloat.setInterpolator(l5.a.f15474a);
        valueAnimatorOfFloat.setDuration(250L);
        return valueAnimatorOfFloat;
    }

    private Animator v(TextView textView, View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(250L);
        animatorSet.play(w(textView));
        if (view != null) {
            animatorSet.play(u(view));
        }
        return animatorSet;
    }

    private Animator w(TextView textView) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.f(textView));
        valueAnimatorOfFloat.setInterpolator(l5.a.f15474a);
        valueAnimatorOfFloat.setDuration(250L);
        return valueAnimatorOfFloat;
    }

    boolean A(AnimatorListenerAdapter animatorListenerAdapter) {
        return this.f10276c.remove(animatorListenerAdapter);
    }

    boolean B(AnimatorListenerAdapter animatorListenerAdapter) {
        return this.f10275b.remove(animatorListenerAdapter);
    }

    boolean C(SearchBar.b bVar) {
        return this.f10274a.remove(bVar);
    }

    void D(boolean z10) {
        this.f10281h = z10;
    }

    void E(SearchBar searchBar, View view, AppBarLayout appBarLayout, boolean z10) {
        Animator animator;
        if (y() && (animator = this.f10282i) != null) {
            animator.cancel();
        }
        this.f10280g = true;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(l(searchBar, view, appBarLayout), s(searchBar));
        animatorSet.addListener(new e());
        Iterator it = this.f10276c.iterator();
        while (it.hasNext()) {
            animatorSet.addListener((AnimatorListenerAdapter) it.next());
        }
        if (z10) {
            animatorSet.setDuration(0L);
        }
        animatorSet.start();
        this.f10282i = animatorSet;
    }

    void F(final SearchBar searchBar, final View view, final AppBarLayout appBarLayout, final boolean z10) {
        Animator animator;
        if (x() && (animator = this.f10282i) != null) {
            animator.cancel();
        }
        this.f10279f = true;
        view.setVisibility(4);
        view.post(new Runnable() { // from class: com.google.android.material.search.d
            @Override // java.lang.Runnable
            public final void run() {
                g.b(this.f10243a, searchBar, view, appBarLayout, z10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(SearchBar searchBar) {
        k(new com.google.android.material.search.c());
        TextView textView = searchBar.getTextView();
        View centerView = searchBar.getCenterView();
        View viewE = com.google.android.material.internal.a0.e(searchBar);
        Animator animatorV = v(textView, viewE);
        animatorV.addListener(new a());
        this.f10277d = animatorV;
        textView.setAlpha(0.0f);
        if (viewE != null) {
            viewE.setAlpha(0.0f);
        }
        if (centerView == null) {
            animatorV.start();
            return;
        }
        centerView.setAlpha(0.0f);
        centerView.setVisibility(0);
        Animator animatorM = m(centerView);
        this.f10278e = animatorM;
        animatorM.addListener(new b(centerView, animatorV));
        animatorM.start();
    }

    void H(SearchBar searchBar) {
        Animator animator = this.f10277d;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.f10278e;
        if (animator2 != null) {
            animator2.end();
        }
        View centerView = searchBar.getCenterView();
        if (centerView != null) {
            centerView.setAlpha(0.0f);
        }
    }

    void h(AnimatorListenerAdapter animatorListenerAdapter) {
        this.f10276c.add(animatorListenerAdapter);
    }

    void i(AnimatorListenerAdapter animatorListenerAdapter) {
        this.f10275b.add(animatorListenerAdapter);
    }

    void j(SearchBar.b bVar) {
        this.f10274a.add(bVar);
    }

    boolean x() {
        return this.f10280g;
    }

    boolean y() {
        return this.f10279f;
    }

    boolean z() {
        return this.f10281h;
    }
}
