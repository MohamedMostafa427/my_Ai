package b2;

import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements a2.d.c {
    @Override // a2.d.c
    public a2.d a(a2.d.b configuration) {
        k.f(configuration, "configuration");
        return new FrameworkSQLiteOpenHelper(configuration.f111a, configuration.f112b, configuration.f113c, configuration.f114d, configuration.f115e);
    }
}
