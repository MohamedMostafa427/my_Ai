package com.google.android.play.core.review;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import i6.t;
import i6.v;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i6.i f11233c = new i6.i("ReviewService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    t f11234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11235b;

    /* JADX WARN: Type inference failed for: r7v0, types: [com.google.android.play.core.review.e] */
    public i(Context context) {
        this.f11235b = context.getPackageName();
        if (v.a(context)) {
            this.f11234a = new t(context, f11233c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), new Object() { // from class: com.google.android.play.core.review.e
            }, null);
        }
    }

    public final Task a() {
        String str = this.f11235b;
        i6.i iVar = f11233c;
        iVar.c("requestInAppReview (%s)", str);
        if (this.f11234a == null) {
            iVar.a("Play Store app is either not installed or not the official version", new Object[0]);
            return Tasks.forException(new ReviewException(-1));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f11234a.s(new f(this, taskCompletionSource, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
