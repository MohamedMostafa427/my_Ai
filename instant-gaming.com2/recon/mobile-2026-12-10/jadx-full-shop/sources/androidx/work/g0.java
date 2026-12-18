package androidx.work;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {
    public static final Object a(f0 f0Var, String label, m8.a block) {
        kotlin.jvm.internal.j.f(f0Var, "<this>");
        kotlin.jvm.internal.j.f(label, "label");
        kotlin.jvm.internal.j.f(block, "block");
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
