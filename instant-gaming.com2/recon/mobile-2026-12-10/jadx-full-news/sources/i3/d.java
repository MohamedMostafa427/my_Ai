package i3;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13712a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b.a f13713c;

    d(Context context, b.a aVar) {
        this.f13712a = context.getApplicationContext();
        this.f13713c = aVar;
    }

    private void b() {
        r.a(this.f13712a).d(this.f13713c);
    }

    private void f() {
        r.a(this.f13712a).e(this.f13713c);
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
