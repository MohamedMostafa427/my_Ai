package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.ImageHeaderParser;
import com.google.firebase.perf.util.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f6970a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final byte[] f6971b = "MPF".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f6972c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface Reader {

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        int a();

        int b(byte[] bArr, int i10);

        short c();

        long skip(long j10);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f6973a;

        a(ByteBuffer byteBuffer) {
            this.f6973a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a() {
            return (c() << 8) | c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int b(byte[] bArr, int i10) {
            int iMin = Math.min(i10, this.f6973a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f6973a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short c() throws Reader.EndOfFileException {
            if (this.f6973a.remaining() >= 1) {
                return (short) (this.f6973a.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j10) {
            int iMin = (int) Math.min(this.f6973a.remaining(), j10);
            ByteBuffer byteBuffer = this.f6973a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f6974a;

        b(byte[] bArr, int i10) {
            this.f6974a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i10);
        }

        private boolean c(int i10, int i11) {
            return this.f6974a.remaining() - i10 >= i11;
        }

        short a(int i10) {
            if (c(i10, 2)) {
                return this.f6974a.getShort(i10);
            }
            return (short) -1;
        }

        int b(int i10) {
            if (c(i10, 4)) {
                return this.f6974a.getInt(i10);
            }
            return -1;
        }

        int d() {
            return this.f6974a.remaining();
        }

        void e(ByteOrder byteOrder) {
            this.f6974a.order(byteOrder);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c implements Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStream f6975a;

        c(InputStream inputStream) {
            this.f6975a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a() {
            return (c() << 8) | c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int b(byte[] bArr, int i10) throws Reader.EndOfFileException {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10 && (i12 = this.f6975a.read(bArr, i11, i10 - i11)) != -1) {
                i11 += i12;
            }
            if (i11 == 0 && i12 == -1) {
                throw new Reader.EndOfFileException();
            }
            return i11;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short c() throws IOException {
            int i10 = this.f6975a.read();
            if (i10 != -1) {
                return (short) i10;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j10) throws IOException {
            if (j10 < 0) {
                return 0L;
            }
            long j11 = j10;
            while (j11 > 0) {
                long jSkip = this.f6975a.skip(j11);
                if (jSkip <= 0) {
                    if (this.f6975a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j11 -= jSkip;
            }
            return j10 - j11;
        }
    }

    private static int g(int i10, int i11) {
        return i10 + 2 + (i11 * 12);
    }

    private int h(Reader reader, x2.b bVar) {
        int iP;
        try {
            if (!j(reader.a()) || (iP = p(reader)) == -1) {
                return -1;
            }
            byte[] bArr = (byte[]) bVar.d(iP, byte[].class);
            try {
                return s(reader, bArr, iP);
            } finally {
                bVar.put(bArr);
            }
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    private ImageHeaderParser.ImageType i(Reader reader) {
        try {
            int iA = reader.a();
            if (iA == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iC = (iA << 8) | reader.c();
            if (iC == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iC2 = (iC << 8) | reader.c();
            if (iC2 == -1991225785) {
                reader.skip(21L);
                try {
                    return reader.c() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iC2 != 1380533830) {
                return t(reader, iC2);
            }
            reader.skip(4L);
            if (((reader.a() << 16) | reader.a()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iA2 = (reader.a() << 16) | reader.a();
            if ((iA2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i10 = iA2 & Constants.MAX_HOST_LENGTH;
            if (i10 != 88) {
                if (i10 != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                }
                reader.skip(4L);
                return (reader.c() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            reader.skip(4L);
            short sC = reader.c();
            if ((sC & 2) != 0) {
                return ImageHeaderParser.ImageType.ANIMATED_WEBP;
            }
            return (sC & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    private static boolean j(int i10) {
        return (i10 & 65496) == 65496 || i10 == 19789 || i10 == 18761;
    }

    private boolean k(byte[] bArr, int i10) {
        return n(bArr, i10, f6970a);
    }

    private boolean l(Reader reader, x2.b bVar) {
        if (i(reader) != ImageHeaderParser.ImageType.JPEG) {
            return false;
        }
        int iO = o(reader);
        while (iO > 0) {
            byte[] bArr = (byte[]) bVar.d(iO, byte[].class);
            try {
                if (m(reader, bArr, iO)) {
                    return true;
                }
                bVar.put(bArr);
                iO = o(reader);
            } finally {
                bVar.put(bArr);
            }
        }
        return false;
    }

    private boolean m(Reader reader, byte[] bArr, int i10) {
        if (reader.b(bArr, i10) != i10) {
            return false;
        }
        return n(bArr, i10, f6971b);
    }

    private boolean n(byte[] bArr, int i10, byte[] bArr2) {
        boolean z10 = (bArr == null || bArr2 == null || i10 <= bArr2.length) ? false : true;
        if (z10) {
            for (int i11 = 0; i11 < bArr2.length; i11++) {
                if (bArr[i11] != bArr2[i11]) {
                    return false;
                }
            }
        }
        return z10;
    }

    private int o(Reader reader) {
        return q(reader, 226);
    }

    private int p(Reader reader) {
        return q(reader, 225);
    }

    private int q(Reader reader, int i10) {
        short sC;
        while (reader.c() == 255 && (sC = reader.c()) != 218 && sC != 217) {
            int iA = reader.a() - 2;
            if (sC == i10) {
                return iA;
            }
            long j10 = iA;
            if (reader.skip(j10) != j10) {
                return -1;
            }
        }
        return -1;
    }

    private static int r(b bVar) {
        short sA;
        int iB;
        int i10;
        int i11;
        short sA2 = bVar.a(6);
        bVar.e(sA2 != 18761 ? sA2 != 19789 ? ByteOrder.BIG_ENDIAN : ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        int iB2 = bVar.b(10) + 6;
        short sA3 = bVar.a(iB2);
        for (int i12 = 0; i12 < sA3; i12++) {
            int iG = g(iB2, i12);
            if (bVar.a(iG) == 274 && (sA = bVar.a(iG + 2)) >= 1 && sA <= 12 && (iB = bVar.b(iG + 4)) >= 0 && (i10 = iB + f6972c[sA]) <= 4 && (i11 = iG + 8) >= 0 && i11 <= bVar.d() && i10 >= 0 && i10 + i11 <= bVar.d()) {
                return bVar.a(i11);
            }
        }
        return -1;
    }

    private int s(Reader reader, byte[] bArr, int i10) {
        if (reader.b(bArr, i10) == i10 && k(bArr, i10)) {
            return r(new b(bArr, i10));
        }
        return -1;
    }

    private ImageHeaderParser.ImageType t(Reader reader, int i10) {
        if (((reader.a() << 16) | reader.a()) != 1718909296) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int iA = (reader.a() << 16) | reader.a();
        if (iA == 1635150195) {
            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        int i11 = 0;
        boolean z10 = iA == 1635150182;
        reader.skip(4L);
        int i12 = i10 - 16;
        if (i12 % 4 == 0) {
            while (i11 < 5 && i12 > 0) {
                int iA2 = (reader.a() << 16) | reader.a();
                if (iA2 == 1635150195) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                if (iA2 == 1635150182) {
                    z10 = true;
                }
                i11++;
                i12 -= 4;
            }
        }
        return z10 ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType a(ByteBuffer byteBuffer) {
        return i(new a((ByteBuffer) p3.k.e(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType b(InputStream inputStream) {
        return i(new c((InputStream) p3.k.e(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public boolean c(ByteBuffer byteBuffer, x2.b bVar) {
        return l(new a((ByteBuffer) p3.k.e(byteBuffer)), (x2.b) p3.k.e(bVar));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public boolean d(InputStream inputStream, x2.b bVar) {
        return l(new c((InputStream) p3.k.e(inputStream)), (x2.b) p3.k.e(bVar));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int e(ByteBuffer byteBuffer, x2.b bVar) {
        return h(new a((ByteBuffer) p3.k.e(byteBuffer)), (x2.b) p3.k.e(bVar));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int f(InputStream inputStream, x2.b bVar) {
        return h(new c((InputStream) p3.k.e(inputStream)), (x2.b) p3.k.e(bVar));
    }
}
