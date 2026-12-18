package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class n {
    public s8.c b(Class cls) {
        return new d(cls);
    }

    public s8.d c(Class cls, String str) {
        return new l(cls, str);
    }

    public String g(h hVar) {
        String string = hVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String h(Lambda lambda) {
        return g(lambda);
    }

    public s8.e a(FunctionReference functionReference) {
        return functionReference;
    }

    public s8.g d(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    public s8.h e(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    public s8.i f(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }
}
