package t2;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f17435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f17436c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f17434a = new byte[UserVerificationMethods.USER_VERIFY_HANDPRINT];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17437d = 0;

    private boolean b() {
        return this.f17436c.f17422b != 0;
    }

    private int d() {
        try {
            return this.f17435b.get() & 255;
        } catch (Exception unused) {
            this.f17436c.f17422b = 1;
            return 0;
        }
    }

    private void e() {
        this.f17436c.f17424d.f17410a = n();
        this.f17436c.f17424d.f17411b = n();
        this.f17436c.f17424d.f17412c = n();
        this.f17436c.f17424d.f17413d = n();
        int iD = d();
        boolean z10 = (iD & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        b bVar = this.f17436c.f17424d;
        bVar.f17414e = (iD & 64) != 0;
        if (z10) {
            bVar.f17420k = g(iPow);
        } else {
            bVar.f17420k = null;
        }
        this.f17436c.f17424d.f17419j = this.f17435b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f17436c;
        cVar.f17423c++;
        cVar.f17425e.add(cVar.f17424d);
    }

    private void f() {
        int iD = d();
        this.f17437d = iD;
        if (iD <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            try {
                int i11 = this.f17437d;
                if (i10 >= i11) {
                    return;
                }
                int i12 = i11 - i10;
                this.f17435b.get(this.f17434a, i10, i12);
                i10 += i12;
            } catch (Exception unused) {
                this.f17436c.f17422b = 1;
                return;
            }
        }
    }

    private int[] g(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f17435b.get(bArr);
            iArr = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | (-16777216) | (bArr[i14] & 255);
                i11 = i16;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            this.f17436c.f17422b = 1;
            return iArr;
        }
    }

    private void h() {
        i(Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    private void i(int i10) {
        boolean z10 = false;
        while (!z10 && !b() && this.f17436c.f17423c <= i10) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    q();
                } else if (iD2 == 249) {
                    this.f17436c.f17424d = new b();
                    j();
                } else if (iD2 == 254) {
                    q();
                } else if (iD2 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb = new StringBuilder();
                    for (int i11 = 0; i11 < 11; i11++) {
                        sb.append((char) this.f17434a[i11]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (iD == 44) {
                c cVar = this.f17436c;
                if (cVar.f17424d == null) {
                    cVar.f17424d = new b();
                }
                e();
            } else if (iD != 59) {
                this.f17436c.f17422b = 1;
            } else {
                z10 = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        b bVar = this.f17436c.f17424d;
        int i10 = (iD & 28) >> 2;
        bVar.f17416g = i10;
        if (i10 == 0) {
            bVar.f17416g = 1;
        }
        bVar.f17415f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        b bVar2 = this.f17436c.f17424d;
        bVar2.f17418i = iN * 10;
        bVar2.f17417h = d();
        d();
    }

    private void k() {
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb.append((char) d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f17436c.f17422b = 1;
            return;
        }
        l();
        if (!this.f17436c.f17428h || b()) {
            return;
        }
        c cVar = this.f17436c;
        cVar.f17421a = g(cVar.f17429i);
        c cVar2 = this.f17436c;
        cVar2.f17432l = cVar2.f17421a[cVar2.f17430j];
    }

    private void l() {
        this.f17436c.f17426f = n();
        this.f17436c.f17427g = n();
        int iD = d();
        c cVar = this.f17436c;
        cVar.f17428h = (iD & 128) != 0;
        cVar.f17429i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f17436c.f17430j = d();
        this.f17436c.f17431k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f17434a;
            if (bArr[0] == 1) {
                this.f17436c.f17433m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f17437d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f17435b.getShort();
    }

    private void o() {
        this.f17435b = null;
        Arrays.fill(this.f17434a, (byte) 0);
        this.f17436c = new c();
        this.f17437d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f17435b.position(Math.min(this.f17435b.position() + iD, this.f17435b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f17435b = null;
        this.f17436c = null;
    }

    public c c() {
        if (this.f17435b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f17436c;
        }
        k();
        if (!b()) {
            h();
            c cVar = this.f17436c;
            if (cVar.f17423c < 0) {
                cVar.f17422b = 1;
            }
        }
        return this.f17436c;
    }

    public d p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f17435b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f17435b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
