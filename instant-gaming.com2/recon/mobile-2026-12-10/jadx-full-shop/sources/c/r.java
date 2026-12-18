package c;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6296a;

    public r(Context context) {
        this.f6296a = context;
    }

    private void b(SharedPreferences sharedPreferences) {
        Map<String, ?> all = sharedPreferences.getAll();
        SharedPreferences.Editor editorEdit = g().edit();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                editorEdit.putInt(key, ((Integer) value).intValue()).commit();
                sharedPreferences.edit().remove(key).apply();
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue()).commit();
                sharedPreferences.edit().remove(key).apply();
            } else if (value instanceof Long) {
                editorEdit.putLong(key, ((Long) value).longValue()).commit();
                sharedPreferences.edit().remove(key).apply();
            } else if (value instanceof Float) {
                editorEdit.putFloat(key, ((Float) value).floatValue()).commit();
                sharedPreferences.edit().remove(key).apply();
            } else {
                editorEdit.putString(key, (String) value).commit();
                sharedPreferences.edit().remove(key).apply();
            }
        }
        i("true", "PREF_MIGRATION_KEY");
    }

    public void a() {
        g().edit().clear().commit();
    }

    public boolean c(String str) {
        return g().getBoolean(str, false);
    }

    MasterKey d(Context context) {
        try {
            return new MasterKey.a(context).b(MasterKey.KeyScheme.AES256_GCM).a();
        } catch (IOException | GeneralSecurityException unused) {
            return null;
        }
    }

    public String e(String str) {
        return g().getString(str, null);
    }

    public void f() {
        SharedPreferences sharedPreferences = this.f6296a.getSharedPreferences("IG-PREFS", 0);
        if (sharedPreferences == null || sharedPreferences.getAll().isEmpty()) {
            return;
        }
        b(sharedPreferences);
    }

    public SharedPreferences g() {
        SharedPreferences sharedPreferences = this.f6296a.getSharedPreferences("IG-PREFS", 0);
        MasterKey masterKeyD = d(this.f6296a);
        if (masterKeyD != null) {
            try {
                return EncryptedSharedPreferences.a(this.f6296a, "IG-PREFS-SECURE", masterKeyD, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            } catch (IOException | GeneralSecurityException e10) {
                if (e10.getLocalizedMessage() != null) {
                    e10.getLocalizedMessage();
                }
            }
        }
        return sharedPreferences;
    }

    public void h(boolean z10, String str) {
        SharedPreferences.Editor editorEdit = g().edit();
        editorEdit.putBoolean(str, z10);
        editorEdit.apply();
    }

    public void i(String str, String str2) {
        SharedPreferences.Editor editorEdit = g().edit();
        editorEdit.putString(str2, str);
        editorEdit.apply();
    }
}
