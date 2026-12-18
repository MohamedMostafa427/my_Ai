package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.t;
import kotlin.jvm.internal.j;
import l2.e;
import l2.g;
import o2.b;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BroadcastReceiverConstraintTracker extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BroadcastReceiver f5649f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BroadcastReceiverConstraintTracker(Context context, b taskExecutor) {
        super(context, taskExecutor);
        j.f(context, "context");
        j.f(taskExecutor, "taskExecutor");
        this.f5649f = new BroadcastReceiver() { // from class: androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                j.f(context2, "context");
                j.f(intent, "intent");
                this.f5650a.l(intent);
            }
        };
    }

    @Override // l2.g
    public void i() {
        t.e().a(e.f15453a, getClass().getSimpleName() + ": registering receiver");
        d().registerReceiver(this.f5649f, k());
    }

    @Override // l2.g
    public void j() {
        t.e().a(e.f15453a, getClass().getSimpleName() + ": unregistering receiver");
        d().unregisterReceiver(this.f5649f);
    }

    public abstract IntentFilter k();

    public abstract void l(Intent intent);
}
