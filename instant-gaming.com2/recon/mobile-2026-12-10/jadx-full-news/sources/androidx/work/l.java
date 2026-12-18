package androidx.work;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public abstract k a(String str);

    public final k b(String className) {
        kotlin.jvm.internal.k.f(className, "className");
        k kVarA = a(className);
        return kVarA == null ? m.a(className) : kVarA;
    }
}
