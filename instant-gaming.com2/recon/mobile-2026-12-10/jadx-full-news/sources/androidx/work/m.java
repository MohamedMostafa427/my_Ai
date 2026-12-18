package androidx.work;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5894a;

    static {
        String strI = t.i("InputMerger");
        kotlin.jvm.internal.k.e(strI, "tagWithPrefix(...)");
        f5894a = strI;
    }

    public static final k a(String className) {
        kotlin.jvm.internal.k.f(className, "className");
        try {
            Object objNewInstance = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
            kotlin.jvm.internal.k.d(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (k) objNewInstance;
        } catch (Exception e10) {
            t.e().d(f5894a, "Trouble instantiating " + className, e10);
            return null;
        }
    }
}
