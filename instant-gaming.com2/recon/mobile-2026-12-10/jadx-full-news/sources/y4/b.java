package y4;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f18697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h5.a f18698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h5.a f18699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18700d;

    b(Context context, h5.a aVar, h5.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f18697a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f18698b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f18699c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f18700d = str;
    }

    @Override // y4.f
    public Context b() {
        return this.f18697a;
    }

    @Override // y4.f
    public String c() {
        return this.f18700d;
    }

    @Override // y4.f
    public h5.a d() {
        return this.f18699c;
    }

    @Override // y4.f
    public h5.a e() {
        return this.f18698b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f18697a.equals(fVar.b()) && this.f18698b.equals(fVar.e()) && this.f18699c.equals(fVar.d()) && this.f18700d.equals(fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f18697a.hashCode() ^ 1000003) * 1000003) ^ this.f18698b.hashCode()) * 1000003) ^ this.f18699c.hashCode()) * 1000003) ^ this.f18700d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f18697a + ", wallClock=" + this.f18698b + ", monotonicClock=" + this.f18699c + ", backendName=" + this.f18700d + "}";
    }
}
