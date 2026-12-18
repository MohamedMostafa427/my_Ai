package Model;

import g7.c;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class IconScheduleList {

    @c("iconSchedule")
    private final List<IconSchedule> iconSchedule;

    public IconScheduleList(List<IconSchedule> iconSchedule) {
        k.f(iconSchedule, "iconSchedule");
        this.iconSchedule = iconSchedule;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IconScheduleList copy$default(IconScheduleList iconScheduleList, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = iconScheduleList.iconSchedule;
        }
        return iconScheduleList.copy(list);
    }

    public final List<IconSchedule> component1() {
        return this.iconSchedule;
    }

    public final IconScheduleList copy(List<IconSchedule> iconSchedule) {
        k.f(iconSchedule, "iconSchedule");
        return new IconScheduleList(iconSchedule);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IconScheduleList) && k.a(this.iconSchedule, ((IconScheduleList) obj).iconSchedule);
    }

    public final List<IconSchedule> getIconSchedule() {
        return this.iconSchedule;
    }

    public int hashCode() {
        return this.iconSchedule.hashCode();
    }

    public String toString() {
        return "IconScheduleList(iconSchedule=" + this.iconSchedule + ')';
    }
}
