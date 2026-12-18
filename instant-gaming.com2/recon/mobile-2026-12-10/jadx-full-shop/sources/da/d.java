package da;

import android.os.Looper;
import ca.e;
import ca.g;
import ca.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class d implements g {
    @Override // ca.g
    public boolean a() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    @Override // ca.g
    public k b(ca.c cVar) {
        return new e(cVar, Looper.getMainLooper(), 10);
    }
}
