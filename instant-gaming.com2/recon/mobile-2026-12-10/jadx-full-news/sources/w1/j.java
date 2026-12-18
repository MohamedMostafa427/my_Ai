package w1;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static Bundle a(Bundle source) {
        kotlin.jvm.internal.k.f(source, "source");
        return source;
    }

    public static final void b(Bundle bundle, Bundle from) {
        kotlin.jvm.internal.k.f(from, "from");
        bundle.putAll(from);
    }

    public static final void c(Bundle bundle, String key, Bundle value) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(value, "value");
        bundle.putBundle(key, value);
    }

    public static final void d(Bundle bundle, String key, List value) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(value, "value");
        bundle.putStringArrayList(key, k.a(value));
    }

    public static final void e(Bundle bundle, String key) {
        kotlin.jvm.internal.k.f(key, "key");
        bundle.remove(key);
    }
}
