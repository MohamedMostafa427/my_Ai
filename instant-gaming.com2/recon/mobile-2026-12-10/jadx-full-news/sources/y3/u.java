package y3;

import android.os.Bundle;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.z;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f18682a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f18683b = kotlin.collections.k.e("fb_currency");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f18684c = kotlin.collections.k.e("_valueToSum");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f18685d = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List f18686e = kotlin.collections.k.o(z7.g.a("fb_iap_product_id", kotlin.collections.k.e("fb_iap_product_id")), z7.g.a("fb_iap_product_description", kotlin.collections.k.e("fb_iap_product_description")), z7.g.a("fb_iap_product_title", kotlin.collections.k.e("fb_iap_product_title")), z7.g.a("fb_iap_purchase_token", kotlin.collections.k.e("fb_iap_purchase_token")));

    private u() {
    }

    public final Pair a(Bundle bundle, Bundle bundle2, com.facebook.appevents.g gVar) {
        Bundle bundle3;
        com.facebook.appevents.g gVar2;
        if (bundle == null) {
            return new Pair(bundle2, gVar);
        }
        try {
            bundle3 = bundle2;
            gVar2 = gVar;
            for (String key : bundle.keySet()) {
                try {
                    String string = bundle.getString(key);
                    if (string != null) {
                        com.facebook.appevents.g.a aVar = com.facebook.appevents.g.f7581b;
                        OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
                        kotlin.jvm.internal.k.e(key, "key");
                        Pair pairB = aVar.b(operationalDataEnum, key, string, bundle3, gVar2);
                        Bundle bundle4 = (Bundle) pairB.a();
                        gVar2 = (com.facebook.appevents.g) pairB.b();
                        bundle3 = bundle4;
                    }
                } catch (Exception unused) {
                    bundle2 = bundle3;
                    gVar = gVar2;
                    bundle3 = bundle2;
                    gVar2 = gVar;
                }
            }
        } catch (Exception unused2) {
        }
        return new Pair(bundle3, gVar2);
    }

    public final Currency b(Bundle bundle) {
        Iterator it = c().iterator();
        while (true) {
            String string = null;
            if (!it.hasNext()) {
                return null;
            }
            String str = (String) it.next();
            if (bundle != null) {
                try {
                    string = bundle.getString(str);
                    if (string != null && string.length() != 0) {
                        return Currency.getInstance(string);
                    }
                } catch (Exception unused) {
                    continue;
                }
            } else {
                if (string != null) {
                    return Currency.getInstance(string);
                }
                continue;
            }
        }
    }

    public final List c() {
        com.facebook.internal.s sVarF = FetchedAppSettingsManager.f(z.n());
        return ((sVarF != null ? sVarF.e() : null) == null || sVarF.e().isEmpty()) ? f18683b : sVarF.e();
    }

    public final List d(boolean z10) {
        com.facebook.internal.s sVarF = FetchedAppSettingsManager.f(z.n());
        if ((sVarF != null ? sVarF.n() : null) == null || sVarF.n().isEmpty()) {
            return f18686e;
        }
        if (!z10) {
            return sVarF.n();
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : sVarF.n()) {
            Iterator it = ((List) pair.d()).iterator();
            while (it.hasNext()) {
                arrayList.add(new Pair((String) it.next(), kotlin.collections.k.e(pair.c())));
            }
        }
        return arrayList;
    }

    public final long e() {
        Long lF;
        com.facebook.internal.s sVarF = FetchedAppSettingsManager.f(z.n());
        return ((sVarF != null ? sVarF.f() : null) == null || ((lF = sVarF.f()) != null && lF.longValue() == 0)) ? f18685d : sVarF.f().longValue();
    }

    public final List f(boolean z10) {
        List listZ;
        com.facebook.internal.s sVarF = FetchedAppSettingsManager.f(z.n());
        if (sVarF == null || (listZ = sVarF.z()) == null || listZ.isEmpty()) {
            return null;
        }
        if (!z10) {
            return sVarF.z();
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : sVarF.z()) {
            Iterator it = ((List) pair.d()).iterator();
            while (it.hasNext()) {
                arrayList.add(new Pair((String) it.next(), kotlin.collections.k.e(pair.c())));
            }
        }
        return arrayList;
    }

    public final Double g(Double d10, Bundle bundle) {
        if (d10 != null) {
            return d10;
        }
        Iterator it = h().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (bundle != null) {
                try {
                    return Double.valueOf(bundle.getDouble(str));
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return null;
    }

    public final List h() {
        com.facebook.internal.s sVarF = FetchedAppSettingsManager.f(z.n());
        return ((sVarF != null ? sVarF.p() : null) == null || sVarF.p().isEmpty()) ? f18684c : sVarF.p();
    }
}
