package i8;

import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class a extends h8.a {

    /* JADX INFO: renamed from: i8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class C0181a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0181a f13793a = new C0181a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f13794b;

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
            f13794b = num2;
        }

        private C0181a() {
        }
    }

    private final boolean c(int i10) {
        Integer num = C0181a.f13794b;
        return num == null || num.intValue() >= i10;
    }

    @Override // g8.a
    public Random b() {
        return c(34) ? new q8.a() : super.b();
    }
}
