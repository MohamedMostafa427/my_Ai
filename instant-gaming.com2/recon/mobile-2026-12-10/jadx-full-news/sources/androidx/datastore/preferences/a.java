package androidx.datastore.preferences;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final File a(Context context, String name) {
        k.f(context, "<this>");
        k.f(name, "name");
        return c1.a.a(context, name + ".preferences_pb");
    }
}
