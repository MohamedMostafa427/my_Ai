package s;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.app.g;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f17232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f17233b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Intent f17234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList f17235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bundle f17236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList f17237d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f17238e;

        public a(e eVar) {
            Intent intent = new Intent("android.intent.action.VIEW");
            this.f17234a = intent;
            this.f17235b = null;
            this.f17236c = null;
            this.f17237d = null;
            this.f17238e = true;
            if (eVar != null) {
                intent.setPackage(eVar.b().getPackageName());
            }
            Bundle bundle = new Bundle();
            g.b(bundle, "android.support.customtabs.extra.SESSION", eVar != null ? eVar.a() : null);
            intent.putExtras(bundle);
        }

        public c a() {
            ArrayList<? extends Parcelable> arrayList = this.f17235b;
            if (arrayList != null) {
                this.f17234a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f17237d;
            if (arrayList2 != null) {
                this.f17234a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f17234a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f17238e);
            return new c(this.f17234a, this.f17236c);
        }
    }

    c(Intent intent, Bundle bundle) {
        this.f17232a = intent;
        this.f17233b = bundle;
    }

    public void a(Context context, Uri uri) {
        this.f17232a.setData(uri);
        d0.a.p(context, this.f17232a, this.f17233b);
    }
}
