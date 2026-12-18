package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t f9757c = new t(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f9758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f9759b;

    private t(Long l10, TimeZone timeZone) {
        this.f9758a = l10;
        this.f9759b = timeZone;
    }

    static t c() {
        return f9757c;
    }

    Calendar a() {
        return b(this.f9759b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f9758a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}
