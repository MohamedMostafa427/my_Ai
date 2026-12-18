package androidx.fragment.app;

import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class m0 extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3813a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f3814c = new StringBuilder(128);

    m0(String str) {
        this.f3813a = str;
    }

    private void a() {
        if (this.f3814c.length() > 0) {
            this.f3814c.toString();
            StringBuilder sb = this.f3814c;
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
                this.f3814c.append(c10);
            }
        }
    }
}
