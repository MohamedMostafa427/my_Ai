package j7;

import com.google.firebase.perf.util.Constants;
import com.google.gson.Strictness;
import com.google.gson.internal.bind.h;
import com.google.gson.internal.r;
import com.google.gson.internal.y;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import com.karumi.dexter.R;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Reader f14152a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f14161n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f14162o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f14163p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f14164q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String[] f14166s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int[] f14167t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Strictness f14153c = Strictness.LEGACY_STRICT;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14154e = Constants.MAX_HOST_LENGTH;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final char[] f14155h = new char[1024];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14156i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f14157j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f14158k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f14159l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f14160m = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f14165r = 1;

    /* JADX INFO: renamed from: j7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class C0188a extends r {
        C0188a() {
        }

        @Override // com.google.gson.internal.r
        public void a(a aVar) throws IOException {
            if (aVar instanceof h) {
                ((h) aVar).W0();
                return;
            }
            int iK = aVar.f14160m;
            if (iK == 0) {
                iK = aVar.k();
            }
            if (iK == 13) {
                aVar.f14160m = 9;
            } else if (iK == 12) {
                aVar.f14160m = 8;
            } else {
                if (iK != 14) {
                    throw aVar.P0("a name");
                }
                aVar.f14160m = 10;
            }
        }
    }

    static {
        r.f12440a = new C0188a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f14164q = iArr;
        iArr[0] = 6;
        this.f14166s = new String[32];
        this.f14167t = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f14152a = reader;
    }

    private void G0(int i10) throws MalformedJsonException {
        int i11 = this.f14165r;
        if (i11 - 1 >= this.f14154e) {
            throw new MalformedJsonException("Nesting limit " + this.f14154e + " reached" + U());
        }
        int[] iArr = this.f14164q;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f14164q = Arrays.copyOf(iArr, i12);
            this.f14167t = Arrays.copyOf(this.f14167t, i12);
            this.f14166s = (String[]) Arrays.copyOf(this.f14166s, i12);
        }
        int[] iArr2 = this.f14164q;
        int i13 = this.f14165r;
        this.f14165r = i13 + 1;
        iArr2[i13] = i10;
    }

    private char H0() throws MalformedJsonException {
        int i10;
        if (this.f14156i == this.f14157j && !p(1)) {
            throw O0("Unterminated escape sequence");
        }
        char[] cArr = this.f14155h;
        int i11 = this.f14156i;
        int i12 = i11 + 1;
        this.f14156i = i12;
        char c10 = cArr[i11];
        if (c10 != '\n') {
            if (c10 != '\"') {
                if (c10 != '\'') {
                    if (c10 != '/' && c10 != '\\') {
                        if (c10 == 'b') {
                            return '\b';
                        }
                        if (c10 == 'f') {
                            return '\f';
                        }
                        if (c10 == 'n') {
                            return '\n';
                        }
                        if (c10 == 'r') {
                            return '\r';
                        }
                        if (c10 == 't') {
                            return '\t';
                        }
                        if (c10 != 'u') {
                            throw O0("Invalid escape sequence");
                        }
                        if (i11 + 5 > this.f14157j && !p(4)) {
                            throw O0("Unterminated escape sequence");
                        }
                        int i13 = this.f14156i;
                        int i14 = i13 + 4;
                        int i15 = 0;
                        while (i13 < i14) {
                            char c11 = this.f14155h[i13];
                            int i16 = i15 << 4;
                            if (c11 >= '0' && c11 <= '9') {
                                i10 = c11 - '0';
                            } else if (c11 >= 'a' && c11 <= 'f') {
                                i10 = c11 - 'W';
                            } else {
                                if (c11 < 'A' || c11 > 'F') {
                                    throw O0("Malformed Unicode escape \\u" + new String(this.f14155h, this.f14156i, 4));
                                }
                                i10 = c11 - '7';
                            }
                            i15 = i16 + i10;
                            i13++;
                        }
                        this.f14156i += 4;
                        return (char) i15;
                    }
                }
            }
            return c10;
        }
        if (this.f14153c == Strictness.STRICT) {
            throw O0("Cannot escape a newline character in strict mode");
        }
        this.f14158k++;
        this.f14159l = i12;
        if (this.f14153c == Strictness.STRICT) {
            throw O0("Invalid escaped character \"'\" in strict mode");
        }
        return c10;
    }

    private boolean J(char c10) throws MalformedJsonException {
        if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
            return false;
        }
        if (c10 != '#') {
            if (c10 == ',') {
                return false;
            }
            if (c10 != '/' && c10 != '=') {
                if (c10 == '{' || c10 == '}' || c10 == ':') {
                    return false;
                }
                if (c10 != ';') {
                    switch (c10) {
                        case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                        case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                            return false;
                        case R.styleable.AppCompatTheme_ratingBarStyle /* 92 */:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        e();
        return false;
    }

    private void J0(char c10) throws MalformedJsonException {
        char[] cArr = this.f14155h;
        do {
            int i10 = this.f14156i;
            int i11 = this.f14157j;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c11 = cArr[i10];
                if (c11 == c10) {
                    this.f14156i = i12;
                    return;
                }
                if (c11 == '\\') {
                    this.f14156i = i12;
                    H0();
                    i10 = this.f14156i;
                    i11 = this.f14157j;
                } else {
                    if (c11 == '\n') {
                        this.f14158k++;
                        this.f14159l = i12;
                    }
                    i10 = i12;
                }
            }
            this.f14156i = i10;
        } while (p(1));
        throw O0("Unterminated string");
    }

    private boolean K0(String str) {
        int length = str.length();
        while (true) {
            if (this.f14156i + length > this.f14157j && !p(length)) {
                return false;
            }
            char[] cArr = this.f14155h;
            int i10 = this.f14156i;
            if (cArr[i10] != '\n') {
                for (int i11 = 0; i11 < length; i11++) {
                    if (this.f14155h[this.f14156i + i11] == str.charAt(i11)) {
                    }
                }
                return true;
            }
            this.f14158k++;
            this.f14159l = i10 + 1;
            this.f14156i++;
        }
    }

    private void L0() {
        char c10;
        do {
            if (this.f14156i >= this.f14157j && !p(1)) {
                return;
            }
            char[] cArr = this.f14155h;
            int i10 = this.f14156i;
            int i11 = i10 + 1;
            this.f14156i = i11;
            c10 = cArr[i10];
            if (c10 == '\n') {
                this.f14158k++;
                this.f14159l = i11;
                return;
            }
        } while (c10 != '\r');
    }

    private void M0() throws MalformedJsonException {
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.f14156i;
                if (i11 + i10 < this.f14157j) {
                    char c10 = this.f14155h[i11 + i10];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                                                case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                                                    break;
                                                case R.styleable.AppCompatTheme_ratingBarStyle /* 92 */:
                                                    break;
                                                default:
                                                    i10++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        e();
                    }
                    this.f14156i += i10;
                    return;
                }
                this.f14156i = i11 + i10;
            }
        } while (p(1));
    }

    private MalformedJsonException O0(String str) throws MalformedJsonException {
        throw new MalformedJsonException(str + U() + "\nSee " + y.a("malformed-json"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IllegalStateException P0(String str) {
        return new IllegalStateException("Expected " + str + " but was " + w0() + U() + "\nSee " + y.a(w0() == JsonToken.NULL ? "adapter-not-null-safe" : "unexpected-json-structure"));
    }

    private void Q0(String str) throws MalformedJsonException {
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (str.charAt(i10) > 127) {
                throw O0("String contains non-ASCII characters: " + str);
            }
        }
    }

    private void e() throws MalformedJsonException {
        if (this.f14153c != Strictness.LENIENT) {
            throw O0("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    private void f() throws IOException {
        i0(true);
        int i10 = this.f14156i;
        this.f14156i = i10 - 1;
        if (i10 + 4 <= this.f14157j || p(5)) {
            int i11 = this.f14156i;
            char[] cArr = this.f14155h;
            if (cArr[i11] == ')' && cArr[i11 + 1] == ']' && cArr[i11 + 2] == '}' && cArr[i11 + 3] == '\'' && cArr[i11 + 4] == '\n') {
                this.f14156i = i11 + 5;
            }
        }
    }

    private int i0(boolean z10) throws IOException {
        char[] cArr = this.f14155h;
        int i10 = this.f14156i;
        int i11 = this.f14157j;
        while (true) {
            if (i10 == i11) {
                this.f14156i = i10;
                if (!p(1)) {
                    if (!z10) {
                        return -1;
                    }
                    throw new EOFException("End of input" + U());
                }
                i10 = this.f14156i;
                i11 = this.f14157j;
            }
            int i12 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == '\n') {
                this.f14158k++;
                this.f14159l = i12;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 == '/') {
                    this.f14156i = i12;
                    if (i12 == i11) {
                        this.f14156i = i10;
                        boolean zP = p(2);
                        this.f14156i++;
                        if (!zP) {
                        }
                        return c10;
                    }
                    e();
                    int i13 = this.f14156i;
                    char c11 = cArr[i13];
                    if (c11 == '*') {
                        this.f14156i = i13 + 1;
                        if (!K0("*/")) {
                            throw O0("Unterminated comment");
                        }
                        i10 = this.f14156i + 2;
                        i11 = this.f14157j;
                    } else {
                        if (c11 != '/') {
                            return c10;
                        }
                        this.f14156i = i13 + 1;
                        L0();
                        i10 = this.f14156i;
                        i11 = this.f14157j;
                    }
                } else {
                    if (c10 != '#') {
                        this.f14156i = i12;
                        return c10;
                    }
                    this.f14156i = i12;
                    e();
                    L0();
                    i10 = this.f14156i;
                    i11 = this.f14157j;
                }
            }
            i10 = i12;
        }
    }

    private boolean p(int i10) throws IOException {
        int i11;
        int i12;
        char[] cArr = this.f14155h;
        int i13 = this.f14159l;
        int i14 = this.f14156i;
        this.f14159l = i13 - i14;
        int i15 = this.f14157j;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f14157j = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f14157j = 0;
        }
        this.f14156i = 0;
        do {
            Reader reader = this.f14152a;
            int i17 = this.f14157j;
            int i18 = reader.read(cArr, i17, cArr.length - i17);
            if (i18 == -1) {
                return false;
            }
            i11 = this.f14157j + i18;
            this.f14157j = i11;
            if (this.f14158k == 0 && (i12 = this.f14159l) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f14156i++;
                this.f14159l = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    private String q0(char c10) throws MalformedJsonException {
        int i10;
        char[] cArr = this.f14155h;
        StringBuilder sb = null;
        do {
            int i11 = this.f14156i;
            int i12 = this.f14157j;
            while (true) {
                int i13 = i12;
                i10 = i11;
                while (true) {
                    if (i11 < i13) {
                        int i14 = i11 + 1;
                        char c11 = cArr[i11];
                        if (this.f14153c == Strictness.STRICT && c11 < ' ') {
                            throw O0("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                        }
                        if (c11 == c10) {
                            this.f14156i = i14;
                            int i15 = (i14 - i10) - 1;
                            if (sb == null) {
                                return new String(cArr, i10, i15);
                            }
                            sb.append(cArr, i10, i15);
                            return sb.toString();
                        }
                        if (c11 == '\\') {
                            this.f14156i = i14;
                            int i16 = i14 - i10;
                            int i17 = i16 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i16 * 2, 16));
                            }
                            sb.append(cArr, i10, i17);
                            sb.append(H0());
                            i11 = this.f14156i;
                            i12 = this.f14157j;
                        } else {
                            if (c11 == '\n') {
                                this.f14158k++;
                                this.f14159l = i14;
                            }
                            i11 = i14;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i11 - i10) * 2, 16));
            }
            sb.append(cArr, i10, i11 - i10);
            this.f14156i = i11;
        } while (p(1));
        throw O0("Unterminated string");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    private String u0() throws MalformedJsonException {
        String string;
        StringBuilder sb = null;
        int i10 = 0;
        while (true) {
            int i11 = 0;
            while (true) {
                int i12 = this.f14156i;
                if (i12 + i11 < this.f14157j) {
                    char c10 = this.f14155h[i12 + i11];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                                                case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                                                    break;
                                                case R.styleable.AppCompatTheme_ratingBarStyle /* 92 */:
                                                    break;
                                                default:
                                                    i11++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        e();
                    }
                    i10 = i11;
                } else if (i11 >= this.f14155h.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i11, 16));
                    }
                    sb.append(this.f14155h, this.f14156i, i11);
                    this.f14156i += i11;
                    if (!p(1)) {
                    }
                } else if (!p(i11 + 1)) {
                    i10 = i11;
                }
                if (sb == null) {
                    string = new String(this.f14155h, this.f14156i, i10);
                } else {
                    sb.append(this.f14155h, this.f14156i, i10);
                    string = sb.toString();
                }
                this.f14156i += i10;
                return string;
            }
        }
    }

    private String x(boolean z10) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f14165r;
            if (i10 >= i11) {
                return sb.toString();
            }
            int i12 = this.f14164q[i10];
            switch (i12) {
                case 1:
                case 2:
                    int i13 = this.f14167t[i10];
                    if (z10 && i13 > 0 && i10 == i11 - 1) {
                        i13--;
                    }
                    sb.append('[');
                    sb.append(i13);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.f14166s[i10];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError("Unknown scope value: " + i12);
            }
            i10++;
        }
    }

    private int y0() {
        String str;
        String str2;
        int i10;
        char c10 = this.f14155h[this.f14156i];
        if (c10 == 't' || c10 == 'T') {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (c10 == 'f' || c10 == 'F') {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (c10 != 'n' && c10 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        boolean z10 = this.f14153c != Strictness.STRICT;
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (this.f14156i + i11 >= this.f14157j && !p(i11 + 1)) {
                return 0;
            }
            char c11 = this.f14155h[this.f14156i + i11];
            if (c11 != str.charAt(i11) && (!z10 || c11 != str2.charAt(i11))) {
                return 0;
            }
        }
        if ((this.f14156i + length < this.f14157j || p(length + 1)) && J(this.f14155h[this.f14156i + length])) {
            return 0;
        }
        this.f14156i += length;
        this.f14160m = i10;
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:85:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00da  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e1  */
    private int z0() {
        char c10;
        int i10;
        char[] cArr = this.f14155h;
        int i11 = this.f14156i;
        int i12 = this.f14157j;
        int i13 = 0;
        int i14 = 0;
        char c11 = 0;
        boolean z10 = false;
        int i15 = 1;
        long j10 = 0;
        while (true) {
            char c12 = 2;
            if (i11 + i14 != i12) {
                c10 = cArr[i11 + i14];
                i10 = i13;
                if (c10 != '+') {
                    if (c10 != 'E' || c10 == 'e') {
                        if (c11 == 2 && c11 != 4) {
                            return i10;
                        }
                        c11 = 5;
                    } else if (c10 == '-') {
                        c12 = 6;
                        if (c11 == 0) {
                            c11 = 1;
                            z10 = true;
                        } else if (c11 != 5) {
                            return i10;
                        }
                    } else if (c10 != '.') {
                        if (c10 < '0' || c10 > '9') {
                            if (!J(c10)) {
                                break;
                            }
                            return i10;
                        }
                        if (c11 == 1 || c11 == 0) {
                            j10 = -(c10 - '0');
                        } else if (c11 == 2) {
                            if (j10 == 0) {
                                return i10;
                            }
                            long j11 = (10 * j10) - ((long) (c10 - '0'));
                            i15 &= (j10 > -922337203685477580L || (j10 == -922337203685477580L && j11 < j10)) ? 1 : i10;
                            j10 = j11;
                        } else if (c11 == 3) {
                            c11 = 4;
                        } else if (c11 == 5 || c11 == 6) {
                            c11 = 7;
                        }
                    } else {
                        if (c11 != 2) {
                            return i10;
                        }
                        c11 = 3;
                    }
                    i14++;
                    i13 = i10;
                } else {
                    c12 = 6;
                    if (c11 != 5) {
                        return i10;
                    }
                }
                c11 = c12;
                i14++;
                i13 = i10;
            } else {
                if (i14 == cArr.length) {
                    return i13;
                }
                if (!p(i14 + 1)) {
                    i10 = i13;
                    break;
                }
                i11 = this.f14156i;
                i12 = this.f14157j;
                c10 = cArr[i11 + i14];
                i10 = i13;
                if (c10 != '+') {
                    if (c10 != 'E') {
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    } else {
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    }
                    i14++;
                    i13 = i10;
                } else {
                    c12 = 6;
                    if (c11 != 5) {
                        return i10;
                    }
                }
                c11 = c12;
                i14++;
                i13 = i10;
            }
        }
        if (c11 == 2 && i15 != 0 && ((j10 != Long.MIN_VALUE || z10) && (j10 != 0 || !z10))) {
            if (!z10) {
                j10 = -j10;
            }
            this.f14161n = j10;
            this.f14156i += i14;
            this.f14160m = 15;
            return 15;
        }
        if (c11 != 2 && c11 != 4 && c11 != 7) {
            return i10;
        }
        this.f14162o = i14;
        this.f14160m = 16;
        return 16;
    }

    public boolean E() throws IOException {
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        return (iK == 2 || iK == 4 || iK == 17) ? false : true;
    }

    public final boolean F() {
        return this.f14153c == Strictness.LENIENT;
    }

    public final void I0(Strictness strictness) {
        Objects.requireNonNull(strictness);
        this.f14153c = strictness;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void N0() throws IOException {
        int i10 = 0;
        do {
            int iK = this.f14160m;
            if (iK == 0) {
                iK = k();
            }
            switch (iK) {
                case 1:
                    G0(3);
                    i10++;
                    this.f14160m = 0;
                    break;
                case 2:
                    if (i10 == 0) {
                        this.f14166s[this.f14165r - 1] = null;
                    }
                    this.f14165r--;
                    i10--;
                    this.f14160m = 0;
                    break;
                case 3:
                    G0(1);
                    i10++;
                    this.f14160m = 0;
                    break;
                case 4:
                    this.f14165r--;
                    i10--;
                    this.f14160m = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f14160m = 0;
                    break;
                case 8:
                    J0('\'');
                    this.f14160m = 0;
                    break;
                case 9:
                    J0('\"');
                    this.f14160m = 0;
                    break;
                case 10:
                    M0();
                    this.f14160m = 0;
                    break;
                case 12:
                    J0('\'');
                    if (i10 == 0) {
                        this.f14166s[this.f14165r - 1] = "<skipped>";
                    }
                    this.f14160m = 0;
                    break;
                case 13:
                    J0('\"');
                    if (i10 == 0) {
                        this.f14166s[this.f14165r - 1] = "<skipped>";
                    }
                    this.f14160m = 0;
                    break;
                case 14:
                    M0();
                    if (i10 == 0) {
                        this.f14166s[this.f14165r - 1] = "<skipped>";
                    }
                    this.f14160m = 0;
                    break;
                case 16:
                    this.f14156i += this.f14162o;
                    this.f14160m = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i10 > 0);
        int[] iArr = this.f14167t;
        int i11 = this.f14165r - 1;
        iArr[i11] = iArr[i11] + 1;
    }

    String U() {
        return " at line " + (this.f14158k + 1) + " column " + ((this.f14156i - this.f14159l) + 1) + " path " + n0();
    }

    public boolean V() throws IOException {
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 5) {
            this.f14160m = 0;
            int[] iArr = this.f14167t;
            int i10 = this.f14165r - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iK != 6) {
            throw P0("a boolean");
        }
        this.f14160m = 0;
        int[] iArr2 = this.f14167t;
        int i11 = this.f14165r - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return false;
    }

    public double Z() throws IOException {
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            this.f14160m = 0;
            int[] iArr = this.f14167t;
            int i10 = this.f14165r - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f14161n;
        }
        if (iK == 16) {
            this.f14163p = new String(this.f14155h, this.f14156i, this.f14162o);
            this.f14156i += this.f14162o;
        } else if (iK == 8 || iK == 9) {
            this.f14163p = q0(iK == 8 ? '\'' : '\"');
        } else if (iK == 10) {
            this.f14163p = u0();
        } else if (iK != 11) {
            throw P0("a double");
        }
        this.f14160m = 11;
        double d10 = Double.parseDouble(this.f14163p);
        if (this.f14153c != Strictness.LENIENT && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw O0("JSON forbids NaN and infinities: " + d10);
        }
        this.f14163p = null;
        this.f14160m = 0;
        int[] iArr2 = this.f14167t;
        int i11 = this.f14165r - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return d10;
    }

    public void b() throws IOException {
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 3) {
            throw P0("BEGIN_ARRAY");
        }
        G0(1);
        this.f14167t[this.f14165r - 1] = 0;
        this.f14160m = 0;
    }

    public int c0() throws IOException {
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            long j10 = this.f14161n;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f14160m = 0;
                int[] iArr = this.f14167t;
                int i11 = this.f14165r - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new NumberFormatException("Expected an int but was " + this.f14161n + U());
        }
        if (iK == 16) {
            this.f14163p = new String(this.f14155h, this.f14156i, this.f14162o);
            this.f14156i += this.f14162o;
        } else {
            if (iK != 8 && iK != 9 && iK != 10) {
                throw P0("an int");
            }
            if (iK == 10) {
                this.f14163p = u0();
            } else {
                this.f14163p = q0(iK == 8 ? '\'' : '\"');
            }
            Q0(this.f14163p);
            try {
                int i12 = Integer.parseInt(this.f14163p);
                this.f14160m = 0;
                int[] iArr2 = this.f14167t;
                int i13 = this.f14165r - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        }
        this.f14160m = 11;
        double d10 = Double.parseDouble(this.f14163p);
        int i14 = (int) d10;
        if (i14 != d10) {
            throw new NumberFormatException("Expected an int but was " + this.f14163p + U());
        }
        this.f14163p = null;
        this.f14160m = 0;
        int[] iArr3 = this.f14167t;
        int i15 = this.f14165r - 1;
        iArr3[i15] = iArr3[i15] + 1;
        return i14;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f14160m = 0;
        this.f14164q[0] = 8;
        this.f14165r = 1;
        this.f14152a.close();
    }

    public void d() throws IOException {
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 1) {
            throw P0("BEGIN_OBJECT");
        }
        G0(3);
        this.f14160m = 0;
    }

    public long d0() throws IOException {
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            this.f14160m = 0;
            int[] iArr = this.f14167t;
            int i10 = this.f14165r - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f14161n;
        }
        if (iK == 16) {
            this.f14163p = new String(this.f14155h, this.f14156i, this.f14162o);
            this.f14156i += this.f14162o;
        } else {
            if (iK != 8 && iK != 9 && iK != 10) {
                throw P0("a long");
            }
            if (iK == 10) {
                this.f14163p = u0();
            } else {
                this.f14163p = q0(iK == 8 ? '\'' : '\"');
            }
            Q0(this.f14163p);
            try {
                long j10 = Long.parseLong(this.f14163p);
                this.f14160m = 0;
                int[] iArr2 = this.f14167t;
                int i11 = this.f14165r - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return j10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f14160m = 11;
        double d10 = Double.parseDouble(this.f14163p);
        long j11 = (long) d10;
        if (j11 != d10) {
            throw new NumberFormatException("Expected a long but was " + this.f14163p + U());
        }
        this.f14163p = null;
        this.f14160m = 0;
        int[] iArr3 = this.f14167t;
        int i12 = this.f14165r - 1;
        iArr3[i12] = iArr3[i12] + 1;
        return j11;
    }

    public String f0() throws IOException {
        String strQ0;
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 14) {
            strQ0 = u0();
        } else if (iK == 12) {
            strQ0 = q0('\'');
        } else {
            if (iK != 13) {
                throw P0("a name");
            }
            strQ0 = q0('\"');
        }
        this.f14160m = 0;
        this.f14166s[this.f14165r - 1] = strQ0;
        return strQ0;
    }

    public void j0() throws IOException {
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 7) {
            throw P0("null");
        }
        this.f14160m = 0;
        int[] iArr = this.f14167t;
        int i10 = this.f14165r - 1;
        iArr[i10] = iArr[i10] + 1;
    }

    int k() throws IOException {
        int iI0;
        int[] iArr = this.f14164q;
        int i10 = this.f14165r;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iI1 = i0(true);
            if (iI1 != 44) {
                if (iI1 != 59) {
                    if (iI1 != 93) {
                        throw O0("Unterminated array");
                    }
                    this.f14160m = 4;
                    return 4;
                }
                e();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5 && (iI0 = i0(true)) != 44) {
                    if (iI0 != 59) {
                        if (iI0 != 125) {
                            throw O0("Unterminated object");
                        }
                        this.f14160m = 2;
                        return 2;
                    }
                    e();
                }
                int iI2 = i0(true);
                if (iI2 == 34) {
                    this.f14160m = 13;
                    return 13;
                }
                if (iI2 == 39) {
                    e();
                    this.f14160m = 12;
                    return 12;
                }
                if (iI2 == 125) {
                    if (i11 == 5) {
                        throw O0("Expected name");
                    }
                    this.f14160m = 2;
                    return 2;
                }
                e();
                this.f14156i--;
                if (!J((char) iI2)) {
                    throw O0("Expected name");
                }
                this.f14160m = 14;
                return 14;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iI3 = i0(true);
                if (iI3 != 58) {
                    if (iI3 != 61) {
                        throw O0("Expected ':'");
                    }
                    e();
                    if (this.f14156i < this.f14157j || p(1)) {
                        char[] cArr = this.f14155h;
                        int i12 = this.f14156i;
                        if (cArr[i12] == '>') {
                            this.f14156i = i12 + 1;
                        }
                    }
                }
            } else if (i11 == 6) {
                if (this.f14153c == Strictness.LENIENT) {
                    f();
                }
                this.f14164q[this.f14165r - 1] = 7;
            } else if (i11 == 7) {
                if (i0(false) == -1) {
                    this.f14160m = 17;
                    return 17;
                }
                e();
                this.f14156i--;
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iI4 = i0(true);
        if (iI4 == 34) {
            this.f14160m = 9;
            return 9;
        }
        if (iI4 == 39) {
            e();
            this.f14160m = 8;
            return 8;
        }
        if (iI4 != 44 && iI4 != 59) {
            if (iI4 == 91) {
                this.f14160m = 3;
                return 3;
            }
            if (iI4 != 93) {
                if (iI4 == 123) {
                    this.f14160m = 1;
                    return 1;
                }
                this.f14156i--;
                int iY0 = y0();
                if (iY0 != 0) {
                    return iY0;
                }
                int iZ0 = z0();
                if (iZ0 != 0) {
                    return iZ0;
                }
                if (!J(this.f14155h[this.f14156i])) {
                    throw O0("Expected value");
                }
                e();
                this.f14160m = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f14160m = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw O0("Unexpected value");
        }
        e();
        this.f14156i--;
        this.f14160m = 7;
        return 7;
    }

    public void n() throws IOException {
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 4) {
            throw P0("END_ARRAY");
        }
        int i10 = this.f14165r;
        this.f14165r = i10 - 1;
        int[] iArr = this.f14167t;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f14160m = 0;
    }

    public String n0() {
        return x(false);
    }

    public void o() throws IOException {
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 2) {
            throw P0("END_OBJECT");
        }
        int i10 = this.f14165r;
        int i11 = i10 - 1;
        this.f14165r = i11;
        this.f14166s[i11] = null;
        int[] iArr = this.f14167t;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f14160m = 0;
    }

    public String s0() throws IOException {
        String str;
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 10) {
            str = u0();
        } else if (iK == 8) {
            str = q0('\'');
        } else if (iK == 9) {
            str = q0('\"');
        } else if (iK == 11) {
            str = this.f14163p;
            this.f14163p = null;
        } else if (iK == 15) {
            str = Long.toString(this.f14161n);
        } else {
            if (iK != 16) {
                throw P0("a string");
            }
            str = new String(this.f14155h, this.f14156i, this.f14162o);
            this.f14156i += this.f14162o;
        }
        this.f14160m = 0;
        int[] iArr = this.f14167t;
        int i10 = this.f14165r - 1;
        iArr[i10] = iArr[i10] + 1;
        return str;
    }

    public String toString() {
        return getClass().getSimpleName() + U();
    }

    public JsonToken w0() throws IOException {
        int iK = this.f14160m;
        if (iK == 0) {
            iK = k();
        }
        switch (iK) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public String y() {
        return x(true);
    }

    public final Strictness z() {
        return this.f14153c;
    }
}
