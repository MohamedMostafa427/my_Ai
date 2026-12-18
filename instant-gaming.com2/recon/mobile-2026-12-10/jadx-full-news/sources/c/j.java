package c;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @g7.c("enabled")
    private final Boolean f6251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @g7.c("allow_dismiss")
    private final Boolean f6252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @g7.c("messages")
    private final Map<String, i> f6253c;

    public j() {
        this(null, null, null, 7, null);
    }

    public final Boolean a() {
        return this.f6252b;
    }

    public final Boolean b() {
        return this.f6251a;
    }

    public final Map c() {
        return this.f6253c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.k.a(this.f6251a, jVar.f6251a) && kotlin.jvm.internal.k.a(this.f6252b, jVar.f6252b) && kotlin.jvm.internal.k.a(this.f6253c, jVar.f6253c);
    }

    public int hashCode() {
        Boolean bool = this.f6251a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f6252b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Map<String, i> map = this.f6253c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "AppUpdateModeConfig(enabled=" + this.f6251a + ", allowDismiss=" + this.f6252b + ", messages=" + this.f6253c + ')';
    }

    public j(Boolean bool, Boolean bool2, Map map) {
        this.f6251a = bool;
        this.f6252b = bool2;
        this.f6253c = map;
    }

    public /* synthetic */ j(Boolean bool, Boolean bool2, Map map, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bool2, (i10 & 4) != 0 ? null : map);
    }
}
