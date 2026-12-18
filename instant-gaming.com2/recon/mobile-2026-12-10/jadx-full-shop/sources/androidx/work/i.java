package androidx.work;

import android.app.Notification;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Notification f5534c;

    public i(int i10, Notification notification) {
        this(i10, notification, 0);
    }

    public int a() {
        return this.f5533b;
    }

    public Notification b() {
        return this.f5534c;
    }

    public int c() {
        return this.f5532a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f5532a == iVar.f5532a && this.f5533b == iVar.f5533b) {
            return this.f5534c.equals(iVar.f5534c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f5532a * 31) + this.f5533b) * 31) + this.f5534c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f5532a + ", mForegroundServiceType=" + this.f5533b + ", mNotification=" + this.f5534c + '}';
    }

    public i(int i10, Notification notification, int i11) {
        this.f5532a = i10;
        this.f5534c = notification;
        this.f5533b = i11;
    }
}
