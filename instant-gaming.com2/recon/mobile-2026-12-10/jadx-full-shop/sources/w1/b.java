package w1;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.w;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.lifecycle.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17915c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f17916a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: w1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0262b implements f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f17917a;

        public C0262b(f registry) {
            kotlin.jvm.internal.j.f(registry, "registry");
            this.f17917a = new LinkedHashSet();
            registry.c("androidx.savedstate.Restarter", this);
        }

        @Override // w1.f.b
        public Bundle a() {
            Pair[] pairArr;
            Map mapH = w.h();
            if (mapH.isEmpty()) {
                pairArr = new Pair[0];
            } else {
                ArrayList arrayList = new ArrayList(mapH.size());
                for (Map.Entry entry : mapH.entrySet()) {
                    arrayList.add(z7.g.a((String) entry.getKey(), entry.getValue()));
                }
                pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
            }
            Bundle bundleA = l0.d.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            j.d(j.a(bundleA), "classes_to_restore", kotlin.collections.k.k0(this.f17917a));
            return bundleA;
        }

        public final void b(String className) {
            kotlin.jvm.internal.j.f(className, "className");
            this.f17917a.add(className);
        }
    }

    public b(i owner) {
        kotlin.jvm.internal.j.f(owner, "owner");
        this.f17916a = owner;
    }

    private final void c(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(f.a.class);
            kotlin.jvm.internal.j.c(clsAsSubclass);
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    kotlin.jvm.internal.j.c(objNewInstance);
                    ((f.a) objNewInstance).a(this.f17916a);
                } catch (Exception e10) {
                    throw new RuntimeException("Failed to instantiate " + str, e10);
                }
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Class " + str + " wasn't found", e12);
        }
    }

    @Override // androidx.lifecycle.l
    public void d(n source, Lifecycle.Event event) {
        kotlin.jvm.internal.j.f(source, "source");
        kotlin.jvm.internal.j.f(event, "event");
        if (event != Lifecycle.Event.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        source.getLifecycle().c(this);
        Bundle bundleA = this.f17916a.getSavedStateRegistry().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        List listE = c.e(c.a(bundleA), "classes_to_restore");
        if (listE == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            c((String) it.next());
        }
    }
}
