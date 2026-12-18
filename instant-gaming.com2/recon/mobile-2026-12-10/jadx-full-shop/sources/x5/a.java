package x5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f18284a;

    public a(float f10) {
        this.f18284a = f10;
    }

    @Override // x5.d
    public float a(RectF rectF) {
        return this.f18284a;
    }

    public float b() {
        return this.f18284a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f18284a == ((a) obj).f18284a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f18284a)});
    }

    public String toString() {
        return b() + "px";
    }
}
