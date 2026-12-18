package androidx.activity;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f448e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f452d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public b(float f10, float f11, float f12, int i10) {
        this.f449a = f10;
        this.f450b = f11;
        this.f451c = f12;
        this.f452d = i10;
    }

    public final float a() {
        return this.f451c;
    }

    public final int b() {
        return this.f452d;
    }

    public final float c() {
        return this.f450b;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.f449a + ", touchY=" + this.f450b + ", progress=" + this.f451c + ", swipeEdge=" + this.f452d + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(BackEvent backEvent) {
        kotlin.jvm.internal.k.f(backEvent, "backEvent");
        androidx.activity.a aVar = androidx.activity.a.f447a;
        this(aVar.c(backEvent), aVar.d(backEvent), aVar.a(backEvent), aVar.b(backEvent));
    }
}
