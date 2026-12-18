package Model;

import g7.c;
import java.util.List;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class IconScheduleList {

    @c("iconSchedule")
    private final List<IconSchedule> iconSchedule;

    public IconScheduleList(List<IconSchedule> iconSchedule) {
        j.f(iconSchedule, "iconSchedule");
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
        j.f(iconSchedule, "iconSchedule");
        return new IconScheduleList(iconSchedule);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IconScheduleList) && j.a(this.iconSchedule, ((IconScheduleList) obj).iconSchedule);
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
