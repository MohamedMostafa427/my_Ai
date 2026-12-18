package Model;

import g7.c;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class IconSchedule {

    @c("endDate")
    private final String endDate;

    @c("iconType")
    private final String iconType;

    @c("startDate")
    private final String startDate;

    public IconSchedule(String startDate, String endDate, String iconType) {
        k.f(startDate, "startDate");
        k.f(endDate, "endDate");
        k.f(iconType, "iconType");
        this.startDate = startDate;
        this.endDate = endDate;
        this.iconType = iconType;
    }

    public static /* synthetic */ IconSchedule copy$default(IconSchedule iconSchedule, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iconSchedule.startDate;
        }
        if ((i10 & 2) != 0) {
            str2 = iconSchedule.endDate;
        }
        if ((i10 & 4) != 0) {
            str3 = iconSchedule.iconType;
        }
        return iconSchedule.copy(str, str2, str3);
    }

    public final String component1() {
        return this.startDate;
    }

    public final String component2() {
        return this.endDate;
    }

    public final String component3() {
        return this.iconType;
    }

    public final IconSchedule copy(String startDate, String endDate, String iconType) {
        k.f(startDate, "startDate");
        k.f(endDate, "endDate");
        k.f(iconType, "iconType");
        return new IconSchedule(startDate, endDate, iconType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconSchedule)) {
            return false;
        }
        IconSchedule iconSchedule = (IconSchedule) obj;
        return k.a(this.startDate, iconSchedule.startDate) && k.a(this.endDate, iconSchedule.endDate) && k.a(this.iconType, iconSchedule.iconType);
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getIconType() {
        return this.iconType;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return (((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + this.iconType.hashCode();
    }

    public String toString() {
        return "IconSchedule(startDate=" + this.startDate + ", endDate=" + this.endDate + ", iconType=" + this.iconType + ')';
    }
}
