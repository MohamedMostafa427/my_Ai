package k9;

import java.util.List;
import kotlin.collections.k;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public /* synthetic */ b(f fVar) {
        this();
    }

    public static /* synthetic */ d9.b b(b bVar, s8.c cVar, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i10 & 2) != 0) {
            list = k.l();
        }
        return bVar.a(cVar, list);
    }

    public abstract d9.b a(s8.c cVar, List list);

    private b() {
    }
}
