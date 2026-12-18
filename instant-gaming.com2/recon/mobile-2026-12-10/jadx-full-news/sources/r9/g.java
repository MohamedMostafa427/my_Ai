package r9;

import com.google.android.gms.common.api.Api;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17208c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f17210b = new int[10];

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public final int a(int i10) {
        return this.f17210b[i10];
    }

    public final int b() {
        if ((this.f17209a & 2) != 0) {
            return this.f17210b[1];
        }
        return -1;
    }

    public final int c() {
        if ((this.f17209a & 128) != 0) {
            return this.f17210b[7];
        }
        return 65535;
    }

    public final int d() {
        return (this.f17209a & 16) != 0 ? this.f17210b[4] : Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    public final int e(int i10) {
        return (this.f17209a & 32) != 0 ? this.f17210b[5] : i10;
    }

    public final boolean f(int i10) {
        return ((1 << i10) & this.f17209a) != 0;
    }

    public final void g(g other) {
        k.f(other, "other");
        for (int i10 = 0; i10 < 10; i10++) {
            if (other.f(i10)) {
                h(i10, other.a(i10));
            }
        }
    }

    public final g h(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f17210b;
            if (i10 < iArr.length) {
                this.f17209a = (1 << i10) | this.f17209a;
                iArr[i10] = i11;
            }
        }
        return this;
    }

    public final int i() {
        return Integer.bitCount(this.f17209a);
    }
}
