package x5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f18352a;

    public m(float f10) {
        this.f18352a = f10;
    }

    private static float b(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // x5.d
    public float a(RectF rectF) {
        return this.f18352a * b(rectF);
    }

    public float c() {
        return this.f18352a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f18352a == ((m) obj).f18352a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f18352a)});
    }

    public String toString() {
        return ((int) (c() * 100.0f)) + "%";
    }
}
