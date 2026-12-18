package com.instantgaming.android.Activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.activity.r;
import com.instantgaming.android.Activities.WidgetOnBoardingActivity;
import com.instantgaming.android.news.R;
import kotlin.jvm.internal.k;
import q0.h0;
import q0.x1;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class WidgetOnBoardingActivity extends androidx.appcompat.app.c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final x1 U(View v10, x1 insets) {
        k.f(v10, "v");
        k.f(insets, "insets");
        g0.b bVarF = insets.f(x1.l.e());
        k.e(bVarF, "getInsets(...)");
        v10.setPadding(bVarF.f13423a, bVarF.f13424b, bVarF.f13425c, bVarF.f13426d);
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
        y0.u0(findViewById(R.id.main), new h0() { // from class: w7.y
            @Override // q0.h0
            public final x1 a(View view, x1 x1Var) {
                return WidgetOnBoardingActivity.U(view, x1Var);
            }
        });
        View viewFindViewById = findViewById(R.id.close_modal_widget);
        k.e(viewFindViewById, "findViewById(...)");
        ((ImageButton) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: w7.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WidgetOnBoardingActivity.V(this.f18012a, view);
            }
        });
    }
}
