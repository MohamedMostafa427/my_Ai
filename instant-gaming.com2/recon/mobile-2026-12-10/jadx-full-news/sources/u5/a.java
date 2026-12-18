package u5;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f17613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0252a f17614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17615c;

    /* JADX INFO: renamed from: u5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface InterfaceC0252a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0252a interfaceC0252a, Typeface typeface) {
        this.f17613a = typeface;
        this.f17614b = interfaceC0252a;
    }

    private void d(Typeface typeface) {
        if (this.f17615c) {
            return;
        }
        this.f17614b.a(typeface);
    }

    @Override // u5.f
    public void a(int i10) {
        d(this.f17613a);
    }

    @Override // u5.f
    public void b(Typeface typeface, boolean z10) {
        d(typeface);
    }

    public void c() {
        this.f17615c = true;
    }
}
