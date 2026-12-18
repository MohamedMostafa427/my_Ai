package w9;

import com.google.firebase.perf.util.Constants;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f18040a = new c.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f18041b = -1234567890;

    public static final boolean a(byte[] a10, int i10, byte[] b10, int i11, int i12) {
        kotlin.jvm.internal.j.f(a10, "a");
        kotlin.jvm.internal.j.f(b10, "b");
        for (int i13 = 0; i13 < i12; i13++) {
            if (a10[i13 + i10] != b10[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException("size=" + j10 + " offset=" + j11 + " byteCount=" + j12);
        }
    }

    public static final int c() {
        return f18041b;
    }

    public static final int d(ByteString byteString, int i10) {
        kotlin.jvm.internal.j.f(byteString, "<this>");
        return i10 == f18041b ? byteString.t() : i10;
    }

    public static final int e(byte[] bArr, int i10) {
        kotlin.jvm.internal.j.f(bArr, "<this>");
        return i10 == f18041b ? bArr.length : i10;
    }

    public static final int f(int i10) {
        return ((i10 & Constants.MAX_HOST_LENGTH) << 24) | (((-16777216) & i10) >>> 24) | ((16711680 & i10) >>> 8) | ((65280 & i10) << 8);
    }

    public static final short g(short s10) {
        return (short) (((s10 & 255) << 8) | ((65280 & s10) >>> 8));
    }

    public static final String h(byte b10) {
        return kotlin.text.f.u(new char[]{x9.b.f()[(b10 >> 4) & 15], x9.b.f()[b10 & 15]});
    }

    public static final String i(int i10) {
        if (i10 == 0) {
            return "0";
        }
        int i11 = 0;
        char[] cArr = {x9.b.f()[(i10 >> 28) & 15], x9.b.f()[(i10 >> 24) & 15], x9.b.f()[(i10 >> 20) & 15], x9.b.f()[(i10 >> 16) & 15], x9.b.f()[(i10 >> 12) & 15], x9.b.f()[(i10 >> 8) & 15], x9.b.f()[(i10 >> 4) & 15], x9.b.f()[i10 & 15]};
        while (i11 < 8 && cArr[i11] == '0') {
            i11++;
        }
        return kotlin.text.f.v(cArr, i11, 8);
    }
}
