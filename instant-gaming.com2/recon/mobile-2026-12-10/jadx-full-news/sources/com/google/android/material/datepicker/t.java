package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t f9743c = new t(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f9744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f9745b;

    private t(Long l10, TimeZone timeZone) {
        this.f9744a = l10;
        this.f9745b = timeZone;
    }

    static t c() {
        return f9743c;
    }

    Calendar a() {
        return b(this.f9745b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f9744a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}
