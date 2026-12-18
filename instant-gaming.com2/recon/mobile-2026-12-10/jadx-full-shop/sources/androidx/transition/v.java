package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f5078b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f5077a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f5079c = new ArrayList();

    public v(View view) {
        this.f5078b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f5078b == vVar.f5078b && this.f5077a.equals(vVar.f5077a);
    }

    public int hashCode() {
        return (this.f5078b.hashCode() * 31) + this.f5077a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f5078b + "\n") + "    values:";
        for (String str2 : this.f5077a.keySet()) {
            str = str + "    " + str2 + ": " + this.f5077a.get(str2) + "\n";
        }
        return str;
    }
}
