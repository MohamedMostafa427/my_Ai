package g1;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f13449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f13450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f13453e = d.a();

    protected int a(int i10) {
        return i10 + this.f13450b.getInt(i10);
    }

    protected int b(int i10) {
        if (i10 < this.f13452d) {
            return this.f13450b.getShort(this.f13451c + i10);
        }
        return 0;
    }

    protected void c(int i10, ByteBuffer byteBuffer) {
        this.f13450b = byteBuffer;
        if (byteBuffer == null) {
            this.f13449a = 0;
            this.f13451c = 0;
            this.f13452d = 0;
        } else {
            this.f13449a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f13451c = i11;
            this.f13452d = this.f13450b.getShort(i11);
        }
    }

    protected int d(int i10) {
        int i11 = i10 + this.f13449a;
        return i11 + this.f13450b.getInt(i11) + 4;
    }

    protected int e(int i10) {
        int i11 = i10 + this.f13449a;
        return this.f13450b.getInt(i11 + this.f13450b.getInt(i11));
    }
}
