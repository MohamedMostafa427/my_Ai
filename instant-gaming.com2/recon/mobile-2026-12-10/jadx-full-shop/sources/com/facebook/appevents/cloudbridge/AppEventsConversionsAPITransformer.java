package com.facebook.appevents.cloudbridge;

import com.facebook.LoggingBehavior;
import com.facebook.internal.n0;
import com.facebook.internal.y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.k;
import kotlin.collections.w;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import z7.g;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AppEventsConversionsAPITransformer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AppEventsConversionsAPITransformer f7381a = new AppEventsConversionsAPITransformer();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f7382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f7383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f7384d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum DataProcessingParameterName {
        OPTIONS("data_processing_options"),
        COUNTRY("data_processing_options_country"),
        STATE("data_processing_options_state");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7385a = new a(null);
        private final String rawValue;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(f fVar) {
                this();
            }

            public final DataProcessingParameterName a(String rawValue) {
                j.f(rawValue, "rawValue");
                for (DataProcessingParameterName dataProcessingParameterName : DataProcessingParameterName.values()) {
                    if (j.a(dataProcessingParameterName.b(), rawValue)) {
                        return dataProcessingParameterName;
                    }
                }
                return null;
            }

            private a() {
            }
        }

        DataProcessingParameterName(String str) {
            this.rawValue = str;
        }

        public final String b() {
            return this.rawValue;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum ValueTransformationType {
        ARRAY,
        BOOL,
        INT;


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7390a = new a(null);

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(f fVar) {
                this();
            }

            public final ValueTransformationType a(String rawValue) {
                j.f(rawValue, "rawValue");
                if (j.a(rawValue, AppEventUserAndAppDataField.EXT_INFO.b())) {
                    return ValueTransformationType.ARRAY;
                }
                if (j.a(rawValue, AppEventUserAndAppDataField.URL_SCHEMES.b())) {
                    return ValueTransformationType.ARRAY;
                }
                if (j.a(rawValue, CustomEventField.CONTENT_IDS.b())) {
                    return ValueTransformationType.ARRAY;
                }
                if (j.a(rawValue, CustomEventField.CONTENTS.b())) {
                    return ValueTransformationType.ARRAY;
                }
                if (j.a(rawValue, DataProcessingParameterName.OPTIONS.b())) {
                    return ValueTransformationType.ARRAY;
                }
                if (j.a(rawValue, AppEventUserAndAppDataField.ADV_TE.b())) {
                    return ValueTransformationType.BOOL;
                }
                if (j.a(rawValue, AppEventUserAndAppDataField.APP_TE.b())) {
                    return ValueTransformationType.BOOL;
                }
                if (j.a(rawValue, CustomEventField.EVENT_TIME.b())) {
                    return ValueTransformationType.INT;
                }
                return null;
            }

            private a() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ConversionsAPISection f7395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ConversionsAPICustomEventField f7396b;

        public a(ConversionsAPISection conversionsAPISection, ConversionsAPICustomEventField field) {
            j.f(field, "field");
            this.f7395a = conversionsAPISection;
            this.f7396b = field;
        }

        public final ConversionsAPICustomEventField a() {
            return this.f7396b;
        }

        public final ConversionsAPISection b() {
            return this.f7395a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f7395a == aVar.f7395a && this.f7396b == aVar.f7396b;
        }

        public int hashCode() {
            ConversionsAPISection conversionsAPISection = this.f7395a;
            return ((conversionsAPISection == null ? 0 : conversionsAPISection.hashCode()) * 31) + this.f7396b.hashCode();
        }

        public String toString() {
            return "SectionCustomEventFieldMapping(section=" + this.f7395a + ", field=" + this.f7396b + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ConversionsAPISection f7397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ConversionsAPIUserAndAppDataField f7398b;

        public b(ConversionsAPISection section, ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField) {
            j.f(section, "section");
            this.f7397a = section;
            this.f7398b = conversionsAPIUserAndAppDataField;
        }

        public final ConversionsAPIUserAndAppDataField a() {
            return this.f7398b;
        }

        public final ConversionsAPISection b() {
            return this.f7397a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f7397a == bVar.f7397a && this.f7398b == bVar.f7398b;
        }

        public int hashCode() {
            int iHashCode = this.f7397a.hashCode() * 31;
            ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField = this.f7398b;
            return iHashCode + (conversionsAPIUserAndAppDataField == null ? 0 : conversionsAPIUserAndAppDataField.hashCode());
        }

        public String toString() {
            return "SectionFieldMapping(section=" + this.f7397a + ", field=" + this.f7398b + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f7400b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f7401c;

        static {
            int[] iArr = new int[ValueTransformationType.values().length];
            try {
                iArr[ValueTransformationType.ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ValueTransformationType.BOOL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ValueTransformationType.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7399a = iArr;
            int[] iArr2 = new int[ConversionsAPISection.values().length];
            try {
                iArr2[ConversionsAPISection.APP_DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ConversionsAPISection.USER_DATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f7400b = iArr2;
            int[] iArr3 = new int[AppEventType.values().length];
            try {
                iArr3[AppEventType.MOBILE_APP_INSTALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[AppEventType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f7401c = iArr3;
        }
    }

    static {
        AppEventUserAndAppDataField appEventUserAndAppDataField = AppEventUserAndAppDataField.ANON_ID;
        ConversionsAPISection conversionsAPISection = ConversionsAPISection.USER_DATA;
        Pair pairA = g.a(appEventUserAndAppDataField, new b(conversionsAPISection, ConversionsAPIUserAndAppDataField.ANON_ID));
        Pair pairA2 = g.a(AppEventUserAndAppDataField.APP_USER_ID, new b(conversionsAPISection, ConversionsAPIUserAndAppDataField.FB_LOGIN_ID));
        Pair pairA3 = g.a(AppEventUserAndAppDataField.ADVERTISER_ID, new b(conversionsAPISection, ConversionsAPIUserAndAppDataField.MAD_ID));
        Pair pairA4 = g.a(AppEventUserAndAppDataField.PAGE_ID, new b(conversionsAPISection, ConversionsAPIUserAndAppDataField.PAGE_ID));
        Pair pairA5 = g.a(AppEventUserAndAppDataField.PAGE_SCOPED_USER_ID, new b(conversionsAPISection, ConversionsAPIUserAndAppDataField.PAGE_SCOPED_USER_ID));
        AppEventUserAndAppDataField appEventUserAndAppDataField2 = AppEventUserAndAppDataField.ADV_TE;
        ConversionsAPISection conversionsAPISection2 = ConversionsAPISection.APP_DATA;
        f7382b = w.k(pairA, pairA2, pairA3, pairA4, pairA5, g.a(appEventUserAndAppDataField2, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.ADV_TE)), g.a(AppEventUserAndAppDataField.APP_TE, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.APP_TE)), g.a(AppEventUserAndAppDataField.CONSIDER_VIEWS, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.CONSIDER_VIEWS)), g.a(AppEventUserAndAppDataField.DEVICE_TOKEN, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.DEVICE_TOKEN)), g.a(AppEventUserAndAppDataField.EXT_INFO, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.EXT_INFO)), g.a(AppEventUserAndAppDataField.INCLUDE_DWELL_DATA, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.INCLUDE_DWELL_DATA)), g.a(AppEventUserAndAppDataField.INCLUDE_VIDEO_DATA, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.INCLUDE_VIDEO_DATA)), g.a(AppEventUserAndAppDataField.INSTALL_REFERRER, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.INSTALL_REFERRER)), g.a(AppEventUserAndAppDataField.INSTALLER_PACKAGE, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.INSTALLER_PACKAGE)), g.a(AppEventUserAndAppDataField.RECEIPT_DATA, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.RECEIPT_DATA)), g.a(AppEventUserAndAppDataField.URL_SCHEMES, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.URL_SCHEMES)), g.a(AppEventUserAndAppDataField.ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP, new b(conversionsAPISection2, ConversionsAPIUserAndAppDataField.ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP)), g.a(AppEventUserAndAppDataField.USER_DATA, new b(conversionsAPISection, null)));
        Pair pairA6 = g.a(CustomEventField.EVENT_TIME, new a(null, ConversionsAPICustomEventField.EVENT_TIME));
        Pair pairA7 = g.a(CustomEventField.EVENT_NAME, new a(null, ConversionsAPICustomEventField.EVENT_NAME));
        CustomEventField customEventField = CustomEventField.VALUE_TO_SUM;
        ConversionsAPISection conversionsAPISection3 = ConversionsAPISection.CUSTOM_DATA;
        f7383c = w.k(pairA6, pairA7, g.a(customEventField, new a(conversionsAPISection3, ConversionsAPICustomEventField.VALUE_TO_SUM)), g.a(CustomEventField.CONTENT_IDS, new a(conversionsAPISection3, ConversionsAPICustomEventField.CONTENT_IDS)), g.a(CustomEventField.CONTENTS, new a(conversionsAPISection3, ConversionsAPICustomEventField.CONTENTS)), g.a(CustomEventField.CONTENT_TYPE, new a(conversionsAPISection3, ConversionsAPICustomEventField.CONTENT_TYPE)), g.a(CustomEventField.CURRENCY, new a(conversionsAPISection3, ConversionsAPICustomEventField.CURRENCY)), g.a(CustomEventField.DESCRIPTION, new a(conversionsAPISection3, ConversionsAPICustomEventField.DESCRIPTION)), g.a(CustomEventField.LEVEL, new a(conversionsAPISection3, ConversionsAPICustomEventField.LEVEL)), g.a(CustomEventField.MAX_RATING_VALUE, new a(conversionsAPISection3, ConversionsAPICustomEventField.MAX_RATING_VALUE)), g.a(CustomEventField.NUM_ITEMS, new a(conversionsAPISection3, ConversionsAPICustomEventField.NUM_ITEMS)), g.a(CustomEventField.PAYMENT_INFO_AVAILABLE, new a(conversionsAPISection3, ConversionsAPICustomEventField.PAYMENT_INFO_AVAILABLE)), g.a(CustomEventField.REGISTRATION_METHOD, new a(conversionsAPISection3, ConversionsAPICustomEventField.REGISTRATION_METHOD)), g.a(CustomEventField.SEARCH_STRING, new a(conversionsAPISection3, ConversionsAPICustomEventField.SEARCH_STRING)), g.a(CustomEventField.SUCCESS, new a(conversionsAPISection3, ConversionsAPICustomEventField.SUCCESS)), g.a(CustomEventField.ORDER_ID, new a(conversionsAPISection3, ConversionsAPICustomEventField.ORDER_ID)), g.a(CustomEventField.AD_TYPE, new a(conversionsAPISection3, ConversionsAPICustomEventField.AD_TYPE)));
        f7384d = w.k(g.a("fb_mobile_achievement_unlocked", ConversionsAPIEventName.UNLOCKED_ACHIEVEMENT), g.a("fb_mobile_activate_app", ConversionsAPIEventName.ACTIVATED_APP), g.a("fb_mobile_add_payment_info", ConversionsAPIEventName.ADDED_PAYMENT_INFO), g.a("fb_mobile_add_to_cart", ConversionsAPIEventName.ADDED_TO_CART), g.a("fb_mobile_add_to_wishlist", ConversionsAPIEventName.ADDED_TO_WISHLIST), g.a("fb_mobile_complete_registration", ConversionsAPIEventName.COMPLETED_REGISTRATION), g.a("fb_mobile_content_view", ConversionsAPIEventName.VIEWED_CONTENT), g.a("fb_mobile_initiated_checkout", ConversionsAPIEventName.INITIATED_CHECKOUT), g.a("fb_mobile_level_achieved", ConversionsAPIEventName.ACHIEVED_LEVEL), g.a("fb_mobile_purchase", ConversionsAPIEventName.PURCHASED), g.a("fb_mobile_rate", ConversionsAPIEventName.RATED), g.a("fb_mobile_search", ConversionsAPIEventName.SEARCHED), g.a("fb_mobile_spent_credits", ConversionsAPIEventName.SPENT_CREDITS), g.a("fb_mobile_tutorial_completion", ConversionsAPIEventName.COMPLETED_TUTORIAL));
    }

    private AppEventsConversionsAPITransformer() {
    }

    private final List b(Map map, List list) {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map2 = (Map) it.next();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            linkedHashMap.putAll(map2);
            arrayList.add(linkedHashMap);
        }
        return arrayList;
    }

    private final List c(Map map, Object obj) {
        if (obj == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put(ConversionsAPICustomEventField.EVENT_NAME.b(), OtherEventConstants.MOBILE_APP_INSTALL.b());
        linkedHashMap.put(ConversionsAPICustomEventField.EVENT_TIME.b(), obj);
        return k.e(linkedHashMap);
    }

    private final AppEventType f(Map map, Map map2, Map map3, ArrayList arrayList, Map map4) {
        Object obj = map.get(OtherEventConstants.EVENT.b());
        AppEventType.a aVar = AppEventType.f7356a;
        j.d(obj, "null cannot be cast to non-null type kotlin.String");
        AppEventType appEventTypeA = aVar.a((String) obj);
        if (appEventTypeA != AppEventType.OTHER) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                AppEventUserAndAppDataField appEventUserAndAppDataFieldA = AppEventUserAndAppDataField.f7361a.a(str);
                if (appEventUserAndAppDataFieldA != null) {
                    f7381a.g(map2, map3, appEventUserAndAppDataFieldA, value);
                } else {
                    boolean zA = j.a(str, ConversionsAPISection.CUSTOM_EVENTS.b());
                    boolean z10 = value instanceof String;
                    if (appEventTypeA == AppEventType.CUSTOM && zA && z10) {
                        j.d(value, "null cannot be cast to non-null type kotlin.String");
                        ArrayList arrayListK = k((String) value);
                        if (arrayListK != null) {
                            arrayList.addAll(arrayListK);
                        }
                    } else if (DataProcessingParameterName.f7385a.a(str) != null) {
                        map4.put(str, value);
                    }
                }
            }
        }
        return appEventTypeA;
    }

    private final void h(Map map, AppEventUserAndAppDataField appEventUserAndAppDataField, Object obj) {
        ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataFieldA;
        String strB;
        b bVar = (b) f7382b.get(appEventUserAndAppDataField);
        if (bVar == null || (conversionsAPIUserAndAppDataFieldA = bVar.a()) == null || (strB = conversionsAPIUserAndAppDataFieldA.b()) == null) {
            return;
        }
        map.put(strB, obj);
    }

    private final void i(Map map, AppEventUserAndAppDataField appEventUserAndAppDataField, Object obj) {
        ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataFieldA;
        String strB;
        if (appEventUserAndAppDataField == AppEventUserAndAppDataField.USER_DATA) {
            try {
                j.d(obj, "null cannot be cast to non-null type kotlin.String");
                map.putAll(y0.o(new JSONObject((String) obj)));
                return;
            } catch (JSONException e10) {
                n0.f8195e.c(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", obj, e10);
                return;
            }
        }
        b bVar = (b) f7382b.get(appEventUserAndAppDataField);
        if (bVar == null || (conversionsAPIUserAndAppDataFieldA = bVar.a()) == null || (strB = conversionsAPIUserAndAppDataFieldA.b()) == null) {
            return;
        }
        map.put(strB, obj);
    }

    private final String j(String str) {
        String strB;
        Map map = f7384d;
        if (!map.containsKey(str)) {
            return str;
        }
        ConversionsAPIEventName conversionsAPIEventName = (ConversionsAPIEventName) map.get(str);
        return (conversionsAPIEventName == null || (strB = conversionsAPIEventName.b()) == null) ? "" : strB;
    }

    public static final ArrayList k(String appEvents) {
        j.f(appEvents, "appEvents");
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = y0.n(new JSONArray(appEvents)).iterator();
            while (it.hasNext()) {
                arrayList.add(y0.o(new JSONObject((String) it.next())));
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                Map map = (Map) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (String str : map.keySet()) {
                    CustomEventField customEventFieldA = CustomEventField.f7468a.a(str);
                    a aVar = (a) f7383c.get(customEventFieldA);
                    if (customEventFieldA != null && aVar != null) {
                        ConversionsAPISection conversionsAPISectionB = aVar.b();
                        if (conversionsAPISectionB == null) {
                            try {
                                String strB = aVar.a().b();
                                if (customEventFieldA == CustomEventField.EVENT_NAME && ((String) map.get(str)) != null) {
                                    AppEventsConversionsAPITransformer appEventsConversionsAPITransformer = f7381a;
                                    Object obj2 = map.get(str);
                                    j.d(obj2, "null cannot be cast to non-null type kotlin.String");
                                    linkedHashMap2.put(strB, appEventsConversionsAPITransformer.j((String) obj2));
                                } else if (customEventFieldA == CustomEventField.EVENT_TIME && ((Integer) map.get(str)) != null) {
                                    Object obj3 = map.get(str);
                                    j.d(obj3, "null cannot be cast to non-null type kotlin.Any");
                                    Object objL = l(str, obj3);
                                    j.d(objL, "null cannot be cast to non-null type kotlin.Any");
                                    linkedHashMap2.put(strB, objL);
                                }
                            } catch (ClassCastException e10) {
                                n0.f8195e.c(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", z7.a.b(e10));
                            }
                        } else if (conversionsAPISectionB == ConversionsAPISection.CUSTOM_DATA) {
                            String strB2 = aVar.a().b();
                            Object obj4 = map.get(str);
                            j.d(obj4, "null cannot be cast to non-null type kotlin.Any");
                            Object objL2 = l(str, obj4);
                            j.d(objL2, "null cannot be cast to non-null type kotlin.Any");
                            linkedHashMap.put(strB2, objL2);
                        }
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    linkedHashMap2.put(ConversionsAPISection.CUSTOM_DATA.b(), linkedHashMap);
                }
                arrayList2.add(linkedHashMap2);
            }
            return arrayList2;
        } catch (JSONException e11) {
            n0.f8195e.c(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", appEvents, e11);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.Map] */
    public static final Object l(String field, Object value) {
        j.f(field, "field");
        j.f(value, "value");
        ValueTransformationType valueTransformationTypeA = ValueTransformationType.f7390a.a(field);
        String str = value instanceof String ? (String) value : null;
        if (valueTransformationTypeA == null || str == null) {
            return value;
        }
        int i10 = c.f7399a[valueTransformationTypeA.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return kotlin.text.f.q(value.toString());
                }
                throw new NoWhenBranchMatchedException();
            }
            Integer numQ = kotlin.text.f.q(str.toString());
            if (numQ != null) {
                return Boolean.valueOf(numQ.intValue() != 0);
            }
            return null;
        }
        try {
            List<??> listN = y0.n(new JSONArray(str));
            ArrayList arrayList = new ArrayList();
            for (?? N : listN) {
                try {
                    try {
                        N = y0.o(new JSONObject((String) N));
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                    N = y0.n(new JSONArray((String) N));
                }
                arrayList.add(N);
            }
            return arrayList;
        } catch (JSONException e10) {
            n0.f8195e.c(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e10);
            return m.f18844a;
        }
    }

    public final List a(AppEventType eventType, Map userData, Map appData, Map restOfData, List customEvents, Object obj) {
        j.f(eventType, "eventType");
        j.f(userData, "userData");
        j.f(appData, "appData");
        j.f(restOfData, "restOfData");
        j.f(customEvents, "customEvents");
        Map mapD = d(userData, appData, restOfData);
        int i10 = c.f7401c[eventType.ordinal()];
        if (i10 == 1) {
            return c(mapD, obj);
        }
        if (i10 != 2) {
            return null;
        }
        return b(mapD, customEvents);
    }

    public final Map d(Map userData, Map appData, Map restOfData) {
        j.f(userData, "userData");
        j.f(appData, "appData");
        j.f(restOfData, "restOfData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(OtherEventConstants.ACTION_SOURCE.b(), OtherEventConstants.APP.b());
        linkedHashMap.put(ConversionsAPISection.USER_DATA.b(), userData);
        linkedHashMap.put(ConversionsAPISection.APP_DATA.b(), appData);
        linkedHashMap.putAll(restOfData);
        return linkedHashMap;
    }

    public final List e(Map parameters) {
        j.f(parameters, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        AppEventType appEventTypeF = f(parameters, linkedHashMap, linkedHashMap2, arrayList, linkedHashMap3);
        if (appEventTypeF == AppEventType.OTHER) {
            return null;
        }
        return a(appEventTypeF, linkedHashMap, linkedHashMap2, linkedHashMap3, arrayList, parameters.get(OtherEventConstants.INSTALL_EVENT_TIME.b()));
    }

    public final void g(Map userData, Map appData, AppEventUserAndAppDataField field, Object value) {
        ConversionsAPISection conversionsAPISectionB;
        j.f(userData, "userData");
        j.f(appData, "appData");
        j.f(field, "field");
        j.f(value, "value");
        b bVar = (b) f7382b.get(field);
        if (bVar == null || (conversionsAPISectionB = bVar.b()) == null) {
            return;
        }
        int i10 = c.f7400b[conversionsAPISectionB.ordinal()];
        if (i10 == 1) {
            h(appData, field, value);
        } else {
            if (i10 != 2) {
                return;
            }
            i(userData, field, value);
        }
    }
}
