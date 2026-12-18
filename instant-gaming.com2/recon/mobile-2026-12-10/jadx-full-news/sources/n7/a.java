package n7;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f15835h = new a(4201, BlockstoreClient.MAX_SIZE, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f15836i = new a(1033, 1024, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f15837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f15838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f15839l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f15840m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f15841n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f15842o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f15843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f15844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f15845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f15846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f15848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f15849g;

    static {
        a aVar = new a(67, 64, 1);
        f15837j = aVar;
        f15838k = new a(19, 16, 1);
        f15839l = new a(285, UserVerificationMethods.USER_VERIFY_HANDPRINT, 0);
        a aVar2 = new a(301, UserVerificationMethods.USER_VERIFY_HANDPRINT, 1);
        f15840m = aVar2;
        f15841n = aVar2;
        f15842o = aVar;
    }

    public a(int i10, int i11, int i12) {
        this.f15848f = i10;
        this.f15847e = i11;
        this.f15849g = i12;
        this.f15843a = new int[i11];
        this.f15844b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f15843a[i14] = i13;
            i13 <<= 1;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f15844b[this.f15843a[i15]] = i15;
        }
        this.f15845c = new b(this, new int[]{0});
        this.f15846d = new b(this, new int[]{1});
    }

    static int a(int i10, int i11) {
        return i10 ^ i11;
    }

    b b(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f15845c;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new b(this, iArr);
    }

    int c(int i10) {
        return this.f15843a[i10];
    }

    public int d() {
        return this.f15849g;
    }

    b e() {
        return this.f15845c;
    }

    int f(int i10) {
        if (i10 != 0) {
            return this.f15843a[(this.f15847e - this.f15844b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    int g(int i10) {
        if (i10 != 0) {
            return this.f15844b[i10];
        }
        throw new IllegalArgumentException();
    }

    int h(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f15843a;
        int[] iArr2 = this.f15844b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f15847e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f15848f) + ',' + this.f15847e + ')';
    }
}
