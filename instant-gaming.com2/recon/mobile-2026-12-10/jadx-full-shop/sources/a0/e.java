package a0;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f89a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f90b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f91c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f92d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f93e;

    public void a(View view) {
        this.f90b = view.getLeft();
        this.f91c = view.getTop();
        this.f92d = view.getRight();
        this.f93e = view.getBottom();
        this.f89a = view.getRotation();
    }

    public int b() {
        return this.f93e - this.f91c;
    }

    public int c() {
        return this.f92d - this.f90b;
    }
}
