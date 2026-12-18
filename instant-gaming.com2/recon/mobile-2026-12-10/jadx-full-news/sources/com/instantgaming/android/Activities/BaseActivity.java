package com.instantgaming.android.Activities;

import Model.Enum.MessageEventType;
import a.n;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import c.u;
import ca.l;
import com.instantgaming.android.Activities.BaseActivity;
import com.instantgaming.android.news.R;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class BaseActivity extends androidx.appcompat.app.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12893e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    b.b f12894h;

    public static /* synthetic */ void S(BaseActivity baseActivity) {
        baseActivity.getClass();
        if (n.a(baseActivity) || baseActivity.f12893e) {
            return;
        }
        baseActivity.f12893e = true;
        baseActivity.startActivity(new Intent(baseActivity, (Class<?>) OfflineActivity.class));
        baseActivity.overridePendingTransition(R.anim.slide_in, R.anim.slide_out);
    }

    private void T() {
        u uVar = (u) ca.c.c().f(u.class);
        if (uVar != null) {
            ca.c.c().r(uVar);
        }
    }

    void U() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: w7.a
            @Override // java.lang.Runnable
            public final void run() {
                BaseActivity.S(this.f17989a);
            }
        }, 1500L);
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        T();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onEvent(u uVar) {
        if (uVar.a() == MessageEventType.offlineViewDissmissed) {
            this.f12893e = false;
            if (!n.a(this)) {
                U();
                return;
            }
            b.b bVar = this.f12894h;
            if (bVar != null) {
                bVar.h();
            }
        }
    }

    @Override // androidx.fragment.app.p, android.app.Activity
    protected void onPause() {
        ca.c.c().t(this);
        super.onPause();
    }

    @Override // androidx.fragment.app.p, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.p, android.app.Activity
    protected void onStart() {
        super.onStart();
        ca.c.c().q(this);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.p, android.app.Activity
    protected void onStop() {
        ca.c.c().t(this);
        super.onStop();
    }
}
