package com.google.protobuf;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ByteString implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteString f12478a = new LiteralByteString(v.f12800d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f12479c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Comparator f12480e;
    private static final long serialVersionUID = 1;
    private int hash = 0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class BoundedByteString extends LiteralByteString {
        private static final long serialVersionUID = 1;
        private final int bytesLength;
        private final int bytesOffset;

        BoundedByteString(byte[] bArr, int i10, int i11) {
            super(bArr);
            ByteString.h(i10, i10 + i11, bArr.length);
            this.bytesOffset = i10;
            this.bytesLength = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString
        protected int N() {
            return this.bytesOffset;
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        public byte f(int i10) {
            ByteString.g(i10, size());
            return this.bytes[this.bytesOffset + i10];
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        protected void q(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.bytes, N() + i10, bArr, i11, i12);
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        byte r(int i10) {
            return this.bytes[this.bytesOffset + i10];
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        public int size() {
            return this.bytesLength;
        }

        Object writeReplace() {
            return ByteString.J(A());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static abstract class LeafByteString extends ByteString {
        private static final long serialVersionUID = 1;

        LeafByteString() {
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.t();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class LiteralByteString extends LeafByteString {
        private static final long serialVersionUID = 1;
        protected final byte[] bytes;

        LiteralByteString(byte[] bArr) {
            bArr.getClass();
            this.bytes = bArr;
        }

        @Override // com.google.protobuf.ByteString
        protected final String D(Charset charset) {
            return new String(this.bytes, N(), size(), charset);
        }

        @Override // com.google.protobuf.ByteString
        final void L(com.google.protobuf.g gVar) {
            gVar.b(this.bytes, N(), size());
        }

        final boolean M(ByteString byteString, int i10, int i11) {
            if (i11 > byteString.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > byteString.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + byteString.size());
            }
            if (!(byteString instanceof LiteralByteString)) {
                return byteString.y(i10, i12).equals(y(0, i11));
            }
            LiteralByteString literalByteString = (LiteralByteString) byteString;
            byte[] bArr = this.bytes;
            byte[] bArr2 = literalByteString.bytes;
            int iN = N() + i11;
            int iN2 = N();
            int iN3 = literalByteString.N() + i10;
            while (iN2 < iN) {
                if (bArr[iN2] != bArr2[iN3]) {
                    return false;
                }
                iN2++;
                iN3++;
            }
            return true;
        }

        protected int N() {
            return 0;
        }

        @Override // com.google.protobuf.ByteString
        public final ByteBuffer e() {
            return ByteBuffer.wrap(this.bytes, N(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.protobuf.ByteString
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString) || size() != ((ByteString) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof LiteralByteString)) {
                return obj.equals(this);
            }
            LiteralByteString literalByteString = (LiteralByteString) obj;
            int iX = x();
            int iX2 = literalByteString.x();
            if (iX == 0 || iX2 == 0 || iX == iX2) {
                return M(literalByteString, 0, size());
            }
            return false;
        }

        @Override // com.google.protobuf.ByteString
        public byte f(int i10) {
            return this.bytes[i10];
        }

        @Override // com.google.protobuf.ByteString
        protected void q(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.bytes, i10, bArr, i11, i12);
        }

        @Override // com.google.protobuf.ByteString
        byte r(int i10) {
            return this.bytes[i10];
        }

        @Override // com.google.protobuf.ByteString
        public final boolean s() {
            int iN = N();
            return Utf8.t(this.bytes, iN, size() + iN);
        }

        @Override // com.google.protobuf.ByteString
        public int size() {
            return this.bytes.length;
        }

        @Override // com.google.protobuf.ByteString
        public final com.google.protobuf.h v() {
            return com.google.protobuf.h.m(this.bytes, N(), size(), true);
        }

        @Override // com.google.protobuf.ByteString
        protected final int w(int i10, int i11, int i12) {
            return v.i(i10, this.bytes, N() + i11, i12);
        }

        @Override // com.google.protobuf.ByteString
        public final ByteString y(int i10, int i11) {
            int iH = ByteString.h(i10, i11, size());
            return iH == 0 ? ByteString.f12478a : new BoundedByteString(this.bytes, N() + i10, iH);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12481a = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f12482c;

        a() {
            this.f12482c = ByteString.this.size();
        }

        @Override // com.google.protobuf.ByteString.f
        public byte a() {
            int i10 = this.f12481a;
            if (i10 >= this.f12482c) {
                throw new NoSuchElementException();
            }
            this.f12481a = i10 + 1;
            return ByteString.this.r(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12481a < this.f12482c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ByteString byteString, ByteString byteString2) {
            f fVarT = byteString.t();
            f fVarT2 = byteString2.t();
            while (fVarT.hasNext() && fVarT2.hasNext()) {
                int iCompareTo = Integer.valueOf(ByteString.B(fVarT.a())).compareTo(Integer.valueOf(ByteString.B(fVarT2.a())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(byteString.size()).compareTo(Integer.valueOf(byteString2.size()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static abstract class c implements f {
        c() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(a());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d implements e {
        private d() {
        }

        @Override // com.google.protobuf.ByteString.e
        public byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface e {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface f extends Iterator {
        byte a();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f12484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f12485b;

        /* synthetic */ g(int i10, a aVar) {
            this(i10);
        }

        public ByteString a() {
            this.f12484a.d();
            return new LiteralByteString(this.f12485b);
        }

        public CodedOutputStream b() {
            return this.f12484a;
        }

        private g(int i10) {
            byte[] bArr = new byte[i10];
            this.f12485b = bArr;
            this.f12484a = CodedOutputStream.d0(bArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class h implements e {
        private h() {
        }

        @Override // com.google.protobuf.ByteString.e
        public byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f12479c = com.google.protobuf.d.c() ? new h(aVar) : new d(aVar);
        f12480e = new b();
    }

    ByteString() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int B(byte b10) {
        return b10 & 255;
    }

    private String H() {
        if (size() <= 50) {
            return d1.a(this);
        }
        return d1.a(y(0, 47)) + "...";
    }

    static ByteString I(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new NioByteString(byteBuffer);
        }
        return K(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    static ByteString J(byte[] bArr) {
        return new LiteralByteString(bArr);
    }

    static ByteString K(byte[] bArr, int i10, int i11) {
        return new BoundedByteString(bArr, i10, i11);
    }

    static void g(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    static int h(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    public static ByteString i(ByteBuffer byteBuffer) {
        return j(byteBuffer, byteBuffer.remaining());
    }

    public static ByteString j(ByteBuffer byteBuffer, int i10) {
        h(0, i10, byteBuffer.remaining());
        byte[] bArr = new byte[i10];
        byteBuffer.get(bArr);
        return new LiteralByteString(bArr);
    }

    public static ByteString l(byte[] bArr) {
        return m(bArr, 0, bArr.length);
    }

    public static ByteString m(byte[] bArr, int i10, int i11) {
        h(i10, i10 + i11, bArr.length);
        return new LiteralByteString(f12479c.a(bArr, i10, i11));
    }

    public static ByteString p(String str) {
        return new LiteralByteString(str.getBytes(v.f12798b));
    }

    static g u(int i10) {
        return new g(i10, null);
    }

    public final byte[] A() {
        int size = size();
        if (size == 0) {
            return v.f12800d;
        }
        byte[] bArr = new byte[size];
        q(bArr, 0, 0, size);
        return bArr;
    }

    public final String C(Charset charset) {
        return size() == 0 ? "" : D(charset);
    }

    protected abstract String D(Charset charset);

    public final String G() {
        return C(v.f12798b);
    }

    abstract void L(com.google.protobuf.g gVar);

    public abstract ByteBuffer e();

    public abstract boolean equals(Object obj);

    public abstract byte f(int i10);

    public final int hashCode() {
        int iW = this.hash;
        if (iW == 0) {
            int size = size();
            iW = w(size, 0, size);
            if (iW == 0) {
                iW = 1;
            }
            this.hash = iW;
        }
        return iW;
    }

    protected abstract void q(byte[] bArr, int i10, int i11, int i12);

    abstract byte r(int i10);

    public abstract boolean s();

    public abstract int size();

    public f t() {
        return new a();
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), H());
    }

    public abstract com.google.protobuf.h v();

    protected abstract int w(int i10, int i11, int i12);

    protected final int x() {
        return this.hash;
    }

    public abstract ByteString y(int i10, int i11);
}
