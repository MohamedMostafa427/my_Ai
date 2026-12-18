package androidx.work;

import android.app.Notification;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Notification f5539c;

    public i(int i10, Notification notification) {
        this(i10, notification, 0);
    }

    public int a() {
        return this.f5538b;
    }

    public Notification b() {
        return this.f5539c;
    }

    public int c() {
        return this.f5537a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f5537a == iVar.f5537a && this.f5538b == iVar.f5538b) {
            return this.f5539c.equals(iVar.f5539c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f5537a * 31) + this.f5538b) * 31) + this.f5539c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f5537a + ", mForegroundServiceType=" + this.f5538b + ", mNotification=" + this.f5539c + '}';
    }

    public i(int i10, Notification notification, int i11) {
        this.f5537a = i10;
        this.f5539c = notification;
        this.f5538b = i11;
    }
}
