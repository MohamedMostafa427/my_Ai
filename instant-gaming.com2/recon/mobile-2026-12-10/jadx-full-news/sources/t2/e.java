package t2;

import android.graphics.Bitmap;
import android.util.Log;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.perf.util.Constants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f17438u = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f17439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f17440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0247a f17441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f17442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f17443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short[] f17444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f17445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f17446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f17447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f17448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f17450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f17451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17452n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f17453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f17454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f17455q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f17456r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Boolean f17457s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Bitmap.Config f17458t;

    public e(a.InterfaceC0247a interfaceC0247a, c cVar, ByteBuffer byteBuffer, int i10) {
        this(interfaceC0247a);
        q(cVar, byteBuffer, i10);
    }

    private int i(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f17454p + i10; i18++) {
            byte[] bArr = this.f17447i;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f17439a[bArr[i18] & 255];
            if (i19 != 0) {
                i13 += (i19 >> 24) & Constants.MAX_HOST_LENGTH;
                i14 += (i19 >> 16) & Constants.MAX_HOST_LENGTH;
                i15 += (i19 >> 8) & Constants.MAX_HOST_LENGTH;
                i16 += i19 & Constants.MAX_HOST_LENGTH;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f17454p + i20; i21++) {
            byte[] bArr2 = this.f17447i;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f17439a[bArr2[i21] & 255];
            if (i22 != 0) {
                i13 += (i22 >> 24) & Constants.MAX_HOST_LENGTH;
                i14 += (i22 >> 16) & Constants.MAX_HOST_LENGTH;
                i15 += (i22 >> 8) & Constants.MAX_HOST_LENGTH;
                i16 += i22 & Constants.MAX_HOST_LENGTH;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    private void j(b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr = this.f17448j;
        int i14 = bVar.f17413d;
        int i15 = this.f17454p;
        int i16 = i14 / i15;
        int i17 = bVar.f17411b / i15;
        int i18 = bVar.f17412c / i15;
        int i19 = bVar.f17410a / i15;
        boolean z10 = this.f17449k == 0;
        int i20 = this.f17456r;
        int i21 = this.f17455q;
        byte[] bArr = this.f17447i;
        int[] iArr2 = this.f17439a;
        Boolean bool = this.f17457s;
        int i22 = 8;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1;
        while (i24 < i16) {
            int[] iArr3 = iArr;
            if (bVar.f17414e) {
                if (i23 >= i16) {
                    int i26 = i25 + 1;
                    i10 = i16;
                    if (i26 == 2) {
                        i25 = i26;
                        i23 = 4;
                    } else if (i26 == 3) {
                        i25 = i26;
                        i22 = 4;
                        i23 = 2;
                    } else if (i26 != 4) {
                        i25 = i26;
                    } else {
                        i25 = i26;
                        i23 = 1;
                        i22 = 2;
                    }
                } else {
                    i10 = i16;
                }
                i11 = i23 + i22;
            } else {
                i10 = i16;
                i11 = i23;
                i23 = i24;
            }
            int i27 = i23 + i17;
            boolean z11 = i15 == 1;
            if (i27 < i21) {
                int i28 = i27 * i20;
                int i29 = i28 + i19;
                int i30 = i29 + i18;
                int i31 = i28 + i20;
                if (i31 < i30) {
                    i30 = i31;
                }
                i12 = i11;
                int i32 = i24 * i15 * bVar.f17412c;
                if (z11) {
                    int i33 = i29;
                    while (i33 < i30) {
                        int i34 = i33;
                        int i35 = iArr2[bArr[i32] & 255];
                        if (i35 != 0) {
                            iArr3[i34] = i35;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i15;
                        i33 = i34 + 1;
                    }
                } else {
                    int i36 = ((i30 - i29) * i15) + i32;
                    i13 = i15;
                    int i37 = i29;
                    while (i37 < i30) {
                        int i38 = i30;
                        int i39 = i(i32, i36, bVar.f17412c);
                        if (i39 != 0) {
                            iArr3[i37] = i39;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i13;
                        i37++;
                        i30 = i38;
                    }
                }
                i24++;
                i15 = i13;
                iArr = iArr3;
                i16 = i10;
                i23 = i12;
            } else {
                i12 = i11;
            }
            i13 = i15;
            i24++;
            i15 = i13;
            iArr = iArr3;
            i16 = i10;
            i23 = i12;
        }
        if (this.f17457s == null) {
            this.f17457s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    private void k(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f17448j;
        int i10 = bVar2.f17413d;
        int i11 = bVar2.f17411b;
        int i12 = bVar2.f17412c;
        int i13 = bVar2.f17410a;
        boolean z10 = this.f17449k == 0;
        int i14 = this.f17456r;
        byte[] bArr = this.f17447i;
        int[] iArr2 = this.f17439a;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = bVar2.f17412c * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int[] iArr3 = iArr;
                int i22 = b11 & 255;
                if (i22 != b10) {
                    int i23 = iArr2[i22];
                    if (i23 != 0) {
                        iArr3[i21] = i23;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                iArr = iArr3;
            }
            i15++;
            bVar2 = bVar;
        }
        Boolean bool = this.f17457s;
        this.f17457s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f17457s == null && z10 && b10 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private void l(b bVar) {
        int i10;
        int i11;
        short s10;
        e eVar = this;
        if (bVar != null) {
            eVar.f17442d.position(bVar.f17419j);
        }
        if (bVar == null) {
            c cVar = eVar.f17450l;
            i10 = cVar.f17426f;
            i11 = cVar.f17427g;
        } else {
            i10 = bVar.f17412c;
            i11 = bVar.f17413d;
        }
        int i12 = i10 * i11;
        byte[] bArr = eVar.f17447i;
        if (bArr == null || bArr.length < i12) {
            eVar.f17447i = eVar.f17441c.e(i12);
        }
        byte[] bArr2 = eVar.f17447i;
        if (eVar.f17444f == null) {
            eVar.f17444f = new short[BlockstoreClient.MAX_SIZE];
        }
        short[] sArr = eVar.f17444f;
        if (eVar.f17445g == null) {
            eVar.f17445g = new byte[BlockstoreClient.MAX_SIZE];
        }
        byte[] bArr3 = eVar.f17445g;
        if (eVar.f17446h == null) {
            eVar.f17446h = new byte[4097];
        }
        byte[] bArr4 = eVar.f17446h;
        int iP = eVar.p();
        int i13 = 1 << iP;
        int i14 = i13 + 1;
        int i15 = i13 + 2;
        int i16 = iP + 1;
        int i17 = (1 << i16) - 1;
        byte b10 = 0;
        for (int i18 = 0; i18 < i13; i18++) {
            sArr[i18] = 0;
            bArr3[i18] = (byte) i18;
        }
        byte[] bArr5 = eVar.f17443e;
        int i19 = i16;
        int i20 = i15;
        int i21 = i17;
        int i22 = 0;
        int iO = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = -1;
        while (i22 < i12) {
            if (iO == 0) {
                iO = eVar.o();
                if (iO <= 0) {
                    eVar.f17453o = 3;
                    break;
                }
                i23 = b10;
            }
            i25 += (bArr5[i23] & 255) << i24;
            i23++;
            iO--;
            int i30 = i24 + 8;
            i20 = i20;
            int i31 = i19;
            int i32 = i29;
            short[] sArr2 = sArr;
            int i33 = i27;
            while (true) {
                bArr3 = bArr3;
                if (i30 < i31) {
                    i27 = i33;
                    break;
                }
                int i34 = i25 & i21;
                i25 >>= i31;
                i30 -= i31;
                if (i34 == i13) {
                    i31 = i16;
                    i20 = i15;
                    i21 = i17;
                    i32 = -1;
                } else {
                    if (i34 == i14) {
                        i27 = i33;
                        break;
                    }
                    byte[] bArr6 = bArr4;
                    if (i32 == -1) {
                        bArr2[i26] = bArr3[i34];
                        i26++;
                        i22++;
                        i32 = i34;
                        i33 = i32;
                        bArr4 = bArr6;
                    } else {
                        if (i34 >= i20) {
                            bArr6[i28] = (byte) i33;
                            i28++;
                            s10 = i32;
                        } else {
                            s10 = i34;
                        }
                        while (s10 >= i13) {
                            bArr6[i28] = bArr3[s10];
                            i28++;
                            s10 = sArr2[s10];
                        }
                        int i35 = bArr3[s10] & 255;
                        byte b11 = (byte) i35;
                        bArr2[i26] = b11;
                        while (true) {
                            i26++;
                            i22++;
                            if (i28 <= 0) {
                                break;
                            }
                            i28--;
                            bArr2[i26] = bArr6[i28];
                        }
                        if (i20 < 4096) {
                            sArr2[i20] = (short) i32;
                            bArr3[i20] = b11;
                            i20++;
                            if ((i20 & i21) == 0 && i20 < 4096) {
                                i31++;
                                i21 += i20;
                            }
                        }
                        i32 = i34;
                        bArr4 = bArr6;
                        i33 = i35;
                    }
                }
            }
            i24 = i30;
            sArr = sArr2;
            bArr3 = bArr3;
            b10 = 0;
            i29 = i32;
            i19 = i31;
            eVar = this;
        }
        Arrays.fill(bArr2, i26, i12, b10);
    }

    private Bitmap n() {
        Boolean bool = this.f17457s;
        Bitmap bitmapA = this.f17441c.a(this.f17456r, this.f17455q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f17458t);
        bitmapA.setHasAlpha(true);
        return bitmapA;
    }

    private int o() {
        int iP = p();
        if (iP <= 0) {
            return iP;
        }
        ByteBuffer byteBuffer = this.f17442d;
        byteBuffer.get(this.f17443e, 0, Math.min(iP, byteBuffer.remaining()));
        return iP;
    }

    private int p() {
        return this.f17442d.get() & 255;
    }

    private Bitmap r(b bVar, b bVar2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f17448j;
        int i12 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f17451m;
            if (bitmap2 != null) {
                this.f17441c.c(bitmap2);
            }
            this.f17451m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f17416g == 3 && this.f17451m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i11 = bVar2.f17416g) > 0) {
            if (i11 == 2) {
                if (!bVar.f17415f) {
                    c cVar = this.f17450l;
                    int i13 = cVar.f17432l;
                    if (bVar.f17420k == null || cVar.f17430j != bVar.f17417h) {
                        i12 = i13;
                    }
                }
                int i14 = bVar2.f17413d;
                int i15 = this.f17454p;
                int i16 = i14 / i15;
                int i17 = bVar2.f17411b / i15;
                int i18 = bVar2.f17412c / i15;
                int i19 = bVar2.f17410a / i15;
                int i20 = this.f17456r;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f17456r;
                }
            } else if (i11 == 3 && (bitmap = this.f17451m) != null) {
                int i25 = this.f17456r;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f17455q);
            }
        }
        l(bVar);
        if (bVar.f17414e || this.f17454p != 1) {
            j(bVar);
        } else {
            k(bVar);
        }
        if (this.f17452n && ((i10 = bVar.f17416g) == 0 || i10 == 1)) {
            if (this.f17451m == null) {
                this.f17451m = n();
            }
            Bitmap bitmap3 = this.f17451m;
            int i26 = this.f17456r;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f17455q);
        }
        Bitmap bitmapN = n();
        int i27 = this.f17456r;
        bitmapN.setPixels(iArr, 0, i27, 0, 0, i27, this.f17455q);
        return bitmapN;
    }

    @Override // t2.a
    public synchronized Bitmap a() {
        try {
            if (this.f17450l.f17423c <= 0 || this.f17449k < 0) {
                if (Log.isLoggable(f17438u, 3)) {
                    int i10 = this.f17450l.f17423c;
                }
                this.f17453o = 1;
            }
            int i11 = this.f17453o;
            if (i11 != 1 && i11 != 2) {
                this.f17453o = 0;
                if (this.f17443e == null) {
                    this.f17443e = this.f17441c.e(Constants.MAX_HOST_LENGTH);
                }
                b bVar = (b) this.f17450l.f17425e.get(this.f17449k);
                int i12 = this.f17449k - 1;
                b bVar2 = i12 >= 0 ? (b) this.f17450l.f17425e.get(i12) : null;
                int[] iArr = bVar.f17420k;
                if (iArr == null) {
                    iArr = this.f17450l.f17421a;
                }
                this.f17439a = iArr;
                if (iArr == null) {
                    this.f17453o = 1;
                    return null;
                }
                if (bVar.f17415f) {
                    System.arraycopy(iArr, 0, this.f17440b, 0, iArr.length);
                    int[] iArr2 = this.f17440b;
                    this.f17439a = iArr2;
                    iArr2[bVar.f17417h] = 0;
                    if (bVar.f17416g == 2 && this.f17449k == 0) {
                        this.f17457s = Boolean.TRUE;
                    }
                }
                return r(bVar, bVar2);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // t2.a
    public void b() {
        this.f17449k = (this.f17449k + 1) % this.f17450l.f17423c;
    }

    @Override // t2.a
    public int c() {
        return this.f17450l.f17423c;
    }

    @Override // t2.a
    public void clear() {
        this.f17450l = null;
        byte[] bArr = this.f17447i;
        if (bArr != null) {
            this.f17441c.d(bArr);
        }
        int[] iArr = this.f17448j;
        if (iArr != null) {
            this.f17441c.f(iArr);
        }
        Bitmap bitmap = this.f17451m;
        if (bitmap != null) {
            this.f17441c.c(bitmap);
        }
        this.f17451m = null;
        this.f17442d = null;
        this.f17457s = null;
        byte[] bArr2 = this.f17443e;
        if (bArr2 != null) {
            this.f17441c.d(bArr2);
        }
    }

    @Override // t2.a
    public int d() {
        int i10;
        if (this.f17450l.f17423c <= 0 || (i10 = this.f17449k) < 0) {
            return 0;
        }
        return m(i10);
    }

    @Override // t2.a
    public void e(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f17458t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // t2.a
    public void f() {
        this.f17449k = -1;
    }

    @Override // t2.a
    public int g() {
        return this.f17449k;
    }

    @Override // t2.a
    public ByteBuffer getData() {
        return this.f17442d;
    }

    @Override // t2.a
    public int h() {
        return this.f17442d.limit() + this.f17447i.length + (this.f17448j.length * 4);
    }

    public int m(int i10) {
        if (i10 < 0) {
            return -1;
        }
        c cVar = this.f17450l;
        if (i10 < cVar.f17423c) {
            return ((b) cVar.f17425e.get(i10)).f17418i;
        }
        return -1;
    }

    public synchronized void q(c cVar, ByteBuffer byteBuffer, int i10) {
        try {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
            int iHighestOneBit = Integer.highestOneBit(i10);
            this.f17453o = 0;
            this.f17450l = cVar;
            this.f17449k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f17442d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f17442d.order(ByteOrder.LITTLE_ENDIAN);
            this.f17452n = false;
            Iterator it = cVar.f17425e.iterator();
            while (it.hasNext()) {
                if (((b) it.next()).f17416g == 3) {
                    this.f17452n = true;
                    break;
                }
            }
            this.f17454p = iHighestOneBit;
            int i11 = cVar.f17426f;
            this.f17456r = i11 / iHighestOneBit;
            int i12 = cVar.f17427g;
            this.f17455q = i12 / iHighestOneBit;
            this.f17447i = this.f17441c.e(i11 * i12);
            this.f17448j = this.f17441c.b(this.f17456r * this.f17455q);
        } catch (Throwable th) {
            throw th;
        }
    }

    public e(a.InterfaceC0247a interfaceC0247a) {
        this.f17440b = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];
        this.f17458t = Bitmap.Config.ARGB_8888;
        this.f17441c = interfaceC0247a;
        this.f17450l = new c();
    }
}
