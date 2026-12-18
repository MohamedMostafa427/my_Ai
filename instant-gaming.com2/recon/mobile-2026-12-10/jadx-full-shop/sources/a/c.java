package a;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.instantgaming.android.R;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f66a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c.l f67b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Dialog f68c;

    public c(Activity activity, c.l prompt) {
        kotlin.jvm.internal.j.f(activity, "activity");
        kotlin.jvm.internal.j.f(prompt, "prompt");
        this.f66a = activity;
        this.f67b = prompt;
    }

    private final void e() {
        String strB = this.f67b.b();
        if (strB == null) {
            return;
        }
        try {
            this.f66a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strB)));
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(c cVar, View view) {
        cVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Dialog dialog, View view) {
        dialog.dismiss();
    }

    public final void c() {
        Dialog dialog = this.f68c;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.f68c = null;
    }

    public final boolean d() {
        Dialog dialog = this.f68c;
        return dialog != null && dialog.isShowing();
    }

    public final void f() {
        if (d() || this.f66a.isFinishing() || this.f66a.isDestroyed()) {
            return;
        }
        boolean zD = this.f67b.d();
        final Dialog dialog = new Dialog(this.f66a);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.dialog_app_update);
        dialog.setCancelable(zD);
        dialog.setCanceledOnTouchOutside(zD);
        TextView textView = (TextView) dialog.findViewById(R.id.app_update_title);
        String strC = this.f67b.c();
        if (strC == null) {
            strC = this.f66a.getString(R.string.app_update_default_title);
            kotlin.jvm.internal.j.e(strC, "getString(...)");
        }
        textView.setText(strC);
        TextView textView2 = (TextView) dialog.findViewById(R.id.app_update_description);
        String strA = this.f67b.a();
        if (strA == null) {
            strA = this.f66a.getString(R.string.app_update_default_description);
            kotlin.jvm.internal.j.e(strA, "getString(...)");
        }
        textView2.setText(strA);
        Button button = (Button) dialog.findViewById(R.id.app_update_button);
        button.setEnabled(this.f67b.b() != null);
        button.setAlpha(button.isEnabled() ? 1.0f : 0.4f);
        button.setOnClickListener(new View.OnClickListener() { // from class: a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.g(this.f64a, view);
            }
        });
        Button button2 = (Button) dialog.findViewById(R.id.app_update_later);
        button2.setVisibility(zD ? 0 : 8);
        button2.setOnClickListener(new View.OnClickListener() { // from class: a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.h(dialog, view);
            }
        });
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(this.f66a.getResources().getDisplayMetrics().widthPixels - (((int) (24 * this.f66a.getResources().getDisplayMetrics().density)) * 2), -2);
        }
        this.f68c = dialog;
        dialog.show();
    }
}
