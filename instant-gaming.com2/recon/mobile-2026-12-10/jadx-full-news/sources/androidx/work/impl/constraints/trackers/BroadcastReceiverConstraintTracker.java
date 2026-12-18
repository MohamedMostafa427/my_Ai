package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.t;
import kotlin.jvm.internal.k;
import l2.e;
import l2.g;
import o2.b;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class BroadcastReceiverConstraintTracker extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BroadcastReceiver f5654f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BroadcastReceiverConstraintTracker(Context context, b taskExecutor) {
        super(context, taskExecutor);
        k.f(context, "context");
        k.f(taskExecutor, "taskExecutor");
        this.f5654f = new BroadcastReceiver() { // from class: androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                k.f(context2, "context");
                k.f(intent, "intent");
                this.f5655a.l(intent);
            }
        };
    }

    @Override // l2.g
    public void i() {
        t.e().a(e.f15437a, getClass().getSimpleName() + ": registering receiver");
        d().registerReceiver(this.f5654f, k());
    }

    @Override // l2.g
    public void j() {
        t.e().a(e.f15437a, getClass().getSimpleName() + ": unregistering receiver");
        d().unregisterReceiver(this.f5654f);
    }

    public abstract IntentFilter k();

    public abstract void l(Intent intent);
}
