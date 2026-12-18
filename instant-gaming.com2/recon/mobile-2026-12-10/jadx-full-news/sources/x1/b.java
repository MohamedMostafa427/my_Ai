package x1;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.w;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import l0.d;
import w1.i;
import w1.j;
import z7.g;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f18116i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f18117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.a f18118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f18119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f18120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bundle f18122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18124h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    public b(i owner, m8.a onAttach) {
        k.f(owner, "owner");
        k.f(onAttach, "onAttach");
        this.f18117a = owner;
        this.f18118b = onAttach;
        this.f18119c = new c();
        this.f18120d = new LinkedHashMap();
        this.f18124h = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(b bVar, n nVar, Lifecycle.Event event) {
        k.f(nVar, "<unused var>");
        k.f(event, "event");
        if (event == Lifecycle.Event.ON_START) {
            bVar.f18124h = true;
        } else if (event == Lifecycle.Event.ON_STOP) {
            bVar.f18124h = false;
        }
    }

    public final Bundle c(String key) {
        k.f(key, "key");
        if (!this.f18123g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.f18122f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleA = w1.c.a(bundle);
        Bundle bundleC = w1.c.b(bundleA, key) ? w1.c.c(bundleA, key) : null;
        j.e(j.a(bundle), key);
        if (w1.c.f(w1.c.a(bundle))) {
            this.f18122f = null;
        }
        return bundleC;
    }

    public final w1.f.b d(String key) {
        w1.f.b bVar;
        k.f(key, "key");
        synchronized (this.f18119c) {
            Iterator it = this.f18120d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                w1.f.b bVar2 = (w1.f.b) entry.getValue();
                if (k.a(str, key)) {
                    bVar = bVar2;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    public final boolean e() {
        return this.f18124h;
    }

    public final void f() {
        if (this.f18117a.getLifecycle().b() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f18121e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f18118b.invoke();
        this.f18117a.getLifecycle().a(new l() { // from class: x1.a
            @Override // androidx.lifecycle.l
            public final void d(n nVar, Lifecycle.Event event) {
                b.g(this.f18115a, nVar, event);
            }
        });
        this.f18121e = true;
    }

    public final void h(Bundle bundle) {
        if (!this.f18121e) {
            f();
        }
        if (this.f18117a.getLifecycle().b().b(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.f18117a.getLifecycle().b()).toString());
        }
        if (this.f18123g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleC = null;
        if (bundle != null) {
            Bundle bundleA = w1.c.a(bundle);
            if (w1.c.b(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundleC = w1.c.c(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.f18122f = bundleC;
        this.f18123g = true;
    }

    public final void i(Bundle outBundle) {
        Pair[] pairArr;
        k.f(outBundle, "outBundle");
        Map mapH = w.h();
        if (mapH.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapH.size());
            for (Map.Entry entry : mapH.entrySet()) {
                arrayList.add(g.a((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = d.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleA2 = j.a(bundleA);
        Bundle bundle = this.f18122f;
        if (bundle != null) {
            j.b(bundleA2, bundle);
        }
        synchronized (this.f18119c) {
            try {
                for (Map.Entry entry2 : this.f18120d.entrySet()) {
                    j.c(bundleA2, (String) entry2.getKey(), ((w1.f.b) entry2.getValue()).a());
                }
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (w1.c.f(w1.c.a(bundleA))) {
            return;
        }
        j.c(j.a(outBundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleA);
    }

    public final void j(String key, w1.f.b provider) {
        k.f(key, "key");
        k.f(provider, "provider");
        synchronized (this.f18119c) {
            if (this.f18120d.containsKey(key)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.f18120d.put(key, provider);
            m mVar = m.f18828a;
        }
    }
}
