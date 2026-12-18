package i2;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f13668c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13670b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a extends g {
        a(String str, String str2) {
            super(str, str2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b extends g {
        b(String str, String str2) {
            super(str, str2);
        }
    }

    g(String str, String str2) {
        this.f13669a = str;
        this.f13670b = str2;
        f13668c.add(this);
    }
}
