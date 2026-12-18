package s2;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f17286a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Charset f17287c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f17288e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17290i;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, b.this.f17287c.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    b(InputStream inputStream, Charset charset) {
        this(inputStream, UserMetadata.MAX_INTERNAL_KEY_SIZE, charset);
    }

    private void b() throws IOException {
        InputStream inputStream = this.f17286a;
        byte[] bArr = this.f17288e;
        int i10 = inputStream.read(bArr, 0, bArr.length);
        if (i10 == -1) {
            throw new EOFException();
        }
        this.f17289h = 0;
        this.f17290i = i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f17286a) {
            try {
                if (this.f17288e != null) {
                    this.f17288e = null;
                    this.f17286a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean d() {
        return this.f17290i == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    String e() {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f17286a) {
            try {
                if (this.f17288e == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f17289h >= this.f17290i) {
                    b();
                }
                for (int i12 = this.f17289h; i12 != this.f17290i; i12++) {
                    byte[] bArr2 = this.f17288e;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f17289h;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] != 13) {
                                i11 = i12;
                            }
                        } else {
                            i11 = i12;
                        }
                        String str = new String(bArr2, i13, i11 - i13, this.f17287c.name());
                        this.f17289h = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f17290i - this.f17289h) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f17288e;
                    int i14 = this.f17289h;
                    aVar.write(bArr3, i14, this.f17290i - i14);
                    this.f17290i = -1;
                    b();
                    i10 = this.f17289h;
                    while (i10 != this.f17290i) {
                        bArr = this.f17288e;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.f17289h;
                if (i10 != i15) {
                    aVar.write(bArr, i15, i10 - i15);
                }
                this.f17289h = i10 + 1;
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
        if (!charset.equals(c.f17292a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f17286a = inputStream;
        this.f17287c = charset;
        this.f17288e = new byte[i10];
    }
}
