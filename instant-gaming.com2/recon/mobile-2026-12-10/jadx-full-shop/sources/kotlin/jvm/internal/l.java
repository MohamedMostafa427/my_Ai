package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f15027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s8.c[] f15028b;

    static {
        m mVar = null;
        try {
            mVar = (m) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (mVar == null) {
            mVar = new m();
        }
        f15027a = mVar;
        f15028b = new s8.c[0];
    }

    public static s8.e a(FunctionReference functionReference) {
        return f15027a.a(functionReference);
    }

    public static s8.c b(Class cls) {
        return f15027a.b(cls);
    }

    public static s8.d c(Class cls) {
        return f15027a.c(cls, "");
    }

    public static s8.g d(PropertyReference0 propertyReference0) {
        return f15027a.d(propertyReference0);
    }

    public static s8.h e(PropertyReference1 propertyReference1) {
        return f15027a.e(propertyReference1);
    }

    public static s8.i f(PropertyReference2 propertyReference2) {
        return f15027a.f(propertyReference2);
    }

    public static String g(h hVar) {
        return f15027a.g(hVar);
    }

    public static String h(Lambda lambda) {
        return f15027a.h(lambda);
    }
}
