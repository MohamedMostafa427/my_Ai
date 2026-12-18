package h1;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.gms.common.api.Api;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f13568a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f13569c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.emoji2.text.f.AbstractC0040f f13570e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f13571h = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13572i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f13573j = true;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a extends androidx.emoji2.text.f.AbstractC0040f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference f13574a;

        a(EditText editText) {
            this.f13574a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.f.AbstractC0040f
        public void b() {
            super.b();
            g.c((EditText) this.f13574a.get(), 1);
        }
    }

    g(EditText editText, boolean z10) {
        this.f13568a = editText;
        this.f13569c = z10;
    }

    private androidx.emoji2.text.f.AbstractC0040f a() {
        if (this.f13570e == null) {
            this.f13570e = new a(this.f13568a);
        }
        return this.f13570e;
    }

    static void c(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.f.c().p(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean e() {
        if (this.f13573j) {
            return (this.f13569c || androidx.emoji2.text.f.i()) ? false : true;
        }
        return true;
    }

    public boolean b() {
        return this.f13573j;
    }

    public void d(boolean z10) {
        if (this.f13573j != z10) {
            if (this.f13570e != null) {
                androidx.emoji2.text.f.c().u(this.f13570e);
            }
            this.f13573j = z10;
            if (z10) {
                c(this.f13568a, androidx.emoji2.text.f.c().e());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f13568a.isInEditMode() || e() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iE = androidx.emoji2.text.f.c().e();
        if (iE != 0) {
            if (iE == 1) {
                androidx.emoji2.text.f.c().s((Spannable) charSequence, i10, i10 + i12, this.f13571h, this.f13572i);
                return;
            } else if (iE != 3) {
                return;
            }
        }
        androidx.emoji2.text.f.c().t(a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
