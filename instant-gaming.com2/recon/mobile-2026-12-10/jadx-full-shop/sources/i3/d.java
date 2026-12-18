package i3;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13729a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b.a f13730c;

    d(Context context, b.a aVar) {
        this.f13729a = context.getApplicationContext();
        this.f13730c = aVar;
    }

    private void b() {
        r.a(this.f13729a).d(this.f13730c);
    }

    private void f() {
        r.a(this.f13729a).e(this.f13730c);
    }

    @Override // i3.l
    public void onStart() {
        b();
    }

    @Override // i3.l
    public void onStop() {
        f();
    }

    @Override // i3.l
    public void onDestroy() {
    }
}
