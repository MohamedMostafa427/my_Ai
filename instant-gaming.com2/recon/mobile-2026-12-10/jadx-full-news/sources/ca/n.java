package ca;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Method f6564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f6565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class f6566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f6567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f6568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f6569f;

    public n(Method method, Class cls, ThreadMode threadMode, int i10, boolean z10) {
        this.f6564a = method;
        this.f6565b = threadMode;
        this.f6566c = cls;
        this.f6567d = i10;
        this.f6568e = z10;
    }

    private synchronized void a() {
        if (this.f6569f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f6564a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f6564a.getName());
            sb.append('(');
            sb.append(this.f6566c.getName());
            this.f6569f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        a();
        n nVar = (n) obj;
        nVar.a();
        return this.f6569f.equals(nVar.f6569f);
    }

    public int hashCode() {
        return this.f6564a.hashCode();
    }
}
