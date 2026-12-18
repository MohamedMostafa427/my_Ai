package g3;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements t2.a.InterfaceC0248a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x2.d f13488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x2.b f13489b;

    public b(x2.d dVar, x2.b bVar) {
        this.f13488a = dVar;
        this.f13489b = bVar;
    }

    @Override // t2.a.InterfaceC0248a
    public Bitmap a(int i10, int i11, Bitmap.Config config) {
        return this.f13488a.e(i10, i11, config);
    }

    @Override // t2.a.InterfaceC0248a
    public int[] b(int i10) {
        x2.b bVar = this.f13489b;
        return bVar == null ? new int[i10] : (int[]) bVar.d(i10, int[].class);
    }

    @Override // t2.a.InterfaceC0248a
    public void c(Bitmap bitmap) {
        this.f13488a.c(bitmap);
    }

    @Override // t2.a.InterfaceC0248a
    public void d(byte[] bArr) {
        x2.b bVar = this.f13489b;
        if (bVar == null) {
            return;
        }
        bVar.put(bArr);
    }

    @Override // t2.a.InterfaceC0248a
    public byte[] e(int i10) {
        x2.b bVar = this.f13489b;
        return bVar == null ? new byte[i10] : (byte[]) bVar.d(i10, byte[].class);
    }

    @Override // t2.a.InterfaceC0248a
    public void f(int[] iArr) {
        x2.b bVar = this.f13489b;
        if (bVar == null) {
            return;
        }
        bVar.put(iArr);
    }
}
