package com.facebook.appevents;

import android.os.Bundle;
import com.facebook.FacebookException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.c0;
import kotlin.collections.w;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7594b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f7595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f7596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f7597e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f7598a = new LinkedHashMap();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: com.facebook.appevents.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public /* synthetic */ class C0110a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f7599a;

            static {
                int[] iArr = new int[ParameterClassification.values().length];
                try {
                    iArr[ParameterClassification.CustomData.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ParameterClassification.OperationalData.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ParameterClassification.CustomAndOperationalData.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f7599a = iArr;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(OperationalDataEnum typeOfParameter, String key, String value, Bundle customEventsParams, g operationalData) {
            j.f(typeOfParameter, "typeOfParameter");
            j.f(key, "key");
            j.f(value, "value");
            j.f(customEventsParams, "customEventsParams");
            j.f(operationalData, "operationalData");
            int i10 = C0110a.f7599a[d(typeOfParameter, key).ordinal()];
            if (i10 == 1) {
                customEventsParams.putCharSequence(key, value);
                return;
            }
            if (i10 == 2) {
                operationalData.b(typeOfParameter, key, value);
            } else {
                if (i10 != 3) {
                    return;
                }
                operationalData.b(typeOfParameter, key, value);
                customEventsParams.putCharSequence(key, value);
            }
        }

        public final Pair b(OperationalDataEnum typeOfParameter, String key, String value, Bundle bundle, g gVar) {
            j.f(typeOfParameter, "typeOfParameter");
            j.f(key, "key");
            j.f(value, "value");
            int i10 = C0110a.f7599a[d(typeOfParameter, key).ordinal()];
            if (i10 == 1) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putCharSequence(key, value);
            } else if (i10 == 2) {
                if (gVar == null) {
                    gVar = new g();
                }
                gVar.b(typeOfParameter, key, value);
            } else if (i10 == 3) {
                if (gVar == null) {
                    gVar = new g();
                }
                if (bundle == null) {
                    bundle = new Bundle();
                }
                gVar.b(typeOfParameter, key, value);
                bundle.putCharSequence(key, value);
            }
            return new Pair(bundle, gVar);
        }

        public final Object c(OperationalDataEnum typeOfParameter, String key, Bundle bundle, g gVar) {
            j.f(typeOfParameter, "typeOfParameter");
            j.f(key, "key");
            Object objD = gVar != null ? gVar.d(typeOfParameter, key) : null;
            return objD == null ? bundle != null ? bundle.getCharSequence(key) : null : objD;
        }

        public final ParameterClassification d(OperationalDataEnum typeOfParameter, String parameter) {
            j.f(typeOfParameter, "typeOfParameter");
            j.f(parameter, "parameter");
            Pair pair = (Pair) g.f7597e.get(typeOfParameter);
            Set set = pair != null ? (Set) pair.c() : null;
            Pair pair2 = (Pair) g.f7597e.get(typeOfParameter);
            Set set2 = pair2 != null ? (Set) pair2.d() : null;
            if (set == null || !set.contains(parameter)) {
                return (set2 == null || !set2.contains(parameter)) ? ParameterClassification.CustomData : ParameterClassification.CustomAndOperationalData;
            }
            return ParameterClassification.OperationalData;
        }

        private a() {
        }
    }

    static {
        Set setI = c0.i("fb_iap_package_name", "fb_iap_subs_auto_renewing", "fb_free_trial_period", "fb_intro_price_amount_micros", "fb_intro_price_cycles", "fb_iap_base_plan", "is_implicit_purchase_logging_enabled", "fb_iap_sdk_supported_library_versions", "is_autolog_app_events_enabled", "fb_iap_client_library_version", "fb_iap_subs_period", "fb_iap_purchase_token", "fb_iap_non_deduped_event_time", "fb_iap_actual_dedup_result", "fb_iap_actual_dedup_key_used", "fb_iap_test_dedup_result", "fb_iap_test_dedup_key_used");
        f7595c = setI;
        Set setI2 = c0.i("fb_iap_product_id", "fb_iap_product_type", "fb_iap_purchase_time");
        f7596d = setI2;
        f7597e = w.f(z7.g.a(OperationalDataEnum.IAPParameters, new Pair(setI, setI2)));
    }

    public final void b(OperationalDataEnum type, String key, Object value) {
        j.f(type, "type");
        j.f(key, "key");
        j.f(value, "value");
        try {
            AppEvent.f7318a.a(key);
            if (!(value instanceof String) && !(value instanceof Number)) {
                n nVar = n.f15029a;
                String str = String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{value, key}, 2));
                j.e(str, "format(format, *args)");
                throw new FacebookException(str);
            }
            if (!this.f7598a.containsKey(type)) {
                this.f7598a.put(type, new LinkedHashMap());
            }
            Map map = (Map) this.f7598a.get(type);
            if (map != null) {
                map.put(key, value);
            }
        } catch (Exception unused) {
        }
    }

    public final g c() {
        g gVar = new g();
        for (OperationalDataEnum operationalDataEnum : this.f7598a.keySet()) {
            Map map = (Map) this.f7598a.get(operationalDataEnum);
            if (map != null) {
                for (String str : map.keySet()) {
                    Object obj = map.get(str);
                    if (obj != null) {
                        gVar.b(operationalDataEnum, str, obj);
                    }
                }
            }
        }
        return gVar;
    }

    public final Object d(OperationalDataEnum type, String key) {
        Map map;
        j.f(type, "type");
        j.f(key, "key");
        if (this.f7598a.containsKey(type) && (map = (Map) this.f7598a.get(type)) != null) {
            return map.get(key);
        }
        return null;
    }

    public final JSONObject e() {
        JSONObject jSONObject;
        try {
            Map map = this.f7598a;
            LinkedHashMap linkedHashMap = new LinkedHashMap(w.e(map.size()));
            for (Object obj : map.entrySet()) {
                linkedHashMap.put(((OperationalDataEnum) ((Map.Entry) obj).getKey()).b(), ((Map.Entry) obj).getValue());
            }
            jSONObject = new JSONObject(w.r(linkedHashMap));
        } catch (Exception unused) {
            jSONObject = null;
        }
        return jSONObject == null ? new JSONObject() : jSONObject;
    }
}
