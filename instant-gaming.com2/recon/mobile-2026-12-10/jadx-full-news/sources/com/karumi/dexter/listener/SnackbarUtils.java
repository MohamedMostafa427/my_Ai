package com.karumi.dexter.listener;

import android.view.View;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class SnackbarUtils {
    public static void show(View view, String str, int i10, String str2, View.OnClickListener onClickListener, BaseTransientBottomBar.q qVar) {
        Snackbar snackbarJ0 = Snackbar.j0(view, str, i10);
        if (str2 != null && onClickListener != null) {
            snackbarJ0.l0(str2, onClickListener);
        }
        snackbarJ0.V();
    }
}
