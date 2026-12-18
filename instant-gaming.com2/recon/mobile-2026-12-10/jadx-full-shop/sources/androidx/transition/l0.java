package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0 extends k {
    private static final String[] R = {"android:visibility:visibility", "android:visibility:parent"};
    private int Q = 3;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a extends AnimatorListenerAdapter implements k.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f5049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f5051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f5052d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5053e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f5054f = false;

        a(View view, int i10, boolean z10) {
            this.f5049a = view;
            this.f5050b = i10;
            this.f5051c = (ViewGroup) view.getParent();
            this.f5052d = z10;
            i(true);
        }

        private void h() {
            if (!this.f5054f) {
                y.f(this.f5049a, this.f5050b);
                ViewGroup viewGroup = this.f5051c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            i(false);
        }

        private void i(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f5052d || this.f5053e == z10 || (viewGroup = this.f5051c) == null) {
                return;
            }
            this.f5053e = z10;
            x.b(viewGroup, z10);
        }

        @Override // androidx.transition.k.g
        public void b(k kVar) {
            i(false);
            if (this.f5054f) {
                return;
            }
            y.f(this.f5049a, this.f5050b);
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
            kVar.Y(this);
        }

        @Override // androidx.transition.k.g
        public void g(k kVar) {
            i(true);
            if (this.f5054f) {
                return;
            }
            y.f(this.f5049a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5054f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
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
                y.f(this.f5049a, 0);
                ViewGroup viewGroup = this.f5051c;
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
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class b extends AnimatorListenerAdapter implements k.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f5055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f5056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f5057c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5058d = true;

        b(ViewGroup viewGroup, View view, View view2) {
            this.f5055a = viewGroup;
            this.f5056b = view;
            this.f5057c = view2;
        }

        private void h() {
            this.f5057c.setTag(h.f5006a, null);
            this.f5055a.getOverlay().remove(this.f5056b);
            this.f5058d = false;
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
            kVar.Y(this);
        }

        @Override // androidx.transition.k.g
        public void e(k kVar) {
            if (this.f5058d) {
                h();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f5055a.getOverlay().remove(this.f5056b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f5056b.getParent() == null) {
                this.f5055a.getOverlay().add(this.f5056b);
            } else {
                l0.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                this.f5057c.setTag(h.f5006a, this.f5056b);
                this.f5055a.getOverlay().add(this.f5056b);
                this.f5058d = true;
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f5060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f5061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f5064e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f5065f;

        c() {
        }
    }

    private void l0(v vVar) {
        vVar.f5077a.put("android:visibility:visibility", Integer.valueOf(vVar.f5078b.getVisibility()));
        vVar.f5077a.put("android:visibility:parent", vVar.f5078b.getParent());
        int[] iArr = new int[2];
        vVar.f5078b.getLocationOnScreen(iArr);
        vVar.f5077a.put("android:visibility:screenLocation", iArr);
    }

    private c m0(v vVar, v vVar2) {
        c cVar = new c();
        cVar.f5060a = false;
        cVar.f5061b = false;
        if (vVar == null || !vVar.f5077a.containsKey("android:visibility:visibility")) {
            cVar.f5062c = -1;
            cVar.f5064e = null;
        } else {
            cVar.f5062c = ((Integer) vVar.f5077a.get("android:visibility:visibility")).intValue();
            cVar.f5064e = (ViewGroup) vVar.f5077a.get("android:visibility:parent");
        }
        if (vVar2 == null || !vVar2.f5077a.containsKey("android:visibility:visibility")) {
            cVar.f5063d = -1;
            cVar.f5065f = null;
        } else {
            cVar.f5063d = ((Integer) vVar2.f5077a.get("android:visibility:visibility")).intValue();
            cVar.f5065f = (ViewGroup) vVar2.f5077a.get("android:visibility:parent");
        }
        if (vVar != null && vVar2 != null) {
            int i10 = cVar.f5062c;
            int i11 = cVar.f5063d;
            if (i10 != i11 || cVar.f5064e != cVar.f5065f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f5061b = false;
                        cVar.f5060a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f5061b = true;
                        cVar.f5060a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f5065f == null) {
                        cVar.f5061b = false;
                        cVar.f5060a = true;
                        return cVar;
                    }
                    if (cVar.f5064e == null) {
                        cVar.f5061b = true;
                        cVar.f5060a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (vVar == null && cVar.f5063d == 0) {
                cVar.f5061b = true;
                cVar.f5060a = true;
                return cVar;
            }
            if (vVar2 == null && cVar.f5062c == 0) {
                cVar.f5061b = false;
                cVar.f5060a = true;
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
        if (vVar != null && vVar2 != null && vVar2.f5077a.containsKey("android:visibility:visibility") != vVar.f5077a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarM0 = m0(vVar, vVar2);
        return cVarM0.f5060a && (cVarM0.f5062c == 0 || cVarM0.f5063d == 0);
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
            View view = (View) vVar2.f5078b.getParent();
            if (m0(z(view, false), L(view, false)).f5060a) {
                return null;
            }
        }
        return n0(viewGroup, vVar2.f5078b, vVar, vVar2);
    }

    @Override // androidx.transition.k
    public Animator p(ViewGroup viewGroup, v vVar, v vVar2) {
        c cVarM0 = m0(vVar, vVar2);
        if (!cVarM0.f5060a) {
            return null;
        }
        if (cVarM0.f5064e == null && cVarM0.f5065f == null) {
            return null;
        }
        return cVarM0.f5061b ? o0(viewGroup, vVar, cVarM0.f5062c, vVar2, cVarM0.f5063d) : q0(viewGroup, vVar, cVarM0.f5062c, vVar2, cVarM0.f5063d);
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
        View view3 = vVar.f5078b;
        View viewA = vVar2 != null ? vVar2.f5078b : null;
        int i12 = h.f5006a;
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
                        if (m0(L(view5, true), z(view5, true)).f5060a) {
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
            int[] iArr = (int[]) vVar.f5077a.get("android:visibility:screenLocation");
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
