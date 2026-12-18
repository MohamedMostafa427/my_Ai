package ca;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Method f6577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f6578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class f6579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f6580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f6581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f6582f;

    public n(Method method, Class cls, ThreadMode threadMode, int i10, boolean z10) {
        this.f6577a = method;
        this.f6578b = threadMode;
        this.f6579c = cls;
        this.f6580d = i10;
        this.f6581e = z10;
    }

    private synchronized void a() {
        if (this.f6582f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f6577a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f6577a.getName());
            sb.append('(');
            sb.append(this.f6579c.getName());
            this.f6582f = sb.toString();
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
        return this.f6582f.equals(nVar.f6582f);
    }

    public int hashCode() {
        return this.f6577a.hashCode();
    }
}
