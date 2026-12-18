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
import kotlin.jvm.internal.j;
import l0.d;
import w1.i;
import z7.g;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f18132i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f18133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.a f18134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f18135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f18136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bundle f18138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18140h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    public b(i owner, m8.a onAttach) {
        j.f(owner, "owner");
        j.f(onAttach, "onAttach");
        this.f18133a = owner;
        this.f18134b = onAttach;
        this.f18135c = new c();
        this.f18136d = new LinkedHashMap();
        this.f18140h = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(b bVar, n nVar, Lifecycle.Event event) {
        j.f(nVar, "<unused var>");
        j.f(event, "event");
        if (event == Lifecycle.Event.ON_START) {
            bVar.f18140h = true;
        } else if (event == Lifecycle.Event.ON_STOP) {
            bVar.f18140h = false;
        }
    }

    public final Bundle c(String key) {
        j.f(key, "key");
        if (!this.f18139g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.f18138f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleA = w1.c.a(bundle);
        Bundle bundleC = w1.c.b(bundleA, key) ? w1.c.c(bundleA, key) : null;
        w1.j.e(w1.j.a(bundle), key);
        if (w1.c.f(w1.c.a(bundle))) {
            this.f18138f = null;
        }
        return bundleC;
    }

    public final w1.f.b d(String key) {
        w1.f.b bVar;
        j.f(key, "key");
        synchronized (this.f18135c) {
            Iterator it = this.f18136d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                w1.f.b bVar2 = (w1.f.b) entry.getValue();
                if (j.a(str, key)) {
                    bVar = bVar2;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    public final boolean e() {
        return this.f18140h;
    }

    public final void f() {
        if (this.f18133a.getLifecycle().b() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f18137e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f18134b.invoke();
        this.f18133a.getLifecycle().a(new l() { // from class: x1.a
            @Override // androidx.lifecycle.l
            public final void d(n nVar, Lifecycle.Event event) {
                b.g(this.f18131a, nVar, event);
            }
        });
        this.f18137e = true;
    }

    public final void h(Bundle bundle) {
        if (!this.f18137e) {
            f();
        }
        if (this.f18133a.getLifecycle().b().b(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.f18133a.getLifecycle().b()).toString());
        }
        if (this.f18139g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleC = null;
        if (bundle != null) {
            Bundle bundleA = w1.c.a(bundle);
            if (w1.c.b(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundleC = w1.c.c(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.f18138f = bundleC;
        this.f18139g = true;
    }

    public final void i(Bundle outBundle) {
        Pair[] pairArr;
        j.f(outBundle, "outBundle");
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
        Bundle bundleA2 = w1.j.a(bundleA);
        Bundle bundle = this.f18138f;
        if (bundle != null) {
            w1.j.b(bundleA2, bundle);
        }
        synchronized (this.f18135c) {
            try {
                for (Map.Entry entry2 : this.f18136d.entrySet()) {
                    w1.j.c(bundleA2, (String) entry2.getKey(), ((w1.f.b) entry2.getValue()).a());
                }
                m mVar = m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (w1.c.f(w1.c.a(bundleA))) {
            return;
        }
        w1.j.c(w1.j.a(outBundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleA);
    }

    public final void j(String key, w1.f.b provider) {
        j.f(key, "key");
        j.f(provider, "provider");
        synchronized (this.f18135c) {
            if (this.f18136d.containsKey(key)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.f18136d.put(key, provider);
            m mVar = m.f18844a;
        }
    }
}
