package j7;

import com.google.gson.Strictness;
import com.google.gson.c;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class b implements Closeable, Flushable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Pattern f14151p = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String[] f14152q = new String[128];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String[] f14153r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Writer f14154a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f14155c = new int[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14156e = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f14157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f14158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f14159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Strictness f14161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f14162m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f14163n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f14164o;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f14152q[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f14152q;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f14153r = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public b(Writer writer) {
        Z(6);
        this.f14161l = Strictness.LEGACY_STRICT;
        this.f14164o = true;
        Objects.requireNonNull(writer, "out == null");
        this.f14154a = writer;
        d0(c.f12201d);
    }

    private void F() throws IOException {
        if (this.f14160k) {
            return;
        }
        this.f14154a.write(this.f14157h.b());
        int i10 = this.f14156e;
        for (int i11 = 1; i11 < i10; i11++) {
            this.f14154a.write(this.f14157h.a());
        }
    }

    private void H0() throws IOException {
        if (this.f14163n != null) {
            b();
            q0(this.f14163n);
            this.f14163n = null;
        }
    }

    private b U(int i10, char c10) throws IOException {
        d();
        Z(i10);
        this.f14154a.write(c10);
        return this;
    }

    private int V() {
        int i10 = this.f14156e;
        if (i10 != 0) {
            return this.f14155c[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void Z(int i10) {
        int i11 = this.f14156e;
        int[] iArr = this.f14155c;
        if (i11 == iArr.length) {
            this.f14155c = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f14155c;
        int i12 = this.f14156e;
        this.f14156e = i12 + 1;
        iArr2[i12] = i10;
    }

    private static boolean a(Class cls) {
        return cls == Integer.class || cls == Long.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void b() throws IOException {
        int iV = V();
        if (iV == 5) {
            this.f14154a.write(this.f14159j);
        } else if (iV != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        F();
        c0(4);
    }

    private void c0(int i10) {
        this.f14155c[this.f14156e - 1] = i10;
    }

    private void d() throws IOException {
        int iV = V();
        if (iV == 1) {
            c0(2);
            F();
            return;
        }
        if (iV == 2) {
            this.f14154a.append((CharSequence) this.f14159j);
            F();
        } else {
            if (iV == 4) {
                this.f14154a.append((CharSequence) this.f14158i);
                c0(5);
                return;
            }
            if (iV != 6) {
                if (iV != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.f14161l != Strictness.LENIENT) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            c0(7);
        }
    }

    private b k(int i10, int i11, char c10) throws IOException {
        int iV = V();
        if (iV != i11 && iV != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f14163n != null) {
            throw new IllegalStateException("Dangling name: " + this.f14163n);
        }
        this.f14156e--;
        if (iV == i11) {
            F();
        }
        this.f14154a.write(c10);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    private void q0(String str) throws IOException {
        String str2;
        String[] strArr = this.f14162m ? f14153r : f14152q;
        this.f14154a.write(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        this.f14154a.write(str, i10, i11 - i10);
                    }
                    this.f14154a.write(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    this.f14154a.write(str, i10, i11 - i10);
                }
                this.f14154a.write(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            this.f14154a.write(str, i10, length - i10);
        }
        this.f14154a.write(34);
    }

    public b E(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f14163n != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iV = V();
        if (iV != 3 && iV != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f14163n = str;
        return this;
    }

    public b G0(boolean z10) throws IOException {
        H0();
        d();
        this.f14154a.write(z10 ? "true" : "false");
        return this;
    }

    public b J() throws IOException {
        if (this.f14163n != null) {
            if (!this.f14164o) {
                this.f14163n = null;
                return this;
            }
            H0();
        }
        d();
        this.f14154a.write("null");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f14154a.close();
        int i10 = this.f14156e;
        if (i10 > 1 || (i10 == 1 && this.f14155c[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f14156e = 0;
    }

    public final void d0(c cVar) {
        Objects.requireNonNull(cVar);
        this.f14157h = cVar;
        this.f14159j = ",";
        if (cVar.c()) {
            this.f14158i = ": ";
            if (this.f14157h.b().isEmpty()) {
                this.f14159j = ", ";
            }
        } else {
            this.f14158i = ":";
        }
        this.f14160k = this.f14157h.b().isEmpty() && this.f14157h.a().isEmpty();
    }

    public b e() throws IOException {
        H0();
        return U(1, '[');
    }

    public b f() throws IOException {
        H0();
        return U(3, '{');
    }

    public final void f0(boolean z10) {
        this.f14162m = z10;
    }

    public void flush() throws IOException {
        if (this.f14156e == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f14154a.flush();
    }

    public final void i0(boolean z10) {
        this.f14164o = z10;
    }

    public final void j0(Strictness strictness) {
        Objects.requireNonNull(strictness);
        this.f14161l = strictness;
    }

    public b n() {
        return k(1, 2, ']');
    }

    public b o() {
        return k(3, 5, '}');
    }

    public final boolean p() {
        return this.f14164o;
    }

    public b s0(double d10) throws IOException {
        H0();
        if (this.f14161l == Strictness.LENIENT || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            d();
            this.f14154a.append((CharSequence) Double.toString(d10));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
    }

    public b u0(long j10) throws IOException {
        H0();
        d();
        this.f14154a.write(Long.toString(j10));
        return this;
    }

    public b w0(Boolean bool) throws IOException {
        if (bool == null) {
            return J();
        }
        H0();
        d();
        this.f14154a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public final Strictness x() {
        return this.f14161l;
    }

    public final boolean y() {
        return this.f14162m;
    }

    public b y0(Number number) throws IOException {
        if (number == null) {
            return J();
        }
        H0();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (!a(cls)) {
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                if (this.f14161l != Strictness.LENIENT) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
                }
            } else if (cls != Float.class && cls != Double.class && !f14151p.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        }
        d();
        this.f14154a.append((CharSequence) string);
        return this;
    }

    public boolean z() {
        return this.f14161l == Strictness.LENIENT;
    }

    public b z0(String str) throws IOException {
        if (str == null) {
            return J();
        }
        H0();
        d();
        q0(str);
        return this;
    }
}
