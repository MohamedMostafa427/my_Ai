package c;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @g7.c("enabled")
    private final Boolean f6261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @g7.c("allow_dismiss")
    private final Boolean f6262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @g7.c("messages")
    private final Map<String, i> f6263c;

    public j() {
        this(null, null, null, 7, null);
    }

    public final Boolean a() {
        return this.f6262b;
    }

    public final Boolean b() {
        return this.f6261a;
    }

    public final Map c() {
        return this.f6263c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.j.a(this.f6261a, jVar.f6261a) && kotlin.jvm.internal.j.a(this.f6262b, jVar.f6262b) && kotlin.jvm.internal.j.a(this.f6263c, jVar.f6263c);
    }

    public int hashCode() {
        Boolean bool = this.f6261a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f6262b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Map<String, i> map = this.f6263c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "AppUpdateModeConfig(enabled=" + this.f6261a + ", allowDismiss=" + this.f6262b + ", messages=" + this.f6263c + ')';
    }

    public j(Boolean bool, Boolean bool2, Map map) {
        this.f6261a = bool;
        this.f6262b = bool2;
        this.f6263c = map;
    }

    public /* synthetic */ j(Boolean bool, Boolean bool2, Map map, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bool2, (i10 & 4) != 0 ? null : map);
    }
}
