package o1;

import androidx.lifecycle.o0;
import androidx.lifecycle.p0;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final o0 a(p0.c factory, s8.c modelClass, a extras) {
        j.f(factory, "factory");
        j.f(modelClass, "modelClass");
        j.f(extras, "extras");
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
