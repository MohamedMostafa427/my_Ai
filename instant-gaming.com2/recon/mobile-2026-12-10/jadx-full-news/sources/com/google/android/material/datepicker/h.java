package com.google.android.material.datepicker;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class h {
    static p0.c a(Long l10, Long l11) {
        return b(l10, l11, null);
    }

    static p0.c b(Long l10, Long l11, SimpleDateFormat simpleDateFormat) {
        if (l10 == null && l11 == null) {
            return p0.c.a(null, null);
        }
        if (l10 == null) {
            return p0.c.a(null, d(l11.longValue(), simpleDateFormat));
        }
        if (l11 == null) {
            return p0.c.a(d(l10.longValue(), simpleDateFormat), null);
        }
        Calendar calendarK = u.k();
        Calendar calendarM = u.m();
        calendarM.setTimeInMillis(l10.longValue());
        Calendar calendarM2 = u.m();
        calendarM2.setTimeInMillis(l11.longValue());
        if (simpleDateFormat != null) {
            return p0.c.a(simpleDateFormat.format(new Date(l10.longValue())), simpleDateFormat.format(new Date(l11.longValue())));
        }
        if (calendarM.get(1) == calendarM2.get(1)) {
            return calendarM.get(1) == calendarK.get(1) ? p0.c.a(g(l10.longValue(), Locale.getDefault()), g(l11.longValue(), Locale.getDefault())) : p0.c.a(g(l10.longValue(), Locale.getDefault()), n(l11.longValue(), Locale.getDefault()));
        }
        return p0.c.a(n(l10.longValue(), Locale.getDefault()), n(l11.longValue(), Locale.getDefault()));
    }

    static String c(long j10) {
        return d(j10, null);
    }

    static String d(long j10, SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            return simpleDateFormat.format(new Date(j10));
        }
        return q(j10) ? f(j10) : m(j10);
    }

    static String e(Context context, long j10, boolean z10, boolean z11, boolean z12) {
        String strJ = j(j10);
        if (z10) {
            strJ = String.format(context.getString(k5.k.T), strJ);
        }
        if (z11) {
            return String.format(context.getString(k5.k.P), strJ);
        }
        return z12 ? String.format(context.getString(k5.k.D), strJ) : strJ;
    }

    static String f(long j10) {
        return g(j10, Locale.getDefault());
    }

    static String g(long j10, Locale locale) {
        return u.b(locale).format(new Date(j10));
    }

    static String h(long j10) {
        return i(j10, Locale.getDefault());
    }

    static String i(long j10, Locale locale) {
        return u.h(locale).format(new Date(j10));
    }

    static String j(long j10) {
        return q(j10) ? h(j10) : o(j10);
    }

    static String k(Context context, int i10) {
        return u.k().get(1) == i10 ? String.format(context.getString(k5.k.I), Integer.valueOf(i10)) : String.format(context.getString(k5.k.J), Integer.valueOf(i10));
    }

    static String l(long j10) {
        return u.p(Locale.getDefault()).format(new Date(j10));
    }

    static String m(long j10) {
        return n(j10, Locale.getDefault());
    }

    static String n(long j10, Locale locale) {
        return u.o(locale).format(new Date(j10));
    }

    static String o(long j10) {
        return p(j10, Locale.getDefault());
    }

    static String p(long j10, Locale locale) {
        return u.q(locale).format(new Date(j10));
    }

    private static boolean q(long j10) {
        Calendar calendarK = u.k();
        Calendar calendarM = u.m();
        calendarM.setTimeInMillis(j10);
        return calendarK.get(1) == calendarM.get(1);
    }
}
