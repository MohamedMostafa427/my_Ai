package com.karumi.dexter.listener.multi;

import android.view.View;
import com.google.android.material.snackbar.Snackbar;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.listener.SettingsClickListener;
import com.karumi.dexter.listener.SnackbarUtils;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class SnackbarOnAnyPermanentlyDeniedMultiplePermissionsListener extends BaseMultiplePermissionsListener {
    private final String buttonText;
    private final int duration;
    private final View.OnClickListener onButtonClickListener;
    private final Snackbar.a snackbarCallback;
    private final String text;
    private final View view;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class Builder {
        private String buttonText;
        private int duration = 0;
        private View.OnClickListener onClickListener;
        private Snackbar.a snackbarCallback;
        private final String text;
        private final View view;

        private Builder(View view, String str) {
            this.view = view;
            this.text = str;
        }

        public static Builder with(View view, int i10) {
            return with(view, view.getContext().getString(i10));
        }

        public SnackbarOnAnyPermanentlyDeniedMultiplePermissionsListener build() {
            return new SnackbarOnAnyPermanentlyDeniedMultiplePermissionsListener(this.view, this.text, this.buttonText, this.onClickListener, null, this.duration);
        }

        public Builder withButton(int i10, View.OnClickListener onClickListener) {
            return withButton(this.view.getContext().getString(i10), onClickListener);
        }

        public Builder withDuration(int i10) {
            this.duration = i10;
            return this;
        }

        public Builder withOpenSettingsButton(int i10) {
            return withOpenSettingsButton(this.view.getContext().getString(i10));
        }

        public static Builder with(View view, String str) {
            return new Builder(view, str);
        }

        public Builder withButton(String str, View.OnClickListener onClickListener) {
            this.buttonText = str;
            this.onClickListener = onClickListener;
            return this;
        }

        public Builder withOpenSettingsButton(String str) {
            this.buttonText = str;
            this.onClickListener = new SettingsClickListener();
            return this;
        }

        public Builder withCallback(Snackbar.a aVar) {
            return this;
        }
    }

    private SnackbarOnAnyPermanentlyDeniedMultiplePermissionsListener(View view, String str, String str2, View.OnClickListener onClickListener, Snackbar.a aVar, int i10) {
        this.view = view;
        this.text = str;
        this.buttonText = str2;
        this.onButtonClickListener = onClickListener;
        this.duration = i10;
    }

    @Override // com.karumi.dexter.listener.multi.BaseMultiplePermissionsListener, com.karumi.dexter.listener.multi.MultiplePermissionsListener
    public void onPermissionsChecked(MultiplePermissionsReport multiplePermissionsReport) {
        super.onPermissionsChecked(multiplePermissionsReport);
        if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied()) {
            return;
        }
        SnackbarUtils.show(this.view, this.text, this.duration, this.buttonText, this.onButtonClickListener, null);
    }
}
