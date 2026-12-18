package com.karumi.dexter.listener;

import android.view.View;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
