package w1;

import android.os.Bundle;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.collections.w;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static Bundle a(Bundle source) {
        kotlin.jvm.internal.j.f(source, "source");
        return source;
    }

    public static final boolean b(Bundle bundle, String key) {
        kotlin.jvm.internal.j.f(key, "key");
        return bundle.containsKey(key);
    }

    public static final Bundle c(Bundle bundle, String key) {
        kotlin.jvm.internal.j.f(key, "key");
        Bundle bundle2 = bundle.getBundle(key);
        if (bundle2 != null) {
            return bundle2;
        }
        d.a(key);
        throw new KotlinNothingValueException();
    }

    public static final Bundle d(Bundle bundle, String key) {
        kotlin.jvm.internal.j.f(key, "key");
        return bundle.getBundle(key);
    }

    public static final List e(Bundle bundle, String key) {
        kotlin.jvm.internal.j.f(key, "key");
        return bundle.getStringArrayList(key);
    }

    public static final boolean f(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static final Map g(Bundle bundle) {
        Map mapD = w.d(bundle.size());
        for (String str : bundle.keySet()) {
            kotlin.jvm.internal.j.c(str);
            mapD.put(str, bundle.get(str));
        }
        return w.b(mapD);
    }
}
