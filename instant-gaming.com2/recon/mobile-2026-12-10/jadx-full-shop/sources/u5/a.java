package u5;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f17628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0253a f17629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17630c;

    /* JADX INFO: renamed from: u5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface InterfaceC0253a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0253a interfaceC0253a, Typeface typeface) {
        this.f17628a = typeface;
        this.f17629b = interfaceC0253a;
    }

    private void d(Typeface typeface) {
        if (this.f17630c) {
            return;
        }
        this.f17629b.a(typeface);
    }

    @Override // u5.f
    public void a(int i10) {
        d(this.f17628a);
    }

    @Override // u5.f
    public void b(Typeface typeface, boolean z10) {
        d(typeface);
    }

    public void c() {
        this.f17630c = true;
    }
}
