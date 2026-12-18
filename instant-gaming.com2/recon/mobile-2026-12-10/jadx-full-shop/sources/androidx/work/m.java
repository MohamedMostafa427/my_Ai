package androidx.work;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5889a;

    static {
        String strI = t.i("InputMerger");
        kotlin.jvm.internal.j.e(strI, "tagWithPrefix(...)");
        f5889a = strI;
    }

    public static final k a(String className) {
        kotlin.jvm.internal.j.f(className, "className");
        try {
            Object objNewInstance = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
            kotlin.jvm.internal.j.d(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (k) objNewInstance;
        } catch (Exception e10) {
            t.e().d(f5889a, "Trouble instantiating " + className, e10);
            return null;
        }
    }
}
