package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.perf.util.Constants;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static SimpleDateFormat T;
    private static SimpleDateFormat U;
    private static final d[] Y;
    private static final d[] Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final d[] f3466a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final d[] f3467b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final d[] f3468c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final d f3469d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final d[] f3470e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final d[] f3471f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final d[] f3472g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final d[] f3473h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    static final d[][] f3474i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final d[] f3475j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final HashMap[] f3476k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final HashMap[] f3477l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final HashSet f3478m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final HashMap f3479n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    static final Charset f3480o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    static final byte[] f3481p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final byte[] f3482q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final Pattern f3483r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final Pattern f3484s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final Pattern f3485t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Pattern f3487u0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileDescriptor f3494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f3495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap[] f3498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set f3499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteOrder f3500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3505m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f3506n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3507o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3508p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3509q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3510r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3511s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f3512t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final boolean f3486u = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final List f3488v = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final List f3489w = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f3490x = {8, 8, 8};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f3491y = {4};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f3492z = {8};
    static final byte[] A = {-1, -40, -1};
    private static final byte[] B = {102, 116, 121, 112};
    private static final byte[] C = {109, 105, 102, 49};
    private static final byte[] D = {104, 101, 105, 99};
    private static final byte[] E = {79, 76, 89, 77, 80, 0};
    private static final byte[] F = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] G = {-119, 80, 78, 71, 13, 10, 26, 10};
    private static final byte[] H = {101, 88, 73, 102};
    private static final byte[] I = {73, 72, 68, 82};
    private static final byte[] J = {73, 69, 78, 68};
    private static final byte[] K = {82, 73, 70, 70};
    private static final byte[] L = {87, 69, 66, 80};
    private static final byte[] M = {69, 88, 73, 70};
    private static final byte[] N = {-99, 1, 42};
    private static final byte[] O = "VP8X".getBytes(Charset.defaultCharset());
    private static final byte[] P = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] Q = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] R = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] S = "ANMF".getBytes(Charset.defaultCharset());
    static final String[] V = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    static final int[] W = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] X = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final ByteOrder f3516i = ByteOrder.LITTLE_ENDIAN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final ByteOrder f3517j = ByteOrder.BIG_ENDIAN;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DataInputStream f3518a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ByteOrder f3519c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f3520e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private byte[] f3521h;

        b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        }

        public int a() {
            return this.f3520e;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f3518a.available();
        }

        public long b() {
            return ((long) readInt()) & 4294967295L;
        }

        public void d(ByteOrder byteOrder) {
            this.f3519c = byteOrder;
        }

        public void e(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i10 - i11;
                int iSkip = (int) this.f3518a.skip(i12);
                if (iSkip <= 0) {
                    if (this.f3521h == null) {
                        this.f3521h = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
                    }
                    iSkip = this.f3518a.read(this.f3521h, 0, Math.min(UserMetadata.MAX_INTERNAL_KEY_SIZE, i12));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i10 + " bytes.");
                    }
                }
                i11 += iSkip;
            }
            this.f3520e += i11;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() {
            this.f3520e++;
            return this.f3518a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f3520e++;
            return this.f3518a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f3520e++;
            int i10 = this.f3518a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f3520e += 2;
            return this.f3518a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.f3520e += i11;
            this.f3518a.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f3520e += 4;
            int i10 = this.f3518a.read();
            int i11 = this.f3518a.read();
            int i12 = this.f3518a.read();
            int i13 = this.f3518a.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f3519c;
            if (byteOrder == f3516i) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == f3517j) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f3519c);
        }

        @Override // java.io.DataInput
        public String readLine() {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f3520e += 8;
            int i10 = this.f3518a.read();
            int i11 = this.f3518a.read();
            int i12 = this.f3518a.read();
            int i13 = this.f3518a.read();
            int i14 = this.f3518a.read();
            int i15 = this.f3518a.read();
            int i16 = this.f3518a.read();
            int i17 = this.f3518a.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f3519c;
            if (byteOrder == f3516i) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == f3517j) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.f3519c);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f3520e += 2;
            int i10 = this.f3518a.read();
            int i11 = this.f3518a.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f3519c;
            if (byteOrder == f3516i) {
                return (short) ((i11 << 8) + i10);
            }
            if (byteOrder == f3517j) {
                return (short) ((i10 << 8) + i11);
            }
            throw new IOException("Invalid byte order: " + this.f3519c);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f3520e += 2;
            return this.f3518a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f3520e++;
            return this.f3518a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f3520e += 2;
            int i10 = this.f3518a.read();
            int i11 = this.f3518a.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f3519c;
            if (byteOrder == f3516i) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == f3517j) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f3519c);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i10) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            this.f3519c = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f3518a = dataInputStream;
            dataInputStream.mark(0);
            this.f3520e = 0;
            this.f3519c = byteOrder;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f3518a.read(bArr, i10, i11);
            this.f3520e += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f3520e += bArr.length;
            this.f3518a.readFully(bArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f3524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f3525d;

        c(int i10, int i11, byte[] bArr) {
            this(i10, i11, -1L, bArr);
        }

        public static c a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f3480o0);
            return new c(2, bytes.length, bytes);
        }

        public static c b(long j10, ByteOrder byteOrder) {
            return c(new long[]{j10}, byteOrder);
        }

        public static c c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.W[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j10 : jArr) {
                byteBufferWrap.putInt((int) j10);
            }
            return new c(4, jArr.length, byteBufferWrap.array());
        }

        public static c d(e eVar, ByteOrder byteOrder) {
            return e(new e[]{eVar}, byteOrder);
        }

        public static c e(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.W[5] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f3530a);
                byteBufferWrap.putInt((int) eVar.f3531b);
            }
            return new c(5, eVarArr.length, byteBufferWrap.array());
        }

        public static c f(int i10, ByteOrder byteOrder) {
            return g(new int[]{i10}, byteOrder);
        }

        public static c g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.W[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putShort((short) i10);
            }
            return new c(3, iArr.length, byteBufferWrap.array());
        }

        public double h(ByteOrder byteOrder) throws Throwable {
            Object objK = k(byteOrder);
            if (objK == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objK instanceof String) {
                return Double.parseDouble((String) objK);
            }
            if (objK instanceof long[]) {
                long[] jArr = (long[]) objK;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objK instanceof int[]) {
                int[] iArr = (int[]) objK;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objK instanceof double[]) {
                double[] dArr = (double[]) objK;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objK instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) objK;
            if (eVarArr.length == 1) {
                return eVarArr[0].a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int i(ByteOrder byteOrder) throws Throwable {
            Object objK = k(byteOrder);
            if (objK == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objK instanceof String) {
                return Integer.parseInt((String) objK);
            }
            if (objK instanceof long[]) {
                long[] jArr = (long[]) objK;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objK instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objK;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String j(ByteOrder byteOrder) throws Throwable {
            Object objK = k(byteOrder);
            if (objK == null) {
                return null;
            }
            if (objK instanceof String) {
                return (String) objK;
            }
            StringBuilder sb = new StringBuilder();
            int i10 = 0;
            if (objK instanceof long[]) {
                long[] jArr = (long[]) objK;
                while (i10 < jArr.length) {
                    sb.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objK instanceof int[]) {
                int[] iArr = (int[]) objK;
                while (i10 < iArr.length) {
                    sb.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objK instanceof double[]) {
                double[] dArr = (double[]) objK;
                while (i10 < dArr.length) {
                    sb.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objK instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objK;
            while (i10 < eVarArr.length) {
                sb.append(eVarArr[i10].f3530a);
                sb.append('/');
                sb.append(eVarArr[i10].f3531b);
                i10++;
                if (i10 != eVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        Object k(ByteOrder byteOrder) throws Throwable {
            b bVar;
            byte b10;
            byte b11;
            b bVar2 = null;
            try {
                bVar = new b(this.f3525d);
                try {
                    bVar.d(byteOrder);
                    int length = 0;
                    switch (this.f3522a) {
                        case 1:
                        case 6:
                            byte[] bArr = this.f3525d;
                            if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                                String str = new String(bArr, a.f3480o0);
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused) {
                                }
                                return str;
                            }
                            String str2 = new String(new char[]{(char) (b10 + 48)});
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused2) {
                            }
                            return str2;
                        case 2:
                        case 7:
                            if (this.f3523b >= a.X.length) {
                                int i10 = 0;
                                while (true) {
                                    byte[] bArr2 = a.X;
                                    if (i10 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (this.f3525d[i10] == bArr2[i10]) {
                                        i10++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < this.f3523b && (b11 = this.f3525d[length]) != 0) {
                                if (b11 >= 32) {
                                    sb.append((char) b11);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            String string = sb.toString();
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused3) {
                            }
                            return string;
                        case 3:
                            int[] iArr = new int[this.f3523b];
                            while (length < this.f3523b) {
                                iArr[length] = bVar.readUnsignedShort();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused4) {
                            }
                            return iArr;
                        case 4:
                            long[] jArr = new long[this.f3523b];
                            while (length < this.f3523b) {
                                jArr[length] = bVar.b();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused5) {
                            }
                            return jArr;
                        case 5:
                            e[] eVarArr = new e[this.f3523b];
                            while (length < this.f3523b) {
                                eVarArr[length] = new e(bVar.b(), bVar.b());
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused6) {
                            }
                            return eVarArr;
                        case 8:
                            int[] iArr2 = new int[this.f3523b];
                            while (length < this.f3523b) {
                                iArr2[length] = bVar.readShort();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused7) {
                            }
                            return iArr2;
                        case 9:
                            int[] iArr3 = new int[this.f3523b];
                            while (length < this.f3523b) {
                                iArr3[length] = bVar.readInt();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused8) {
                            }
                            return iArr3;
                        case 10:
                            e[] eVarArr2 = new e[this.f3523b];
                            while (length < this.f3523b) {
                                eVarArr2[length] = new e(bVar.readInt(), bVar.readInt());
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused9) {
                            }
                            return eVarArr2;
                        case 11:
                            double[] dArr = new double[this.f3523b];
                            while (length < this.f3523b) {
                                dArr[length] = bVar.readFloat();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused10) {
                            }
                            return dArr;
                        case 12:
                            double[] dArr2 = new double[this.f3523b];
                            while (length < this.f3523b) {
                                dArr2[length] = bVar.readDouble();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused11) {
                            }
                            return dArr2;
                        default:
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused12) {
                            }
                            return null;
                    }
                } catch (IOException unused13) {
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (IOException unused14) {
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    bVar2 = bVar;
                    if (bVar2 != null) {
                        try {
                            bVar2.close();
                        } catch (IOException unused15) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused16) {
                bVar = null;
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public String toString() {
            return "(" + a.V[this.f3522a] + ", data length:" + this.f3525d.length + ")";
        }

        c(int i10, int i11, long j10, byte[] bArr) {
            this.f3522a = i10;
            this.f3523b = i11;
            this.f3524c = j10;
            this.f3525d = bArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f3530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f3531b;

        e(long j10, long j11) {
            if (j11 == 0) {
                this.f3530a = 0L;
                this.f3531b = 1L;
            } else {
                this.f3530a = j10;
                this.f3531b = j11;
            }
        }

        public double a() {
            return this.f3530a / this.f3531b;
        }

        public String toString() {
            return this.f3530a + "/" + this.f3531b;
        }
    }

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", Constants.MAX_HOST_LENGTH, 4), new d("ImageWidth", UserVerificationMethods.USER_VERIFY_HANDPRINT, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", Constants.FROZEN_FRAME_TIME, 1)};
        Y = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        Z = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        f3466a0 = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        f3467b0 = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", Constants.MAX_HOST_LENGTH, 4), new d("ThumbnailImageWidth", UserVerificationMethods.USER_VERIFY_HANDPRINT, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f3468c0 = dVarArr5;
        f3469d0 = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", UserVerificationMethods.USER_VERIFY_HANDPRINT, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        f3470e0 = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        f3471f0 = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        f3472g0 = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        f3473h0 = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        f3474i0 = dVarArr10;
        f3475j0 = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f3476k0 = new HashMap[dVarArr10.length];
        f3477l0 = new HashMap[dVarArr10.length];
        f3478m0 = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f3479n0 = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f3480o0 = charsetForName;
        f3481p0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f3482q0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        T = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        U = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            d[][] dVarArr11 = f3474i0;
            if (i10 >= dVarArr11.length) {
                HashMap map = f3479n0;
                d[] dVarArr12 = f3475j0;
                map.put(Integer.valueOf(dVarArr12[0].f3526a), 5);
                map.put(Integer.valueOf(dVarArr12[1].f3526a), 1);
                map.put(Integer.valueOf(dVarArr12[2].f3526a), 2);
                map.put(Integer.valueOf(dVarArr12[3].f3526a), 3);
                map.put(Integer.valueOf(dVarArr12[4].f3526a), 7);
                map.put(Integer.valueOf(dVarArr12[5].f3526a), 8);
                f3483r0 = Pattern.compile(".*[1-9].*");
                f3484s0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f3485t0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f3487u0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f3476k0[i10] = new HashMap();
            f3477l0[i10] = new HashMap();
            for (d dVar : dVarArr11[i10]) {
                f3476k0[i10].put(Integer.valueOf(dVar.f3526a), dVar);
                f3477l0[i10].put(dVar.f3527b, dVar);
            }
            i10++;
        }
    }

    public a(InputStream inputStream) {
        this(inputStream, 0);
    }

    private boolean A(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = K;
            if (i10 >= bArr2.length) {
                int i11 = 0;
                while (true) {
                    byte[] bArr3 = L;
                    if (i11 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[K.length + i11 + 4] != bArr3[i11]) {
                        return false;
                    }
                    i11++;
                }
            } else {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            }
        }
    }

    private void B(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i10 = 0; i10 < f3474i0.length; i10++) {
            try {
                try {
                    this.f3498f[i10] = new HashMap();
                } catch (IOException | UnsupportedOperationException unused) {
                    boolean z10 = f3486u;
                    a();
                    if (z10) {
                        D();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                a();
                if (f3486u) {
                    D();
                }
                throw th;
            }
        }
        if (!this.f3497e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f3496d = g(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (K(this.f3496d)) {
            f fVar = new f(inputStream);
            if (this.f3497e) {
                m(fVar);
            } else {
                int i11 = this.f3496d;
                if (i11 == 12) {
                    e(fVar);
                } else if (i11 == 7) {
                    h(fVar);
                } else if (i11 == 10) {
                    l(fVar);
                } else {
                    k(fVar);
                }
            }
            fVar.f(this.f3508p);
            J(fVar);
        } else {
            b bVar = new b(inputStream);
            int i12 = this.f3496d;
            if (i12 == 4) {
                f(bVar, 0, 0);
            } else if (i12 == 13) {
                i(bVar);
            } else if (i12 == 9) {
                j(bVar);
            } else if (i12 == 14) {
                n(bVar);
            }
        }
        a();
        if (f3486u) {
            D();
        }
    }

    private void C(b bVar) throws IOException {
        ByteOrder byteOrderE = E(bVar);
        this.f3500h = byteOrderE;
        bVar.d(byteOrderE);
        int unsignedShort = bVar.readUnsignedShort();
        int i10 = this.f3496d;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i11 = bVar.readInt();
        if (i11 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i11);
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            bVar.e(i12);
        }
    }

    private void D() throws Throwable {
        for (int i10 = 0; i10 < this.f3498f.length; i10++) {
            this.f3498f[i10].size();
            for (Map.Entry entry : this.f3498f[i10].entrySet()) {
                c cVar = (c) entry.getValue();
                cVar.toString();
                cVar.j(this.f3500h);
            }
        }
    }

    private ByteOrder E(b bVar) throws IOException {
        short s10 = bVar.readShort();
        if (s10 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    private void F(byte[] bArr, int i10) throws IOException {
        f fVar = new f(bArr);
        C(fVar);
        G(fVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:71:0x015d  */
    private void G(f fVar, int i10) throws IOException {
        int i11;
        long j10;
        boolean z10;
        int unsignedShort;
        long jB;
        this.f3499g.add(Integer.valueOf(fVar.f3520e));
        short s10 = fVar.readShort();
        if (s10 <= 0) {
            return;
        }
        short s11 = 0;
        while (s11 < s10) {
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i12 = fVar.readInt();
            long jA = ((long) fVar.a()) + 4;
            d dVar = (d) f3476k0[i10].get(Integer.valueOf(unsignedShort2));
            boolean z11 = f3486u;
            if (z11) {
                i11 = 4;
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i10), Integer.valueOf(unsignedShort2), dVar != null ? dVar.f3527b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i12));
            } else {
                i11 = 4;
            }
            if (dVar != null && unsignedShort3 > 0) {
                int[] iArr = W;
                if (unsignedShort3 >= iArr.length) {
                    j10 = 0;
                } else if (dVar.a(unsignedShort3)) {
                    if (unsignedShort3 == 7) {
                        unsignedShort3 = dVar.f3528c;
                    }
                    j10 = ((long) i12) * ((long) iArr[unsignedShort3]);
                    z10 = j10 >= 0 && j10 <= 2147483647L;
                } else {
                    if (z11) {
                        String str = V[unsignedShort3];
                    }
                    j10 = 0;
                }
            } else {
                j10 = 0;
            }
            if (z10) {
                if (j10 > 4) {
                    int i13 = fVar.readInt();
                    if (this.f3496d == 7) {
                        if ("MakerNote".equals(dVar.f3527b)) {
                            this.f3509q = i13;
                        } else if (i10 == 6 && "ThumbnailImage".equals(dVar.f3527b)) {
                            this.f3510r = i13;
                            this.f3511s = i12;
                            c cVarF = c.f(6, this.f3500h);
                            c cVarB = c.b(this.f3510r, this.f3500h);
                            c cVarB2 = c.b(this.f3511s, this.f3500h);
                            this.f3498f[i11].put("Compression", cVarF);
                            this.f3498f[i11].put("JPEGInterchangeFormat", cVarB);
                            this.f3498f[i11].put("JPEGInterchangeFormatLength", cVarB2);
                        }
                    }
                    fVar.f(i13);
                } else {
                    z11 = z11;
                    unsignedShort2 = unsignedShort2;
                }
                Integer num = (Integer) f3479n0.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i11) {
                            jB = fVar.b();
                        } else if (unsignedShort3 == 8) {
                            unsignedShort = fVar.readShort();
                        } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                            unsignedShort = fVar.readInt();
                        } else {
                            jB = -1;
                        }
                        if (z11) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(jB), dVar.f3527b);
                        }
                        if (jB > 0 && !this.f3499g.contains(Integer.valueOf((int) jB))) {
                            fVar.f(jB);
                            G(fVar, num.intValue());
                        }
                        fVar.f(jA);
                    } else {
                        unsignedShort = fVar.readUnsignedShort();
                    }
                    jB = unsignedShort;
                    if (z11) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(jB), dVar.f3527b);
                    }
                    if (jB > 0) {
                        fVar.f(jB);
                        G(fVar, num.intValue());
                    }
                    fVar.f(jA);
                } else {
                    int iA = fVar.a() + this.f3508p;
                    byte[] bArr = new byte[(int) j10];
                    fVar.readFully(bArr);
                    c cVar = new c(unsignedShort3, i12, iA, bArr);
                    this.f3498f[i10].put(dVar.f3527b, cVar);
                    if ("DNGVersion".equals(dVar.f3527b)) {
                        this.f3496d = 3;
                    }
                    if ((("Make".equals(dVar.f3527b) || "Model".equals(dVar.f3527b)) && cVar.j(this.f3500h).contains("PENTAX")) || ("Compression".equals(dVar.f3527b) && cVar.i(this.f3500h) == 65535)) {
                        this.f3496d = 8;
                    }
                    if (fVar.a() != jA) {
                        fVar.f(jA);
                    }
                }
            } else {
                fVar.f(jA);
                s11 = s11;
            }
            s11 = (short) (s11 + 1);
            s10 = s10;
        }
        int i14 = fVar.readInt();
        if (f3486u) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i14));
        }
        long j11 = i14;
        if (j11 <= 0 || this.f3499g.contains(Integer.valueOf(i14))) {
            return;
        }
        fVar.f(j11);
        if (this.f3498f[4].isEmpty()) {
            G(fVar, 4);
        } else if (this.f3498f[5].isEmpty()) {
            G(fVar, 5);
        }
    }

    private void H(int i10, String str, String str2) {
        if (this.f3498f[i10].isEmpty() || this.f3498f[i10].get(str) == null) {
            return;
        }
        HashMap map = this.f3498f[i10];
        map.put(str2, map.get(str));
        this.f3498f[i10].remove(str);
    }

    private void I(f fVar, int i10) throws Throwable {
        c cVar = (c) this.f3498f[i10].get("ImageLength");
        c cVar2 = (c) this.f3498f[i10].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            c cVar3 = (c) this.f3498f[i10].get("JPEGInterchangeFormat");
            c cVar4 = (c) this.f3498f[i10].get("JPEGInterchangeFormatLength");
            if (cVar3 == null || cVar4 == null) {
                return;
            }
            int i11 = cVar3.i(this.f3500h);
            int i12 = cVar3.i(this.f3500h);
            fVar.f(i11);
            byte[] bArr = new byte[i12];
            fVar.read(bArr);
            f(new b(bArr), i11, i10);
        }
    }

    private void J(b bVar) throws Throwable {
        HashMap map = this.f3498f[4];
        c cVar = (c) map.get("Compression");
        if (cVar == null) {
            this.f3507o = 6;
            o(bVar, map);
            return;
        }
        int i10 = cVar.i(this.f3500h);
        this.f3507o = i10;
        if (i10 != 1) {
            if (i10 == 6) {
                o(bVar, map);
                return;
            } else if (i10 != 7) {
                return;
            }
        }
        if (y(map)) {
            p(bVar, map);
        }
    }

    private static boolean K(int i10) {
        return (i10 == 4 || i10 == 9 || i10 == 13 || i10 == 14) ? false : true;
    }

    private void L(int i10, int i11) throws Throwable {
        if (this.f3498f[i10].isEmpty() || this.f3498f[i11].isEmpty()) {
            return;
        }
        c cVar = (c) this.f3498f[i10].get("ImageLength");
        c cVar2 = (c) this.f3498f[i10].get("ImageWidth");
        c cVar3 = (c) this.f3498f[i11].get("ImageLength");
        c cVar4 = (c) this.f3498f[i11].get("ImageWidth");
        if (cVar == null || cVar2 == null || cVar3 == null || cVar4 == null) {
            return;
        }
        int i12 = cVar.i(this.f3500h);
        int i13 = cVar2.i(this.f3500h);
        int i14 = cVar3.i(this.f3500h);
        int i15 = cVar4.i(this.f3500h);
        if (i12 >= i14 || i13 >= i15) {
            return;
        }
        HashMap[] mapArr = this.f3498f;
        HashMap map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    private void M(f fVar, int i10) throws Throwable {
        c cVarF;
        c cVarF2;
        c cVar = (c) this.f3498f[i10].get("DefaultCropSize");
        c cVar2 = (c) this.f3498f[i10].get("SensorTopBorder");
        c cVar3 = (c) this.f3498f[i10].get("SensorLeftBorder");
        c cVar4 = (c) this.f3498f[i10].get("SensorBottomBorder");
        c cVar5 = (c) this.f3498f[i10].get("SensorRightBorder");
        if (cVar != null) {
            if (cVar.f3522a == 5) {
                e[] eVarArr = (e[]) cVar.k(this.f3500h);
                if (eVarArr == null || eVarArr.length != 2) {
                    Arrays.toString(eVarArr);
                    return;
                } else {
                    cVarF = c.d(eVarArr[0], this.f3500h);
                    cVarF2 = c.d(eVarArr[1], this.f3500h);
                }
            } else {
                int[] iArr = (int[]) cVar.k(this.f3500h);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    cVarF = c.f(iArr[0], this.f3500h);
                    cVarF2 = c.f(iArr[1], this.f3500h);
                }
            }
            this.f3498f[i10].put("ImageWidth", cVarF);
            this.f3498f[i10].put("ImageLength", cVarF2);
            return;
        }
        if (cVar2 == null || cVar3 == null || cVar4 == null || cVar5 == null) {
            I(fVar, i10);
            return;
        }
        int i11 = cVar2.i(this.f3500h);
        int i12 = cVar4.i(this.f3500h);
        int i13 = cVar5.i(this.f3500h);
        int i14 = cVar3.i(this.f3500h);
        if (i12 <= i11 || i13 <= i14) {
            return;
        }
        c cVarF3 = c.f(i12 - i11, this.f3500h);
        c cVarF4 = c.f(i13 - i14, this.f3500h);
        this.f3498f[i10].put("ImageLength", cVarF3);
        this.f3498f[i10].put("ImageWidth", cVarF4);
    }

    private void N() throws Throwable {
        L(0, 5);
        L(0, 4);
        L(5, 4);
        c cVar = (c) this.f3498f[1].get("PixelXDimension");
        c cVar2 = (c) this.f3498f[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.f3498f[0].put("ImageWidth", cVar);
            this.f3498f[0].put("ImageLength", cVar2);
        }
        if (this.f3498f[4].isEmpty() && z(this.f3498f[5])) {
            HashMap[] mapArr = this.f3498f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        z(this.f3498f[4]);
        H(0, "ThumbnailOrientation", "Orientation");
        H(0, "ThumbnailImageLength", "ImageLength");
        H(0, "ThumbnailImageWidth", "ImageWidth");
        H(5, "ThumbnailOrientation", "Orientation");
        H(5, "ThumbnailImageLength", "ImageLength");
        H(5, "ThumbnailImageWidth", "ImageWidth");
        H(4, "Orientation", "ThumbnailOrientation");
        H(4, "ImageLength", "ThumbnailImageLength");
        H(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private void a() {
        String strB = b("DateTimeOriginal");
        if (strB != null && b("DateTime") == null) {
            this.f3498f[0].put("DateTime", c.a(strB));
        }
        if (b("ImageWidth") == null) {
            this.f3498f[0].put("ImageWidth", c.b(0L, this.f3500h));
        }
        if (b("ImageLength") == null) {
            this.f3498f[0].put("ImageLength", c.b(0L, this.f3500h));
        }
        if (b("Orientation") == null) {
            this.f3498f[0].put("Orientation", c.b(0L, this.f3500h));
        }
        if (b("LightSource") == null) {
            this.f3498f[1].put("LightSource", c.b(0L, this.f3500h));
        }
    }

    private c d(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i10 = 0; i10 < f3474i0.length; i10++) {
            c cVar = (c) this.f3498f[i10].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    private void e(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i10;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                androidx.exifinterface.media.b.C0042b.a(mediaMetadataRetriever, new C0041a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f3498f[0].put("ImageWidth", c.f(Integer.parseInt(strExtractMetadata), this.f3500h));
                }
                if (strExtractMetadata2 != null) {
                    this.f3498f[0].put("ImageLength", c.f(Integer.parseInt(strExtractMetadata2), this.f3500h));
                }
                if (strExtractMetadata3 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata3);
                    if (i11 == 90) {
                        i10 = 6;
                    } else if (i11 != 180) {
                        i10 = i11 != 270 ? 1 : 8;
                    } else {
                        i10 = 3;
                    }
                    this.f3498f[0].put("Orientation", c.f(i10, this.f3500h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i12 = Integer.parseInt(strExtractMetadata4);
                    int i13 = Integer.parseInt(strExtractMetadata5);
                    if (i13 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.f(i12);
                    byte[] bArr = new byte[6];
                    if (fVar.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i14 = i12 + 6;
                    int i15 = i13 - 6;
                    if (!Arrays.equals(bArr, f3481p0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i15];
                    if (fVar.read(bArr2) != i15) {
                        throw new IOException("Can't read exif");
                    }
                    this.f3508p = i14;
                    F(bArr2, 0);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private void f(androidx.exifinterface.media.a.b r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.a.f(androidx.exifinterface.media.a$b, int, int):void");
    }

    private int g(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (s(bArr)) {
            return 4;
        }
        if (v(bArr)) {
            return 9;
        }
        if (r(bArr)) {
            return 12;
        }
        if (t(bArr)) {
            return 7;
        }
        if (w(bArr)) {
            return 10;
        }
        if (u(bArr)) {
            return 13;
        }
        return A(bArr) ? 14 : 0;
    }

    private void h(f fVar) throws Throwable {
        int i10;
        int i11;
        k(fVar);
        c cVar = (c) this.f3498f[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f3525d);
            fVar2.d(this.f3500h);
            byte[] bArr = E;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.f(0L);
            byte[] bArr3 = F;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.f(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.f(12L);
            }
            G(fVar2, 6);
            c cVar2 = (c) this.f3498f[7].get("PreviewImageStart");
            c cVar3 = (c) this.f3498f[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                this.f3498f[5].put("JPEGInterchangeFormat", cVar2);
                this.f3498f[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) this.f3498f[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.k(this.f3500h);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                c cVarF = c.f(i14, this.f3500h);
                c cVarF2 = c.f(i15, this.f3500h);
                this.f3498f[0].put("ImageWidth", cVarF);
                this.f3498f[0].put("ImageLength", cVarF2);
            }
        }
    }

    private void i(b bVar) throws Throwable {
        if (f3486u) {
            Objects.toString(bVar);
        }
        bVar.d(ByteOrder.BIG_ENDIAN);
        byte[] bArr = G;
        bVar.e(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i10 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i11 = length + 8;
                if (i11 == 16 && !Arrays.equals(bArr2, I)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, J)) {
                    return;
                }
                if (Arrays.equals(bArr2, H)) {
                    byte[] bArr3 = new byte[i10];
                    if (bVar.read(bArr3) != i10) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.b.a(bArr2));
                    }
                    int i12 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i12) {
                        this.f3508p = i11;
                        F(bArr3, 0);
                        N();
                        J(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                }
                int i13 = i10 + 4;
                bVar.e(i13);
                length = i11 + i13;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void j(b bVar) throws Throwable {
        if (f3486u) {
            Objects.toString(bVar);
        }
        bVar.e(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        bVar.e(i10 - bVar.a());
        bVar.read(bArr4);
        f(new b(bArr4), i10, 5);
        bVar.e(i12 - bVar.a());
        bVar.d(ByteOrder.BIG_ENDIAN);
        int i13 = bVar.readInt();
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f3469d0.f3526a) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                c cVarF = c.f(s10, this.f3500h);
                c cVarF2 = c.f(s11, this.f3500h);
                this.f3498f[0].put("ImageLength", cVarF);
                this.f3498f[0].put("ImageWidth", cVarF2);
                return;
            }
            bVar.e(unsignedShort2);
        }
    }

    private void k(f fVar) throws Throwable {
        c cVar;
        C(fVar);
        G(fVar, 0);
        M(fVar, 0);
        M(fVar, 5);
        M(fVar, 4);
        N();
        if (this.f3496d != 8 || (cVar = (c) this.f3498f[1].get("MakerNote")) == null) {
            return;
        }
        f fVar2 = new f(cVar.f3525d);
        fVar2.d(this.f3500h);
        fVar2.e(6);
        G(fVar2, 9);
        c cVar2 = (c) this.f3498f[9].get("ColorSpace");
        if (cVar2 != null) {
            this.f3498f[1].put("ColorSpace", cVar2);
        }
    }

    private void l(f fVar) throws Throwable {
        if (f3486u) {
            Objects.toString(fVar);
        }
        k(fVar);
        c cVar = (c) this.f3498f[0].get("JpgFromRaw");
        if (cVar != null) {
            f(new b(cVar.f3525d), (int) cVar.f3524c, 5);
        }
        c cVar2 = (c) this.f3498f[0].get("ISO");
        c cVar3 = (c) this.f3498f[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        this.f3498f[1].put("PhotographicSensitivity", cVar2);
    }

    private void m(f fVar) throws IOException {
        byte[] bArr = f3481p0;
        fVar.e(bArr.length);
        byte[] bArr2 = new byte[fVar.available()];
        fVar.readFully(bArr2);
        this.f3508p = bArr.length;
        F(bArr2, 0);
    }

    private void n(b bVar) throws Throwable {
        if (f3486u) {
            Objects.toString(bVar);
        }
        bVar.d(ByteOrder.LITTLE_ENDIAN);
        bVar.e(K.length);
        int i10 = bVar.readInt() + 8;
        byte[] bArr = L;
        bVar.e(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i11 = bVar.readInt();
                int i12 = length + 8;
                if (Arrays.equals(M, bArr2)) {
                    byte[] bArr3 = new byte[i11];
                    if (bVar.read(bArr3) == i11) {
                        this.f3508p = i12;
                        F(bArr3, 0);
                        J(new b(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.b.a(bArr2));
                    }
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.e(i11);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    private void o(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int i10 = cVar.i(this.f3500h);
        int i11 = cVar2.i(this.f3500h);
        if (this.f3496d == 7) {
            i10 += this.f3509q;
        }
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        this.f3501i = true;
        if (this.f3493a == null && this.f3495c == null && this.f3494b == null) {
            byte[] bArr = new byte[i11];
            bVar.skip(i10);
            bVar.read(bArr);
            this.f3506n = bArr;
        }
        this.f3504l = i10;
        this.f3505m = i11;
    }

    private void p(b bVar, HashMap map) {
        c cVar = (c) map.get("StripOffsets");
        c cVar2 = (c) map.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] jArrB = androidx.exifinterface.media.b.b(cVar.k(this.f3500h));
        long[] jArrB2 = androidx.exifinterface.media.b.b(cVar2.k(this.f3500h));
        if (jArrB == null || jArrB.length == 0 || jArrB2 == null || jArrB2.length == 0 || jArrB.length != jArrB2.length) {
            return;
        }
        long j10 = 0;
        for (long j11 : jArrB2) {
            j10 += j11;
        }
        int i10 = (int) j10;
        byte[] bArr = new byte[i10];
        this.f3503k = true;
        this.f3502j = true;
        this.f3501i = true;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < jArrB.length; i13++) {
            int i14 = (int) jArrB[i13];
            int i15 = (int) jArrB2[i13];
            if (i13 < jArrB.length - 1 && i14 + i15 != jArrB[i13 + 1]) {
                this.f3503k = false;
            }
            int i16 = i14 - i11;
            if (i16 < 0) {
                return;
            }
            long j12 = i16;
            if (bVar.skip(j12) != j12) {
                return;
            }
            int i17 = i11 + i16;
            byte[] bArr2 = new byte[i15];
            if (bVar.read(bArr2) != i15) {
                return;
            }
            i11 = i17 + i15;
            System.arraycopy(bArr2, 0, bArr, i12, i15);
            i12 += i15;
        }
        this.f3506n = bArr;
        if (this.f3503k) {
            this.f3504l = (int) jArrB[0];
            this.f3505m = i10;
        }
    }

    private static boolean q(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = f3481p0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i10 = 0;
        while (true) {
            byte[] bArr3 = f3481p0;
            if (i10 >= bArr3.length) {
                return true;
            }
            if (bArr2[i10] != bArr3[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean r(byte[] bArr) throws Throwable {
        long j10;
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                long length = bVar2.readInt();
                byte[] bArr2 = new byte[4];
                bVar2.read(bArr2);
                if (!Arrays.equals(bArr2, B)) {
                    bVar2.close();
                    return false;
                }
                if (length == 1) {
                    length = bVar2.readLong();
                    j10 = 16;
                    if (length < 16) {
                        bVar2.close();
                        return false;
                    }
                } else {
                    j10 = 8;
                }
                if (length > bArr.length) {
                    length = bArr.length;
                }
                long j11 = length - j10;
                if (j11 < 8) {
                    bVar2.close();
                    return false;
                }
                byte[] bArr3 = new byte[4];
                boolean z10 = false;
                boolean z11 = false;
                for (long j12 = 0; j12 < j11 / 4; j12++) {
                    if (bVar2.read(bArr3) != 4) {
                        bVar2.close();
                        return false;
                    }
                    if (j12 != 1) {
                        if (Arrays.equals(bArr3, C)) {
                            z10 = true;
                        } else if (Arrays.equals(bArr3, D)) {
                            z11 = true;
                        }
                        if (z10 && z11) {
                            bVar2.close();
                            return true;
                        }
                    }
                }
                bVar2.close();
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        return false;
    }

    private static boolean s(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = A;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean t(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderE = E(bVar2);
                this.f3500h = byteOrderE;
                bVar2.d(byteOrderE);
                short s10 = bVar2.readShort();
                boolean z10 = s10 == 20306 || s10 == 21330;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean u(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = G;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean v(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i10 = 0; i10 < bytes.length; i10++) {
            if (bArr[i10] != bytes[i10]) {
                return false;
            }
        }
        return true;
    }

    private boolean w(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderE = E(bVar2);
                this.f3500h = byteOrderE;
                bVar2.d(byteOrderE);
                boolean z10 = bVar2.readShort() == 85;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean x(FileDescriptor fileDescriptor) {
        try {
            androidx.exifinterface.media.b.a.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean y(HashMap map) throws Throwable {
        c cVar;
        c cVar2 = (c) map.get("BitsPerSample");
        if (cVar2 == null) {
            return false;
        }
        int[] iArr = (int[]) cVar2.k(this.f3500h);
        int[] iArr2 = f3490x;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.f3496d != 3 || (cVar = (c) map.get("PhotometricInterpretation")) == null) {
            return false;
        }
        int i10 = cVar.i(this.f3500h);
        return (i10 == 1 && Arrays.equals(iArr, f3492z)) || (i10 == 6 && Arrays.equals(iArr, iArr2));
    }

    private boolean z(HashMap map) {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.i(this.f3500h) <= 512 && cVar2.i(this.f3500h) <= 512;
    }

    public String b(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarD = d(str);
        if (cVarD != null) {
            if (!f3478m0.contains(str)) {
                return cVarD.j(this.f3500h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i10 = cVarD.f3522a;
                if (i10 != 5 && i10 != 10) {
                    return null;
                }
                e[] eVarArr = (e[]) cVarD.k(this.f3500h);
                if (eVarArr == null || eVarArr.length != 3) {
                    Arrays.toString(eVarArr);
                    return null;
                }
                e eVar = eVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (eVar.f3530a / eVar.f3531b));
                e eVar2 = eVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (eVar2.f3530a / eVar2.f3531b));
                e eVar3 = eVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f3530a / eVar3.f3531b)));
            }
            try {
                return Double.toString(cVarD.h(this.f3500h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public int c(String str, int i10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarD = d(str);
        if (cVarD != null) {
            try {
                return cVarD.i(this.f3500h);
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class f extends b {
        f(byte[] bArr) {
            super(bArr);
            this.f3518a.mark(Api.BaseClientBuilder.API_PRIORITY_OTHER);
        }

        public void f(long j10) throws IOException {
            int i10 = this.f3520e;
            if (i10 > j10) {
                this.f3520e = 0;
                this.f3518a.reset();
            } else {
                j10 -= (long) i10;
            }
            e((int) j10);
        }

        f(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f3518a.mark(Api.BaseClientBuilder.API_PRIORITY_OTHER);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    public a(InputStream inputStream, int i10) throws Throwable {
        d[][] dVarArr = f3474i0;
        this.f3498f = new HashMap[dVarArr.length];
        this.f3499g = new HashSet(dVarArr.length);
        this.f3500h = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        this.f3493a = null;
        if (i10 == 1) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, f3481p0.length);
            if (!q(bufferedInputStream)) {
                return;
            }
            this.f3497e = true;
            this.f3495c = null;
            this.f3494b = null;
            inputStream = bufferedInputStream;
        } else if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f3495c = (AssetManager.AssetInputStream) inputStream;
            this.f3494b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            if (x(fileInputStream.getFD())) {
                this.f3495c = null;
                this.f3494b = fileInputStream.getFD();
            } else {
                this.f3495c = null;
                this.f3494b = null;
            }
        } else {
            this.f3495c = null;
            this.f3494b = null;
        }
        B(inputStream);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3529d;

        d(String str, int i10, int i11) {
            this.f3527b = str;
            this.f3526a = i10;
            this.f3528c = i11;
            this.f3529d = -1;
        }

        boolean a(int i10) {
            int i11;
            int i12 = this.f3528c;
            if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f3529d) == i10) {
                return true;
            }
            if ((i12 == 4 || i11 == 4) && i10 == 3) {
                return true;
            }
            if ((i12 == 9 || i11 == 9) && i10 == 8) {
                return true;
            }
            return (i12 == 12 || i11 == 12) && i10 == 11;
        }

        d(String str, int i10, int i11, int i12) {
            this.f3527b = str;
            this.f3526a = i10;
            this.f3528c = i11;
            this.f3529d = i12;
        }
    }

    /* JADX INFO: renamed from: androidx.exifinterface.media.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0041a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f3513a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f3514c;

        C0041a(f fVar) {
            this.f3514c = fVar;
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j10, byte[] bArr, int i10, int i11) {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f3513a;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) this.f3514c.available())) {
                        return -1;
                    }
                    this.f3514c.f(j10);
                    this.f3513a = j10;
                }
                if (i11 > this.f3514c.available()) {
                    i11 = this.f3514c.available();
                }
                int i12 = this.f3514c.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f3513a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f3513a = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
