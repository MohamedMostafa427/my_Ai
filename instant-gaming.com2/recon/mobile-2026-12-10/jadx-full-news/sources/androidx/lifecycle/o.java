package androidx.lifecycle;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class o extends Lifecycle {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f3928k = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p.a f3930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Lifecycle.State f3931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakReference f3932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3935h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f3936i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final kotlinx.coroutines.flow.l f3937j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Lifecycle.State a(Lifecycle.State state1, Lifecycle.State state) {
            kotlin.jvm.internal.k.f(state1, "state1");
            return (state == null || state.compareTo(state1) >= 0) ? state1 : state;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Lifecycle.State f3938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l f3939b;

        public b(m mVar, Lifecycle.State initialState) {
            kotlin.jvm.internal.k.f(initialState, "initialState");
            kotlin.jvm.internal.k.c(mVar);
            this.f3939b = s.f(mVar);
            this.f3938a = initialState;
        }

        public final void a(n nVar, Lifecycle.Event event) {
            kotlin.jvm.internal.k.f(event, "event");
            Lifecycle.State stateC = event.c();
            this.f3938a = o.f3928k.a(this.f3938a, stateC);
            l lVar = this.f3939b;
            kotlin.jvm.internal.k.c(nVar);
            lVar.d(nVar, event);
            this.f3938a = stateC;
        }

        public final Lifecycle.State b() {
            return this.f3938a;
        }
    }

    private o(n nVar, boolean z10) {
        this.f3929b = z10;
        this.f3930c = new p.a();
        Lifecycle.State state = Lifecycle.State.INITIALIZED;
        this.f3931d = state;
        this.f3936i = new ArrayList();
        this.f3932e = new WeakReference(nVar);
        this.f3937j = kotlinx.coroutines.flow.r.a(state);
    }

    private final void d(n nVar) {
        Iterator itDescendingIterator = this.f3930c.descendingIterator();
        kotlin.jvm.internal.k.e(itDescendingIterator, "descendingIterator(...)");
        while (itDescendingIterator.hasNext() && !this.f3935h) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            kotlin.jvm.internal.k.c(entry);
            m mVar = (m) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f3931d) > 0 && !this.f3935h && this.f3930c.contains(mVar)) {
                Lifecycle.Event eventA = Lifecycle.Event.Companion.a(bVar.b());
                if (eventA == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                l(eventA.c());
                bVar.a(nVar, eventA);
                k();
            }
        }
    }

    private final Lifecycle.State e(m mVar) {
        b bVar;
        Map.Entry entryL = this.f3930c.l(mVar);
        Lifecycle.State state = null;
        Lifecycle.State stateB = (entryL == null || (bVar = (b) entryL.getValue()) == null) ? null : bVar.b();
        if (!this.f3936i.isEmpty()) {
            ArrayList arrayList = this.f3936i;
            state = (Lifecycle.State) arrayList.get(arrayList.size() - 1);
        }
        a aVar = f3928k;
        return aVar.a(aVar.a(this.f3931d, stateB), state);
    }

    private final void f(String str) {
        if (!this.f3929b || q.a()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void g(n nVar) {
        p.b.d dVarF = this.f3930c.f();
        kotlin.jvm.internal.k.e(dVarF, "iteratorWithAdditions(...)");
        while (dVarF.hasNext() && !this.f3935h) {
            Map.Entry entry = (Map.Entry) dVarF.next();
            m mVar = (m) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f3931d) < 0 && !this.f3935h && this.f3930c.contains(mVar)) {
                l(bVar.b());
                Lifecycle.Event eventB = Lifecycle.Event.Companion.b(bVar.b());
                if (eventB == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(nVar, eventB);
                k();
            }
        }
    }

    private final boolean i() {
        if (this.f3930c.size() == 0) {
            return true;
        }
        Map.Entry entryC = this.f3930c.c();
        kotlin.jvm.internal.k.c(entryC);
        Lifecycle.State stateB = ((b) entryC.getValue()).b();
        Map.Entry entryG = this.f3930c.g();
        kotlin.jvm.internal.k.c(entryG);
        Lifecycle.State stateB2 = ((b) entryG.getValue()).b();
        return stateB == stateB2 && this.f3931d == stateB2;
    }

    private final void j(Lifecycle.State state) {
        if (this.f3931d == state) {
            return;
        }
        p.a((n) this.f3932e.get(), this.f3931d, state);
        this.f3931d = state;
        if (this.f3934g || this.f3933f != 0) {
            this.f3935h = true;
            return;
        }
        this.f3934g = true;
        n();
        this.f3934g = false;
        if (this.f3931d == Lifecycle.State.DESTROYED) {
            this.f3930c = new p.a();
        }
    }

    private final void k() {
        ArrayList arrayList = this.f3936i;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void l(Lifecycle.State state) {
        this.f3936i.add(state);
    }

    private final void n() {
        n nVar = (n) this.f3932e.get();
        if (nVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!i()) {
            this.f3935h = false;
            Lifecycle.State state = this.f3931d;
            Map.Entry entryC = this.f3930c.c();
            kotlin.jvm.internal.k.c(entryC);
            if (state.compareTo(((b) entryC.getValue()).b()) < 0) {
                d(nVar);
            }
            Map.Entry entryG = this.f3930c.g();
            if (!this.f3935h && entryG != null && this.f3931d.compareTo(((b) entryG.getValue()).b()) > 0) {
                g(nVar);
            }
        }
        this.f3935h = false;
        this.f3937j.setValue(b());
    }

    @Override // androidx.lifecycle.Lifecycle
    public void a(m observer) {
        n nVar;
        kotlin.jvm.internal.k.f(observer, "observer");
        f("addObserver");
        Lifecycle.State state = this.f3931d;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        b bVar = new b(observer, state2);
        if (((b) this.f3930c.i(observer, bVar)) == null && (nVar = (n) this.f3932e.get()) != null) {
            boolean z10 = this.f3933f != 0 || this.f3934g;
            Lifecycle.State stateE = e(observer);
            this.f3933f++;
            while (bVar.b().compareTo(stateE) < 0 && this.f3930c.contains(observer)) {
                l(bVar.b());
                Lifecycle.Event eventB = Lifecycle.Event.Companion.b(bVar.b());
                if (eventB == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(nVar, eventB);
                k();
                stateE = e(observer);
            }
            if (!z10) {
                n();
            }
            this.f3933f--;
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    public Lifecycle.State b() {
        return this.f3931d;
    }

    @Override // androidx.lifecycle.Lifecycle
    public void c(m observer) {
        kotlin.jvm.internal.k.f(observer, "observer");
        f("removeObserver");
        this.f3930c.j(observer);
    }

    public void h(Lifecycle.Event event) {
        kotlin.jvm.internal.k.f(event, "event");
        f("handleLifecycleEvent");
        j(event.c());
    }

    public void m(Lifecycle.State state) {
        kotlin.jvm.internal.k.f(state, "state");
        f("setCurrentState");
        j(state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(n provider) {
        this(provider, true);
        kotlin.jvm.internal.k.f(provider, "provider");
    }
}
