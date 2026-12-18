package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f5083b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f5082a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f5084c = new ArrayList();

    public v(View view) {
        this.f5083b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f5083b == vVar.f5083b && this.f5082a.equals(vVar.f5082a);
    }

    public int hashCode() {
        return (this.f5083b.hashCode() * 31) + this.f5082a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f5083b + "\n") + "    values:";
        for (String str2 : this.f5082a.keySet()) {
            str = str + "    " + str2 + ": " + this.f5082a.get(str2) + "\n";
        }
        return str;
    }
}
