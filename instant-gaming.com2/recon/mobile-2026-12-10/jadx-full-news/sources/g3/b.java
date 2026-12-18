package g3;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements t2.a.InterfaceC0247a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x2.d f13471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x2.b f13472b;

    public b(x2.d dVar, x2.b bVar) {
        this.f13471a = dVar;
        this.f13472b = bVar;
    }

    @Override // t2.a.InterfaceC0247a
    public Bitmap a(int i10, int i11, Bitmap.Config config) {
        return this.f13471a.e(i10, i11, config);
    }

    @Override // t2.a.InterfaceC0247a
    public int[] b(int i10) {
        x2.b bVar = this.f13472b;
        return bVar == null ? new int[i10] : (int[]) bVar.d(i10, int[].class);
    }

    @Override // t2.a.InterfaceC0247a
    public void c(Bitmap bitmap) {
        this.f13471a.c(bitmap);
    }

    @Override // t2.a.InterfaceC0247a
    public void d(byte[] bArr) {
        x2.b bVar = this.f13472b;
        if (bVar == null) {
            return;
        }
        bVar.put(bArr);
    }

    @Override // t2.a.InterfaceC0247a
    public byte[] e(int i10) {
        x2.b bVar = this.f13472b;
        return bVar == null ? new byte[i10] : (byte[]) bVar.d(i10, byte[].class);
    }

    @Override // t2.a.InterfaceC0247a
    public void f(int[] iArr) {
        x2.b bVar = this.f13472b;
        if (bVar == null) {
            return;
        }
        bVar.put(iArr);
    }
}
