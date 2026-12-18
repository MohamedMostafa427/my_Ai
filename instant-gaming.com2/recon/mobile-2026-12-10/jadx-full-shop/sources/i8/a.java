package i8;

import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class a extends h8.a {

    /* JADX INFO: renamed from: i8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0182a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0182a f13810a = new C0182a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f13811b;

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
            f13811b = num2;
        }

        private C0182a() {
        }
    }

    private final boolean c(int i10) {
        Integer num = C0182a.f13811b;
        return num == null || num.intValue() >= i10;
    }

    @Override // g8.a
    public Random b() {
        return c(34) ? new q8.a() : super.b();
    }
}
