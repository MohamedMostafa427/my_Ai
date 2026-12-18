package p8;

import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends Random {
    @Override // kotlin.random.Random
    public int b(int i10) {
        return c.d(g().nextInt(), i10);
    }

    @Override // kotlin.random.Random
    public double c() {
        return g().nextDouble();
    }

    @Override // kotlin.random.Random
    public int d() {
        return g().nextInt();
    }

    @Override // kotlin.random.Random
    public int e(int i10) {
        return g().nextInt(i10);
    }

    public abstract java.util.Random g();
}
