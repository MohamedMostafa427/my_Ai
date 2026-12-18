package Model.NewsWidget;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class NewsCacheStorage {
    private final String GROUP_NAME = "group.instantgaming.news.widget.storage";
    private Context context;

    private final SharedPreferences getAppGroupSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(this.GROUP_NAME, 0);
        k.e(sharedPreferences, "getSharedPreferences(...)");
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
            return kotlin.collections.k.l();
        }
        Object objFromJson = new Gson().fromJson(string, new TypeToken<List<? extends NewsItem>>() { // from class: Model.NewsWidget.NewsCacheStorage$newsCache$type$1
        }.getType());
        k.c(objFromJson);
        return (List) objFromJson;
    }

    public final void initialize(Context context) {
        k.f(context, "context");
        this.context = context.getApplicationContext();
    }

    public final void setNewsCache(List<NewsItem> value) {
        k.f(value, "value");
        getAppGroupSharedPreferences(requireContext()).edit().putString("latestNewsCache", new Gson().toJson(value)).apply();
    }
}
