package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f3953a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.f3953a.values().iterator();
        while (it.hasNext()) {
            ((o0) it.next()).b();
        }
        this.f3953a.clear();
    }

    public final o0 b(String key) {
        kotlin.jvm.internal.k.f(key, "key");
        return (o0) this.f3953a.get(key);
    }

    public final Set c() {
        return new HashSet(this.f3953a.keySet());
    }

    public final void d(String key, o0 viewModel) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(viewModel, "viewModel");
        o0 o0Var = (o0) this.f3953a.put(key, viewModel);
        if (o0Var != null) {
            o0Var.b();
        }
    }
}
