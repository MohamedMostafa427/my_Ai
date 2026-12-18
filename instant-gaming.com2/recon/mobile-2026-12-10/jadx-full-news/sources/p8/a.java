package p8;

import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
