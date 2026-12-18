package com.instantgaming.android.Activities;

import Model.Enum.MessageEventType;
import a.n;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import c.y;
import ca.l;
import com.instantgaming.android.Activities.BaseActivity;
import com.instantgaming.android.R;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class BaseActivity extends androidx.appcompat.app.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12907e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    b.b f12908h;

    public static /* synthetic */ void S(BaseActivity baseActivity) {
        baseActivity.getClass();
        if (n.a(baseActivity) || baseActivity.f12907e) {
            return;
        }
        baseActivity.f12907e = true;
        baseActivity.startActivity(new Intent(baseActivity, (Class<?>) OfflineActivity.class));
        baseActivity.overridePendingTransition(R.anim.slide_in, R.anim.slide_out);
    }

    private void T() {
        y yVar = (y) ca.c.c().f(y.class);
        if (yVar != null) {
            ca.c.c().r(yVar);
        }
    }

    void U() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: w7.a
            @Override // java.lang.Runnable
            public final void run() {
                BaseActivity.S(this.f18004a);
            }
        }, 1500L);
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        T();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onEvent(y yVar) {
        if (yVar.a() == MessageEventType.offlineViewDissmissed) {
            this.f12907e = false;
            if (!n.a(this)) {
                U();
                return;
            }
            b.b bVar = this.f12908h;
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
