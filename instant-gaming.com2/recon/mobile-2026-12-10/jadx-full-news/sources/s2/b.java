package s2;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f17270a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Charset f17271c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f17272e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17274i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends ByteArrayOutputStream {
        a(int i10) {
            super(i10);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i10 = ((ByteArrayOutputStream) this).count;
            if (i10 > 0 && ((ByteArrayOutputStream) this).buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, b.this.f17271c.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    b(InputStream inputStream, Charset charset) {
        this(inputStream, UserMetadata.MAX_INTERNAL_KEY_SIZE, charset);
    }

    private void b() throws IOException {
        InputStream inputStream = this.f17270a;
        byte[] bArr = this.f17272e;
        int i10 = inputStream.read(bArr, 0, bArr.length);
        if (i10 == -1) {
            throw new EOFException();
        }
        this.f17273h = 0;
        this.f17274i = i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f17270a) {
            try {
                if (this.f17272e != null) {
                    this.f17272e = null;
                    this.f17270a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean d() {
        return this.f17274i == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    String e() {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f17270a) {
            try {
                if (this.f17272e == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f17273h >= this.f17274i) {
                    b();
                }
                for (int i12 = this.f17273h; i12 != this.f17274i; i12++) {
                    byte[] bArr2 = this.f17272e;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f17273h;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] != 13) {
                                i11 = i12;
                            }
                        } else {
                            i11 = i12;
                        }
                        String str = new String(bArr2, i13, i11 - i13, this.f17271c.name());
                        this.f17273h = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f17274i - this.f17273h) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f17272e;
                    int i14 = this.f17273h;
                    aVar.write(bArr3, i14, this.f17274i - i14);
                    this.f17274i = -1;
                    b();
                    i10 = this.f17273h;
                    while (i10 != this.f17274i) {
                        bArr = this.f17272e;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.f17273h;
                if (i10 != i15) {
                    aVar.write(bArr, i15, i10 - i15);
                }
                this.f17273h = i10 + 1;
                return aVar.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    b(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(c.f17276a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f17270a = inputStream;
        this.f17271c = charset;
        this.f17272e = new byte[i10];
    }
}
