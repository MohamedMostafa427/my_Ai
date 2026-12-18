package m3;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15608a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15609c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l3.b f15610e;

    public a() {
        this(RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION);
    }

    @Override // m3.d
    public final void c(c cVar) {
        cVar.d(this.f15608a, this.f15609c);
    }

    @Override // m3.d
    public final l3.b h() {
        return this.f15610e;
    }

    @Override // m3.d
    public final void j(l3.b bVar) {
        this.f15610e = bVar;
    }

    public a(int i10, int i11) {
        if (l.u(i10, i11)) {
            this.f15608a = i10;
            this.f15609c = i11;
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
