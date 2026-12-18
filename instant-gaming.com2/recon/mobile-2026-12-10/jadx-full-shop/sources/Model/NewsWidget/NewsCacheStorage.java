package Model.NewsWidget;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import kotlin.collections.k;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class NewsCacheStorage {
    private final String GROUP_NAME = "group.instantgaming.news.widget.storage";
    private Context context;

    private final SharedPreferences getAppGroupSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(this.GROUP_NAME, 0);
        j.e(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    private final Context requireContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Context has not been initialized");
    }

    public final List<NewsItem> getNewsCache() {
        String string = getAppGroupSharedPreferences(requireContext()).getString("latestNewsCache", null);
        if (string == null) {
            return k.l();
        }
        Object objFromJson = new Gson().fromJson(string, new TypeToken<List<? extends NewsItem>>() { // from class: Model.NewsWidget.NewsCacheStorage$newsCache$type$1
        }.getType());
        j.c(objFromJson);
        return (List) objFromJson;
    }

    public final void initialize(Context context) {
        j.f(context, "context");
        this.context = context.getApplicationContext();
    }

    public final void setNewsCache(List<NewsItem> value) {
        j.f(value, "value");
        getAppGroupSharedPreferences(requireContext()).edit().putString("latestNewsCache", new Gson().toJson(value)).apply();
    }
}
