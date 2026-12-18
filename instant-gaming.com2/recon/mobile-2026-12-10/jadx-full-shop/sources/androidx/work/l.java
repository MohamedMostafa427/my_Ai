package androidx.work;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public abstract k a(String str);

    public final k b(String className) {
        kotlin.jvm.internal.j.f(className, "className");
        k kVarA = a(className);
        return kVarA == null ? m.a(className) : kVarA;
    }
}
