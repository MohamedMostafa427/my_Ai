package a4;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.z;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f274c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f276b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a() {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(z.m()).edit();
            editorEdit.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
            editorEdit.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
            editorEdit.apply();
        }

        public final o b() {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(z.m());
            kotlin.jvm.internal.f fVar = null;
            if (defaultSharedPreferences.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage")) {
                return new o(defaultSharedPreferences.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), defaultSharedPreferences.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false), fVar);
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ o(String str, boolean z10, kotlin.jvm.internal.f fVar) {
        this(str, z10);
    }

    public final void a() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(z.m()).edit();
        editorEdit.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", this.f275a);
        editorEdit.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", this.f276b);
        editorEdit.apply();
    }

    public String toString() {
        String str = this.f276b ? "Applink" : "Unclassified";
        if (this.f275a == null) {
            return str;
        }
        return str + '(' + this.f275a + ')';
    }

    private o(String str, boolean z10) {
        this.f275a = str;
        this.f276b = z10;
    }
}
