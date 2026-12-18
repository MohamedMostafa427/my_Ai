package androidx.room;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InvalidationTracker.b f4717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f4718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f4719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f4720d;

    public n(InvalidationTracker.b observer, int[] tableIds, String[] tableNames) {
        kotlin.jvm.internal.j.f(observer, "observer");
        kotlin.jvm.internal.j.f(tableIds, "tableIds");
        kotlin.jvm.internal.j.f(tableNames, "tableNames");
        this.f4717a = observer;
        this.f4718b = tableIds;
        this.f4719c = tableNames;
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.f4720d = !(tableNames.length == 0) ? kotlin.collections.c0.d(tableNames[0]) : kotlin.collections.c0.e();
    }

    public final InvalidationTracker.b a() {
        return this.f4717a;
    }

    public final int[] b() {
        return this.f4718b;
    }

    public final void c(Set invalidatedTablesIds) {
        Set setE;
        kotlin.jvm.internal.j.f(invalidatedTablesIds, "invalidatedTablesIds");
        int[] iArr = this.f4718b;
        int length = iArr.length;
        if (length != 0) {
            int i10 = 0;
            if (length != 1) {
                Set setB = kotlin.collections.c0.b();
                int[] iArr2 = this.f4718b;
                int length2 = iArr2.length;
                int i11 = 0;
                while (i10 < length2) {
                    int i12 = i11 + 1;
                    if (invalidatedTablesIds.contains(Integer.valueOf(iArr2[i10]))) {
                        setB.add(this.f4719c[i11]);
                    }
                    i10++;
                    i11 = i12;
                }
                setE = kotlin.collections.c0.a(setB);
            } else {
                setE = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.f4720d : kotlin.collections.c0.e();
            }
        } else {
            setE = kotlin.collections.c0.e();
        }
        if (setE.isEmpty()) {
            return;
        }
        this.f4717a.c(setE);
    }

    public final void d(Set invalidatedTablesNames) {
        Set setE;
        kotlin.jvm.internal.j.f(invalidatedTablesNames, "invalidatedTablesNames");
        int length = this.f4719c.length;
        if (length == 0) {
            setE = kotlin.collections.c0.e();
        } else if (length == 1) {
            if (invalidatedTablesNames != null && invalidatedTablesNames.isEmpty()) {
                setE = kotlin.collections.c0.e();
                break;
            }
            Iterator it = invalidatedTablesNames.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (kotlin.text.f.A((String) it.next(), this.f4719c[0], true)) {
                        setE = this.f4720d;
                        break;
                    }
                } else {
                    setE = kotlin.collections.c0.e();
                    break;
                }
            }
        } else {
            Set setB = kotlin.collections.c0.b();
            Iterator it2 = invalidatedTablesNames.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                for (String str2 : this.f4719c) {
                    if (kotlin.text.f.A(str2, str, true)) {
                        setB.add(str2);
                        break;
                    }
                }
            }
            setE = kotlin.collections.c0.a(setB);
        }
        if (setE.isEmpty()) {
            return;
        }
        this.f4717a.c(setE);
    }
}
