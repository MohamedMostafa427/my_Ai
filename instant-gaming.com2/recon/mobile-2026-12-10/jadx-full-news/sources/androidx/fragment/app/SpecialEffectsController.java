package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpecialEffectsController {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f3675f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f3676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f3678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3680e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class Operation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private State f3681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LifecycleImpact f3682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Fragment f3683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f3684d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Set f3685e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f3686f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f3687g;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f3692a = new a(null);

            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            public static final class a {
                public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                    this();
                }

                public final State a(View view) {
                    kotlin.jvm.internal.k.f(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? State.INVISIBLE : b(view.getVisibility());
                }

                public final State b(int i10) {
                    if (i10 == 0) {
                        return State.VISIBLE;
                    }
                    if (i10 == 4) {
                        return State.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return State.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + i10);
                }

                private a() {
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            public /* synthetic */ class b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f3698a;

                static {
                    int[] iArr = new int[State.values().length];
                    try {
                        iArr[State.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[State.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[State.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[State.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f3698a = iArr;
                }
            }

            public static final State c(int i10) {
                return f3692a.b(i10);
            }

            public final void b(View view) {
                kotlin.jvm.internal.k.f(view, "view");
                int i10 = b.f3698a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (FragmentManager.H0(2)) {
                            view.toString();
                            viewGroup.toString();
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (FragmentManager.H0(2)) {
                        Objects.toString(view);
                    }
                    view.setVisibility(0);
                } else if (i10 == 3) {
                    if (FragmentManager.H0(2)) {
                        Objects.toString(view);
                    }
                    view.setVisibility(8);
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    if (FragmentManager.H0(2)) {
                        Objects.toString(view);
                    }
                    view.setVisibility(4);
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f3699a;

            static {
                int[] iArr = new int[LifecycleImpact.values().length];
                try {
                    iArr[LifecycleImpact.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifecycleImpact.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifecycleImpact.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f3699a = iArr;
            }
        }

        public Operation(State finalState, LifecycleImpact lifecycleImpact, Fragment fragment, l0.e cancellationSignal) {
            kotlin.jvm.internal.k.f(finalState, "finalState");
            kotlin.jvm.internal.k.f(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.k.f(fragment, "fragment");
            kotlin.jvm.internal.k.f(cancellationSignal, "cancellationSignal");
            this.f3681a = finalState;
            this.f3682b = lifecycleImpact;
            this.f3683c = fragment;
            this.f3684d = new ArrayList();
            this.f3685e = new LinkedHashSet();
            cancellationSignal.b(new l0.e.a() { // from class: androidx.fragment.app.p0
                @Override // l0.e.a
                public final void onCancel() {
                    SpecialEffectsController.Operation.b(this.f3827a);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(Operation this$0) {
            kotlin.jvm.internal.k.f(this$0, "this$0");
            this$0.d();
        }

        public final void c(Runnable listener) {
            kotlin.jvm.internal.k.f(listener, "listener");
            this.f3684d.add(listener);
        }

        public final void d() {
            if (this.f3686f) {
                return;
            }
            this.f3686f = true;
            if (this.f3685e.isEmpty()) {
                e();
                return;
            }
            Iterator it = kotlin.collections.k.n0(this.f3685e).iterator();
            while (it.hasNext()) {
                ((l0.e) it.next()).a();
            }
        }

        public void e() {
            if (this.f3687g) {
                return;
            }
            if (FragmentManager.H0(2)) {
                toString();
            }
            this.f3687g = true;
            Iterator it = this.f3684d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void f(l0.e signal) {
            kotlin.jvm.internal.k.f(signal, "signal");
            if (this.f3685e.remove(signal) && this.f3685e.isEmpty()) {
                e();
            }
        }

        public final State g() {
            return this.f3681a;
        }

        public final Fragment h() {
            return this.f3683c;
        }

        public final LifecycleImpact i() {
            return this.f3682b;
        }

        public final boolean j() {
            return this.f3686f;
        }

        public final boolean k() {
            return this.f3687g;
        }

        public final void l(l0.e signal) {
            kotlin.jvm.internal.k.f(signal, "signal");
            n();
            this.f3685e.add(signal);
        }

        public final void m(State finalState, LifecycleImpact lifecycleImpact) {
            kotlin.jvm.internal.k.f(finalState, "finalState");
            kotlin.jvm.internal.k.f(lifecycleImpact, "lifecycleImpact");
            int i10 = a.f3699a[lifecycleImpact.ordinal()];
            if (i10 == 1) {
                if (this.f3681a == State.REMOVED) {
                    if (FragmentManager.H0(2)) {
                        Objects.toString(this.f3683c);
                        Objects.toString(this.f3682b);
                    }
                    this.f3681a = State.VISIBLE;
                    this.f3682b = LifecycleImpact.ADDING;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (FragmentManager.H0(2)) {
                    Objects.toString(this.f3683c);
                    Objects.toString(this.f3681a);
                    Objects.toString(this.f3682b);
                }
                this.f3681a = State.REMOVED;
                this.f3682b = LifecycleImpact.REMOVING;
                return;
            }
            if (i10 == 3 && this.f3681a != State.REMOVED) {
                if (FragmentManager.H0(2)) {
                    Objects.toString(this.f3683c);
                    Objects.toString(this.f3681a);
                    Objects.toString(finalState);
                }
                this.f3681a = finalState;
            }
        }

        public abstract void n();

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.f3681a + " lifecycleImpact = " + this.f3682b + " fragment = " + this.f3683c + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SpecialEffectsController a(ViewGroup container, FragmentManager fragmentManager) {
            kotlin.jvm.internal.k.f(container, "container");
            kotlin.jvm.internal.k.f(fragmentManager, "fragmentManager");
            q0 q0VarZ0 = fragmentManager.z0();
            kotlin.jvm.internal.k.e(q0VarZ0, "fragmentManager.specialEffectsControllerFactory");
            return b(container, q0VarZ0);
        }

        public final SpecialEffectsController b(ViewGroup container, q0 factory) {
            kotlin.jvm.internal.k.f(container, "container");
            kotlin.jvm.internal.k.f(factory, "factory");
            int i10 = i1.b.f13637b;
            Object tag = container.getTag(i10);
            if (tag instanceof SpecialEffectsController) {
                return (SpecialEffectsController) tag;
            }
            SpecialEffectsController specialEffectsControllerA = factory.a(container);
            kotlin.jvm.internal.k.e(specialEffectsControllerA, "factory.createController(container)");
            container.setTag(i10, specialEffectsControllerA);
            return specialEffectsControllerA;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends Operation {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final f0 f3700h;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(Operation.State finalState, Operation.LifecycleImpact lifecycleImpact, f0 fragmentStateManager, l0.e cancellationSignal) {
            kotlin.jvm.internal.k.f(finalState, "finalState");
            kotlin.jvm.internal.k.f(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.k.f(fragmentStateManager, "fragmentStateManager");
            kotlin.jvm.internal.k.f(cancellationSignal, "cancellationSignal");
            Fragment fragmentK = fragmentStateManager.k();
            kotlin.jvm.internal.k.e(fragmentK, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, fragmentK, cancellationSignal);
            this.f3700h = fragmentStateManager;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void e() {
            super.e();
            this.f3700h.m();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void n() {
            if (i() != Operation.LifecycleImpact.ADDING) {
                if (i() == Operation.LifecycleImpact.REMOVING) {
                    Fragment fragmentK = this.f3700h.k();
                    kotlin.jvm.internal.k.e(fragmentK, "fragmentStateManager.fragment");
                    View viewRequireView = fragmentK.requireView();
                    kotlin.jvm.internal.k.e(viewRequireView, "fragment.requireView()");
                    if (FragmentManager.H0(2)) {
                        Objects.toString(viewRequireView.findFocus());
                        viewRequireView.toString();
                        fragmentK.toString();
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentK2 = this.f3700h.k();
            kotlin.jvm.internal.k.e(fragmentK2, "fragmentStateManager.fragment");
            View viewFindFocus = fragmentK2.mView.findFocus();
            if (viewFindFocus != null) {
                fragmentK2.setFocusedView(viewFindFocus);
                if (FragmentManager.H0(2)) {
                    viewFindFocus.toString();
                    fragmentK2.toString();
                }
            }
            View viewRequireView2 = h().requireView();
            kotlin.jvm.internal.k.e(viewRequireView2, "this.fragment.requireView()");
            if (viewRequireView2.getParent() == null) {
                this.f3700h.b();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragmentK2.getPostOnViewCreatedAlpha());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3701a;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            try {
                iArr[Operation.LifecycleImpact.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f3701a = iArr;
        }
    }

    public SpecialEffectsController(ViewGroup container) {
        kotlin.jvm.internal.k.f(container, "container");
        this.f3676a = container;
        this.f3677b = new ArrayList();
        this.f3678c = new ArrayList();
    }

    private final void c(Operation.State state, Operation.LifecycleImpact lifecycleImpact, f0 f0Var) {
        synchronized (this.f3677b) {
            l0.e eVar = new l0.e();
            Fragment fragmentK = f0Var.k();
            kotlin.jvm.internal.k.e(fragmentK, "fragmentStateManager.fragment");
            Operation operationL = l(fragmentK);
            if (operationL != null) {
                operationL.m(state, lifecycleImpact);
                return;
            }
            final b bVar = new b(state, lifecycleImpact, f0Var, eVar);
            this.f3677b.add(bVar);
            bVar.c(new Runnable() { // from class: androidx.fragment.app.n0
                @Override // java.lang.Runnable
                public final void run() {
                    SpecialEffectsController.d(this.f3821a, bVar);
                }
            });
            bVar.c(new Runnable() { // from class: androidx.fragment.app.o0
                @Override // java.lang.Runnable
                public final void run() {
                    SpecialEffectsController.e(this.f3824a, bVar);
                }
            });
            z7.m mVar = z7.m.f18828a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(SpecialEffectsController this$0, b operation) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(operation, "$operation");
        if (this$0.f3677b.contains(operation)) {
            Operation.State stateG = operation.g();
            View view = operation.h().mView;
            kotlin.jvm.internal.k.e(view, "operation.fragment.mView");
            stateG.b(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(SpecialEffectsController this$0, b operation) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(operation, "$operation");
        this$0.f3677b.remove(operation);
        this$0.f3678c.remove(operation);
    }

    private final Operation l(Fragment fragment) {
        Object next;
        Iterator it = this.f3677b.iterator();
        while (it.hasNext()) {
            next = it.next();
            Operation operation = (Operation) next;
            if (kotlin.jvm.internal.k.a(operation.h(), fragment) && !operation.j()) {
                return (Operation) next;
            }
        }
        next = null;
        return (Operation) next;
    }

    private final Operation m(Fragment fragment) {
        Object next;
        Iterator it = this.f3678c.iterator();
        while (it.hasNext()) {
            next = it.next();
            Operation operation = (Operation) next;
            if (kotlin.jvm.internal.k.a(operation.h(), fragment) && !operation.j()) {
                return (Operation) next;
            }
        }
        next = null;
        return (Operation) next;
    }

    public static final SpecialEffectsController r(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return f3675f.a(viewGroup, fragmentManager);
    }

    public static final SpecialEffectsController s(ViewGroup viewGroup, q0 q0Var) {
        return f3675f.b(viewGroup, q0Var);
    }

    private final void u() {
        for (Operation operation : this.f3677b) {
            if (operation.i() == Operation.LifecycleImpact.ADDING) {
                View viewRequireView = operation.h().requireView();
                kotlin.jvm.internal.k.e(viewRequireView, "fragment.requireView()");
                operation.m(Operation.State.f3692a.b(viewRequireView.getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    public final void f(Operation.State finalState, f0 fragmentStateManager) {
        kotlin.jvm.internal.k.f(finalState, "finalState");
        kotlin.jvm.internal.k.f(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.H0(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(finalState, Operation.LifecycleImpact.ADDING, fragmentStateManager);
    }

    public final void g(f0 fragmentStateManager) {
        kotlin.jvm.internal.k.f(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.H0(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(Operation.State.GONE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    public final void h(f0 fragmentStateManager) {
        kotlin.jvm.internal.k.f(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.H0(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, fragmentStateManager);
    }

    public final void i(f0 fragmentStateManager) {
        kotlin.jvm.internal.k.f(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.H0(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    public abstract void j(List list, boolean z10);

    public final void k() {
        if (this.f3680e) {
            return;
        }
        if (!y0.O(this.f3676a)) {
            n();
            this.f3679d = false;
            return;
        }
        synchronized (this.f3677b) {
            try {
                if (!this.f3677b.isEmpty()) {
                    List<Operation> listM0 = kotlin.collections.k.m0(this.f3678c);
                    this.f3678c.clear();
                    for (Operation operation : listM0) {
                        if (FragmentManager.H0(2)) {
                            Objects.toString(operation);
                        }
                        operation.d();
                        if (!operation.k()) {
                            this.f3678c.add(operation);
                        }
                    }
                    u();
                    List listM1 = kotlin.collections.k.m0(this.f3677b);
                    this.f3677b.clear();
                    this.f3678c.addAll(listM1);
                    FragmentManager.H0(2);
                    Iterator it = listM1.iterator();
                    while (it.hasNext()) {
                        ((Operation) it.next()).n();
                    }
                    j(listM1, this.f3679d);
                    this.f3679d = false;
                    FragmentManager.H0(2);
                }
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        FragmentManager.H0(2);
        boolean zO = y0.O(this.f3676a);
        synchronized (this.f3677b) {
            try {
                u();
                Iterator it = this.f3677b.iterator();
                while (it.hasNext()) {
                    ((Operation) it.next()).n();
                }
                for (Operation operation : kotlin.collections.k.m0(this.f3678c)) {
                    if (FragmentManager.H0(2)) {
                        if (!zO) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Container ");
                            sb.append(this.f3676a);
                            sb.append(" is not attached to window. ");
                        }
                        Objects.toString(operation);
                    }
                    operation.d();
                }
                for (Operation operation2 : kotlin.collections.k.m0(this.f3677b)) {
                    if (FragmentManager.H0(2)) {
                        if (!zO) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.f3676a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(operation2);
                    }
                    operation2.d();
                }
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        if (this.f3680e) {
            FragmentManager.H0(2);
            this.f3680e = false;
            k();
        }
    }

    public final Operation.LifecycleImpact p(f0 fragmentStateManager) {
        kotlin.jvm.internal.k.f(fragmentStateManager, "fragmentStateManager");
        Fragment fragmentK = fragmentStateManager.k();
        kotlin.jvm.internal.k.e(fragmentK, "fragmentStateManager.fragment");
        Operation operationL = l(fragmentK);
        Operation.LifecycleImpact lifecycleImpactI = operationL != null ? operationL.i() : null;
        Operation operationM = m(fragmentK);
        Operation.LifecycleImpact lifecycleImpactI2 = operationM != null ? operationM.i() : null;
        int i10 = lifecycleImpactI == null ? -1 : c.f3701a[lifecycleImpactI.ordinal()];
        return (i10 == -1 || i10 == 1) ? lifecycleImpactI2 : lifecycleImpactI;
    }

    public final ViewGroup q() {
        return this.f3676a;
    }

    public final void t() {
        Object objPrevious;
        synchronized (this.f3677b) {
            try {
                u();
                List list = this.f3677b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    Operation operation = (Operation) objPrevious;
                    Operation.State.a aVar = Operation.State.f3692a;
                    View view = operation.h().mView;
                    kotlin.jvm.internal.k.e(view, "operation.fragment.mView");
                    Operation.State stateA = aVar.a(view);
                    Operation.State stateG = operation.g();
                    Operation.State state = Operation.State.VISIBLE;
                    if (stateG == state && stateA != state) {
                        break;
                    }
                }
                Operation operation2 = (Operation) objPrevious;
                Fragment fragmentH = operation2 != null ? operation2.h() : null;
                this.f3680e = fragmentH != null ? fragmentH.isPostponed() : false;
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(boolean z10) {
        this.f3679d = z10;
    }
}
