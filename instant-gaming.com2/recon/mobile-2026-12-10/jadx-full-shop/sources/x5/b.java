package x5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f18285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f18286b;

    public b(float f10, d dVar) {
        while (dVar instanceof b) {
            dVar = ((b) dVar).f18285a;
            f10 += ((b) dVar).f18286b;
        }
        this.f18285a = dVar;
        this.f18286b = f10;
    }

    @Override // x5.d
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f18285a.a(rectF) + this.f18286b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f18285a.equals(bVar.f18285a) && this.f18286b == bVar.f18286b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18285a, Float.valueOf(this.f18286b)});
    }
}
