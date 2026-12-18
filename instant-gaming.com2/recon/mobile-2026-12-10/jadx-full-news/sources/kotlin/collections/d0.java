package kotlin.collections;

import java.util.Collections;
import java.util.Set;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d0 {
    public static Set a(Set builder) {
        kotlin.jvm.internal.k.f(builder, "builder");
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
        kotlin.jvm.internal.k.e(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
