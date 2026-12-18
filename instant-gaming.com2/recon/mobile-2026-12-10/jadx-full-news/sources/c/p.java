package c;

import androidx.lifecycle.o0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class p extends o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f6270d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f6271e = kotlin.collections.c0.i("staging", "stagingReleaseTest", "newsSTG");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f6272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6273c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(FirebaseRemoteConfig firebaseRemoteConfig, String str, p pVar, m8.l lVar, Task task) {
        kotlin.jvm.internal.k.f(task, "task");
        task.isSuccessful();
        l lVarD = m.d(firebaseRemoteConfig.getString(str), "1.1.4", Locale.getDefault().getLanguage());
        pVar.f6272b = lVarD;
        if (lVarD != null) {
            lVar.invoke(lVarD);
        }
    }

    private final boolean i() {
        return f6271e.contains("newsRelease");
    }

    public final void f(final m8.l onPrompt) {
        kotlin.jvm.internal.k.f(onPrompt, "onPrompt");
        if (this.f6273c) {
            l lVar = this.f6272b;
            if (lVar != null) {
                onPrompt.invoke(lVar);
                return;
            }
            return;
        }
        this.f6273c = true;
        if (i()) {
            return;
        }
        final FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
        kotlin.jvm.internal.k.e(firebaseRemoteConfig, "getInstance(...)");
        firebaseRemoteConfig.setConfigSettingsAsync(new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(28800L).build());
        final String str = "app_news_update_config";
        firebaseRemoteConfig.fetchAndActivate().addOnCompleteListener(new OnCompleteListener() { // from class: c.o
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                p.g(firebaseRemoteConfig, str, this, onPrompt, task);
            }
        });
    }

    public final l h() {
        return this.f6272b;
    }
}
