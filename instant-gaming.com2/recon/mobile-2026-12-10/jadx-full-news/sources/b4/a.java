package b4;

import a8.i;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0091a f6127d = new C0091a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f6128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f6130c;

    /* JADX INFO: renamed from: b4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0091a {
        public /* synthetic */ C0091a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(int[] iArr) {
            if (iArr.length == 0) {
                throw new UnsupportedOperationException("Empty array can't be reduced.");
            }
            int i10 = iArr[0];
            i it = new r8.f(1, kotlin.collections.e.E(iArr)).iterator();
            while (it.hasNext()) {
                i10 *= iArr[it.nextInt()];
            }
            return i10;
        }

        private C0091a() {
        }
    }

    public a(int[] shape) {
        k.f(shape, "shape");
        this.f6128a = shape;
        int iB = f6127d.b(shape);
        this.f6129b = iB;
        this.f6130c = new float[iB];
    }

    public final float[] a() {
        return this.f6130c;
    }

    public final int b(int i10) {
        return this.f6128a[i10];
    }

    public final int c() {
        return this.f6128a.length;
    }

    public final void d(int[] shape) {
        k.f(shape, "shape");
        this.f6128a = shape;
        int iB = f6127d.b(shape);
        float[] fArr = new float[iB];
        System.arraycopy(this.f6130c, 0, fArr, 0, Math.min(this.f6129b, iB));
        this.f6130c = fArr;
        this.f6129b = iB;
    }
}
