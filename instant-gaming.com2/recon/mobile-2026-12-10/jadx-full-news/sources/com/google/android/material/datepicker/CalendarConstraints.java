package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Month f9566a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Month f9567c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DateValidator f9568e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Month f9569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f9570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f9571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f9572k;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface DateValidator extends Parcelable {
        boolean i0(long j10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i10) {
            return new CalendarConstraints[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f9573f = u.a(Month.b(1900, 0).f9632j);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final long f9574g = u.a(Month.b(2100, 11).f9632j);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f9575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f9576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f9577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f9578d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DateValidator f9579e;

        b(CalendarConstraints calendarConstraints) {
            this.f9575a = f9573f;
            this.f9576b = f9574g;
            this.f9579e = DateValidatorPointForward.a(Long.MIN_VALUE);
            this.f9575a = calendarConstraints.f9566a.f9632j;
            this.f9576b = calendarConstraints.f9567c.f9632j;
            this.f9577c = Long.valueOf(calendarConstraints.f9569h.f9632j);
            this.f9578d = calendarConstraints.f9570i;
            this.f9579e = calendarConstraints.f9568e;
        }

        public CalendarConstraints a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f9579e);
            Month monthC = Month.c(this.f9575a);
            Month monthC2 = Month.c(this.f9576b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f9577c;
            return new CalendarConstraints(monthC, monthC2, dateValidator, l10 == null ? null : Month.c(l10.longValue()), this.f9578d, null);
        }

        public b b(long j10) {
            this.f9577c = Long.valueOf(j10);
            return this;
        }
    }

    /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i10, a aVar) {
        this(month, month2, dateValidator, month3, i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f9566a.equals(calendarConstraints.f9566a) && this.f9567c.equals(calendarConstraints.f9567c) && p0.b.a(this.f9569h, calendarConstraints.f9569h) && this.f9570i == calendarConstraints.f9570i && this.f9568e.equals(calendarConstraints.f9568e);
    }

    Month f(Month month) {
        if (month.compareTo(this.f9566a) < 0) {
            return this.f9566a;
        }
        return month.compareTo(this.f9567c) > 0 ? this.f9567c : month;
    }

    public DateValidator g() {
        return this.f9568e;
    }

    Month h() {
        return this.f9567c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9566a, this.f9567c, this.f9569h, Integer.valueOf(this.f9570i), this.f9568e});
    }

    int i() {
        return this.f9570i;
    }

    int j() {
        return this.f9572k;
    }

    Month k() {
        return this.f9569h;
    }

    Month l() {
        return this.f9566a;
    }

    int m() {
        return this.f9571j;
    }

    boolean n(long j10) {
        if (this.f9566a.h(1) > j10) {
            return false;
        }
        Month month = this.f9567c;
        return j10 <= month.h(month.f9631i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f9566a, 0);
        parcel.writeParcelable(this.f9567c, 0);
        parcel.writeParcelable(this.f9569h, 0);
        parcel.writeParcelable(this.f9568e, 0);
        parcel.writeInt(this.f9570i);
    }

    private CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i10) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f9566a = month;
        this.f9567c = month2;
        this.f9569h = month3;
        this.f9570i = i10;
        this.f9568e = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > u.m().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f9572k = month.m(month2) + 1;
        this.f9571j = (month2.f9629e - month.f9629e) + 1;
    }
}
