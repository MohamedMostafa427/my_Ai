package m3;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15592a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15593c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l3.b f15594e;

    public a() {
        this(RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION);
    }

    @Override // m3.d
    public final void c(c cVar) {
        cVar.d(this.f15592a, this.f15593c);
    }

    @Override // m3.d
    public final l3.b h() {
        return this.f15594e;
    }

    @Override // m3.d
    public final void j(l3.b bVar) {
        this.f15594e = bVar;
    }

    public a(int i10, int i11) {
        if (l.u(i10, i11)) {
            this.f15592a = i10;
            this.f15593c = i11;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i10 + " and height: " + i11);
    }

    @Override // i3.l
    public void onDestroy() {
    }

    @Override // i3.l
    public void onStart() {
    }

    @Override // i3.l
    public void onStop() {
    }

    @Override // m3.d
    public final void a(c cVar) {
    }

    @Override // m3.d
    public void d(Drawable drawable) {
    }

    @Override // m3.d
    public void e(Drawable drawable) {
    }
}
