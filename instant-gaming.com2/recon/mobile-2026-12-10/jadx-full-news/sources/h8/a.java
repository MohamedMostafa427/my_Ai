package h8;

import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends g8.a {

    /* JADX INFO: renamed from: h8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class C0175a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0175a f13577a = new C0175a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f13578b;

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
            f13578b = num2;
        }

        private C0175a() {
        }
    }

    private final boolean c(int i10) {
        Integer num = C0175a.f13578b;
        return num == null || num.intValue() >= i10;
    }

    @Override // g8.a
    public void a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        k.f(cause, "cause");
        k.f(exception, "exception");
        if (c(19)) {
            cause.addSuppressed(exception);
        } else {
            super.a(cause, exception);
        }
    }
}
