package com.instantgaming.android.Activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.activity.r;
import com.instantgaming.android.Activities.WidgetOnBoardingActivity;
import com.instantgaming.android.R;
import q0.h0;
import q0.x1;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class WidgetOnBoardingActivity extends androidx.appcompat.app.c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final x1 U(View v10, x1 insets) {
        kotlin.jvm.internal.j.f(v10, "v");
        kotlin.jvm.internal.j.f(insets, "insets");
        g0.b bVarF = insets.f(x1.l.e());
        kotlin.jvm.internal.j.e(bVarF, "getInsets(...)");
        v10.setPadding(bVarF.f13440a, bVarF.f13441b, bVarF.f13442c, bVarF.f13443d);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(WidgetOnBoardingActivity widgetOnBoardingActivity, View view) {
        widgetOnBoardingActivity.finish();
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        r.b(this, null, null, 3, null);
        setContentView(R.layout.activity_widget_onboarding);
        y0.u0(findViewById(R.id.main), new h0() { // from class: w7.z
            @Override // q0.h0
            public final x1 a(View view, x1 x1Var) {
                return WidgetOnBoardingActivity.U(view, x1Var);
            }
        });
        View viewFindViewById = findViewById(R.id.close_modal_widget);
        kotlin.jvm.internal.j.e(viewFindViewById, "findViewById(...)");
        ((ImageButton) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: w7.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WidgetOnBoardingActivity.V(this.f18005a, view);
            }
        });
    }
}
