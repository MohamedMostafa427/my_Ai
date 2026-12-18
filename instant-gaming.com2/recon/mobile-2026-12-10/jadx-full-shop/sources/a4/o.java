package a4;

import android.content.SharedPreferences;
import com.facebook.internal.u0;
import com.facebook.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f269c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f271b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a() {
            SharedPreferences.Editor editorEdit = u0.a(z.m()).edit();
            editorEdit.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
            editorEdit.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
            editorEdit.apply();
        }

        public final o b() {
            SharedPreferences sharedPreferencesA = u0.a(z.m());
            kotlin.jvm.internal.f fVar = null;
            if (sharedPreferencesA.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage")) {
                return new o(sharedPreferencesA.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), sharedPreferencesA.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false), fVar);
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
        SharedPreferences.Editor editorEdit = u0.a(z.m()).edit();
        editorEdit.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", this.f270a);
        editorEdit.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", this.f271b);
        editorEdit.apply();
    }

    public String toString() {
        String str = this.f271b ? "Applink" : "Unclassified";
        if (this.f270a == null) {
            return str;
        }
        return str + '(' + this.f270a + ')';
    }

    private o(String str, boolean z10) {
        this.f270a = str;
        this.f271b = z10;
    }
}
