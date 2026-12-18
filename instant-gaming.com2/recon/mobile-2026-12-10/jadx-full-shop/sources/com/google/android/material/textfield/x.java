package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class x extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EditText f10595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final View.OnClickListener f10596g;

    x(r rVar, int i10) {
        super(rVar);
        this.f10594e = k5.f.f14491a;
        this.f10596g = new View.OnClickListener() { // from class: com.google.android.material.textfield.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x.v(this.f10593a, view);
            }
        };
        if (i10 != 0) {
            this.f10594e = i10;
        }
    }

    public static /* synthetic */ void v(x xVar, View view) {
        EditText editText = xVar.f10595f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (xVar.w()) {
            xVar.f10595f.setTransformationMethod(null);
        } else {
            xVar.f10595f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            xVar.f10595f.setSelection(selectionEnd);
        }
        xVar.r();
    }

    private boolean w() {
        EditText editText = this.f10595f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private static boolean x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.s
    void b(CharSequence charSequence, int i10, int i11, int i12) {
        r();
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return k5.k.f14589c0;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return this.f10594e;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f10596g;
    }

    @Override // com.google.android.material.textfield.s
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean m() {
        return !w();
    }

    @Override // com.google.android.material.textfield.s
    void n(EditText editText) {
        this.f10595f = editText;
        r();
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        if (x(this.f10595f)) {
            this.f10595f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        EditText editText = this.f10595f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
