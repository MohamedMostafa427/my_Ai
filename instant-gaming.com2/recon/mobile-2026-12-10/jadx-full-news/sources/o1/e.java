package o1;

import androidx.lifecycle.o0;
import androidx.lifecycle.p0;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final o0 a(p0.c factory, s8.c modelClass, a extras) {
        k.f(factory, "factory");
        k.f(modelClass, "modelClass");
        k.f(extras, "extras");
        try {
            try {
                return factory.c(modelClass, extras);
            } catch (AbstractMethodError unused) {
                return factory.a(l8.a.a(modelClass));
            }
        } catch (AbstractMethodError unused2) {
            return factory.b(l8.a.a(modelClass), extras);
        }
    }
}
