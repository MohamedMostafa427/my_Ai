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
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.o;
import kotlin.random.Random;
import t8.g;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f490h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f491a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f492b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f493c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f494d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Map f495e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f496f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f497g = new Bundle();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h.a f498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i.a f499b;

        public a(h.a callback, i.a contract) {
            j.f(callback, "callback");
            j.f(contract, "contract");
            this.f498a = callback;
            this.f499b = contract;
        }

        public final h.a a() {
            return this.f498a;
        }

        public final i.a b() {
            return this.f499b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lifecycle f500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f501b;

        public c(Lifecycle lifecycle) {
            j.f(lifecycle, "lifecycle");
            this.f500a = lifecycle;
            this.f501b = new ArrayList();
        }

        public final void a(l observer) {
            j.f(observer, "observer");
            this.f500a.a(observer);
            this.f501b.add(observer);
        }

        public final void b() {
            Iterator it = this.f501b.iterator();
            while (it.hasNext()) {
                this.f500a.c((l) it.next());
            }
            this.f501b.clear();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class d extends h.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i.a f504c;

        d(String str, i.a aVar) {
            this.f503b = str;
            this.f504c = aVar;
        }

        @Override // h.b
        public i.a a() {
            return this.f504c;
        }

        @Override // h.b
        public void c(Object obj, androidx.core.app.c cVar) throws Exception {
            Object obj2 = ActivityResultRegistry.this.f492b.get(this.f503b);
            i.a aVar = this.f504c;
            if (obj2 != null) {
                int iIntValue = ((Number) obj2).intValue();
                ActivityResultRegistry.this.f494d.add(this.f503b);
                try {
                    ActivityResultRegistry.this.i(iIntValue, this.f504c, obj, cVar);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f494d.remove(this.f503b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // h.b
        public void d() {
            ActivityResultRegistry.this.p(this.f503b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class e extends h.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i.a f507c;

        e(String str, i.a aVar) {
            this.f506b = str;
            this.f507c = aVar;
        }

        @Override // h.b
        public i.a a() {
            return this.f507c;
        }

        @Override // h.b
        public void c(Object obj, androidx.core.app.c cVar) throws Exception {
            Object obj2 = ActivityResultRegistry.this.f492b.get(this.f506b);
            i.a aVar = this.f507c;
            if (obj2 != null) {
                int iIntValue = ((Number) obj2).intValue();
                ActivityResultRegistry.this.f494d.add(this.f506b);
                try {
                    ActivityResultRegistry.this.i(iIntValue, this.f507c, obj, cVar);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f494d.remove(this.f506b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // h.b
        public void d() {
            ActivityResultRegistry.this.p(this.f506b);
        }
    }

    private final void d(int i10, String str) {
        this.f491a.put(Integer.valueOf(i10), str);
        this.f492b.put(str, Integer.valueOf(i10));
    }

    private final void g(String str, int i10, Intent intent, a aVar) {
        if ((aVar != null ? aVar.a() : null) == null || !this.f494d.contains(str)) {
            this.f496f.remove(str);
            this.f497g.putParcelable(str, new ActivityResult(i10, intent));
        } else {
            aVar.a().a(aVar.b().c(i10, intent));
            this.f494d.remove(str);
        }
    }

    private final int h() {
        for (Number number : g.d(new m8.a() { // from class: androidx.activity.result.ActivityResultRegistry$generateRandomNumber$1
            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(Random.f15030a.e(2147418112) + 65536);
            }
        })) {
            if (!this.f491a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(ActivityResultRegistry activityResultRegistry, String str, h.a aVar, i.a aVar2, n nVar, Lifecycle.Event event) {
        j.f(nVar, "<anonymous parameter 0>");
        j.f(event, "event");
        if (Lifecycle.Event.ON_START != event) {
            if (Lifecycle.Event.ON_STOP == event) {
                activityResultRegistry.f495e.remove(str);
                return;
            } else {
                if (Lifecycle.Event.ON_DESTROY == event) {
                    activityResultRegistry.p(str);
                    return;
                }
                return;
            }
        }
        activityResultRegistry.f495e.put(str, new a(aVar, aVar2));
        if (activityResultRegistry.f496f.containsKey(str)) {
            Object obj = activityResultRegistry.f496f.get(str);
            activityResultRegistry.f496f.remove(str);
            aVar.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) l0.c.a(activityResultRegistry.f497g, str, ActivityResult.class);
        if (activityResult != null) {
            activityResultRegistry.f497g.remove(str);
            aVar.a(aVar2.c(activityResult.b(), activityResult.a()));
        }
    }

    private final void o(String str) {
        if (((Integer) this.f492b.get(str)) != null) {
            return;
        }
        d(h(), str);
    }

    public final boolean e(int i10, int i11, Intent intent) {
        String str = (String) this.f491a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        g(str, i11, intent, (a) this.f495e.get(str));
        return true;
    }

    public final boolean f(int i10, Object obj) {
        String str = (String) this.f491a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        a aVar = (a) this.f495e.get(str);
        if ((aVar != null ? aVar.a() : null) == null) {
            this.f497g.remove(str);
            this.f496f.put(str, obj);
            return true;
        }
        h.a aVarA = aVar.a();
        j.d(aVarA, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.f494d.remove(str)) {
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
            this.f494d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f497g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            if (this.f492b.containsKey(str)) {
                Integer num = (Integer) this.f492b.remove(str);
                if (!this.f497g.containsKey(str)) {
                    o.b(this.f491a).remove(num);
                }
            }
            Integer num2 = integerArrayList.get(i10);
            j.e(num2, "rcs[i]");
            int iIntValue = num2.intValue();
            String str2 = stringArrayList.get(i10);
            j.e(str2, "keys[i]");
            d(iIntValue, str2);
        }
    }

    public final void k(Bundle outState) {
        j.f(outState, "outState");
        outState.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f492b.values()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f492b.keySet()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f494d));
        outState.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f497g));
    }

    public final h.b l(final String key, n lifecycleOwner, final i.a contract, final h.a callback) {
        j.f(key, "key");
        j.f(lifecycleOwner, "lifecycleOwner");
        j.f(contract, "contract");
        j.f(callback, "callback");
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.b().b(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        o(key);
        c cVar = (c) this.f493c.get(key);
        if (cVar == null) {
            cVar = new c(lifecycle);
        }
        cVar.a(new l() { // from class: h.c
            @Override // androidx.lifecycle.l
            public final void d(n nVar, Lifecycle.Event event) {
                ActivityResultRegistry.n(this.f13543a, key, callback, contract, nVar, event);
            }
        });
        this.f493c.put(key, cVar);
        return new d(key, contract);
    }

    public final h.b m(String key, i.a contract, h.a callback) {
        j.f(key, "key");
        j.f(contract, "contract");
        j.f(callback, "callback");
        o(key);
        this.f495e.put(key, new a(callback, contract));
        if (this.f496f.containsKey(key)) {
            Object obj = this.f496f.get(key);
            this.f496f.remove(key);
            callback.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) l0.c.a(this.f497g, key, ActivityResult.class);
        if (activityResult != null) {
            this.f497g.remove(key);
            callback.a(contract.c(activityResult.b(), activityResult.a()));
        }
        return new e(key, contract);
    }

    public final void p(String key) {
        Integer num;
        j.f(key, "key");
        if (!this.f494d.contains(key) && (num = (Integer) this.f492b.remove(key)) != null) {
            this.f491a.remove(num);
        }
        this.f495e.remove(key);
        if (this.f496f.containsKey(key)) {
            Objects.toString(this.f496f.get(key));
            this.f496f.remove(key);
        }
        if (this.f497g.containsKey(key)) {
            Objects.toString((ActivityResult) l0.c.a(this.f497g, key, ActivityResult.class));
            this.f497g.remove(key);
        }
        c cVar = (c) this.f493c.get(key);
        if (cVar != null) {
            cVar.b();
            this.f493c.remove(key);
        }
    }
}
