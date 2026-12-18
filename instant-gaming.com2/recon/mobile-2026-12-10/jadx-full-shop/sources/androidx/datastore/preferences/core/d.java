package androidx.datastore.preferences.core;

import java.util.Arrays;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final c a() {
        return new MutablePreferences(null, true, 1, null);
    }

    public static final MutablePreferences b(c.b... pairs) {
        j.f(pairs, "pairs");
        MutablePreferences mutablePreferences = new MutablePreferences(null, false, 1, null);
        mutablePreferences.h((c.b[]) Arrays.copyOf(pairs, pairs.length));
        return mutablePreferences;
    }
}
