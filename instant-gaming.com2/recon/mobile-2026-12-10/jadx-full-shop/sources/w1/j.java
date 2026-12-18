package w1;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static Bundle a(Bundle source) {
        kotlin.jvm.internal.j.f(source, "source");
        return source;
    }

    public static final void b(Bundle bundle, Bundle from) {
        kotlin.jvm.internal.j.f(from, "from");
        bundle.putAll(from);
    }

    public static final void c(Bundle bundle, String key, Bundle value) {
        kotlin.jvm.internal.j.f(key, "key");
        kotlin.jvm.internal.j.f(value, "value");
        bundle.putBundle(key, value);
    }

    public static final void d(Bundle bundle, String key, List value) {
        kotlin.jvm.internal.j.f(key, "key");
        kotlin.jvm.internal.j.f(value, "value");
        bundle.putStringArrayList(key, k.a(value));
    }

    public static final void e(Bundle bundle, String key) {
        kotlin.jvm.internal.j.f(key, "key");
        bundle.remove(key);
    }
}
