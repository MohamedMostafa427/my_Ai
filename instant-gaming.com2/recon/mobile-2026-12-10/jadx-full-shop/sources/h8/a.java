package h8;

import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends g8.a {

    /* JADX INFO: renamed from: h8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0176a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0176a f13594a = new C0176a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f13595b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f13595b = num2;
        }

        private C0176a() {
        }
    }

    private final boolean c(int i10) {
        Integer num = C0176a.f13595b;
        return num == null || num.intValue() >= i10;
    }

    @Override // g8.a
    public void a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        j.f(cause, "cause");
        j.f(exception, "exception");
        if (c(19)) {
            cause.addSuppressed(exception);
        } else {
            super.a(cause, exception);
        }
    }
}
