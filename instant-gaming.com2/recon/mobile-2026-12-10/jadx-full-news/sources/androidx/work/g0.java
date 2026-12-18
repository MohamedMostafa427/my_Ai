package androidx.work;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {
    public static final Object a(f0 f0Var, String label, m8.a block) {
        kotlin.jvm.internal.k.f(f0Var, "<this>");
        kotlin.jvm.internal.k.f(label, "label");
        kotlin.jvm.internal.k.f(block, "block");
        boolean zIsEnabled = f0Var.isEnabled();
        if (zIsEnabled) {
            try {
                f0Var.a(label);
            } finally {
                kotlin.jvm.internal.i.b(1);
                if (zIsEnabled) {
                    f0Var.b();
                }
                kotlin.jvm.internal.i.a(1);
            }
        }
        return block.invoke();
    }
}
