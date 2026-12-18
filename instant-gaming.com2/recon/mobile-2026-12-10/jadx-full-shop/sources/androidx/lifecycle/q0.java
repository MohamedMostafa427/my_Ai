package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f3948a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.f3948a.values().iterator();
        while (it.hasNext()) {
            ((o0) it.next()).b();
        }
        this.f3948a.clear();
    }

    public final o0 b(String key) {
        kotlin.jvm.internal.j.f(key, "key");
        return (o0) this.f3948a.get(key);
    }

    public final Set c() {
        return new HashSet(this.f3948a.keySet());
    }

    public final void d(String key, o0 viewModel) {
        kotlin.jvm.internal.j.f(key, "key");
        kotlin.jvm.internal.j.f(viewModel, "viewModel");
        o0 o0Var = (o0) this.f3948a.put(key, viewModel);
        if (o0Var != null) {
            o0Var.b();
        }
    }
}
