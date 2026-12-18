package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResultRegistry;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.p;
import kotlin.random.Random;
import t8.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f495h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f496a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f497b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f498c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f499d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Map f500e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f501f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f502g = new Bundle();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h.a f503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i.a f504b;

        public a(h.a callback, i.a contract) {
            k.f(callback, "callback");
            k.f(contract, "contract");
            this.f503a = callback;
            this.f504b = contract;
        }

        public final h.a a() {
            return this.f503a;
        }

        public final i.a b() {
            return this.f504b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lifecycle f505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f506b;

        public c(Lifecycle lifecycle) {
            k.f(lifecycle, "lifecycle");
            this.f505a = lifecycle;
            this.f506b = new ArrayList();
        }

        public final void a(l observer) {
            k.f(observer, "observer");
            this.f505a.a(observer);
            this.f506b.add(observer);
        }

        public final void b() {
            Iterator it = this.f506b.iterator();
            while (it.hasNext()) {
                this.f505a.c((l) it.next());
            }
            this.f506b.clear();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class d extends h.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i.a f509c;

        d(String str, i.a aVar) {
            this.f508b = str;
            this.f509c = aVar;
        }

        @Override // h.b
        public i.a a() {
            return this.f509c;
        }

        @Override // h.b
        public void c(Object obj, androidx.core.app.c cVar) throws Exception {
            Object obj2 = ActivityResultRegistry.this.f497b.get(this.f508b);
            i.a aVar = this.f509c;
            if (obj2 != null) {
                int iIntValue = ((Number) obj2).intValue();
                ActivityResultRegistry.this.f499d.add(this.f508b);
                try {
                    ActivityResultRegistry.this.i(iIntValue, this.f509c, obj, cVar);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f499d.remove(this.f508b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // h.b
        public void d() {
            ActivityResultRegistry.this.p(this.f508b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class e extends h.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i.a f512c;

        e(String str, i.a aVar) {
            this.f511b = str;
            this.f512c = aVar;
        }

        @Override // h.b
        public i.a a() {
            return this.f512c;
        }

        @Override // h.b
        public void c(Object obj, androidx.core.app.c cVar) throws Exception {
            Object obj2 = ActivityResultRegistry.this.f497b.get(this.f511b);
            i.a aVar = this.f512c;
            if (obj2 != null) {
                int iIntValue = ((Number) obj2).intValue();
                ActivityResultRegistry.this.f499d.add(this.f511b);
                try {
                    ActivityResultRegistry.this.i(iIntValue, this.f512c, obj, cVar);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f499d.remove(this.f511b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // h.b
        public void d() {
            ActivityResultRegistry.this.p(this.f511b);
        }
    }

    private final void d(int i10, String str) {
        this.f496a.put(Integer.valueOf(i10), str);
        this.f497b.put(str, Integer.valueOf(i10));
    }

    private final void g(String str, int i10, Intent intent, a aVar) {
        if ((aVar != null ? aVar.a() : null) == null || !this.f499d.contains(str)) {
            this.f501f.remove(str);
            this.f502g.putParcelable(str, new ActivityResult(i10, intent));
        } else {
            aVar.a().a(aVar.b().c(i10, intent));
            this.f499d.remove(str);
        }
    }

    private final int h() {
        for (Number number : g.d(new m8.a() { // from class: androidx.activity.result.ActivityResultRegistry$generateRandomNumber$1
            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(Random.f15014a.e(2147418112) + 65536);
            }
        })) {
            if (!this.f496a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(ActivityResultRegistry activityResultRegistry, String str, h.a aVar, i.a aVar2, n nVar, Lifecycle.Event event) {
        k.f(nVar, "<anonymous parameter 0>");
        k.f(event, "event");
        if (Lifecycle.Event.ON_START != event) {
            if (Lifecycle.Event.ON_STOP == event) {
                activityResultRegistry.f500e.remove(str);
                return;
            } else {
                if (Lifecycle.Event.ON_DESTROY == event) {
                    activityResultRegistry.p(str);
                    return;
                }
                return;
            }
        }
        activityResultRegistry.f500e.put(str, new a(aVar, aVar2));
        if (activityResultRegistry.f501f.containsKey(str)) {
            Object obj = activityResultRegistry.f501f.get(str);
            activityResultRegistry.f501f.remove(str);
            aVar.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) l0.c.a(activityResultRegistry.f502g, str, ActivityResult.class);
        if (activityResult != null) {
            activityResultRegistry.f502g.remove(str);
            aVar.a(aVar2.c(activityResult.b(), activityResult.a()));
        }
    }

    private final void o(String str) {
        if (((Integer) this.f497b.get(str)) != null) {
            return;
        }
        d(h(), str);
    }

    public final boolean e(int i10, int i11, Intent intent) {
        String str = (String) this.f496a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        g(str, i11, intent, (a) this.f500e.get(str));
        return true;
    }

    public final boolean f(int i10, Object obj) {
        String str = (String) this.f496a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        a aVar = (a) this.f500e.get(str);
        if ((aVar != null ? aVar.a() : null) == null) {
            this.f502g.remove(str);
            this.f501f.put(str, obj);
            return true;
        }
        h.a aVarA = aVar.a();
        k.d(aVarA, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.f499d.remove(str)) {
            return true;
        }
        aVarA.a(obj);
        return true;
    }

    public abstract void i(int i10, i.a aVar, Object obj, androidx.core.app.c cVar);

    public final void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f499d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f502g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            if (this.f497b.containsKey(str)) {
                Integer num = (Integer) this.f497b.remove(str);
                if (!this.f502g.containsKey(str)) {
                    p.b(this.f496a).remove(num);
                }
            }
            Integer num2 = integerArrayList.get(i10);
            k.e(num2, "rcs[i]");
            int iIntValue = num2.intValue();
            String str2 = stringArrayList.get(i10);
            k.e(str2, "keys[i]");
            d(iIntValue, str2);
        }
    }

    public final void k(Bundle outState) {
        k.f(outState, "outState");
        outState.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f497b.values()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f497b.keySet()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f499d));
        outState.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f502g));
    }

    public final h.b l(final String key, n lifecycleOwner, final i.a contract, final h.a callback) {
        k.f(key, "key");
        k.f(lifecycleOwner, "lifecycleOwner");
        k.f(contract, "contract");
        k.f(callback, "callback");
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.b().b(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        o(key);
        c cVar = (c) this.f498c.get(key);
        if (cVar == null) {
            cVar = new c(lifecycle);
        }
        cVar.a(new l() { // from class: h.c
            @Override // androidx.lifecycle.l
            public final void d(n nVar, Lifecycle.Event event) {
                ActivityResultRegistry.n(this.f13526a, key, callback, contract, nVar, event);
            }
        });
        this.f498c.put(key, cVar);
        return new d(key, contract);
    }

    public final h.b m(String key, i.a contract, h.a callback) {
        k.f(key, "key");
        k.f(contract, "contract");
        k.f(callback, "callback");
        o(key);
        this.f500e.put(key, new a(callback, contract));
        if (this.f501f.containsKey(key)) {
            Object obj = this.f501f.get(key);
            this.f501f.remove(key);
            callback.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) l0.c.a(this.f502g, key, ActivityResult.class);
        if (activityResult != null) {
            this.f502g.remove(key);
            callback.a(contract.c(activityResult.b(), activityResult.a()));
        }
        return new e(key, contract);
    }

    public final void p(String key) {
        Integer num;
        k.f(key, "key");
        if (!this.f499d.contains(key) && (num = (Integer) this.f497b.remove(key)) != null) {
            this.f496a.remove(num);
        }
        this.f500e.remove(key);
        if (this.f501f.containsKey(key)) {
            Objects.toString(this.f501f.get(key));
            this.f501f.remove(key);
        }
        if (this.f502g.containsKey(key)) {
            Objects.toString((ActivityResult) l0.c.a(this.f502g, key, ActivityResult.class));
            this.f502g.remove(key);
        }
        c cVar = (c) this.f498c.get(key);
        if (cVar != null) {
            cVar.b();
            this.f498c.remove(key);
        }
    }
}
