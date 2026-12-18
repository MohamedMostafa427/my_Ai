package okio;

import com.google.firebase.messaging.Constants;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.collections.e;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import w9.c;
import w9.z;
import x9.b;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class ByteString implements Serializable, Comparable<ByteString> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f16535e = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ByteString f16536h = new ByteString(new byte[0]);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient int f16537a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient String f16538c;
    private final byte[] data;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        public static /* synthetic */ ByteString e(a aVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = w9.a.c();
            }
            return aVar.d(bArr, i10, i11);
        }

        public final ByteString a(String str) {
            j.f(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) ((b.e(str.charAt(i11)) << 4) + b.e(str.charAt(i11 + 1)));
            }
            return new ByteString(bArr);
        }

        public final ByteString b(String str, Charset charset) {
            j.f(str, "<this>");
            j.f(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            j.e(bytes, "this as java.lang.String).getBytes(charset)");
            return new ByteString(bytes);
        }

        public final ByteString c(String str) {
            j.f(str, "<this>");
            ByteString byteString = new ByteString(z.a(str));
            byteString.r(str);
            return byteString;
        }

        public final ByteString d(byte[] bArr, int i10, int i11) {
            j.f(bArr, "<this>");
            int iE = w9.a.e(bArr, i11);
            w9.a.b(bArr.length, i10, iE);
            return new ByteString(e.o(bArr, i10, iE + i10));
        }

        public final ByteString f(InputStream inputStream, int i10) throws IOException {
            j.f(inputStream, "<this>");
            if (i10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + i10).toString());
            }
            byte[] bArr = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = inputStream.read(bArr, i11, i10 - i11);
                if (i12 == -1) {
                    throw new EOFException();
                }
                i11 += i12;
            }
            return new ByteString(bArr);
        }

        private a() {
        }
    }

    public ByteString(byte[] data) {
        j.f(data, "data");
        this.data = data;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException {
        ByteString byteStringF = f16535e.f(objectInputStream, objectInputStream.readInt());
        Field declaredField = ByteString.class.getDeclaredField(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        declaredField.setAccessible(true);
        declaredField.set(this, byteStringF.data);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    public String a() {
        return okio.a.b(g(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(ByteString other) {
        j.f(other, "other");
        int iT = t();
        int iT2 = other.t();
        int iMin = Math.min(iT, iT2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iD = d(i10) & 255;
            int iD2 = other.d(i10) & 255;
            if (iD != iD2) {
                return iD < iD2 ? -1 : 1;
            }
        }
        if (iT == iT2) {
            return 0;
        }
        return iT < iT2 ? -1 : 1;
    }

    public ByteString c(String algorithm) throws NoSuchAlgorithmException {
        j.f(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.data, 0, t());
        byte[] bArrDigest = messageDigest.digest();
        j.c(bArrDigest);
        return new ByteString(bArrDigest);
    }

    public final byte d(int i10) {
        return m(i10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.t() == g().length && byteString.o(0, g(), 0, g().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte[] g() {
        return this.data;
    }

    public final int h() {
        return this.f16537a;
    }

    public int hashCode() {
        int iH = h();
        if (iH != 0) {
            return iH;
        }
        int iHashCode = Arrays.hashCode(g());
        q(iHashCode);
        return iHashCode;
    }

    public int i() {
        return g().length;
    }

    public final String j() {
        return this.f16538c;
    }

    public String k() {
        char[] cArr = new char[g().length * 2];
        int i10 = 0;
        for (byte b10 : g()) {
            int i11 = i10 + 1;
            cArr[i10] = b.f()[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = b.f()[b10 & 15];
        }
        return kotlin.text.f.u(cArr);
    }

    public byte[] l() {
        return g();
    }

    public byte m(int i10) {
        return g()[i10];
    }

    public boolean n(int i10, ByteString other, int i11, int i12) {
        j.f(other, "other");
        return other.o(i11, g(), i10, i12);
    }

    public boolean o(int i10, byte[] other, int i11, int i12) {
        j.f(other, "other");
        return i10 >= 0 && i10 <= g().length - i12 && i11 >= 0 && i11 <= other.length - i12 && w9.a.a(g(), i10, other, i11, i12);
    }

    public final void q(int i10) {
        this.f16537a = i10;
    }

    public final void r(String str) {
        this.f16538c = str;
    }

    public final ByteString s() {
        return c("SHA-256");
    }

    public final int t() {
        return i();
    }

    public String toString() {
        if (g().length == 0) {
            return "[size=0]";
        }
        int iC = b.c(g(), 64);
        if (iC != -1) {
            String strW = w();
            String strSubstring = strW.substring(0, iC);
            j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strH = kotlin.text.f.H(kotlin.text.f.H(kotlin.text.f.H(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iC >= strW.length()) {
                return "[text=" + strH + ']';
            }
            return "[size=" + g().length + " text=" + strH + "…]";
        }
        if (g().length <= 64) {
            return "[hex=" + k() + ']';
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[size=");
        sb.append(g().length);
        sb.append(" hex=");
        int iD = w9.a.d(this, 64);
        if (iD <= g().length) {
            if (iD < 0) {
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            sb.append((iD == g().length ? this : new ByteString(e.o(g(), 0, iD))).k());
            sb.append("…]");
            return sb.toString();
        }
        throw new IllegalArgumentException(("endIndex > length(" + g().length + ')').toString());
    }

    public final boolean u(ByteString prefix) {
        j.f(prefix, "prefix");
        return n(0, prefix, 0, prefix.t());
    }

    public ByteString v() {
        for (int i10 = 0; i10 < g().length; i10++) {
            byte b10 = g()[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] bArrG = g();
                byte[] bArrCopyOf = Arrays.copyOf(bArrG, bArrG.length);
                j.e(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return this;
    }

    public String w() {
        String strJ = j();
        if (strJ != null) {
            return strJ;
        }
        String strB = z.b(l());
        r(strB);
        return strB;
    }

    public void x(c buffer, int i10, int i11) {
        j.f(buffer, "buffer");
        b.d(this, buffer, i10, i11);
    }
}
