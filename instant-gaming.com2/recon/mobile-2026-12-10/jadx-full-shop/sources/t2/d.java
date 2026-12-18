package t2;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f17450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f17451c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f17449a = new byte[UserVerificationMethods.USER_VERIFY_HANDPRINT];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17452d = 0;

    private boolean b() {
        return this.f17451c.f17437b != 0;
    }

    private int d() {
        try {
            return this.f17450b.get() & 255;
        } catch (Exception unused) {
            this.f17451c.f17437b = 1;
            return 0;
        }
    }

    private void e() {
        this.f17451c.f17439d.f17425a = n();
        this.f17451c.f17439d.f17426b = n();
        this.f17451c.f17439d.f17427c = n();
        this.f17451c.f17439d.f17428d = n();
        int iD = d();
        boolean z10 = (iD & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        b bVar = this.f17451c.f17439d;
        bVar.f17429e = (iD & 64) != 0;
        if (z10) {
            bVar.f17435k = g(iPow);
        } else {
            bVar.f17435k = null;
        }
        this.f17451c.f17439d.f17434j = this.f17450b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f17451c;
        cVar.f17438c++;
        cVar.f17440e.add(cVar.f17439d);
    }

    private void f() {
        int iD = d();
        this.f17452d = iD;
        if (iD <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            try {
                int i11 = this.f17452d;
                if (i10 >= i11) {
                    return;
                }
                int i12 = i11 - i10;
                this.f17450b.get(this.f17449a, i10, i12);
                i10 += i12;
            } catch (Exception unused) {
                this.f17451c.f17437b = 1;
                return;
            }
        }
    }

    private int[] g(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f17450b.get(bArr);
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
            this.f17451c.f17437b = 1;
            return iArr;
        }
    }

    private void h() {
        i(Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    private void i(int i10) {
        boolean z10 = false;
        while (!z10 && !b() && this.f17451c.f17438c <= i10) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    q();
                } else if (iD2 == 249) {
                    this.f17451c.f17439d = new b();
                    j();
                } else if (iD2 == 254) {
                    q();
                } else if (iD2 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb = new StringBuilder();
                    for (int i11 = 0; i11 < 11; i11++) {
                        sb.append((char) this.f17449a[i11]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (iD == 44) {
                c cVar = this.f17451c;
                if (cVar.f17439d == null) {
                    cVar.f17439d = new b();
                }
                e();
            } else if (iD != 59) {
                this.f17451c.f17437b = 1;
            } else {
                z10 = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        b bVar = this.f17451c.f17439d;
        int i10 = (iD & 28) >> 2;
        bVar.f17431g = i10;
        if (i10 == 0) {
            bVar.f17431g = 1;
        }
        bVar.f17430f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        b bVar2 = this.f17451c.f17439d;
        bVar2.f17433i = iN * 10;
        bVar2.f17432h = d();
        d();
    }

    private void k() {
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb.append((char) d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f17451c.f17437b = 1;
            return;
        }
        l();
        if (!this.f17451c.f17443h || b()) {
            return;
        }
        c cVar = this.f17451c;
        cVar.f17436a = g(cVar.f17444i);
        c cVar2 = this.f17451c;
        cVar2.f17447l = cVar2.f17436a[cVar2.f17445j];
    }

    private void l() {
        this.f17451c.f17441f = n();
        this.f17451c.f17442g = n();
        int iD = d();
        c cVar = this.f17451c;
        cVar.f17443h = (iD & 128) != 0;
        cVar.f17444i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f17451c.f17445j = d();
        this.f17451c.f17446k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f17449a;
            if (bArr[0] == 1) {
                this.f17451c.f17448m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f17452d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f17450b.getShort();
    }

    private void o() {
        this.f17450b = null;
        Arrays.fill(this.f17449a, (byte) 0);
        this.f17451c = new c();
        this.f17452d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f17450b.position(Math.min(this.f17450b.position() + iD, this.f17450b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f17450b = null;
        this.f17451c = null;
    }

    public c c() {
        if (this.f17450b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f17451c;
        }
        k();
        if (!b()) {
            h();
            c cVar = this.f17451c;
            if (cVar.f17438c < 0) {
                cVar.f17437b = 1;
            }
        }
        return this.f17451c;
    }

    public d p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f17450b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f17450b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
