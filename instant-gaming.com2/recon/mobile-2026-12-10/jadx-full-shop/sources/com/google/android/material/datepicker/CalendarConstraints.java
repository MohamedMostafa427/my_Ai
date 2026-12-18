package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Month f9580a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Month f9581c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DateValidator f9582e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Month f9583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f9584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f9585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f9586k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface DateValidator extends Parcelable {
        boolean i0(long j10);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f9587f = u.a(Month.b(1900, 0).f9646j);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final long f9588g = u.a(Month.b(2100, 11).f9646j);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f9589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f9590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f9591c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f9592d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DateValidator f9593e;

        b(CalendarConstraints calendarConstraints) {
            this.f9589a = f9587f;
            this.f9590b = f9588g;
            this.f9593e = DateValidatorPointForward.a(Long.MIN_VALUE);
            this.f9589a = calendarConstraints.f9580a.f9646j;
            this.f9590b = calendarConstraints.f9581c.f9646j;
            this.f9591c = Long.valueOf(calendarConstraints.f9583h.f9646j);
            this.f9592d = calendarConstraints.f9584i;
            this.f9593e = calendarConstraints.f9582e;
        }

        public CalendarConstraints a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f9593e);
            Month monthC = Month.c(this.f9589a);
            Month monthC2 = Month.c(this.f9590b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f9591c;
            return new CalendarConstraints(monthC, monthC2, dateValidator, l10 == null ? null : Month.c(l10.longValue()), this.f9592d, null);
        }

        public b b(long j10) {
            this.f9591c = Long.valueOf(j10);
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
        return this.f9580a.equals(calendarConstraints.f9580a) && this.f9581c.equals(calendarConstraints.f9581c) && p0.b.a(this.f9583h, calendarConstraints.f9583h) && this.f9584i == calendarConstraints.f9584i && this.f9582e.equals(calendarConstraints.f9582e);
    }

    Month f(Month month) {
        if (month.compareTo(this.f9580a) < 0) {
            return this.f9580a;
        }
        return month.compareTo(this.f9581c) > 0 ? this.f9581c : month;
    }

    public DateValidator g() {
        return this.f9582e;
    }

    Month h() {
        return this.f9581c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9580a, this.f9581c, this.f9583h, Integer.valueOf(this.f9584i), this.f9582e});
    }

    int i() {
        return this.f9584i;
    }

    int j() {
        return this.f9586k;
    }

    Month k() {
        return this.f9583h;
    }

    Month l() {
        return this.f9580a;
    }

    int m() {
        return this.f9585j;
    }

    boolean n(long j10) {
        if (this.f9580a.h(1) > j10) {
            return false;
        }
        Month month = this.f9581c;
        return j10 <= month.h(month.f9645i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f9580a, 0);
        parcel.writeParcelable(this.f9581c, 0);
        parcel.writeParcelable(this.f9583h, 0);
        parcel.writeParcelable(this.f9582e, 0);
        parcel.writeInt(this.f9584i);
    }

    private CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i10) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f9580a = month;
        this.f9581c = month2;
        this.f9583h = month3;
        this.f9584i = i10;
        this.f9582e = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > u.m().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f9586k = month.m(month2) + 1;
        this.f9585j = (month2.f9643e - month.f9643e) + 1;
    }
}
