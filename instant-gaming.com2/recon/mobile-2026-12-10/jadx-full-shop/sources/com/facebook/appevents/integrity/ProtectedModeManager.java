package com.facebook.appevents.integrity;

import android.os.Bundle;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.z;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import kotlin.a;
import kotlin.collections.c0;
import kotlin.jvm.internal.j;
import org.json.JSONArray;
import org.json.JSONObject;
import z7.f;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ProtectedModeManager {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f7769b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static HashSet f7771d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ProtectedModeManager f7768a = new ProtectedModeManager();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f7770c = a.b(new m8.a() { // from class: com.facebook.appevents.integrity.ProtectedModeManager$defaultStandardParameterNames$2
        @Override // m8.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashSet invoke() {
            return c0.f("_currency", "_valueToSum", "fb_availability", "fb_body_style", "fb_checkin_date", "fb_checkout_date", "fb_city", "fb_condition_of_vehicle", "fb_content_ids", "fb_content_type", "fb_contents", "fb_country", "fb_currency", "fb_delivery_category", "fb_departing_arrival_date", "fb_departing_departure_date", "fb_destination_airport", "fb_destination_ids", "fb_dma_code", "fb_drivetrain", "fb_exterior_color", "fb_fuel_type", "fb_hotel_score", "fb_interior_color", "fb_lease_end_date", "fb_lease_start_date", "fb_listing_type", "fb_make", "fb_mileage.unit", "fb_mileage.value", "fb_model", "fb_neighborhood", "fb_num_adults", "fb_num_children", "fb_num_infants", "fb_num_items", "fb_order_id", "fb_origin_airport", "fb_postal_code", "fb_predicted_ltv", "fb_preferred_baths_range", "fb_preferred_beds_range", "fb_preferred_neighborhoods", "fb_preferred_num_stops", "fb_preferred_price_range", "fb_preferred_star_ratings", "fb_price", "fb_property_type", "fb_region", "fb_returning_arrival_date", "fb_returning_departure_date", "fb_state_of_vehicle", "fb_suggested_destinations", "fb_suggested_home_listings", "fb_suggested_hotels", "fb_suggested_jobs", "fb_suggested_local_service_businesses", "fb_suggested_location_based_items", "fb_suggested_vehicles", "fb_transmission", "fb_travel_class", "fb_travel_end", "fb_travel_start", "fb_trim", "fb_user_bucket", "fb_value", "fb_vin", "fb_year", "lead_event_source", "predicted_ltv", "product_catalog_id", "app_user_id", RemoteConfigConstants.RequestFieldKey.APP_VERSION, "_eventName", "_eventName_md5", "_implicitlyLogged", "_inBackground", "_isTimedEvent", "_logTime", "_session_id", "_ui", "fb_screen_title", "_valueToUpdate", "_is_fb_codeless", "_is_suggested_event", "_fb_pixel_referral_id", "fb_pixel_id", "trace_id", "subscription_id", "event_id", "_restrictedParams", "_onDeviceParams", "purchase_valid_result_type", "core_lib_included", "login_lib_included", "share_lib_included", "place_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "_codeless_action", "sdk_initialized", "billing_client_lib_included", "billing_service_lib_included", "user_data_keys", "device_push_token", "fb_mobile_pckg_fp", "fb_mobile_app_cert_hash", "aggregate_id", "anonymous_id", "campaign_ids", "add_to_messaging_customer_base_for_whatsapp", "fb_post_attachment", "receipt_data", "ad_type", "fb_content", "fb_content_id", "fb_description", "fb_level", "fb_max_rating_value", "fb_payment_info_available", "fb_registration_method", "fb_success", "pm", "_audiencePropertyIds", "cs_maca");
        }
    });

    private ProtectedModeManager() {
    }

    private final HashSet a(JSONArray jSONArray) {
        if (!m4.a.c(this) && jSONArray != null) {
            try {
                if (jSONArray.length() != 0) {
                    HashSet hashSet = new HashSet();
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        String string = jSONArray.getString(i10);
                        j.e(string, "jsonArray.getString(i)");
                        hashSet.add(string);
                    }
                    return hashSet;
                }
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        }
        return null;
    }

    public static final void b() {
        if (m4.a.c(ProtectedModeManager.class)) {
            return;
        }
        try {
            f7769b = true;
            f7768a.e();
        } catch (Throwable th) {
            m4.a.b(th, ProtectedModeManager.class);
        }
    }

    public static final boolean d() {
        if (m4.a.c(ProtectedModeManager.class)) {
            return false;
        }
        try {
            return f7769b;
        } catch (Throwable th) {
            m4.a.b(th, ProtectedModeManager.class);
            return false;
        }
    }

    private final void e() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(z.n(), false);
            if (sVarV == null) {
                return;
            }
            HashSet hashSetA = a(sVarV.o());
            if (hashSetA == null) {
                hashSetA = c();
            }
            f7771d = hashSetA;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final void f(Bundle bundle) {
        if (m4.a.c(ProtectedModeManager.class)) {
            return;
        }
        try {
            if (f7769b && bundle != null && !bundle.isEmpty() && f7771d != null) {
                ArrayList arrayList = new ArrayList();
                Set<String> setKeySet = bundle.keySet();
                j.e(setKeySet, "parameters.keySet()");
                for (String param : setKeySet) {
                    HashSet hashSet = f7771d;
                    j.c(hashSet);
                    if (!hashSet.contains(param)) {
                        j.e(param, "param");
                        arrayList.add(param);
                    }
                }
                int size = arrayList.size();
                boolean z10 = false;
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    String str = (String) obj;
                    if (bundle.containsKey(str)) {
                        bundle.remove(str);
                        z10 = true;
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cd", z10);
                bundle.putString("pm_metadata", jSONObject.toString());
                bundle.putString("pm", "1");
            }
        } catch (Throwable th) {
            m4.a.b(th, ProtectedModeManager.class);
        }
    }

    public final HashSet c() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return (HashSet) f7770c.getValue();
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final boolean g(Bundle bundle) {
        if (m4.a.c(this) || bundle == null) {
            return false;
        }
        try {
            return bundle.containsKey("pm") && j.a(bundle.get("pm"), "1");
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }
}
