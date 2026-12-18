package x2;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
