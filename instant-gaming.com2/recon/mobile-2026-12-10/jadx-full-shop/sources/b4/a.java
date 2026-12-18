package b4;

import a8.i;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0091a f6122d = new C0091a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f6123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f6125c;

    /* JADX INFO: renamed from: b4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        j.f(shape, "shape");
        this.f6123a = shape;
        int iB = f6122d.b(shape);
        this.f6124b = iB;
        this.f6125c = new float[iB];
    }

    public final float[] a() {
        return this.f6125c;
    }

    public final int b(int i10) {
        return this.f6123a[i10];
    }

    public final int c() {
        return this.f6123a.length;
    }

    public final void d(int[] shape) {
        j.f(shape, "shape");
        this.f6123a = shape;
        int iB = f6122d.b(shape);
        float[] fArr = new float[iB];
        System.arraycopy(this.f6125c, 0, fArr, 0, Math.min(this.f6124b, iB));
        this.f6125c = fArr;
        this.f6124b = iB;
    }
}
