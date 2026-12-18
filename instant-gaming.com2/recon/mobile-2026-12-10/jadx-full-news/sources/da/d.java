package da;

import android.os.Looper;
import ca.e;
import ca.g;
import ca.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
