package a;

import Model.IconSchedule;
import Model.IconScheduleList;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.gson.Gson;
import com.instantgaming.android.news.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f73a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f74b;

    private k() {
    }

    private final void c(String str) {
        Context context = f74b;
        Context context2 = null;
        if (context == null) {
            kotlin.jvm.internal.k.u("context");
            context = null;
        }
        PackageManager packageManager = context.getPackageManager();
        Context context3 = f74b;
        if (context3 == null) {
            kotlin.jvm.internal.k.u("context");
            context3 = null;
        }
        String packageName = context3.getPackageName();
        try {
            packageManager.setComponentEnabledSetting(new ComponentName(packageName, packageName + '.' + str), 1, 1);
            for (String str2 : kotlin.collections.k.o("classic_icon", "bf_icon")) {
                if (!kotlin.jvm.internal.k.a(str2, str)) {
                    packageManager.setComponentEnabledSetting(new ComponentName(packageName, packageName + '.' + str2), 2, 1);
                }
            }
            o(str);
            Context context4 = f74b;
            if (context4 == null) {
                kotlin.jvm.internal.k.u("context");
            } else {
                context2 = context4;
            }
            Toast.makeText(context2, R.string.icon_dialog_message, 1).show();
            m();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(FirebaseRemoteConfig firebaseRemoteConfig, Task task) {
        kotlin.jvm.internal.k.f(task, "task");
        if (!task.isSuccessful()) {
            l();
            return;
        }
        String string = firebaseRemoteConfig.getString("alternateIcons");
        kotlin.jvm.internal.k.e(string, "getString(...)");
        f73a.h(string);
    }

    private static final String f() {
        Context context = f74b;
        if (context == null) {
            kotlin.jvm.internal.k.u("context");
            context = null;
        }
        return context.getSharedPreferences("IconManagerPrefs", 0).getString("current_icon_type", "classic_icon");
    }

    private final SimpleDateFormat g() {
        return new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
    }

    private final void h(String str) {
        if (kotlin.text.f.d0(str)) {
            l();
            return;
        }
        try {
            q(k(str));
        } catch (Exception e10) {
            e10.getMessage();
            l();
        }
    }

    public static final k i(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        f74b = context;
        return f73a;
    }

    private final boolean j(String str, String str2) {
        try {
            Date date = new Date();
            Date date2 = g().parse(str);
            Date date3 = g().parse(str2);
            if (date.compareTo(date2) < 0) {
                return false;
            }
            kotlin.jvm.internal.k.c(date3);
            return date.compareTo(date3) <= 0;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    private final List k(String str) {
        return ((IconScheduleList) new Gson().fromJson(str, IconScheduleList.class)).getIconSchedule();
    }

    private static final void l() {
        if (kotlin.jvm.internal.k.a(f(), "classic_icon")) {
            return;
        }
        p("classic_icon");
    }

    private final void m() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: a.j
            @Override // java.lang.Runnable
            public final void run() {
                k.n();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n() {
        Context context = f74b;
        Context context2 = null;
        if (context == null) {
            kotlin.jvm.internal.k.u("context");
            context = null;
        }
        PackageManager packageManager = context.getPackageManager();
        Context context3 = f74b;
        if (context3 == null) {
            kotlin.jvm.internal.k.u("context");
            context3 = null;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(context3.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(335544320);
        }
        Context context4 = f74b;
        if (context4 == null) {
            kotlin.jvm.internal.k.u("context");
        } else {
            context2 = context4;
        }
        context2.startActivity(launchIntentForPackage);
        Runtime.getRuntime().exit(0);
    }

    private final void o(String str) {
        Context context = f74b;
        if (context == null) {
            kotlin.jvm.internal.k.u("context");
            context = null;
        }
        context.getSharedPreferences("IconManagerPrefs", 0).edit().putString("current_icon_type", str).apply();
    }

    public static final void p(String alias) {
        kotlin.jvm.internal.k.f(alias, "alias");
        if (kotlin.jvm.internal.k.a(f(), alias)) {
            return;
        }
        f73a.c(alias);
    }

    private final void q(List list) {
        String strF = f();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IconSchedule iconSchedule = (IconSchedule) it.next();
            if (j(iconSchedule.getStartDate(), iconSchedule.getEndDate())) {
                if (kotlin.jvm.internal.k.a(strF, iconSchedule.getIconType())) {
                    return;
                }
                p(iconSchedule.getIconType());
                return;
            }
        }
        if (kotlin.jvm.internal.k.a(strF, "classic_icon")) {
            return;
        }
        p("classic_icon");
    }

    public final void d() {
        final FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
        kotlin.jvm.internal.k.e(firebaseRemoteConfig, "getInstance(...)");
        FirebaseRemoteConfigSettings firebaseRemoteConfigSettingsBuild = new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(21600L).build();
        kotlin.jvm.internal.k.e(firebaseRemoteConfigSettingsBuild, "build(...)");
        firebaseRemoteConfig.setConfigSettingsAsync(firebaseRemoteConfigSettingsBuild);
        firebaseRemoteConfig.fetchAndActivate().addOnCompleteListener(new OnCompleteListener() { // from class: a.i
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                k.e(firebaseRemoteConfig, task);
            }
        });
    }
}
