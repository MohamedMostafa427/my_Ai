package androidx.datastore.preferences.core;

import java.util.Arrays;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final c a() {
        return new MutablePreferences(null, true, 1, null);
    }

    public static final MutablePreferences b(c.b... pairs) {
        k.f(pairs, "pairs");
        MutablePreferences mutablePreferences = new MutablePreferences(null, false, 1, null);
        mutablePreferences.h((c.b[]) Arrays.copyOf(pairs, pairs.length));
        return mutablePreferences;
    }
}
