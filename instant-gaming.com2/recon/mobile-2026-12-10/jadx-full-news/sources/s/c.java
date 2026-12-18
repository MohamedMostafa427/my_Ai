package s;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.app.g;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f17216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f17217b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Intent f17218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList f17219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bundle f17220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList f17221d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f17222e;

        public a(e eVar) {
            Intent intent = new Intent("android.intent.action.VIEW");
            this.f17218a = intent;
            this.f17219b = null;
            this.f17220c = null;
            this.f17221d = null;
            this.f17222e = true;
            if (eVar != null) {
                intent.setPackage(eVar.b().getPackageName());
            }
            Bundle bundle = new Bundle();
            g.b(bundle, "android.support.customtabs.extra.SESSION", eVar != null ? eVar.a() : null);
            intent.putExtras(bundle);
        }

        public c a() {
            ArrayList<? extends Parcelable> arrayList = this.f17219b;
            if (arrayList != null) {
                this.f17218a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f17221d;
            if (arrayList2 != null) {
                this.f17218a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f17218a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f17222e);
            return new c(this.f17218a, this.f17220c);
        }
    }

    c(Intent intent, Bundle bundle) {
        this.f17216a = intent;
        this.f17217b = bundle;
    }

    public void a(Context context, Uri uri) {
        this.f17216a.setData(uri);
        d0.a.p(context, this.f17216a, this.f17217b);
    }
}
