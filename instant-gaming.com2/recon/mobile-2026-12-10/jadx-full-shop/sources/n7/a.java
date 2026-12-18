package n7;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f15851h = new a(4201, BlockstoreClient.MAX_SIZE, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f15852i = new a(1033, 1024, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f15853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f15854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f15855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f15856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f15857n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f15858o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f15859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f15860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f15861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f15862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f15864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f15865g;

    static {
        a aVar = new a(67, 64, 1);
        f15853j = aVar;
        f15854k = new a(19, 16, 1);
        f15855l = new a(285, UserVerificationMethods.USER_VERIFY_HANDPRINT, 0);
        a aVar2 = new a(301, UserVerificationMethods.USER_VERIFY_HANDPRINT, 1);
        f15856m = aVar2;
        f15857n = aVar2;
        f15858o = aVar;
    }

    public a(int i10, int i11, int i12) {
        this.f15864f = i10;
        this.f15863e = i11;
        this.f15865g = i12;
        this.f15859a = new int[i11];
        this.f15860b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f15859a[i14] = i13;
            i13 <<= 1;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f15860b[this.f15859a[i15]] = i15;
        }
        this.f15861c = new b(this, new int[]{0});
        this.f15862d = new b(this, new int[]{1});
    }

    static int a(int i10, int i11) {
        return i10 ^ i11;
    }

    b b(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f15861c;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new b(this, iArr);
    }

    int c(int i10) {
        return this.f15859a[i10];
    }

    public int d() {
        return this.f15865g;
    }

    b e() {
        return this.f15861c;
    }

    int f(int i10) {
        if (i10 != 0) {
            return this.f15859a[(this.f15863e - this.f15860b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    int g(int i10) {
        if (i10 != 0) {
            return this.f15860b[i10];
        }
        throw new IllegalArgumentException();
    }

    int h(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f15859a;
        int[] iArr2 = this.f15860b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f15863e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f15864f) + ',' + this.f15863e + ')';
    }
}
