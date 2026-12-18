package y4;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f18713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h5.a f18714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h5.a f18715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18716d;

    b(Context context, h5.a aVar, h5.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f18713a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f18714b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f18715c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f18716d = str;
    }

    @Override // y4.f
    public Context b() {
        return this.f18713a;
    }

    @Override // y4.f
    public String c() {
        return this.f18716d;
    }

    @Override // y4.f
    public h5.a d() {
        return this.f18715c;
    }

    @Override // y4.f
    public h5.a e() {
        return this.f18714b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f18713a.equals(fVar.b()) && this.f18714b.equals(fVar.e()) && this.f18715c.equals(fVar.d()) && this.f18716d.equals(fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f18713a.hashCode() ^ 1000003) * 1000003) ^ this.f18714b.hashCode()) * 1000003) ^ this.f18715c.hashCode()) * 1000003) ^ this.f18716d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f18713a + ", wallClock=" + this.f18714b + ", monotonicClock=" + this.f18715c + ", backendName=" + this.f18716d + "}";
    }
}
