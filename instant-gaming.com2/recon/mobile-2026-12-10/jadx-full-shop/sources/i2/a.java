package i2;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements i2.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f13663c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13665b;

    /* JADX INFO: renamed from: i2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class C0178a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Set f13666a = new HashSet(Arrays.asList(k.d().a()));
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b extends a {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // i2.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class c extends a {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // i2.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class d extends a {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // i2.a
        public final boolean c() {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class e extends a {
        e(String str) {
            super("IMPLEMENTATION_ONLY_FEATURE", str);
        }

        @Override // i2.a
        public final boolean c() {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class f extends a {
        f(String str, String str2) {
            super(str, str2);
        }

        @Override // i2.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class g extends a {
        g(String str, String str2) {
            super(str, str2);
        }

        @Override // i2.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class h extends a {
        h(String str, String str2) {
            super(str, str2);
        }

        @Override // i2.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class i extends a {
        i(String str, String str2) {
            super(str, str2);
        }

        @Override // i2.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class j extends a {
        j(String str, String str2) {
            super(str, str2);
        }

        @Override // i2.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    a(String str, String str2) {
        this.f13664a = str;
        this.f13665b = str2;
        f13663c.add(this);
    }

    public static Set e() {
        return Collections.unmodifiableSet(f13663c);
    }

    @Override // i2.e
    public boolean a() {
        return c() || d();
    }

    @Override // i2.e
    public String b() {
        return this.f13664a;
    }

    public abstract boolean c();

    public boolean d() {
        return ba.a.b(C0178a.f13666a, this.f13665b);
    }
}
