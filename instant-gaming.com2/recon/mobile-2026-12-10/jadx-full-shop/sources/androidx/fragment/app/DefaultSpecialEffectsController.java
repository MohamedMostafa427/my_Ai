package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import q0.c1;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultSpecialEffectsController extends SpecialEffectsController {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f3543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3544d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private q.a f3545e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SpecialEffectsController.Operation operation, l0.e signal, boolean z10) {
            super(operation, signal);
            kotlin.jvm.internal.j.f(operation, "operation");
            kotlin.jvm.internal.j.f(signal, "signal");
            this.f3543c = z10;
        }

        public final q.a e(Context context) {
            kotlin.jvm.internal.j.f(context, "context");
            if (this.f3544d) {
                return this.f3545e;
            }
            q.a aVarB = q.b(context, b().h(), b().g() == SpecialEffectsController.Operation.State.VISIBLE, this.f3543c);
            this.f3545e = aVarB;
            this.f3544d = true;
            return aVarB;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SpecialEffectsController.Operation f3546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l0.e f3547b;

        public b(SpecialEffectsController.Operation operation, l0.e signal) {
            kotlin.jvm.internal.j.f(operation, "operation");
            kotlin.jvm.internal.j.f(signal, "signal");
            this.f3546a = operation;
            this.f3547b = signal;
        }

        public final void a() {
            this.f3546a.f(this.f3547b);
        }

        public final SpecialEffectsController.Operation b() {
            return this.f3546a;
        }

        public final l0.e c() {
            return this.f3547b;
        }

        public final boolean d() {
            SpecialEffectsController.Operation.State.a aVar = SpecialEffectsController.Operation.State.f3687a;
            View view = this.f3546a.h().mView;
            kotlin.jvm.internal.j.e(view, "operation.fragment.mView");
            SpecialEffectsController.Operation.State stateA = aVar.a(view);
            SpecialEffectsController.Operation.State stateG = this.f3546a.g();
            if (stateA == stateG) {
                return true;
            }
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            return (stateA == state || stateG == state) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class c extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f3548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f3549d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Object f3550e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SpecialEffectsController.Operation operation, l0.e signal, boolean z10, boolean z11) {
            Object returnTransition;
            super(operation, signal);
            kotlin.jvm.internal.j.f(operation, "operation");
            kotlin.jvm.internal.j.f(signal, "signal");
            SpecialEffectsController.Operation.State stateG = operation.g();
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateG == state) {
                Fragment fragmentH = operation.h();
                returnTransition = z10 ? fragmentH.getReenterTransition() : fragmentH.getEnterTransition();
            } else {
                Fragment fragmentH2 = operation.h();
                returnTransition = z10 ? fragmentH2.getReturnTransition() : fragmentH2.getExitTransition();
            }
            this.f3548c = returnTransition;
            this.f3549d = operation.g() == state ? z10 ? operation.h().getAllowReturnTransitionOverlap() : operation.h().getAllowEnterTransitionOverlap() : true;
            this.f3550e = z11 ? z10 ? operation.h().getSharedElementReturnTransition() : operation.h().getSharedElementEnterTransition() : null;
        }

        private final k0 f(Object obj) {
            if (obj == null) {
                return null;
            }
            k0 k0Var = i0.f3774b;
            if (k0Var != null && k0Var.e(obj)) {
                return k0Var;
            }
            k0 k0Var2 = i0.f3775c;
            if (k0Var2 != null && k0Var2.e(obj)) {
                return k0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().h() + " is not a valid framework Transition or AndroidX Transition");
        }

        public final k0 e() {
            k0 k0VarF = f(this.f3548c);
            k0 k0VarF2 = f(this.f3550e);
            if (k0VarF == null || k0VarF2 == null || k0VarF == k0VarF2) {
                return k0VarF == null ? k0VarF2 : k0VarF;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().h() + " returned Transition " + this.f3548c + " which uses a different Transition  type than its shared element transition " + this.f3550e).toString());
        }

        public final Object g() {
            return this.f3550e;
        }

        public final Object h() {
            return this.f3548c;
        }

        public final boolean i() {
            return this.f3550e != null;
        }

        public final boolean j() {
            return this.f3549d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f3553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f3554d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f3555e;

        d(View view, boolean z10, SpecialEffectsController.Operation operation, a aVar) {
            this.f3552b = view;
            this.f3553c = z10;
            this.f3554d = operation;
            this.f3555e = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator anim) {
            kotlin.jvm.internal.j.f(anim, "anim");
            DefaultSpecialEffectsController.this.q().endViewTransition(this.f3552b);
            if (this.f3553c) {
                SpecialEffectsController.Operation.State stateG = this.f3554d.g();
                View viewToAnimate = this.f3552b;
                kotlin.jvm.internal.j.e(viewToAnimate, "viewToAnimate");
                stateG.b(viewToAnimate);
            }
            this.f3555e.a();
            if (FragmentManager.H0(2)) {
                Objects.toString(this.f3554d);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class e implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f3556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DefaultSpecialEffectsController f3557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f3558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f3559d;

        e(SpecialEffectsController.Operation operation, DefaultSpecialEffectsController defaultSpecialEffectsController, View view, a aVar) {
            this.f3556a = operation;
            this.f3557b = defaultSpecialEffectsController;
            this.f3558c = view;
            this.f3559d = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(DefaultSpecialEffectsController this$0, View view, a animationInfo) {
            kotlin.jvm.internal.j.f(this$0, "this$0");
            kotlin.jvm.internal.j.f(animationInfo, "$animationInfo");
            this$0.q().endViewTransition(view);
            animationInfo.a();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            kotlin.jvm.internal.j.f(animation, "animation");
            ViewGroup viewGroupQ = this.f3557b.q();
            final DefaultSpecialEffectsController defaultSpecialEffectsController = this.f3557b;
            final View view = this.f3558c;
            final a aVar = this.f3559d;
            viewGroupQ.post(new Runnable() { // from class: androidx.fragment.app.i
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultSpecialEffectsController.e.b(defaultSpecialEffectsController, view, aVar);
                }
            });
            if (FragmentManager.H0(2)) {
                Objects.toString(this.f3556a);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            kotlin.jvm.internal.j.f(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            kotlin.jvm.internal.j.f(animation, "animation");
            if (FragmentManager.H0(2)) {
                Objects.toString(this.f3556a);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultSpecialEffectsController(ViewGroup container) {
        super(container);
        kotlin.jvm.internal.j.f(container, "container");
    }

    private final void D(SpecialEffectsController.Operation operation) {
        View view = operation.h().mView;
        SpecialEffectsController.Operation.State stateG = operation.g();
        kotlin.jvm.internal.j.e(view, "view");
        stateG.b(view);
    }

    private final void E(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (c1.a(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View child = viewGroup.getChildAt(i10);
            if (child.getVisibility() == 0) {
                kotlin.jvm.internal.j.e(child, "child");
                E(arrayList, child);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(List awaitingContainerChanges, SpecialEffectsController.Operation operation, DefaultSpecialEffectsController this$0) {
        kotlin.jvm.internal.j.f(awaitingContainerChanges, "$awaitingContainerChanges");
        kotlin.jvm.internal.j.f(operation, "$operation");
        kotlin.jvm.internal.j.f(this$0, "this$0");
        if (awaitingContainerChanges.contains(operation)) {
            awaitingContainerChanges.remove(operation);
            this$0.D(operation);
        }
    }

    private final void G(Map map, View view) {
        String strG = y0.G(view);
        if (strG != null) {
            map.put(strG, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = viewGroup.getChildAt(i10);
                if (child.getVisibility() == 0) {
                    kotlin.jvm.internal.j.e(child, "child");
                    G(map, child);
                }
            }
        }
    }

    private final void H(androidx.collection.a aVar, final Collection collection) {
        Set entries = aVar.entrySet();
        kotlin.jvm.internal.j.e(entries, "entries");
        kotlin.collections.k.D(entries, new m8.l() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // m8.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Map.Entry entry) {
                kotlin.jvm.internal.j.f(entry, "entry");
                return Boolean.valueOf(kotlin.collections.k.F(collection, y0.G((View) entry.getValue())));
            }
        });
    }

    private final void I(List list, List list2, boolean z10, Map map) {
        Context context = q().getContext();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i10 = 0;
        boolean z11 = false;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.d()) {
                aVar.a();
            } else {
                kotlin.jvm.internal.j.e(context, "context");
                q.a aVarE = aVar.e(context);
                if (aVarE == null) {
                    aVar.a();
                } else {
                    final Animator animator = aVarE.f3824b;
                    if (animator == null) {
                        arrayList.add(aVar);
                    } else {
                        final SpecialEffectsController.Operation operationB = aVar.b();
                        Fragment fragmentH = operationB.h();
                        if (kotlin.jvm.internal.j.a(map.get(operationB), Boolean.TRUE)) {
                            if (FragmentManager.H0(2)) {
                                Objects.toString(fragmentH);
                            }
                            aVar.a();
                        } else {
                            boolean z12 = operationB.g() == SpecialEffectsController.Operation.State.GONE;
                            if (z12) {
                                list2.remove(operationB);
                            }
                            View view = fragmentH.mView;
                            q().startViewTransition(view);
                            animator.addListener(new d(view, z12, operationB, aVar));
                            animator.setTarget(view);
                            animator.start();
                            if (FragmentManager.H0(2)) {
                                operationB.toString();
                            }
                            aVar.c().b(new l0.e.a() { // from class: androidx.fragment.app.c
                                @Override // l0.e.a
                                public final void onCancel() {
                                    DefaultSpecialEffectsController.J(animator, operationB);
                                }
                            });
                            z11 = true;
                        }
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            final a aVar2 = (a) obj;
            final SpecialEffectsController.Operation operationB2 = aVar2.b();
            Fragment fragmentH2 = operationB2.h();
            if (z10) {
                if (FragmentManager.H0(2)) {
                    Objects.toString(fragmentH2);
                }
                aVar2.a();
            } else if (z11) {
                if (FragmentManager.H0(2)) {
                    Objects.toString(fragmentH2);
                }
                aVar2.a();
            } else {
                final View view2 = fragmentH2.mView;
                kotlin.jvm.internal.j.e(context, "context");
                q.a aVarE2 = aVar2.e(context);
                if (aVarE2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Animation animation = aVarE2.f3823a;
                if (animation == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (operationB2.g() != SpecialEffectsController.Operation.State.REMOVED) {
                    view2.startAnimation(animation);
                    aVar2.a();
                } else {
                    q().startViewTransition(view2);
                    q.b bVar = new q.b(animation, q(), view2);
                    bVar.setAnimationListener(new e(operationB2, this, view2, aVar2));
                    view2.startAnimation(bVar);
                    if (FragmentManager.H0(2)) {
                        operationB2.toString();
                    }
                }
                aVar2.c().b(new l0.e.a() { // from class: androidx.fragment.app.d
                    @Override // l0.e.a
                    public final void onCancel() {
                        DefaultSpecialEffectsController.K(view2, this, aVar2, operationB2);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(Animator animator, SpecialEffectsController.Operation operation) {
        kotlin.jvm.internal.j.f(operation, "$operation");
        animator.end();
        if (FragmentManager.H0(2)) {
            Objects.toString(operation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(View view, DefaultSpecialEffectsController this$0, a animationInfo, SpecialEffectsController.Operation operation) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        kotlin.jvm.internal.j.f(animationInfo, "$animationInfo");
        kotlin.jvm.internal.j.f(operation, "$operation");
        view.clearAnimation();
        this$0.q().endViewTransition(view);
        animationInfo.a();
        if (FragmentManager.H0(2)) {
            Objects.toString(operation);
        }
    }

    private final Map L(List list, List list2, final boolean z10, final SpecialEffectsController.Operation operation, final SpecialEffectsController.Operation operation2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        ArrayList arrayList;
        View view;
        SpecialEffectsController.Operation operation3;
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap;
        View view2;
        Pair pairA;
        int i10;
        View view3;
        final View view4;
        this = this;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : list) {
            if (!((c) obj5).d()) {
                arrayList3.add(obj5);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj6 = arrayList3.get(i11);
            i11++;
            if (((c) obj6).e() != null) {
                arrayList4.add(obj6);
            }
        }
        int size2 = arrayList4.size();
        final k0 k0Var = null;
        int i12 = 0;
        while (i12 < size2) {
            Object obj7 = arrayList4.get(i12);
            i12++;
            c cVar = (c) obj7;
            k0 k0VarE = cVar.e();
            if (k0Var != null && k0VarE != k0Var) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + cVar.b().h() + " returned Transition " + cVar.h() + " which uses a different Transition type than other Fragments.").toString());
            }
            k0Var = k0VarE;
        }
        if (k0Var == null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c cVar2 = (c) it.next();
                linkedHashMap2.put(cVar2.b(), Boolean.FALSE);
                cVar2.a();
            }
        } else {
            View view5 = new View(this.q().getContext());
            final Rect rect = new Rect();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            androidx.collection.a aVar = new androidx.collection.a();
            Iterator it2 = list.iterator();
            Object obj8 = null;
            View view6 = null;
            boolean z11 = false;
            while (true) {
                obj = obj8;
                if (!it2.hasNext()) {
                    break;
                }
                c cVar3 = (c) it2.next();
                if (!cVar3.i() || operation == null || operation2 == null) {
                    arrayList2 = arrayList6;
                    linkedHashMap = linkedHashMap2;
                    view2 = view5;
                    arrayList5 = arrayList5;
                    obj8 = obj;
                    view6 = view6;
                    aVar = aVar;
                    view5 = view2;
                    linkedHashMap2 = linkedHashMap;
                    arrayList6 = arrayList2;
                } else {
                    Object objU = k0Var.u(k0Var.f(cVar3.g()));
                    ArrayList<String> sharedElementSourceNames = operation2.h().getSharedElementSourceNames();
                    kotlin.jvm.internal.j.e(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementSourceNames2 = operation.h().getSharedElementSourceNames();
                    kotlin.jvm.internal.j.e(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementTargetNames = operation.h().getSharedElementTargetNames();
                    View view7 = view6;
                    kotlin.jvm.internal.j.e(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
                    int size3 = sharedElementTargetNames.size();
                    LinkedHashMap linkedHashMap3 = linkedHashMap2;
                    int i13 = 0;
                    while (i13 < size3) {
                        int i14 = size3;
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i13));
                        ArrayList<String> arrayList7 = sharedElementTargetNames;
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i13));
                        }
                        i13++;
                        size3 = i14;
                        sharedElementTargetNames = arrayList7;
                    }
                    ArrayList<String> sharedElementTargetNames2 = operation2.h().getSharedElementTargetNames();
                    kotlin.jvm.internal.j.e(sharedElementTargetNames2, "lastIn.fragment.sharedElementTargetNames");
                    if (z10) {
                        operation.h().getEnterTransitionCallback();
                        operation2.h().getExitTransitionCallback();
                        pairA = z7.g.a(null, null);
                    } else {
                        operation.h().getExitTransitionCallback();
                        operation2.h().getEnterTransitionCallback();
                        pairA = z7.g.a(null, null);
                    }
                    android.support.v4.media.a.a(pairA.a());
                    android.support.v4.media.a.a(pairA.b());
                    int i15 = 0;
                    for (int size4 = sharedElementSourceNames.size(); i15 < size4; size4 = size4) {
                        aVar.put(sharedElementSourceNames.get(i15), sharedElementTargetNames2.get(i15));
                        i15++;
                    }
                    if (FragmentManager.H0(2)) {
                        int size5 = sharedElementTargetNames2.size();
                        for (int i16 = 0; i16 < size5; i16++) {
                            sharedElementTargetNames2.get(i16);
                        }
                        int size6 = sharedElementSourceNames.size();
                        for (int i17 = 0; i17 < size6; i17++) {
                            sharedElementSourceNames.get(i17);
                        }
                    }
                    androidx.collection.a aVar2 = new androidx.collection.a();
                    View view8 = operation.h().mView;
                    kotlin.jvm.internal.j.e(view8, "firstOut.fragment.mView");
                    this.G(aVar2, view8);
                    aVar2.o(sharedElementSourceNames);
                    aVar.o(aVar2.keySet());
                    final androidx.collection.a aVar3 = new androidx.collection.a();
                    View view9 = operation2.h().mView;
                    View view10 = view5;
                    kotlin.jvm.internal.j.e(view9, "lastIn.fragment.mView");
                    this.G(aVar3, view9);
                    aVar3.o(sharedElementTargetNames2);
                    aVar3.o(aVar.values());
                    i0.c(aVar, aVar3);
                    Set setKeySet = aVar.keySet();
                    kotlin.jvm.internal.j.e(setKeySet, "sharedElementNameMapping.keys");
                    this.H(aVar2, setKeySet);
                    Collection collectionValues = aVar.values();
                    kotlin.jvm.internal.j.e(collectionValues, "sharedElementNameMapping.values");
                    this.H(aVar3, collectionValues);
                    if (aVar.isEmpty()) {
                        arrayList5.clear();
                        arrayList6.clear();
                        view6 = view7;
                        linkedHashMap2 = linkedHashMap3;
                        view5 = view10;
                        obj8 = null;
                    } else {
                        androidx.collection.a aVar4 = aVar;
                        i0.a(operation2.h(), operation.h(), z10, aVar2, true);
                        q0.k0.a(this.q(), new Runnable() { // from class: androidx.fragment.app.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                DefaultSpecialEffectsController.P(operation2, operation, z10, aVar3);
                            }
                        });
                        arrayList5.addAll(aVar2.values());
                        if (sharedElementSourceNames.isEmpty()) {
                            i10 = 0;
                            view3 = view7;
                        } else {
                            i10 = 0;
                            view3 = (View) aVar2.get(sharedElementSourceNames.get(0));
                            k0Var.p(objU, view3);
                        }
                        arrayList6.addAll(aVar3.values());
                        if (!sharedElementTargetNames2.isEmpty() && (view4 = (View) aVar3.get(sharedElementTargetNames2.get(i10))) != null) {
                            q0.k0.a(this.q(), new Runnable() { // from class: androidx.fragment.app.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DefaultSpecialEffectsController.M(k0Var, view4, rect);
                                }
                            });
                            z11 = true;
                        }
                        view2 = view10;
                        k0Var.s(objU, view2, arrayList5);
                        ArrayList arrayList8 = arrayList6;
                        k0Var.n(objU, null, null, null, null, objU, arrayList8);
                        arrayList2 = arrayList8;
                        Boolean bool = Boolean.TRUE;
                        linkedHashMap = linkedHashMap3;
                        linkedHashMap.put(operation, bool);
                        linkedHashMap.put(operation2, bool);
                        view6 = view3;
                        obj8 = objU;
                        aVar = aVar4;
                        arrayList5 = arrayList5;
                        view5 = view2;
                        linkedHashMap2 = linkedHashMap;
                        arrayList6 = arrayList2;
                    }
                }
            }
            androidx.collection.a aVar5 = aVar;
            ArrayList arrayList9 = arrayList6;
            View view11 = view6;
            boolean z12 = true;
            LinkedHashMap linkedHashMap4 = linkedHashMap2;
            View view12 = view5;
            ArrayList arrayList10 = arrayList5;
            ArrayList arrayList11 = new ArrayList();
            Iterator it3 = list.iterator();
            Object objK = null;
            Object objK2 = null;
            while (it3.hasNext()) {
                c cVar4 = (c) it3.next();
                if (cVar4.d()) {
                    linkedHashMap4.put(cVar4.b(), Boolean.FALSE);
                    cVar4.a();
                } else {
                    Object objF = k0Var.f(cVar4.h());
                    SpecialEffectsController.Operation operationB = cVar4.b();
                    boolean z13 = (obj == null || !(operationB == operation || operationB == operation2)) ? false : z12;
                    if (objF != null) {
                        LinkedHashMap linkedHashMap5 = linkedHashMap4;
                        final ArrayList arrayList12 = new ArrayList();
                        View view13 = operationB.h().mView;
                        it3 = it3;
                        kotlin.jvm.internal.j.e(view13, "operation.fragment.mView");
                        this.E(arrayList12, view13);
                        if (z13) {
                            if (operationB == operation) {
                                arrayList12.removeAll(kotlin.collections.k.o0(arrayList10));
                            } else {
                                arrayList12.removeAll(kotlin.collections.k.o0(arrayList9));
                            }
                        }
                        if (arrayList12.isEmpty()) {
                            k0Var.a(objF, view12);
                            view12 = view12;
                            obj3 = objK;
                            obj4 = objK2;
                            obj2 = objF;
                            operation3 = operationB;
                            linkedHashMap4 = linkedHashMap5;
                            z12 = true;
                            arrayList = arrayList9;
                            view = view11;
                            arrayList10 = arrayList10;
                            obj = obj;
                        } else {
                            k0Var.b(objF, arrayList12);
                            Object obj9 = objK;
                            obj2 = objF;
                            obj3 = obj9;
                            view12 = view12;
                            obj4 = objK2;
                            linkedHashMap4 = linkedHashMap5;
                            z12 = true;
                            arrayList = arrayList9;
                            view = view11;
                            arrayList10 = arrayList10;
                            obj = obj;
                            k0Var.n(obj2, obj2, arrayList12, null, null, null, null);
                            if (operationB.g() == SpecialEffectsController.Operation.State.GONE) {
                                operation3 = operationB;
                                list2.remove(operation3);
                                ArrayList arrayList13 = new ArrayList(arrayList12);
                                arrayList13.remove(operation3.h().mView);
                                k0Var.m(obj2, operation3.h().mView, arrayList13);
                                q0.k0.a(q(), new Runnable() { // from class: androidx.fragment.app.g
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        DefaultSpecialEffectsController.N(arrayList12);
                                    }
                                });
                            } else {
                                operation3 = operationB;
                            }
                        }
                        if (operation3.g() == SpecialEffectsController.Operation.State.VISIBLE) {
                            arrayList11.addAll(arrayList12);
                            if (z11) {
                                k0Var.o(obj2, rect);
                            }
                        } else {
                            k0Var.p(obj2, view);
                        }
                        linkedHashMap4.put(operation3, Boolean.TRUE);
                        if (cVar4.j()) {
                            objK = k0Var.k(obj3, obj2, null);
                            objK2 = obj4;
                        } else {
                            objK2 = k0Var.k(obj4, obj2, null);
                            objK = obj3;
                        }
                        view11 = view;
                        arrayList9 = arrayList;
                    } else if (!z13) {
                        linkedHashMap4.put(operationB, Boolean.FALSE);
                        cVar4.a();
                    }
                }
            }
            ArrayList arrayList14 = arrayList10;
            ArrayList arrayList15 = arrayList9;
            boolean z14 = z12;
            linkedHashMap2 = linkedHashMap4;
            Object obj10 = obj;
            Object objJ = k0Var.j(objK, objK2, obj10);
            if (objJ != null) {
                ArrayList arrayList16 = new ArrayList();
                for (Object obj11 : list) {
                    if (!((c) obj11).d()) {
                        arrayList16.add(obj11);
                    }
                }
                int size7 = arrayList16.size();
                int i18 = 0;
                while (i18 < size7) {
                    Object obj12 = arrayList16.get(i18);
                    i18++;
                    final c cVar5 = (c) obj12;
                    Object objH = cVar5.h();
                    final SpecialEffectsController.Operation operationB2 = cVar5.b();
                    boolean z15 = (obj10 == null || !(operationB2 == operation || operationB2 == operation2)) ? false : z14;
                    if (objH != null || z15) {
                        if (y0.P(q())) {
                            k0Var.q(cVar5.b().h(), objJ, cVar5.c(), new Runnable() { // from class: androidx.fragment.app.h
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DefaultSpecialEffectsController.O(cVar5, operationB2);
                                }
                            });
                        } else {
                            if (FragmentManager.H0(2)) {
                                Objects.toString(q());
                                Objects.toString(operationB2);
                            }
                            cVar5.a();
                        }
                    }
                }
                if (y0.P(q())) {
                    i0.d(arrayList11, 4);
                    ArrayList arrayListL = k0Var.l(arrayList15);
                    if (FragmentManager.H0(2)) {
                        int size8 = arrayList14.size();
                        int i19 = 0;
                        while (i19 < size8) {
                            Object sharedElementFirstOutViews = arrayList14.get(i19);
                            i19++;
                            kotlin.jvm.internal.j.e(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                            View view14 = (View) sharedElementFirstOutViews;
                            Objects.toString(view14);
                            y0.G(view14);
                        }
                        int size9 = arrayList15.size();
                        int i20 = 0;
                        while (i20 < size9) {
                            Object sharedElementLastInViews = arrayList15.get(i20);
                            i20++;
                            kotlin.jvm.internal.j.e(sharedElementLastInViews, "sharedElementLastInViews");
                            View view15 = (View) sharedElementLastInViews;
                            Objects.toString(view15);
                            y0.G(view15);
                        }
                    }
                    k0Var.c(q(), objJ);
                    k0Var.r(q(), arrayList14, arrayList15, arrayListL, aVar5);
                    i0.d(arrayList11, 0);
                    k0Var.t(obj10, arrayList14, arrayList15);
                    return linkedHashMap2;
                }
            }
        }
        return linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(k0 impl, View view, Rect lastInEpicenterRect) {
        kotlin.jvm.internal.j.f(impl, "$impl");
        kotlin.jvm.internal.j.f(lastInEpicenterRect, "$lastInEpicenterRect");
        impl.h(view, lastInEpicenterRect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(ArrayList transitioningViews) {
        kotlin.jvm.internal.j.f(transitioningViews, "$transitioningViews");
        i0.d(transitioningViews, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(c transitionInfo, SpecialEffectsController.Operation operation) {
        kotlin.jvm.internal.j.f(transitionInfo, "$transitionInfo");
        kotlin.jvm.internal.j.f(operation, "$operation");
        transitionInfo.a();
        if (FragmentManager.H0(2)) {
            Objects.toString(operation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z10, androidx.collection.a lastInViews) {
        kotlin.jvm.internal.j.f(lastInViews, "$lastInViews");
        i0.a(operation.h(), operation2.h(), z10, lastInViews, false);
    }

    private final void Q(List list) {
        Fragment fragmentH = ((SpecialEffectsController.Operation) kotlin.collections.k.W(list)).h();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) it.next();
            operation.h().mAnimationInfo.f3581c = fragmentH.mAnimationInfo.f3581c;
            operation.h().mAnimationInfo.f3582d = fragmentH.mAnimationInfo.f3582d;
            operation.h().mAnimationInfo.f3583e = fragmentH.mAnimationInfo.f3583e;
            operation.h().mAnimationInfo.f3584f = fragmentH.mAnimationInfo.f3584f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
    @Override // androidx.fragment.app.SpecialEffectsController
    public void j(List operations, boolean z10) {
        Object obj;
        Object next;
        kotlin.jvm.internal.j.f(operations, "operations");
        Iterator it = operations.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) next;
            SpecialEffectsController.Operation.State.a aVar = SpecialEffectsController.Operation.State.f3687a;
            View view = operation.h().mView;
            kotlin.jvm.internal.j.e(view, "operation.fragment.mView");
            SpecialEffectsController.Operation.State stateA = aVar.a(view);
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateA == state && operation.g() != state) {
                break;
            }
        }
        SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) next;
        ListIterator listIterator = operations.listIterator(operations.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            SpecialEffectsController.Operation operation3 = (SpecialEffectsController.Operation) objPrevious;
            SpecialEffectsController.Operation.State.a aVar2 = SpecialEffectsController.Operation.State.f3687a;
            View view2 = operation3.h().mView;
            kotlin.jvm.internal.j.e(view2, "operation.fragment.mView");
            SpecialEffectsController.Operation.State stateA2 = aVar2.a(view2);
            SpecialEffectsController.Operation.State state2 = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateA2 != state2 && operation3.g() == state2) {
                obj = objPrevious;
                break;
            }
        }
        SpecialEffectsController.Operation operation4 = (SpecialEffectsController.Operation) obj;
        if (FragmentManager.H0(2)) {
            Objects.toString(operation2);
            Objects.toString(operation4);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final List listM0 = kotlin.collections.k.m0(operations);
        Q(operations);
        Iterator it2 = operations.iterator();
        while (it2.hasNext()) {
            final SpecialEffectsController.Operation operation5 = (SpecialEffectsController.Operation) it2.next();
            l0.e eVar = new l0.e();
            operation5.l(eVar);
            arrayList.add(new a(operation5, eVar, z10));
            l0.e eVar2 = new l0.e();
            operation5.l(eVar2);
            boolean z11 = false;
            if (z10) {
                if (operation5 == operation2) {
                    z11 = true;
                }
            } else if (operation5 == operation4) {
                z11 = true;
            }
            arrayList2.add(new c(operation5, eVar2, z10, z11));
            operation5.c(new Runnable() { // from class: androidx.fragment.app.b
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultSpecialEffectsController.F(listM0, operation5, this);
                }
            });
        }
        Map mapL = L(arrayList2, listM0, z10, operation2, operation4);
        I(arrayList, listM0, mapL.containsValue(Boolean.TRUE), mapL);
        Iterator it3 = listM0.iterator();
        while (it3.hasNext()) {
            D((SpecialEffectsController.Operation) it3.next());
        }
        listM0.clear();
        if (FragmentManager.H0(2)) {
            Objects.toString(operation2);
            Objects.toString(operation4);
        }
    }
}
