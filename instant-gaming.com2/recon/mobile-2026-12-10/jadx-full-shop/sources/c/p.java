package c;

import androidx.lifecycle.o0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f6284d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f6285e = kotlin.collections.c0.i("staging", "stagingReleaseTest", "newsSTG");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f6286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6287c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(FirebaseRemoteConfig firebaseRemoteConfig, String str, p pVar, m8.l lVar, Task task) {
        kotlin.jvm.internal.j.f(task, "task");
        task.isSuccessful();
        l lVarD = m.d(firebaseRemoteConfig.getString(str), "10.0.33", Locale.getDefault().getLanguage());
        pVar.f6286b = lVarD;
        if (lVarD != null) {
            lVar.invoke(lVarD);
        }
    }

    private final boolean i() {
        return f6285e.contains("release");
    }

    public final void f(final m8.l onPrompt) {
        kotlin.jvm.internal.j.f(onPrompt, "onPrompt");
        if (this.f6287c) {
            l lVar = this.f6286b;
            if (lVar != null) {
                onPrompt.invoke(lVar);
                return;
            }
            return;
        }
        this.f6287c = true;
        if (i()) {
            return;
        }
        final FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
        kotlin.jvm.internal.j.e(firebaseRemoteConfig, "getInstance(...)");
        firebaseRemoteConfig.setConfigSettingsAsync(new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(28800L).build());
        final String str = "app_update_config";
        firebaseRemoteConfig.fetchAndActivate().addOnCompleteListener(new OnCompleteListener() { // from class: c.o
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                p.g(firebaseRemoteConfig, str, this, onPrompt, task);
            }
        });
    }

    public final l h() {
        return this.f6286b;
    }
}
