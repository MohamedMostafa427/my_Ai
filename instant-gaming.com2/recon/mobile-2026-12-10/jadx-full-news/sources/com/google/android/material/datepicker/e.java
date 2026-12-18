package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.internal.y;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class e extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextInputLayout f9674a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9675c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DateFormat f9676e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CalendarConstraints f9677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f9678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f9679j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Runnable f9680k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9681l = 0;

    e(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f9675c = str;
        this.f9676e = dateFormat;
        this.f9674a = textInputLayout;
        this.f9677h = calendarConstraints;
        this.f9678i = textInputLayout.getContext().getString(k5.k.K);
        this.f9679j = new Runnable() { // from class: com.google.android.material.datepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                e.b(this.f9670a, str);
            }
        };
    }

    public static /* synthetic */ void a(e eVar, long j10) {
        eVar.getClass();
        eVar.f9674a.setError(String.format(eVar.f9678i, eVar.g(h.c(j10))));
        eVar.d();
    }

    public static /* synthetic */ void b(e eVar, String str) {
        TextInputLayout textInputLayout = eVar.f9674a;
        DateFormat dateFormat = eVar.f9676e;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(k5.k.E) + "\n" + String.format(context.getString(k5.k.G), eVar.g(str)) + "\n" + String.format(context.getString(k5.k.F), eVar.g(dateFormat.format(new Date(u.k().getTimeInMillis())))));
        eVar.d();
    }

    private Runnable c(final long j10) {
        return new Runnable() { // from class: com.google.android.material.datepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                e.a(this.f9672a, j10);
            }
        };
    }

    private String g(String str) {
        return str.replace(' ', (char) 160);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.f9675c.length() && editable.length() >= this.f9681l) {
            char cCharAt = this.f9675c.charAt(editable.length());
            if (Character.isLetterOrDigit(cCharAt)) {
                return;
            }
            editable.append(cCharAt);
        }
    }

    @Override // com.google.android.material.internal.y, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f9681l = charSequence.length();
    }

    abstract void d();

    abstract void e(Long l10);

    public void f(View view, Runnable runnable) {
        view.post(runnable);
    }

    @Override // com.google.android.material.internal.y, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f9674a.removeCallbacks(this.f9679j);
        this.f9674a.removeCallbacks(this.f9680k);
        this.f9674a.setError(null);
        e(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.f9675c.length()) {
            return;
        }
        try {
            Date date = this.f9676e.parse(charSequence.toString());
            this.f9674a.setError(null);
            long time = date.getTime();
            if (this.f9677h.g().i0(time) && this.f9677h.n(time)) {
                e(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableC = c(time);
            this.f9680k = runnableC;
            f(this.f9674a, runnableC);
        } catch (ParseException unused) {
            f(this.f9674a, this.f9679j);
        }
    }
}
