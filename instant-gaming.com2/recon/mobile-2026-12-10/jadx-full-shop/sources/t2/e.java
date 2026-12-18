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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f17453u = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f17454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f17455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0248a f17456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f17457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f17458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short[] f17459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f17460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f17461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f17462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f17463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17464k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f17465l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f17466m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17467n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f17468o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f17469p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f17470q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f17471r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Boolean f17472s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Bitmap.Config f17473t;

    public e(a.InterfaceC0248a interfaceC0248a, c cVar, ByteBuffer byteBuffer, int i10) {
        this(interfaceC0248a);
        q(cVar, byteBuffer, i10);
    }

    private int i(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f17469p + i10; i18++) {
            byte[] bArr = this.f17462i;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f17454a[bArr[i18] & 255];
            if (i19 != 0) {
                i13 += (i19 >> 24) & Constants.MAX_HOST_LENGTH;
                i14 += (i19 >> 16) & Constants.MAX_HOST_LENGTH;
                i15 += (i19 >> 8) & Constants.MAX_HOST_LENGTH;
                i16 += i19 & Constants.MAX_HOST_LENGTH;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f17469p + i20; i21++) {
            byte[] bArr2 = this.f17462i;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f17454a[bArr2[i21] & 255];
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
        int[] iArr = this.f17463j;
        int i14 = bVar.f17428d;
        int i15 = this.f17469p;
        int i16 = i14 / i15;
        int i17 = bVar.f17426b / i15;
        int i18 = bVar.f17427c / i15;
        int i19 = bVar.f17425a / i15;
        boolean z10 = this.f17464k == 0;
        int i20 = this.f17471r;
        int i21 = this.f17470q;
        byte[] bArr = this.f17462i;
        int[] iArr2 = this.f17454a;
        Boolean bool = this.f17472s;
        int i22 = 8;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1;
        while (i24 < i16) {
            int[] iArr3 = iArr;
            if (bVar.f17429e) {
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
                int i32 = i24 * i15 * bVar.f17427c;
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
                        int i39 = i(i32, i36, bVar.f17427c);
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
        if (this.f17472s == null) {
            this.f17472s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    private void k(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f17463j;
        int i10 = bVar2.f17428d;
        int i11 = bVar2.f17426b;
        int i12 = bVar2.f17427c;
        int i13 = bVar2.f17425a;
        boolean z10 = this.f17464k == 0;
        int i14 = this.f17471r;
        byte[] bArr = this.f17462i;
        int[] iArr2 = this.f17454a;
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
            int i20 = bVar2.f17427c * i15;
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
        Boolean bool = this.f17472s;
        this.f17472s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f17472s == null && z10 && b10 != -1));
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
            eVar.f17457d.position(bVar.f17434j);
        }
        if (bVar == null) {
            c cVar = eVar.f17465l;
            i10 = cVar.f17441f;
            i11 = cVar.f17442g;
        } else {
            i10 = bVar.f17427c;
            i11 = bVar.f17428d;
        }
        int i12 = i10 * i11;
        byte[] bArr = eVar.f17462i;
        if (bArr == null || bArr.length < i12) {
            eVar.f17462i = eVar.f17456c.e(i12);
        }
        byte[] bArr2 = eVar.f17462i;
        if (eVar.f17459f == null) {
            eVar.f17459f = new short[BlockstoreClient.MAX_SIZE];
        }
        short[] sArr = eVar.f17459f;
        if (eVar.f17460g == null) {
            eVar.f17460g = new byte[BlockstoreClient.MAX_SIZE];
        }
        byte[] bArr3 = eVar.f17460g;
        if (eVar.f17461h == null) {
            eVar.f17461h = new byte[4097];
        }
        byte[] bArr4 = eVar.f17461h;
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
        byte[] bArr5 = eVar.f17458e;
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
                    eVar.f17468o = 3;
                    break;
                }
                i23 = b10;
            }
            i25 += (bArr5[i23] & 255) << i24;
            i23++;
            iO--;
            int i30 = i24 + 8;
            i20 = i20;
            int i31 = i29;
            int i32 = i19;
            short[] sArr2 = sArr;
            int i33 = i28;
            while (true) {
                bArr3 = bArr3;
                if (i30 < i32) {
                    i28 = i33;
                    break;
                }
                int i34 = i25 & i21;
                i25 >>= i32;
                i30 -= i32;
                if (i34 == i13) {
                    i32 = i16;
                    i20 = i15;
                    i21 = i17;
                    i31 = -1;
                } else {
                    if (i34 == i14) {
                        i28 = i33;
                        break;
                    }
                    byte[] bArr6 = bArr4;
                    if (i31 == -1) {
                        bArr2[i26] = bArr3[i34];
                        i26++;
                        i22++;
                        i31 = i34;
                        i33 = i31;
                        bArr4 = bArr6;
                    } else {
                        if (i34 >= i20) {
                            bArr6[i27] = (byte) i33;
                            i27++;
                            s10 = i31;
                        } else {
                            s10 = i34;
                        }
                        while (s10 >= i13) {
                            bArr6[i27] = bArr3[s10];
                            i27++;
                            s10 = sArr2[s10];
                        }
                        int i35 = bArr3[s10] & 255;
                        byte b11 = (byte) i35;
                        bArr2[i26] = b11;
                        while (true) {
                            i26++;
                            i22++;
                            if (i27 <= 0) {
                                break;
                            }
                            i27--;
                            bArr2[i26] = bArr6[i27];
                        }
                        if (i20 < 4096) {
                            sArr2[i20] = (short) i31;
                            bArr3[i20] = b11;
                            i20++;
                            if ((i20 & i21) == 0 && i20 < 4096) {
                                i32++;
                                i21 += i20;
                            }
                        }
                        i31 = i34;
                        bArr4 = bArr6;
                        i33 = i35;
                    }
                }
            }
            i24 = i30;
            sArr = sArr2;
            bArr3 = bArr3;
            b10 = 0;
            i29 = i31;
            i19 = i32;
            eVar = this;
        }
        Arrays.fill(bArr2, i26, i12, b10);
    }

    private Bitmap n() {
        Boolean bool = this.f17472s;
        Bitmap bitmapA = this.f17456c.a(this.f17471r, this.f17470q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f17473t);
        bitmapA.setHasAlpha(true);
        return bitmapA;
    }

    private int o() {
        int iP = p();
        if (iP <= 0) {
            return iP;
        }
        ByteBuffer byteBuffer = this.f17457d;
        byteBuffer.get(this.f17458e, 0, Math.min(iP, byteBuffer.remaining()));
        return iP;
    }

    private int p() {
        return this.f17457d.get() & 255;
    }

    private Bitmap r(b bVar, b bVar2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f17463j;
        int i12 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f17466m;
            if (bitmap2 != null) {
                this.f17456c.c(bitmap2);
            }
            this.f17466m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f17431g == 3 && this.f17466m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i11 = bVar2.f17431g) > 0) {
            if (i11 == 2) {
                if (!bVar.f17430f) {
                    c cVar = this.f17465l;
                    int i13 = cVar.f17447l;
                    if (bVar.f17435k == null || cVar.f17445j != bVar.f17432h) {
                        i12 = i13;
                    }
                }
                int i14 = bVar2.f17428d;
                int i15 = this.f17469p;
                int i16 = i14 / i15;
                int i17 = bVar2.f17426b / i15;
                int i18 = bVar2.f17427c / i15;
                int i19 = bVar2.f17425a / i15;
                int i20 = this.f17471r;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f17471r;
                }
            } else if (i11 == 3 && (bitmap = this.f17466m) != null) {
                int i25 = this.f17471r;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f17470q);
            }
        }
        l(bVar);
        if (bVar.f17429e || this.f17469p != 1) {
            j(bVar);
        } else {
            k(bVar);
        }
        if (this.f17467n && ((i10 = bVar.f17431g) == 0 || i10 == 1)) {
            if (this.f17466m == null) {
                this.f17466m = n();
            }
            Bitmap bitmap3 = this.f17466m;
            int i26 = this.f17471r;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f17470q);
        }
        Bitmap bitmapN = n();
        int i27 = this.f17471r;
        bitmapN.setPixels(iArr, 0, i27, 0, 0, i27, this.f17470q);
        return bitmapN;
    }

    @Override // t2.a
    public synchronized Bitmap a() {
        try {
            if (this.f17465l.f17438c <= 0 || this.f17464k < 0) {
                if (Log.isLoggable(f17453u, 3)) {
                    int i10 = this.f17465l.f17438c;
                }
                this.f17468o = 1;
            }
            int i11 = this.f17468o;
            if (i11 != 1 && i11 != 2) {
                this.f17468o = 0;
                if (this.f17458e == null) {
                    this.f17458e = this.f17456c.e(Constants.MAX_HOST_LENGTH);
                }
                b bVar = (b) this.f17465l.f17440e.get(this.f17464k);
                int i12 = this.f17464k - 1;
                b bVar2 = i12 >= 0 ? (b) this.f17465l.f17440e.get(i12) : null;
                int[] iArr = bVar.f17435k;
                if (iArr == null) {
                    iArr = this.f17465l.f17436a;
                }
                this.f17454a = iArr;
                if (iArr == null) {
                    this.f17468o = 1;
                    return null;
                }
                if (bVar.f17430f) {
                    System.arraycopy(iArr, 0, this.f17455b, 0, iArr.length);
                    int[] iArr2 = this.f17455b;
                    this.f17454a = iArr2;
                    iArr2[bVar.f17432h] = 0;
                    if (bVar.f17431g == 2 && this.f17464k == 0) {
                        this.f17472s = Boolean.TRUE;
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
        this.f17464k = (this.f17464k + 1) % this.f17465l.f17438c;
    }

    @Override // t2.a
    public int c() {
        return this.f17465l.f17438c;
    }

    @Override // t2.a
    public void clear() {
        this.f17465l = null;
        byte[] bArr = this.f17462i;
        if (bArr != null) {
            this.f17456c.d(bArr);
        }
        int[] iArr = this.f17463j;
        if (iArr != null) {
            this.f17456c.f(iArr);
        }
        Bitmap bitmap = this.f17466m;
        if (bitmap != null) {
            this.f17456c.c(bitmap);
        }
        this.f17466m = null;
        this.f17457d = null;
        this.f17472s = null;
        byte[] bArr2 = this.f17458e;
        if (bArr2 != null) {
            this.f17456c.d(bArr2);
        }
    }

    @Override // t2.a
    public int d() {
        int i10;
        if (this.f17465l.f17438c <= 0 || (i10 = this.f17464k) < 0) {
            return 0;
        }
        return m(i10);
    }

    @Override // t2.a
    public void e(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f17473t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // t2.a
    public void f() {
        this.f17464k = -1;
    }

    @Override // t2.a
    public int g() {
        return this.f17464k;
    }

    @Override // t2.a
    public ByteBuffer getData() {
        return this.f17457d;
    }

    @Override // t2.a
    public int h() {
        return this.f17457d.limit() + this.f17462i.length + (this.f17463j.length * 4);
    }

    public int m(int i10) {
        if (i10 < 0) {
            return -1;
        }
        c cVar = this.f17465l;
        if (i10 < cVar.f17438c) {
            return ((b) cVar.f17440e.get(i10)).f17433i;
        }
        return -1;
    }

    public synchronized void q(c cVar, ByteBuffer byteBuffer, int i10) {
        try {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
            int iHighestOneBit = Integer.highestOneBit(i10);
            this.f17468o = 0;
            this.f17465l = cVar;
            this.f17464k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f17457d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f17457d.order(ByteOrder.LITTLE_ENDIAN);
            this.f17467n = false;
            Iterator it = cVar.f17440e.iterator();
            while (it.hasNext()) {
                if (((b) it.next()).f17431g == 3) {
                    this.f17467n = true;
                    break;
                }
            }
            this.f17469p = iHighestOneBit;
            int i11 = cVar.f17441f;
            this.f17471r = i11 / iHighestOneBit;
            int i12 = cVar.f17442g;
            this.f17470q = i12 / iHighestOneBit;
            this.f17462i = this.f17456c.e(i11 * i12);
            this.f17463j = this.f17456c.b(this.f17471r * this.f17470q);
        } catch (Throwable th) {
            throw th;
        }
    }

    public e(a.InterfaceC0248a interfaceC0248a) {
        this.f17455b = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];
        this.f17473t = Bitmap.Config.ARGB_8888;
        this.f17456c = interfaceC0248a;
        this.f17465l = new c();
    }
}
