package x5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f18268a;

    public a(float f10) {
        this.f18268a = f10;
    }

    @Override // x5.d
    public float a(RectF rectF) {
        return this.f18268a;
    }

    public float b() {
        return this.f18268a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f18268a == ((a) obj).f18268a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f18268a)});
    }

    public String toString() {
        return b() + "px";
    }
}
