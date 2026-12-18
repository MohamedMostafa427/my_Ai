package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class m {
    public s8.c b(Class cls) {
        return new d(cls);
    }

    public s8.d c(Class cls, String str) {
        return new k(cls, str);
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
