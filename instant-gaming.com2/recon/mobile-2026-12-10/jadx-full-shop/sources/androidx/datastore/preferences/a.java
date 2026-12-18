package androidx.datastore.preferences;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final File a(Context context, String name) {
        j.f(context, "<this>");
        j.f(name, "name");
        return c1.a.a(context, name + ".preferences_pb");
    }
}
