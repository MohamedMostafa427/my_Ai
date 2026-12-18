package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f1857f = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f1858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f1860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f1861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    HashMap f1862e;

    public d() {
        int i10 = f1857f;
        this.f1858a = i10;
        this.f1859b = i10;
        this.f1860c = null;
    }

    public abstract void a(HashMap map);

    public abstract d b();

    public d c(d dVar) {
        this.f1858a = dVar.f1858a;
        this.f1859b = dVar.f1859b;
        this.f1860c = dVar.f1860c;
        this.f1861d = dVar.f1861d;
        this.f1862e = dVar.f1862e;
        return this;
    }

    abstract void d(HashSet hashSet);

    abstract void e(Context context, AttributeSet attributeSet);

    boolean f(String str) {
        String str2 = this.f1860c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void g(int i10) {
        this.f1858a = i10;
    }

    public d i(int i10) {
        this.f1859b = i10;
        return this;
    }

    boolean j(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    float k(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    int l(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }

    public void h(HashMap map) {
    }
}
