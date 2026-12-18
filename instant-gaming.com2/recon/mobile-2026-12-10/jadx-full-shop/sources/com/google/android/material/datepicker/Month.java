package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f9641a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f9642c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f9643e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f9644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f9645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f9646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f9647k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(Parcel parcel) {
            return Month.b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i10) {
            return new Month[i10];
        }
    }

    private Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarE = u.e(calendar);
        this.f9641a = calendarE;
        this.f9642c = calendarE.get(2);
        this.f9643e = calendarE.get(1);
        this.f9644h = calendarE.getMaximum(7);
        this.f9645i = calendarE.getActualMaximum(5);
        this.f9646j = calendarE.getTimeInMillis();
    }

    static Month b(int i10, int i11) {
        Calendar calendarM = u.m();
        calendarM.set(1, i10);
        calendarM.set(2, i11);
        return new Month(calendarM);
    }

    static Month c(long j10) {
        Calendar calendarM = u.m();
        calendarM.setTimeInMillis(j10);
        return new Month(calendarM);
    }

    static Month d() {
        return new Month(u.k());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Month month) {
        return this.f9641a.compareTo(month.f9641a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f9642c == month.f9642c && this.f9643e == month.f9643e;
    }

    int g(int i10) {
        int i11 = this.f9641a.get(7);
        if (i10 <= 0) {
            i10 = this.f9641a.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.f9644h : i12;
    }

    long h(int i10) {
        Calendar calendarE = u.e(this.f9641a);
        calendarE.set(5, i10);
        return calendarE.getTimeInMillis();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9642c), Integer.valueOf(this.f9643e)});
    }

    int i(long j10) {
        Calendar calendarE = u.e(this.f9641a);
        calendarE.setTimeInMillis(j10);
        return calendarE.get(5);
    }

    String j() {
        if (this.f9647k == null) {
            this.f9647k = h.l(this.f9641a.getTimeInMillis());
        }
        return this.f9647k;
    }

    long k() {
        return this.f9641a.getTimeInMillis();
    }

    Month l(int i10) {
        Calendar calendarE = u.e(this.f9641a);
        calendarE.add(2, i10);
        return new Month(calendarE);
    }

    int m(Month month) {
        if (this.f9641a instanceof GregorianCalendar) {
            return ((month.f9643e - this.f9643e) * 12) + (month.f9642c - this.f9642c);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f9643e);
        parcel.writeInt(this.f9642c);
    }
}
