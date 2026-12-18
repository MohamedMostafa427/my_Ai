package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0 extends k {
    private static final String[] R = {"android:visibility:visibility", "android:visibility:parent"};
    private int Q = 3;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a extends AnimatorListenerAdapter implements k.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f5054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f5056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f5057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5058e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f5059f = false;

        a(View view, int i10, boolean z10) {
            this.f5054a = view;
            this.f5055b = i10;
            this.f5056c = (ViewGroup) view.getParent();
            this.f5057d = z10;
            i(true);
        }

        private void h() {
            if (!this.f5059f) {
                y.f(this.f5054a, this.f5055b);
                ViewGroup viewGroup = this.f5056c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            i(false);
        }

        private void i(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f5057d || this.f5058e == z10 || (viewGroup = this.f5056c) == null) {
                return;
            }
            this.f5058e = z10;
            x.b(viewGroup, z10);
        }

        @Override // androidx.transition.k.g
        public void b(k kVar) {
            i(false);
            if (this.f5059f) {
                return;
            }
            y.f(this.f5054a, this.f5055b);
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
            kVar.Y(this);
        }

        @Override // androidx.transition.k.g
        public void g(k kVar) {
            i(true);
            if (this.f5059f) {
                return;
            }
            y.f(this.f5054a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5059f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            h();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                y.f(this.f5054a, 0);
                ViewGroup viewGroup = this.f5056c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }

        @Override // androidx.transition.k.g
        public void a(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void e(k kVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class b extends AnimatorListenerAdapter implements k.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f5060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f5061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f5062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5063d = true;

        b(ViewGroup viewGroup, View view, View view2) {
            this.f5060a = viewGroup;
            this.f5061b = view;
            this.f5062c = view2;
        }

        private void h() {
            this.f5062c.setTag(h.f5011a, null);
            this.f5060a.getOverlay().remove(this.f5061b);
            this.f5063d = false;
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
            kVar.Y(this);
        }

        @Override // androidx.transition.k.g
        public void e(k kVar) {
            if (this.f5063d) {
                h();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f5060a.getOverlay().remove(this.f5061b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f5061b.getParent() == null) {
                this.f5060a.getOverlay().add(this.f5061b);
            } else {
                l0.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                this.f5062c.setTag(h.f5011a, this.f5061b);
                this.f5060a.getOverlay().add(this.f5061b);
                this.f5063d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            h();
        }

        @Override // androidx.transition.k.g
        public void a(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void b(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void g(k kVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f5065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f5066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5068d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f5069e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f5070f;

        c() {
        }
    }

    private void l0(v vVar) {
        vVar.f5082a.put("android:visibility:visibility", Integer.valueOf(vVar.f5083b.getVisibility()));
        vVar.f5082a.put("android:visibility:parent", vVar.f5083b.getParent());
        int[] iArr = new int[2];
        vVar.f5083b.getLocationOnScreen(iArr);
        vVar.f5082a.put("android:visibility:screenLocation", iArr);
    }

    private c m0(v vVar, v vVar2) {
        c cVar = new c();
        cVar.f5065a = false;
        cVar.f5066b = false;
        if (vVar == null || !vVar.f5082a.containsKey("android:visibility:visibility")) {
            cVar.f5067c = -1;
            cVar.f5069e = null;
        } else {
            cVar.f5067c = ((Integer) vVar.f5082a.get("android:visibility:visibility")).intValue();
            cVar.f5069e = (ViewGroup) vVar.f5082a.get("android:visibility:parent");
        }
        if (vVar2 == null || !vVar2.f5082a.containsKey("android:visibility:visibility")) {
            cVar.f5068d = -1;
            cVar.f5070f = null;
        } else {
            cVar.f5068d = ((Integer) vVar2.f5082a.get("android:visibility:visibility")).intValue();
            cVar.f5070f = (ViewGroup) vVar2.f5082a.get("android:visibility:parent");
        }
        if (vVar != null && vVar2 != null) {
            int i10 = cVar.f5067c;
            int i11 = cVar.f5068d;
            if (i10 != i11 || cVar.f5069e != cVar.f5070f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f5066b = false;
                        cVar.f5065a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f5066b = true;
                        cVar.f5065a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f5070f == null) {
                        cVar.f5066b = false;
                        cVar.f5065a = true;
                        return cVar;
                    }
                    if (cVar.f5069e == null) {
                        cVar.f5066b = true;
                        cVar.f5065a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (vVar == null && cVar.f5068d == 0) {
                cVar.f5066b = true;
                cVar.f5065a = true;
                return cVar;
            }
            if (vVar2 == null && cVar.f5067c == 0) {
                cVar.f5066b = false;
                cVar.f5065a = true;
            }
        }
        return cVar;
    }

    @Override // androidx.transition.k
    public String[] K() {
        return R;
    }

    @Override // androidx.transition.k
    public boolean M(v vVar, v vVar2) {
        if (vVar == null && vVar2 == null) {
            return false;
        }
        if (vVar != null && vVar2 != null && vVar2.f5082a.containsKey("android:visibility:visibility") != vVar.f5082a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarM0 = m0(vVar, vVar2);
        return cVarM0.f5065a && (cVarM0.f5067c == 0 || cVarM0.f5068d == 0);
    }

    @Override // androidx.transition.k
    public void i(v vVar) {
        l0(vVar);
    }

    @Override // androidx.transition.k
    public void l(v vVar) {
        l0(vVar);
    }

    public abstract Animator n0(ViewGroup viewGroup, View view, v vVar, v vVar2);

    public Animator o0(ViewGroup viewGroup, v vVar, int i10, v vVar2, int i11) {
        if ((this.Q & 1) != 1 || vVar2 == null) {
            return null;
        }
        if (vVar == null) {
            View view = (View) vVar2.f5083b.getParent();
            if (m0(z(view, false), L(view, false)).f5065a) {
                return null;
            }
        }
        return n0(viewGroup, vVar2.f5083b, vVar, vVar2);
    }

    @Override // androidx.transition.k
    public Animator p(ViewGroup viewGroup, v vVar, v vVar2) {
        c cVarM0 = m0(vVar, vVar2);
        if (!cVarM0.f5065a) {
            return null;
        }
        if (cVarM0.f5069e == null && cVarM0.f5070f == null) {
            return null;
        }
        return cVarM0.f5066b ? o0(viewGroup, vVar, cVarM0.f5067c, vVar2, cVarM0.f5068d) : q0(viewGroup, vVar, cVarM0.f5067c, vVar2, cVarM0.f5068d);
    }

    public abstract Animator p0(ViewGroup viewGroup, View view, v vVar, v vVar2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public Animator q0(ViewGroup viewGroup, v vVar, int i10, v vVar2, int i11) {
        View view;
        boolean z10;
        View view2;
        boolean z11;
        if ((this.Q & 2) != 2 || vVar == null) {
            return null;
        }
        View view3 = vVar.f5083b;
        View viewA = vVar2 != null ? vVar2.f5083b : null;
        int i12 = h.f5011a;
        View view4 = (View) view3.getTag(i12);
        if (view4 != null) {
            view2 = null;
            z11 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z10 = false;
                } else {
                    viewA = null;
                    view = null;
                    z10 = true;
                }
            } else if (i11 == 4 || view3 == viewA) {
                view = viewA;
                z10 = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z10 = true;
            }
            if (z10) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (m0(L(view5, true), z(view5, true)).f5065a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.A) {
                            }
                        } else {
                            viewA = u.a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                    z11 = false;
                }
                view2 = view;
                z11 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewA;
                view2 = view7;
                z11 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            y.f(view2, 0);
            Animator animatorP0 = p0(viewGroup, view2, vVar, vVar2);
            if (animatorP0 == null) {
                y.f(view2, visibility);
                return animatorP0;
            }
            a aVar = new a(view2, i11, true);
            animatorP0.addListener(aVar);
            D().d(aVar);
            return animatorP0;
        }
        if (!z11) {
            int[] iArr = (int[]) vVar.f5082a.get("android:visibility:screenLocation");
            int i13 = iArr[0];
            int i14 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i13 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i14 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorP1 = p0(viewGroup, view4, vVar, vVar2);
        if (!z11) {
            if (animatorP1 == null) {
                viewGroup.getOverlay().remove(view4);
                return animatorP1;
            }
            view3.setTag(i12, view4);
            b bVar = new b(viewGroup, view4, view3);
            animatorP1.addListener(bVar);
            animatorP1.addPauseListener(bVar);
            D().d(bVar);
        }
        return animatorP1;
    }

    public void r0(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.Q = i10;
    }
}
