package g1;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f13466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f13467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f13470e = d.a();

    protected int a(int i10) {
        return i10 + this.f13467b.getInt(i10);
    }

    protected int b(int i10) {
        if (i10 < this.f13469d) {
            return this.f13467b.getShort(this.f13468c + i10);
        }
        return 0;
    }

    protected void c(int i10, ByteBuffer byteBuffer) {
        this.f13467b = byteBuffer;
        if (byteBuffer == null) {
            this.f13466a = 0;
            this.f13468c = 0;
            this.f13469d = 0;
        } else {
            this.f13466a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f13468c = i11;
            this.f13469d = this.f13467b.getShort(i11);
        }
    }

    protected int d(int i10) {
        int i11 = i10 + this.f13466a;
        return i11 + this.f13467b.getInt(i11) + 4;
    }

    protected int e(int i10) {
        int i11 = i10 + this.f13466a;
        return this.f13467b.getInt(i11 + this.f13467b.getInt(i11));
    }
}
