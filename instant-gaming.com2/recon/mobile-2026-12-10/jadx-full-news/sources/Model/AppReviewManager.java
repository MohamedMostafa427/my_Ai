package Model;

import Model.AppReviewManager;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import c.r;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.a;
import com.google.android.play.core.review.b;
import com.instantgaming.android.news.R;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class AppReviewManager {
    private final Activity activity;
    private final r contentStorageUtil;
    private final String latestReviewDateStorageKey = "latestReviewDateStorageKey";
    private final a reviewManager;

    public AppReviewManager(Activity activity) {
        this.activity = activity;
        this.reviewManager = b.a(activity);
        this.contentStorageUtil = new r(activity.getApplicationContext());
    }

    private boolean checkRatingWindow() {
        String strE = this.contentStorageUtil.e("latestReviewDateStorageKey");
        if (strE == null) {
            return true;
        }
        return Instant.ofEpochMilli(Long.parseLong(strE)).isBefore(Instant.now().minus(61L, (TemporalUnit) ChronoUnit.DAYS));
    }

    public static /* synthetic */ void f(AppReviewManager appReviewManager, Task task) {
        appReviewManager.getClass();
        if (!task.isSuccessful()) {
            appReviewManager.showRateAppFallbackDialog();
            return;
        }
        Task taskA = appReviewManager.reviewManager.a(appReviewManager.activity, (ReviewInfo) task.getResult());
        appReviewManager.saveLatestRatingDate();
        appReviewManager.showDebugToast("Review Request Processed by Google");
        taskA.addOnCompleteListener(new OnCompleteListener() { // from class: c.f
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                AppReviewManager.b(task2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveLatestRatingDate() {
        this.contentStorageUtil.i(String.valueOf(Long.valueOf(System.currentTimeMillis())), "latestReviewDateStorageKey");
    }

    private void showRateAppFallbackDialog() {
        new p5.b(this.activity).C(R.string.rate_app_title).v(R.string.rate_app_message).A(R.string.rate_btn_pos, new DialogInterface.OnClickListener() { // from class: c.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f6224a.redirectToPlayStore();
            }
        }).w(R.string.rate_btn_neg, new DialogInterface.OnClickListener() { // from class: c.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f6227a.saveLatestRatingDate();
            }
        }).x(R.string.rate_btn_later, new DialogInterface.OnClickListener() { // from class: c.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f6230a.saveLatestRatingDate();
            }
        }).y(new DialogInterface.OnDismissListener() { // from class: c.e
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                AppReviewManager.a(dialogInterface);
            }
        }).o();
    }

    public void redirectToPlayStore() {
        String packageName = this.activity.getPackageName();
        try {
            saveLatestRatingDate();
            this.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
        } catch (ActivityNotFoundException unused) {
            this.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
        }
    }

    public void showRateApp() {
        if (!checkRatingWindow()) {
            showDebugToast("Review Request does not meet criteria (10 min)");
        } else {
            showDebugToast("Review Requested");
            this.reviewManager.b().addOnCompleteListener(new OnCompleteListener() { // from class: c.g
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    AppReviewManager.f(this.f6243a, task);
                }
            });
        }
    }

    public static /* synthetic */ void a(DialogInterface dialogInterface) {
    }

    public static /* synthetic */ void b(Task task) {
    }

    private void showDebugToast(String str) {
    }
}
