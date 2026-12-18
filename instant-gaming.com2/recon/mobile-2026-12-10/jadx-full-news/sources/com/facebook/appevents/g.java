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
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7581b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f7582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f7583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f7584e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f7585a = new LinkedHashMap();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: com.facebook.appevents.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public /* synthetic */ class C0110a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f7586a;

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
                f7586a = iArr;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(OperationalDataEnum typeOfParameter, String key, String value, Bundle customEventsParams, g operationalData) {
            k.f(typeOfParameter, "typeOfParameter");
            k.f(key, "key");
            k.f(value, "value");
            k.f(customEventsParams, "customEventsParams");
            k.f(operationalData, "operationalData");
            int i10 = C0110a.f7586a[d(typeOfParameter, key).ordinal()];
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
            k.f(typeOfParameter, "typeOfParameter");
            k.f(key, "key");
            k.f(value, "value");
            int i10 = C0110a.f7586a[d(typeOfParameter, key).ordinal()];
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
            k.f(typeOfParameter, "typeOfParameter");
            k.f(key, "key");
            Object objD = gVar != null ? gVar.d(typeOfParameter, key) : null;
            return objD == null ? bundle != null ? bundle.getCharSequence(key) : null : objD;
        }

        public final ParameterClassification d(OperationalDataEnum typeOfParameter, String parameter) {
            k.f(typeOfParameter, "typeOfParameter");
            k.f(parameter, "parameter");
            Pair pair = (Pair) g.f7584e.get(typeOfParameter);
            Set set = pair != null ? (Set) pair.c() : null;
            Pair pair2 = (Pair) g.f7584e.get(typeOfParameter);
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
        f7582c = setI;
        Set setI2 = c0.i("fb_iap_product_id", "fb_iap_product_type", "fb_iap_purchase_time");
        f7583d = setI2;
        f7584e = w.f(z7.g.a(OperationalDataEnum.IAPParameters, new Pair(setI, setI2)));
    }

    public final void b(OperationalDataEnum type, String key, Object value) {
        k.f(type, "type");
        k.f(key, "key");
        k.f(value, "value");
        try {
            AppEvent.f7305a.a(key);
            if (!(value instanceof String) && !(value instanceof Number)) {
                o oVar = o.f15013a;
                String str = String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{value, key}, 2));
                k.e(str, "format(format, *args)");
                throw new FacebookException(str);
            }
            if (!this.f7585a.containsKey(type)) {
                this.f7585a.put(type, new LinkedHashMap());
            }
            Map map = (Map) this.f7585a.get(type);
            if (map != null) {
                map.put(key, value);
            }
        } catch (Exception unused) {
        }
    }

    public final g c() {
        g gVar = new g();
        for (OperationalDataEnum operationalDataEnum : this.f7585a.keySet()) {
            Map map = (Map) this.f7585a.get(operationalDataEnum);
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
        k.f(type, "type");
        k.f(key, "key");
        if (this.f7585a.containsKey(type) && (map = (Map) this.f7585a.get(type)) != null) {
            return map.get(key);
        }
        return null;
    }

    public final JSONObject e() {
        JSONObject jSONObject;
        try {
            Map map = this.f7585a;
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
