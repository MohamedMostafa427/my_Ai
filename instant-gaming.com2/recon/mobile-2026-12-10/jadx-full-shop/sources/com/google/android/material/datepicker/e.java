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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class e extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextInputLayout f9688a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9689c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DateFormat f9690e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CalendarConstraints f9691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f9692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f9693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Runnable f9694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9695l = 0;

    e(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f9689c = str;
        this.f9690e = dateFormat;
        this.f9688a = textInputLayout;
        this.f9691h = calendarConstraints;
        this.f9692i = textInputLayout.getContext().getString(k5.k.K);
        this.f9693j = new Runnable() { // from class: com.google.android.material.datepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                e.b(this.f9684a, str);
            }
        };
    }

    public static /* synthetic */ void a(e eVar, long j10) {
        eVar.getClass();
        eVar.f9688a.setError(String.format(eVar.f9692i, eVar.g(h.c(j10))));
        eVar.d();
    }

    public static /* synthetic */ void b(e eVar, String str) {
        TextInputLayout textInputLayout = eVar.f9688a;
        DateFormat dateFormat = eVar.f9690e;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(k5.k.E) + "\n" + String.format(context.getString(k5.k.G), eVar.g(str)) + "\n" + String.format(context.getString(k5.k.F), eVar.g(dateFormat.format(new Date(u.k().getTimeInMillis())))));
        eVar.d();
    }

    private Runnable c(final long j10) {
        return new Runnable() { // from class: com.google.android.material.datepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                e.a(this.f9686a, j10);
            }
        };
    }

    private String g(String str) {
        return str.replace(' ', (char) 160);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.f9689c.length() && editable.length() >= this.f9695l) {
            char cCharAt = this.f9689c.charAt(editable.length());
            if (Character.isLetterOrDigit(cCharAt)) {
                return;
            }
            editable.append(cCharAt);
        }
    }

    @Override // com.google.android.material.internal.y, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f9695l = charSequence.length();
    }

    abstract void d();

    abstract void e(Long l10);

    public void f(View view, Runnable runnable) {
        view.post(runnable);
    }

    @Override // com.google.android.material.internal.y, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f9688a.removeCallbacks(this.f9693j);
        this.f9688a.removeCallbacks(this.f9694k);
        this.f9688a.setError(null);
        e(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.f9689c.length()) {
            return;
        }
        try {
            Date date = this.f9690e.parse(charSequence.toString());
            this.f9688a.setError(null);
            long time = date.getTime();
            if (this.f9691h.g().i0(time) && this.f9691h.n(time)) {
                e(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableC = c(time);
            this.f9694k = runnableC;
            f(this.f9688a, runnableC);
        } catch (ParseException unused) {
            f(this.f9688a, this.f9693j);
        }
    }
}
