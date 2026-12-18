package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b extends k {
    private static final String[] R = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property S = new a(PointF.class, "topLeft");
    private static final Property T = new C0068b(PointF.class, "bottomRight");
    private static final Property U = new c(PointF.class, "bottomRight");
    private static final Property V = new d(PointF.class, "topLeft");
    private static final Property W = new e(PointF.class, "position");
    private static final androidx.transition.i X = new androidx.transition.i();
    private boolean Q = false;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.c(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0068b extends Property {
        C0068b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.a(pointF);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            y.d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            y.d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class e extends Property {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            y.d(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f4960a;
        private final i mViewBounds;

        f(i iVar) {
            this.f4960a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class g extends AnimatorListenerAdapter implements k.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f4962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f4963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f4964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f4965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f4966e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f4967f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f4968g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f4969h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f4970i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f4971j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f4972k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f4973l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f4974m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f4975n;

        g(View view, Rect rect, boolean z10, Rect rect2, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f4962a = view;
            this.f4963b = rect;
            this.f4964c = z10;
            this.f4965d = rect2;
            this.f4966e = z11;
            this.f4967f = i10;
            this.f4968g = i11;
            this.f4969h = i12;
            this.f4970i = i13;
            this.f4971j = i14;
            this.f4972k = i15;
            this.f4973l = i16;
            this.f4974m = i17;
        }

        @Override // androidx.transition.k.g
        public void b(k kVar) {
            this.f4962a.setTag(androidx.transition.h.f5012b, this.f4962a.getClipBounds());
            this.f4962a.setClipBounds(this.f4966e ? null : this.f4965d);
        }

        @Override // androidx.transition.k.g
        public void e(k kVar) {
            this.f4975n = true;
        }

        @Override // androidx.transition.k.g
        public void g(k kVar) {
            View view = this.f4962a;
            int i10 = androidx.transition.h.f5012b;
            Rect rect = (Rect) view.getTag(i10);
            this.f4962a.setTag(i10, null);
            this.f4962a.setClipBounds(rect);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f4975n) {
                return;
            }
            Rect rect = null;
            if (z10) {
                if (!this.f4964c) {
                    rect = this.f4963b;
                }
            } else if (!this.f4966e) {
                rect = this.f4965d;
            }
            this.f4962a.setClipBounds(rect);
            if (z10) {
                y.d(this.f4962a, this.f4967f, this.f4968g, this.f4969h, this.f4970i);
            } else {
                y.d(this.f4962a, this.f4971j, this.f4972k, this.f4973l, this.f4974m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            int iMax = Math.max(this.f4969h - this.f4967f, this.f4973l - this.f4971j);
            int iMax2 = Math.max(this.f4970i - this.f4968g, this.f4974m - this.f4972k);
            int i10 = z10 ? this.f4971j : this.f4967f;
            int i11 = z10 ? this.f4972k : this.f4968g;
            y.d(this.f4962a, i10, i11, iMax + i10, iMax2 + i11);
            this.f4962a.setClipBounds(z10 ? this.f4965d : this.f4963b);
        }

        @Override // androidx.transition.k.g
        public void a(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class h extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f4976a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ViewGroup f4977b;

        h(ViewGroup viewGroup) {
            this.f4977b = viewGroup;
        }

        @Override // androidx.transition.q, androidx.transition.k.g
        public void b(k kVar) {
            x.b(this.f4977b, false);
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
            if (!this.f4976a) {
                x.b(this.f4977b, false);
            }
            kVar.Y(this);
        }

        @Override // androidx.transition.q, androidx.transition.k.g
        public void e(k kVar) {
            x.b(this.f4977b, false);
            this.f4976a = true;
        }

        @Override // androidx.transition.q, androidx.transition.k.g
        public void g(k kVar) {
            x.b(this.f4977b, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4981d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f4982e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f4983f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f4984g;

        i(View view) {
            this.f4982e = view;
        }

        private void b() {
            y.d(this.f4982e, this.f4978a, this.f4979b, this.f4980c, this.f4981d);
            this.f4983f = 0;
            this.f4984g = 0;
        }

        void a(PointF pointF) {
            this.f4980c = Math.round(pointF.x);
            this.f4981d = Math.round(pointF.y);
            int i10 = this.f4984g + 1;
            this.f4984g = i10;
            if (this.f4983f == i10) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f4978a = Math.round(pointF.x);
            this.f4979b = Math.round(pointF.y);
            int i10 = this.f4983f + 1;
            this.f4983f = i10;
            if (i10 == this.f4984g) {
                b();
            }
        }
    }

    private void l0(v vVar) {
        View view = vVar.f5083b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        vVar.f5082a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        vVar.f5082a.put("android:changeBounds:parent", vVar.f5083b.getParent());
        if (this.Q) {
            vVar.f5082a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.k
    public String[] K() {
        return R;
    }

    @Override // androidx.transition.k
    public void i(v vVar) {
        l0(vVar);
    }

    @Override // androidx.transition.k
    public void l(v vVar) {
        Rect rect;
        l0(vVar);
        if (!this.Q || (rect = (Rect) vVar.f5083b.getTag(androidx.transition.h.f5012b)) == null) {
            return;
        }
        vVar.f5082a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.k
    public Animator p(ViewGroup viewGroup, v vVar, v vVar2) {
        int i10;
        int i11;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorC;
        if (vVar == null || vVar2 == null) {
            return null;
        }
        Map map = vVar.f5082a;
        Map map2 = vVar2.f5082a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = vVar2.f5083b;
        Rect rect2 = (Rect) vVar.f5082a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) vVar2.f5082a.get("android:changeBounds:bounds");
        int i12 = rect2.left;
        int i13 = rect3.left;
        int i14 = rect2.top;
        int i15 = rect3.top;
        int i16 = rect2.right;
        int i17 = rect3.right;
        int i18 = rect2.bottom;
        int i19 = rect3.bottom;
        int i20 = i16 - i12;
        int i21 = i18 - i14;
        int i22 = i17 - i13;
        int i23 = i19 - i15;
        Rect rect4 = (Rect) vVar.f5082a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) vVar2.f5082a.get("android:changeBounds:clip");
        if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
            i10 = 0;
        } else {
            i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
            if (i16 != i17 || i18 != i19) {
                i10++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i10++;
        }
        int i24 = i10;
        if (i24 <= 0) {
            return null;
        }
        if (this.Q) {
            y.d(view, i12, i14, Math.max(i20, i22) + i12, i14 + Math.max(i21, i23));
            ObjectAnimator objectAnimatorA = (i12 == i13 && i14 == i15) ? null : androidx.transition.f.a(view, W, B().a(i12, i14, i13, i15));
            boolean z10 = rect4 == null;
            if (z10) {
                i11 = 0;
                rect = new Rect(0, 0, i20, i21);
            } else {
                i11 = 0;
                rect = rect4;
            }
            int i25 = rect5 == null ? 1 : i11;
            Rect rect6 = i25 != 0 ? new Rect(i11, i11, i22, i23) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", X, rect, rect6);
                g gVar = new g(view, rect, z10, rect6, i25, i12, i14, i16, i18, i13, i15, i17, i19);
                objectAnimatorOfObject.addListener(gVar);
                d(gVar);
            }
            animatorC = u.c(objectAnimatorA, objectAnimatorOfObject);
        } else {
            y.d(view, i12, i14, i16, i18);
            if (i24 != 2) {
                animatorC = (i12 == i13 && i14 == i15) ? androidx.transition.f.a(view, U, B().a(i16, i18, i17, i19)) : androidx.transition.f.a(view, V, B().a(i12, i14, i13, i15));
            } else if (i20 == i22 && i21 == i23) {
                animatorC = androidx.transition.f.a(view, W, B().a(i12, i14, i13, i15));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorA2 = androidx.transition.f.a(iVar, S, B().a(i12, i14, i13, i15));
                ObjectAnimator objectAnimatorA3 = androidx.transition.f.a(iVar, T, B().a(i16, i18, i17, i19));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new f(iVar));
                animatorC = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            x.b(viewGroup4, true);
            D().d(new h(viewGroup4));
        }
        return animatorC;
    }
}
