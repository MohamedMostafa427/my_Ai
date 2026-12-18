package x2;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class e implements d {
    @Override // x2.d
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // x2.d
    public Bitmap d(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // x2.d
    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        return d(i10, i11, config);
    }

    @Override // x2.d
    public void b() {
    }

    @Override // x2.d
    public void a(int i10) {
    }
}
