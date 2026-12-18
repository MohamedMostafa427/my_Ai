package y3;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.z;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f18703a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap f18704b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashMap f18705c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f18706d = z.m().getPackageName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final SharedPreferences f18707e = z.m().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final SharedPreferences f18708f = z.m().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    private v() {
    }

    public static final Object a(Context context, IBinder iBinder) {
        if (m4.a.c(v.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            return f18703a.n(context, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
        } catch (Throwable th) {
            m4.a.b(th, v.class);
            return null;
        }
    }

    public static final void b() {
        if (m4.a.c(v.class)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = f18707e;
            long j10 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
            if (j10 == 0) {
                sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            } else if (jCurrentTimeMillis - j10 > 604800) {
                sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            }
        } catch (Throwable th) {
            m4.a.b(th, v.class);
        }
    }

    private final ArrayList c(ArrayList arrayList) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            SharedPreferences.Editor editorEdit = f18708f.edit();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString("productId");
                    long j10 = jSONObject.getLong("purchaseTime");
                    String string2 = jSONObject.getString("purchaseToken");
                    if (jCurrentTimeMillis - (j10 / 1000) <= 86400 && !kotlin.jvm.internal.j.a(f18708f.getString(string, ""), string2)) {
                        editorEdit.putString(string, string2);
                        arrayList2.add(str);
                    }
                } catch (JSONException unused) {
                }
            }
            editorEdit.apply();
            return arrayList2;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final Class d(Context context, String str) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            HashMap map = f18705c;
            Class cls = (Class) map.get(str);
            if (cls != null) {
                return cls;
            }
            Class clsB = InAppPurchaseUtils.b(context, str);
            if (clsB == null) {
                return clsB;
            }
            map.put(str, clsB);
            return clsB;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    private final Method e(Class cls, String str) {
        Class[] clsArr;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            HashMap map = f18704b;
            Method method = (Method) map.get(str);
            if (method != null) {
                return method;
            }
            Class TYPE = Integer.TYPE;
            switch (str) {
                case "getPurchases":
                    kotlin.jvm.internal.j.e(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, String.class};
                    break;
                case "isBillingSupported":
                    kotlin.jvm.internal.j.e(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class};
                    break;
                case "asInterface":
                    clsArr = new Class[]{IBinder.class};
                    break;
                case "getPurchaseHistory":
                    kotlin.jvm.internal.j.e(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, String.class, Bundle.class};
                    break;
                case "getSkuDetails":
                    kotlin.jvm.internal.j.e(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, Bundle.class};
                    break;
                default:
                    clsArr = null;
                    break;
            }
            Method methodC = clsArr == null ? InAppPurchaseUtils.c(cls, str, null) : InAppPurchaseUtils.c(cls, str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (methodC != null) {
                map.put(str, methodC);
            }
            return methodC;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    private final ArrayList f(Context context, Object obj, String str) {
        ArrayList arrayList;
        ArrayList<String> stringArrayList;
        ArrayList arrayList2 = null;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList3 = new ArrayList();
            if (o(context, obj, str)) {
                Object string = null;
                int i10 = 0;
                boolean z10 = false;
                while (true) {
                    Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "getPurchaseHistory", obj, new Object[]{6, f18706d, str, string, new Bundle()});
                    if (objN != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        Bundle bundle = (Bundle) objN;
                        if (bundle.getInt("RESPONSE_CODE") != 0 || (stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST")) == null) {
                            arrayList = arrayList2;
                            string = arrayList;
                        } else {
                            int size = stringArrayList.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size) {
                                    arrayList = arrayList2;
                                    break;
                                }
                                String str2 = stringArrayList.get(i11);
                                i11++;
                                String str3 = str2;
                                try {
                                    arrayList = arrayList2;
                                    try {
                                        try {
                                            if (jCurrentTimeMillis - (new JSONObject(str3).getLong("purchaseTime") / 1000) > 1200) {
                                                z10 = true;
                                                break;
                                            }
                                            arrayList3.add(str3);
                                            i10++;
                                        } catch (JSONException unused) {
                                            continue;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        m4.a.b(th, this);
                                        return arrayList;
                                    }
                                } catch (JSONException unused2) {
                                    arrayList = arrayList2;
                                }
                                arrayList2 = arrayList;
                            }
                            string = bundle.getString("INAPP_CONTINUATION_TOKEN");
                        }
                    } else {
                        arrayList = arrayList2;
                        string = arrayList;
                    }
                    if (i10 >= 30 || string == null || z10) {
                        break;
                    }
                    arrayList2 = arrayList;
                }
            }
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            arrayList = arrayList2;
        }
    }

    public static final ArrayList g(Context context, Object obj) {
        v vVar;
        Class clsD;
        if (m4.a.c(v.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            ArrayList arrayList = new ArrayList();
            if (obj != null && (clsD = (vVar = f18703a).d(context, "com.android.vending.billing.IInAppBillingService")) != null && vVar.e(clsD, "getPurchaseHistory") != null) {
                return vVar.c(vVar.f(context, obj, "inapp"));
            }
            return arrayList;
        } catch (Throwable th) {
            m4.a.b(th, v.class);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    private final ArrayList h(Context context, Object obj, String str) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (obj != null && o(context, obj, str)) {
                int size = 0;
                String string = null;
                while (true) {
                    Context context2 = context;
                    Object obj2 = obj;
                    try {
                        Object objN = n(context2, "com.android.vending.billing.IInAppBillingService", "getPurchases", obj2, new Object[]{3, f18706d, str, string});
                        if (objN == null) {
                            string = null;
                            if (size >= 30) {
                                break;
                            }
                            break;
                            break;
                        }
                        Bundle bundle = (Bundle) objN;
                        if (bundle.getInt("RESPONSE_CODE") == 0) {
                            ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                            if (stringArrayList == null) {
                                break;
                            }
                            size += stringArrayList.size();
                            arrayList.addAll(stringArrayList);
                            string = bundle.getString("INAPP_CONTINUATION_TOKEN");
                        } else {
                            string = null;
                        }
                        if (size >= 30 || string == null) {
                            break;
                        }
                        context = context2;
                        obj = obj2;
                    } catch (Throwable th) {
                        th = th;
                        m4.a.b(th, this);
                        return null;
                    }
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final ArrayList i(Context context, Object obj) {
        if (m4.a.c(v.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            v vVar = f18703a;
            return vVar.c(vVar.h(context, obj, "inapp"));
        } catch (Throwable th) {
            m4.a.b(th, v.class);
            return null;
        }
    }

    public static final ArrayList j(Context context, Object obj) {
        if (m4.a.c(v.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            v vVar = f18703a;
            return vVar.c(vVar.h(context, obj, "subs"));
        } catch (Throwable th) {
            m4.a.b(th, v.class);
            return null;
        }
    }

    public static final Map k(Context context, ArrayList skuList, Object obj, boolean z10) {
        if (m4.a.c(v.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(skuList, "skuList");
            Map mapP = f18703a.p(skuList);
            ArrayList arrayList = new ArrayList();
            int size = skuList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = skuList.get(i10);
                i10++;
                String str = (String) obj2;
                if (!mapP.containsKey(str)) {
                    arrayList.add(str);
                }
            }
            mapP.putAll(f18703a.l(context, arrayList, obj, z10));
            return mapP;
        } catch (Throwable th) {
            m4.a.b(th, v.class);
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private final Map l(Context context, ArrayList arrayList, Object obj, boolean z10) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (obj != null && !arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
                try {
                    Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, new Object[]{3, f18706d, z10 ? "subs" : "inapp", bundle});
                    if (objN != null) {
                        Bundle bundle2 = (Bundle) objN;
                        if (bundle2.getInt("RESPONSE_CODE") == 0) {
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                            if (stringArrayList != null && arrayList.size() == stringArrayList.size()) {
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    Object obj2 = arrayList.get(i10);
                                    kotlin.jvm.internal.j.e(obj2, "skuList[i]");
                                    String str = stringArrayList.get(i10);
                                    kotlin.jvm.internal.j.e(str, "skuDetailsList[i]");
                                    linkedHashMap.put(obj2, str);
                                }
                            }
                            q(linkedHashMap);
                            return linkedHashMap;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    m4.a.b(th, this);
                    return null;
                }
            }
            return linkedHashMap;
        } catch (Throwable th2) {
            th = th2;
            m4.a.b(th, this);
            return null;
        }
    }

    private final Object n(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method methodE;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            Class clsD = d(context, str);
            if (clsD == null || (methodE = e(clsD, str2)) == null) {
                return null;
            }
            return InAppPurchaseUtils.e(clsD, methodE, obj, Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final boolean o(Context context, Object obj, String str) {
        if (m4.a.c(this) || obj == null) {
            return false;
        }
        try {
            try {
                Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, f18706d, str});
                return objN != null && ((Integer) objN).intValue() == 0;
            } catch (Throwable th) {
                th = th;
                m4.a.b(th, this);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final Map p(ArrayList arrayList) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String sku = (String) obj;
                String string = f18707e.getString(sku, null);
                if (string != null) {
                    List listB0 = kotlin.text.f.B0(string, new String[]{";"}, false, 2, 2, null);
                    if (jCurrentTimeMillis - Long.parseLong((String) listB0.get(0)) < 43200) {
                        kotlin.jvm.internal.j.e(sku, "sku");
                        linkedHashMap.put(sku, listB0.get(1));
                    } else {
                        continue;
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final void q(Map map) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor editorEdit = f18707e.edit();
            for (Map.Entry entry : map.entrySet()) {
                editorEdit.putString((String) entry.getKey(), jCurrentTimeMillis + ';' + ((String) entry.getValue()));
            }
            editorEdit.apply();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final boolean m(String skuDetail) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            kotlin.jvm.internal.j.f(skuDetail, "skuDetail");
            try {
                String freeTrialPeriod = new JSONObject(skuDetail).optString("freeTrialPeriod");
                kotlin.jvm.internal.j.e(freeTrialPeriod, "freeTrialPeriod");
                return freeTrialPeriod.length() > 0;
            } catch (JSONException unused) {
                return false;
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }
}
