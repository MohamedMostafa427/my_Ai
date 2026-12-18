package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f2824a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f2825c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        Intent e();
    }

    private w(Context context) {
        this.f2825c = context;
    }

    public static w g(Context context) {
        return new w(context);
    }

    public w c(Intent intent) {
        this.f2824a.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w e(Activity activity) {
        Intent intentE = activity instanceof a ? ((a) activity).e() : null;
        if (intentE == null) {
            intentE = k.a(activity);
        }
        if (intentE != null) {
            ComponentName component = intentE.getComponent();
            if (component == null) {
                component = intentE.resolveActivity(this.f2825c.getPackageManager());
            }
            f(component);
            c(intentE);
        }
        return this;
    }

    public w f(ComponentName componentName) {
        int size = this.f2824a.size();
        try {
            Intent intentB = k.b(this.f2825c, componentName);
            while (intentB != null) {
                this.f2824a.add(size, intentB);
                intentB = k.b(this.f2825c, intentB.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public void h() {
        i(null);
    }

    public void i(Bundle bundle) {
        if (this.f2824a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f2824a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (d0.a.o(this.f2825c, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f2825c.startActivity(intent);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f2824a.iterator();
    }
}
