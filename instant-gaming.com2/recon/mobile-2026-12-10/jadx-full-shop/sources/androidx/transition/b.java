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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f4955a;
        private final i mViewBounds;

        f(i iVar) {
            this.f4955a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class g extends AnimatorListenerAdapter implements k.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f4957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f4958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f4959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f4960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f4961e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f4962f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f4963g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f4964h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f4965i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f4966j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f4967k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f4968l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f4969m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f4970n;

        g(View view, Rect rect, boolean z10, Rect rect2, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f4957a = view;
            this.f4958b = rect;
            this.f4959c = z10;
            this.f4960d = rect2;
            this.f4961e = z11;
            this.f4962f = i10;
            this.f4963g = i11;
            this.f4964h = i12;
            this.f4965i = i13;
            this.f4966j = i14;
            this.f4967k = i15;
            this.f4968l = i16;
            this.f4969m = i17;
        }

        @Override // androidx.transition.k.g
        public void b(k kVar) {
            this.f4957a.setTag(androidx.transition.h.f5007b, this.f4957a.getClipBounds());
            this.f4957a.setClipBounds(this.f4961e ? null : this.f4960d);
        }

        @Override // androidx.transition.k.g
        public void e(k kVar) {
            this.f4970n = true;
        }

        @Override // androidx.transition.k.g
        public void g(k kVar) {
            View view = this.f4957a;
            int i10 = androidx.transition.h.f5007b;
            Rect rect = (Rect) view.getTag(i10);
            this.f4957a.setTag(i10, null);
            this.f4957a.setClipBounds(rect);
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
            if (this.f4970n) {
                return;
            }
            Rect rect = null;
            if (z10) {
                if (!this.f4959c) {
                    rect = this.f4958b;
                }
            } else if (!this.f4961e) {
                rect = this.f4960d;
            }
            this.f4957a.setClipBounds(rect);
            if (z10) {
                y.d(this.f4957a, this.f4962f, this.f4963g, this.f4964h, this.f4965i);
            } else {
                y.d(this.f4957a, this.f4966j, this.f4967k, this.f4968l, this.f4969m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            int iMax = Math.max(this.f4964h - this.f4962f, this.f4968l - this.f4966j);
            int iMax2 = Math.max(this.f4965i - this.f4963g, this.f4969m - this.f4967k);
            int i10 = z10 ? this.f4966j : this.f4962f;
            int i11 = z10 ? this.f4967k : this.f4963g;
            y.d(this.f4957a, i10, i11, iMax + i10, iMax2 + i11);
            this.f4957a.setClipBounds(z10 ? this.f4960d : this.f4958b);
        }

        @Override // androidx.transition.k.g
        public void a(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class h extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f4971a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ViewGroup f4972b;

        h(ViewGroup viewGroup) {
            this.f4972b = viewGroup;
        }

        @Override // androidx.transition.q, androidx.transition.k.g
        public void b(k kVar) {
            x.b(this.f4972b, false);
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
            if (!this.f4971a) {
                x.b(this.f4972b, false);
            }
            kVar.Y(this);
        }

        @Override // androidx.transition.q, androidx.transition.k.g
        public void e(k kVar) {
            x.b(this.f4972b, false);
            this.f4971a = true;
        }

        @Override // androidx.transition.q, androidx.transition.k.g
        public void g(k kVar) {
            x.b(this.f4972b, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4976d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f4977e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f4978f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f4979g;

        i(View view) {
            this.f4977e = view;
        }

        private void b() {
            y.d(this.f4977e, this.f4973a, this.f4974b, this.f4975c, this.f4976d);
            this.f4978f = 0;
            this.f4979g = 0;
        }

        void a(PointF pointF) {
            this.f4975c = Math.round(pointF.x);
            this.f4976d = Math.round(pointF.y);
            int i10 = this.f4979g + 1;
            this.f4979g = i10;
            if (this.f4978f == i10) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f4973a = Math.round(pointF.x);
            this.f4974b = Math.round(pointF.y);
            int i10 = this.f4978f + 1;
            this.f4978f = i10;
            if (i10 == this.f4979g) {
                b();
            }
        }
    }

    private void l0(v vVar) {
        View view = vVar.f5078b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        vVar.f5077a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        vVar.f5077a.put("android:changeBounds:parent", vVar.f5078b.getParent());
        if (this.Q) {
            vVar.f5077a.put("android:changeBounds:clip", view.getClipBounds());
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
        if (!this.Q || (rect = (Rect) vVar.f5078b.getTag(androidx.transition.h.f5007b)) == null) {
            return;
        }
        vVar.f5077a.put("android:changeBounds:clip", rect);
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
        Map map = vVar.f5077a;
        Map map2 = vVar2.f5077a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = vVar2.f5078b;
        Rect rect2 = (Rect) vVar.f5077a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) vVar2.f5077a.get("android:changeBounds:bounds");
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
        Rect rect4 = (Rect) vVar.f5077a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) vVar2.f5077a.get("android:changeBounds:clip");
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
