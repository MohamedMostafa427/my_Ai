package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n f15011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s8.c[] f15012b;

    static {
        n nVar = null;
        try {
            nVar = (n) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (nVar == null) {
            nVar = new n();
        }
        f15011a = nVar;
        f15012b = new s8.c[0];
    }

    public static s8.e a(FunctionReference functionReference) {
        return f15011a.a(functionReference);
    }

    public static s8.c b(Class cls) {
        return f15011a.b(cls);
    }

    public static s8.d c(Class cls) {
        return f15011a.c(cls, "");
    }

    public static s8.g d(PropertyReference0 propertyReference0) {
        return f15011a.d(propertyReference0);
    }

    public static s8.h e(PropertyReference1 propertyReference1) {
        return f15011a.e(propertyReference1);
    }

    public static s8.i f(PropertyReference2 propertyReference2) {
        return f15011a.f(propertyReference2);
    }

    public static String g(h hVar) {
        return f15011a.g(hVar);
    }

    public static String h(Lambda lambda) {
        return f15011a.h(lambda);
    }
}
