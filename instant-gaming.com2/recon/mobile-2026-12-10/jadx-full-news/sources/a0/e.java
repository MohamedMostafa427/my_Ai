package a0;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f93a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f94b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f95c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f96d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f97e;

    public void a(View view) {
        this.f94b = view.getLeft();
        this.f95c = view.getTop();
        this.f96d = view.getRight();
        this.f97e = view.getBottom();
        this.f93a = view.getRotation();
    }

    public int b() {
        return this.f97e - this.f95c;
    }

    public int c() {
        return this.f96d - this.f94b;
    }
}
