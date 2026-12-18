package x5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f18269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f18270b;

    public b(float f10, d dVar) {
        while (dVar instanceof b) {
            dVar = ((b) dVar).f18269a;
            f10 += ((b) dVar).f18270b;
        }
        this.f18269a = dVar;
        this.f18270b = f10;
    }

    @Override // x5.d
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f18269a.a(rectF) + this.f18270b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f18269a.equals(bVar.f18269a) && this.f18270b == bVar.f18270b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18269a, Float.valueOf(this.f18270b)});
    }
}
