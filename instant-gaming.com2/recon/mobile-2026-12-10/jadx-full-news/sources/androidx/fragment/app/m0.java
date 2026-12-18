package androidx.fragment.app;

import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class m0 extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3818a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f3819c = new StringBuilder(128);

    m0(String str) {
        this.f3818a = str;
    }

    private void a() {
        if (this.f3819c.length() > 0) {
            this.f3819c.toString();
            StringBuilder sb = this.f3819c;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                a();
            } else {
                this.f3819c.append(c10);
            }
        }
    }
}
