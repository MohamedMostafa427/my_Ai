package kotlin.collections;

import java.util.Collections;
import java.util.Set;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d0 {
    public static Set a(Set builder) {
        kotlin.jvm.internal.j.f(builder, "builder");
        return ((SetBuilder) builder).f();
    }

    public static Set b() {
        return new SetBuilder();
    }

    public static Set c(int i10) {
        return new SetBuilder(i10);
    }

    public static Set d(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        kotlin.jvm.internal.j.e(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
