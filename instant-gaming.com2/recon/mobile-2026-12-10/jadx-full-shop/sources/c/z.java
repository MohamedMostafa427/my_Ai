package c;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f6316a = TimeUnit.DAYS.toMillis(7);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f6317b = new Object();

    public static String a(Context context, String str) {
        if (str == null || !str.matches("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}")) {
            return null;
        }
        SharedPreferences sharedPreferencesC = c(context);
        synchronized (f6317b) {
            String str2 = "click_" + str;
            String string = sharedPreferencesC.getString(str2, null);
            if (string != null && sharedPreferencesC.edit().remove(str2).commit()) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    if (jSONObject.getLong("expires_at") <= System.currentTimeMillis()) {
                        return null;
                    }
                    String string2 = jSONObject.getString(ImagesContract.URL);
                    if (a.b(string2)) {
                        return string2;
                    }
                } catch (JSONException unused) {
                }
                return null;
            }
            return null;
        }
    }

    public static String b(Context context, String str) {
        String str2;
        if (!a.b(str)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ImagesContract.URL, str);
            jSONObject.put("expires_at", f6316a + jCurrentTimeMillis);
            SharedPreferences sharedPreferencesC = c(context);
            synchronized (f6317b) {
                d(sharedPreferencesC, jCurrentTimeMillis);
                SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
                StringBuilder sb = new StringBuilder();
                sb.append("click_");
                sb.append(string);
                str2 = editorEdit.putString(sb.toString(), jSONObject.toString()).commit() ? string : null;
            }
            return str2;
        } catch (JSONException unused) {
            return null;
        }
    }

    private static SharedPreferences c(Context context) {
        return context.getApplicationContext().getSharedPreferences("pending_notification_analytics", 0);
    }

    private static void d(SharedPreferences sharedPreferences, long j10) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        boolean z10 = false;
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            if (entry.getKey().startsWith("click_")) {
                try {
                    if (new JSONObject(String.valueOf(entry.getValue())).getLong("expires_at") <= j10) {
                        editorEdit.remove(entry.getKey());
                        z10 = true;
                    }
                } catch (JSONException unused) {
                    editorEdit.remove(entry.getKey());
                }
            }
        }
        if (z10) {
            editorEdit.commit();
        }
    }
}
