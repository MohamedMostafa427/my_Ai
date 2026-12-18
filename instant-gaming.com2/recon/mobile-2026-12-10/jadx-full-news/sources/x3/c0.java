package x3;

import android.adservices.common.AdData;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.adservices.customaudience.CustomAudience;
import android.adservices.customaudience.CustomAudienceManager;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.TrustedBiddingData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import com.facebook.appevents.AppEvent;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f18164a = new c0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f18165b = "Fledge: " + c0.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f18166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile boolean f18167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static CustomAudienceManager f18168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static w3.a f18169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f18170g;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements OutcomeReceiver {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception error) {
            kotlin.jvm.internal.k.f(error, "error");
            c0.b();
            error.toString();
            w3.a aVarA = c0.a();
            if (aVarA != null) {
                Bundle bundle = new Bundle();
                bundle.putString("gps_pa_failed_reason", error.toString());
                z7.m mVar = z7.m.f18828a;
                aVarA.b("gps_pa_failed", bundle);
            }
        }

        public void onResult(Object result) {
            kotlin.jvm.internal.k.f(result, "result");
            c0.b();
            w3.a aVarA = c0.a();
            if (aVarA != null) {
                aVarA.b("gps_pa_succeed", null);
            }
        }
    }

    private c0() {
    }

    public static final /* synthetic */ w3.a a() {
        if (m4.a.c(c0.class)) {
            return null;
        }
        try {
            return f18169f;
        } catch (Throwable th) {
            m4.a.b(th, c0.class);
            return null;
        }
    }

    public static final /* synthetic */ String b() {
        if (m4.a.c(c0.class)) {
            return null;
        }
        try {
            return f18165b;
        } catch (Throwable th) {
            m4.a.b(th, c0.class);
            return null;
        }
    }

    public static final void c() {
        String string;
        String str;
        if (m4.a.c(c0.class)) {
            return;
        }
        try {
            Context contextM = com.facebook.z.m();
            w3.a aVar = new w3.a(contextM);
            f18169f = aVar;
            f18170g = "https://www." + com.facebook.z.x() + "/privacy_sandbox/pa/logic";
            try {
                CustomAudienceManager customAudienceManager = CustomAudienceManager.get(contextM);
                f18168e = customAudienceManager;
                if (customAudienceManager != null) {
                    f18166c = true;
                }
                str = null;
            } catch (Error e10) {
                string = e10.toString();
                e10.toString();
                str = string;
            } catch (Exception e11) {
                string = e11.toString();
                e11.toString();
                str = string;
            }
            f18167d = true;
            if (f18166c) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gps_pa_failed_reason", str);
            z7.m mVar = z7.m.f18828a;
            aVar.b("gps_pa_failed", bundle);
        } catch (Throwable th) {
            m4.a.b(th, c0.class);
        }
    }

    private final void f(String str, String str2) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            String strG = g(str, str2);
            if (strG == null) {
                return;
            }
            try {
                OutcomeReceiver outcomeReceiverA = l0.l.a(new a());
                q.a();
                AdData.Builder builderA = m.a();
                Uri uri = Uri.parse(f18170g + "/ad");
                kotlin.jvm.internal.k.b(uri, "Uri.parse(this)");
                AdData adDataBuild = builderA.setRenderUri(uri).setMetadata("{'isRealAd': false}").build();
                kotlin.jvm.internal.k.e(adDataBuild, "Builder()\n              …\n                .build()");
                r.a();
                TrustedBiddingData.Builder builderA2 = n.a();
                Uri uri2 = Uri.parse(f18170g + "?trusted_bidding");
                kotlin.jvm.internal.k.b(uri2, "Uri.parse(this)");
                TrustedBiddingData trustedBiddingDataBuild = builderA2.setTrustedBiddingUri(uri2).setTrustedBiddingKeys(kotlin.collections.k.e("")).build();
                kotlin.jvm.internal.k.e(trustedBiddingDataBuild, "Builder()\n              …\n                .build()");
                s.a();
                CustomAudience.Builder buyer = o.a().setName(strG).setBuyer(AdTechIdentifier.fromString("facebook.com"));
                Uri uri3 = Uri.parse(f18170g + "?daily&app_id=" + str);
                kotlin.jvm.internal.k.b(uri3, "Uri.parse(this)");
                CustomAudience.Builder dailyUpdateUri = buyer.setDailyUpdateUri(uri3);
                Uri uri4 = Uri.parse(f18170g + "?bidding");
                kotlin.jvm.internal.k.b(uri4, "Uri.parse(this)");
                CustomAudience customAudienceBuild = dailyUpdateUri.setBiddingLogicUri(uri4).setTrustedBiddingData(trustedBiddingDataBuild).setUserBiddingSignals(AdSelectionSignals.fromString("{}")).setAds(kotlin.collections.k.e(adDataBuild)).build();
                kotlin.jvm.internal.k.e(customAudienceBuild, "Builder()\n              …(listOf(dummyAd)).build()");
                t.a();
                JoinCustomAudienceRequest joinCustomAudienceRequestBuild = p.a().setCustomAudience(customAudienceBuild).build();
                kotlin.jvm.internal.k.e(joinCustomAudienceRequestBuild, "Builder().setCustomAudience(ca).build()");
                CustomAudienceManager customAudienceManager = f18168e;
                if (customAudienceManager != null) {
                    customAudienceManager.joinCustomAudience(joinCustomAudienceRequestBuild, Executors.newSingleThreadExecutor(), outcomeReceiverA);
                }
            } catch (Error e10) {
                e10.toString();
                w3.a aVar = f18169f;
                if (aVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("gps_pa_failed_reason", e10.toString());
                    z7.m mVar = z7.m.f18828a;
                    aVar.b("gps_pa_failed", bundle);
                }
            } catch (Exception e11) {
                e11.toString();
                w3.a aVar2 = f18169f;
                if (aVar2 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("gps_pa_failed_reason", e11.toString());
                    z7.m mVar2 = z7.m.f18828a;
                    aVar2.b("gps_pa_failed", bundle2);
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final String g(String str, String str2) {
        if (!m4.a.c(this) && str != null && str2 != null) {
            try {
                if (!kotlin.jvm.internal.k.a(str2, "_removed_") && !kotlin.text.f.R(str2, "gps", false, 2, null)) {
                    return str + '@' + str2 + '@' + (System.currentTimeMillis() / ((long) 1000)) + "@1";
                }
                return null;
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        }
        return null;
    }

    public final void d(String str, AppEvent appEvent) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (!f18167d) {
                c();
            }
            if (f18166c) {
                String string = null;
                if (appEvent != null) {
                    try {
                        JSONObject jSONObjectC = appEvent.c();
                        if (jSONObjectC != null) {
                            string = jSONObjectC.getString("_eventName");
                        }
                    } catch (JSONException unused) {
                    }
                }
                f(str, string);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void e(String str, String str2) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (!f18167d) {
                c();
            }
            if (f18166c) {
                f(str, str2);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
