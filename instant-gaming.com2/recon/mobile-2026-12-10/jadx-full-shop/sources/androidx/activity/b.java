package androidx.activity;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f443e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f447d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public b(float f10, float f11, float f12, int i10) {
        this.f444a = f10;
        this.f445b = f11;
        this.f446c = f12;
        this.f447d = i10;
    }

    public final float a() {
        return this.f446c;
    }

    public final int b() {
        return this.f447d;
    }

    public final float c() {
        return this.f445b;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.f444a + ", touchY=" + this.f445b + ", progress=" + this.f446c + ", swipeEdge=" + this.f447d + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(BackEvent backEvent) {
        kotlin.jvm.internal.j.f(backEvent, "backEvent");
        androidx.activity.a aVar = androidx.activity.a.f442a;
        this(aVar.c(backEvent), aVar.d(backEvent), aVar.a(backEvent), aVar.b(backEvent));
    }
}
