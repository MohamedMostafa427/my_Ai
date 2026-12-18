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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpecialEffectsController {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f3670f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f3671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f3673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3675e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class Operation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private State f3676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LifecycleImpact f3677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Fragment f3678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f3679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Set f3680e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f3681f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f3682g;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f3687a = new a(null);

            /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
            public static final class a {
                public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                    this();
                }

                public final State a(View view) {
                    kotlin.jvm.internal.j.f(view, "<this>");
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

            /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
            public /* synthetic */ class b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f3693a;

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
                    f3693a = iArr;
                }
            }

            public static final State c(int i10) {
                return f3687a.b(i10);
            }

            public final void b(View view) {
                kotlin.jvm.internal.j.f(view, "view");
                int i10 = b.f3693a[ordinal()];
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

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f3694a;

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
                f3694a = iArr;
            }
        }

        public Operation(State finalState, LifecycleImpact lifecycleImpact, Fragment fragment, l0.e cancellationSignal) {
            kotlin.jvm.internal.j.f(finalState, "finalState");
            kotlin.jvm.internal.j.f(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.j.f(fragment, "fragment");
            kotlin.jvm.internal.j.f(cancellationSignal, "cancellationSignal");
            this.f3676a = finalState;
            this.f3677b = lifecycleImpact;
            this.f3678c = fragment;
            this.f3679d = new ArrayList();
            this.f3680e = new LinkedHashSet();
            cancellationSignal.b(new l0.e.a() { // from class: androidx.fragment.app.p0
                @Override // l0.e.a
                public final void onCancel() {
                    SpecialEffectsController.Operation.b(this.f3822a);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(Operation this$0) {
            kotlin.jvm.internal.j.f(this$0, "this$0");
            this$0.d();
        }

        public final void c(Runnable listener) {
            kotlin.jvm.internal.j.f(listener, "listener");
            this.f3679d.add(listener);
        }

        public final void d() {
            if (this.f3681f) {
                return;
            }
            this.f3681f = true;
            if (this.f3680e.isEmpty()) {
                e();
                return;
            }
            Iterator it = kotlin.collections.k.n0(this.f3680e).iterator();
            while (it.hasNext()) {
                ((l0.e) it.next()).a();
            }
        }

        public void e() {
            if (this.f3682g) {
                return;
            }
            if (FragmentManager.H0(2)) {
                toString();
            }
            this.f3682g = true;
            Iterator it = this.f3679d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void f(l0.e signal) {
            kotlin.jvm.internal.j.f(signal, "signal");
            if (this.f3680e.remove(signal) && this.f3680e.isEmpty()) {
                e();
            }
        }

        public final State g() {
            return this.f3676a;
        }

        public final Fragment h() {
            return this.f3678c;
        }

        public final LifecycleImpact i() {
            return this.f3677b;
        }

        public final boolean j() {
            return this.f3681f;
        }

        public final boolean k() {
            return this.f3682g;
        }

        public final void l(l0.e signal) {
            kotlin.jvm.internal.j.f(signal, "signal");
            n();
            this.f3680e.add(signal);
        }

        public final void m(State finalState, LifecycleImpact lifecycleImpact) {
            kotlin.jvm.internal.j.f(finalState, "finalState");
            kotlin.jvm.internal.j.f(lifecycleImpact, "lifecycleImpact");
            int i10 = a.f3694a[lifecycleImpact.ordinal()];
            if (i10 == 1) {
                if (this.f3676a == State.REMOVED) {
                    if (FragmentManager.H0(2)) {
                        Objects.toString(this.f3678c);
                        Objects.toString(this.f3677b);
                    }
                    this.f3676a = State.VISIBLE;
                    this.f3677b = LifecycleImpact.ADDING;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (FragmentManager.H0(2)) {
                    Objects.toString(this.f3678c);
                    Objects.toString(this.f3676a);
                    Objects.toString(this.f3677b);
                }
                this.f3676a = State.REMOVED;
                this.f3677b = LifecycleImpact.REMOVING;
                return;
            }
            if (i10 == 3 && this.f3676a != State.REMOVED) {
                if (FragmentManager.H0(2)) {
                    Objects.toString(this.f3678c);
                    Objects.toString(this.f3676a);
                    Objects.toString(finalState);
                }
                this.f3676a = finalState;
            }
        }

        public abstract void n();

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.f3676a + " lifecycleImpact = " + this.f3677b + " fragment = " + this.f3678c + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SpecialEffectsController a(ViewGroup container, FragmentManager fragmentManager) {
            kotlin.jvm.internal.j.f(container, "container");
            kotlin.jvm.internal.j.f(fragmentManager, "fragmentManager");
            q0 q0VarZ0 = fragmentManager.z0();
            kotlin.jvm.internal.j.e(q0VarZ0, "fragmentManager.specialEffectsControllerFactory");
            return b(container, q0VarZ0);
        }

        public final SpecialEffectsController b(ViewGroup container, q0 factory) {
            kotlin.jvm.internal.j.f(container, "container");
            kotlin.jvm.internal.j.f(factory, "factory");
            int i10 = i1.b.f13654b;
            Object tag = container.getTag(i10);
            if (tag instanceof SpecialEffectsController) {
                return (SpecialEffectsController) tag;
            }
            SpecialEffectsController specialEffectsControllerA = factory.a(container);
            kotlin.jvm.internal.j.e(specialEffectsControllerA, "factory.createController(container)");
            container.setTag(i10, specialEffectsControllerA);
            return specialEffectsControllerA;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b extends Operation {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final f0 f3695h;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(Operation.State finalState, Operation.LifecycleImpact lifecycleImpact, f0 fragmentStateManager, l0.e cancellationSignal) {
            kotlin.jvm.internal.j.f(finalState, "finalState");
            kotlin.jvm.internal.j.f(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.j.f(fragmentStateManager, "fragmentStateManager");
            kotlin.jvm.internal.j.f(cancellationSignal, "cancellationSignal");
            Fragment fragmentK = fragmentStateManager.k();
            kotlin.jvm.internal.j.e(fragmentK, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, fragmentK, cancellationSignal);
            this.f3695h = fragmentStateManager;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void e() {
            super.e();
            this.f3695h.m();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void n() {
            if (i() != Operation.LifecycleImpact.ADDING) {
                if (i() == Operation.LifecycleImpact.REMOVING) {
                    Fragment fragmentK = this.f3695h.k();
                    kotlin.jvm.internal.j.e(fragmentK, "fragmentStateManager.fragment");
                    View viewRequireView = fragmentK.requireView();
                    kotlin.jvm.internal.j.e(viewRequireView, "fragment.requireView()");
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
            Fragment fragmentK2 = this.f3695h.k();
            kotlin.jvm.internal.j.e(fragmentK2, "fragmentStateManager.fragment");
            View viewFindFocus = fragmentK2.mView.findFocus();
            if (viewFindFocus != null) {
                fragmentK2.setFocusedView(viewFindFocus);
                if (FragmentManager.H0(2)) {
                    viewFindFocus.toString();
                    fragmentK2.toString();
                }
            }
            View viewRequireView2 = h().requireView();
            kotlin.jvm.internal.j.e(viewRequireView2, "this.fragment.requireView()");
            if (viewRequireView2.getParent() == null) {
                this.f3695h.b();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragmentK2.getPostOnViewCreatedAlpha());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3696a;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            try {
                iArr[Operation.LifecycleImpact.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f3696a = iArr;
        }
    }

    public SpecialEffectsController(ViewGroup container) {
        kotlin.jvm.internal.j.f(container, "container");
        this.f3671a = container;
        this.f3672b = new ArrayList();
        this.f3673c = new ArrayList();
    }

    private final void c(Operation.State state, Operation.LifecycleImpact lifecycleImpact, f0 f0Var) {
        synchronized (this.f3672b) {
            l0.e eVar = new l0.e();
            Fragment fragmentK = f0Var.k();
            kotlin.jvm.internal.j.e(fragmentK, "fragmentStateManager.fragment");
            Operation operationL = l(fragmentK);
            if (operationL != null) {
                operationL.m(state, lifecycleImpact);
                return;
            }
            final b bVar = new b(state, lifecycleImpact, f0Var, eVar);
            this.f3672b.add(bVar);
            bVar.c(new Runnable() { // from class: androidx.fragment.app.n0
                @Override // java.lang.Runnable
                public final void run() {
                    SpecialEffectsController.d(this.f3816a, bVar);
                }
            });
            bVar.c(new Runnable() { // from class: androidx.fragment.app.o0
                @Override // java.lang.Runnable
                public final void run() {
                    SpecialEffectsController.e(this.f3819a, bVar);
                }
            });
            z7.m mVar = z7.m.f18844a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(SpecialEffectsController this$0, b operation) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        kotlin.jvm.internal.j.f(operation, "$operation");
        if (this$0.f3672b.contains(operation)) {
            Operation.State stateG = operation.g();
            View view = operation.h().mView;
            kotlin.jvm.internal.j.e(view, "operation.fragment.mView");
            stateG.b(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(SpecialEffectsController this$0, b operation) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        kotlin.jvm.internal.j.f(operation, "$operation");
        this$0.f3672b.remove(operation);
        this$0.f3673c.remove(operation);
    }

    private final Operation l(Fragment fragment) {
        Object next;
        Iterator it = this.f3672b.iterator();
        while (it.hasNext()) {
            next = it.next();
            Operation operation = (Operation) next;
            if (kotlin.jvm.internal.j.a(operation.h(), fragment) && !operation.j()) {
                return (Operation) next;
            }
        }
        next = null;
        return (Operation) next;
    }

    private final Operation m(Fragment fragment) {
        Object next;
        Iterator it = this.f3673c.iterator();
        while (it.hasNext()) {
            next = it.next();
            Operation operation = (Operation) next;
            if (kotlin.jvm.internal.j.a(operation.h(), fragment) && !operation.j()) {
                return (Operation) next;
            }
        }
        next = null;
        return (Operation) next;
    }

    public static final SpecialEffectsController r(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return f3670f.a(viewGroup, fragmentManager);
    }

    public static final SpecialEffectsController s(ViewGroup viewGroup, q0 q0Var) {
        return f3670f.b(viewGroup, q0Var);
    }

    private final void u() {
        for (Operation operation : this.f3672b) {
            if (operation.i() == Operation.LifecycleImpact.ADDING) {
                View viewRequireView = operation.h().requireView();
                kotlin.jvm.internal.j.e(viewRequireView, "fragment.requireView()");
                operation.m(Operation.State.f3687a.b(viewRequireView.getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    public final void f(Operation.State finalState, f0 fragmentStateManager) {
        kotlin.jvm.internal.j.f(finalState, "finalState");
        kotlin.jvm.internal.j.f(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.H0(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(finalState, Operation.LifecycleImpact.ADDING, fragmentStateManager);
    }

    public final void g(f0 fragmentStateManager) {
        kotlin.jvm.internal.j.f(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.H0(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(Operation.State.GONE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    public final void h(f0 fragmentStateManager) {
        kotlin.jvm.internal.j.f(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.H0(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, fragmentStateManager);
    }

    public final void i(f0 fragmentStateManager) {
        kotlin.jvm.internal.j.f(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.H0(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    public abstract void j(List list, boolean z10);

    public final void k() {
        if (this.f3675e) {
            return;
        }
        if (!y0.O(this.f3671a)) {
            n();
            this.f3674d = false;
            return;
        }
        synchronized (this.f3672b) {
            try {
                if (!this.f3672b.isEmpty()) {
                    List<Operation> listM0 = kotlin.collections.k.m0(this.f3673c);
                    this.f3673c.clear();
                    for (Operation operation : listM0) {
                        if (FragmentManager.H0(2)) {
                            Objects.toString(operation);
                        }
                        operation.d();
                        if (!operation.k()) {
                            this.f3673c.add(operation);
                        }
                    }
                    u();
                    List listM1 = kotlin.collections.k.m0(this.f3672b);
                    this.f3672b.clear();
                    this.f3673c.addAll(listM1);
                    FragmentManager.H0(2);
                    Iterator it = listM1.iterator();
                    while (it.hasNext()) {
                        ((Operation) it.next()).n();
                    }
                    j(listM1, this.f3674d);
                    this.f3674d = false;
                    FragmentManager.H0(2);
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        FragmentManager.H0(2);
        boolean zO = y0.O(this.f3671a);
        synchronized (this.f3672b) {
            try {
                u();
                Iterator it = this.f3672b.iterator();
                while (it.hasNext()) {
                    ((Operation) it.next()).n();
                }
                for (Operation operation : kotlin.collections.k.m0(this.f3673c)) {
                    if (FragmentManager.H0(2)) {
                        if (!zO) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Container ");
                            sb.append(this.f3671a);
                            sb.append(" is not attached to window. ");
                        }
                        Objects.toString(operation);
                    }
                    operation.d();
                }
                for (Operation operation2 : kotlin.collections.k.m0(this.f3672b)) {
                    if (FragmentManager.H0(2)) {
                        if (!zO) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.f3671a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(operation2);
                    }
                    operation2.d();
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        if (this.f3675e) {
            FragmentManager.H0(2);
            this.f3675e = false;
            k();
        }
    }

    public final Operation.LifecycleImpact p(f0 fragmentStateManager) {
        kotlin.jvm.internal.j.f(fragmentStateManager, "fragmentStateManager");
        Fragment fragmentK = fragmentStateManager.k();
        kotlin.jvm.internal.j.e(fragmentK, "fragmentStateManager.fragment");
        Operation operationL = l(fragmentK);
        Operation.LifecycleImpact lifecycleImpactI = operationL != null ? operationL.i() : null;
        Operation operationM = m(fragmentK);
        Operation.LifecycleImpact lifecycleImpactI2 = operationM != null ? operationM.i() : null;
        int i10 = lifecycleImpactI == null ? -1 : c.f3696a[lifecycleImpactI.ordinal()];
        return (i10 == -1 || i10 == 1) ? lifecycleImpactI2 : lifecycleImpactI;
    }

    public final ViewGroup q() {
        return this.f3671a;
    }

    public final void t() {
        Object objPrevious;
        synchronized (this.f3672b) {
            try {
                u();
                List list = this.f3672b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    Operation operation = (Operation) objPrevious;
                    Operation.State.a aVar = Operation.State.f3687a;
                    View view = operation.h().mView;
                    kotlin.jvm.internal.j.e(view, "operation.fragment.mView");
                    Operation.State stateA = aVar.a(view);
                    Operation.State stateG = operation.g();
                    Operation.State state = Operation.State.VISIBLE;
                    if (stateG == state && stateA != state) {
                        break;
                    }
                }
                Operation operation2 = (Operation) objPrevious;
                Fragment fragmentH = operation2 != null ? operation2.h() : null;
                this.f3675e = fragmentH != null ? fragmentH.isPostponed() : false;
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(boolean z10) {
        this.f3674d = z10;
    }
}
