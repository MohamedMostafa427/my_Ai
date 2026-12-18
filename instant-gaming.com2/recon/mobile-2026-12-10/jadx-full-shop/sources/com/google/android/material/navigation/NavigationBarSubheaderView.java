package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.widget.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class NavigationBarSubheaderView extends FrameLayout implements g {
    private boolean expanded;
    private androidx.appcompat.view.menu.g itemData;
    boolean onlyShowWhenExpanded;
    private final TextView subheaderLabel;
    private ColorStateList textColor;

    NavigationBarSubheaderView(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(k5.i.f14571o, (ViewGroup) this, true);
        this.subheaderLabel = (TextView) findViewById(k5.g.S);
    }

    private void updateVisibility() {
        androidx.appcompat.view.menu.g gVar = this.itemData;
        if (gVar != null) {
            setVisibility((!gVar.isVisible() || (!this.expanded && this.onlyShowWhenExpanded)) ? 8 : 0);
        }
    }

    @Override // androidx.appcompat.view.menu.l.a
    public androidx.appcompat.view.menu.g getItemData() {
        return this.itemData;
    }

    @Override // androidx.appcompat.view.menu.l.a
    public void initialize(androidx.appcompat.view.menu.g gVar, int i10) {
        this.itemData = gVar;
        gVar.setCheckable(false);
        this.subheaderLabel.setText(gVar.getTitle());
        updateVisibility();
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    public boolean isOnlyVisibleWhenExpanded() {
        return this.onlyShowWhenExpanded;
    }

    @Override // androidx.appcompat.view.menu.l.a
    public boolean prefersCondensedTitle() {
        return false;
    }

    @Override // com.google.android.material.navigation.g
    public void setExpanded(boolean z10) {
        this.expanded = z10;
        updateVisibility();
    }

    @Override // com.google.android.material.navigation.g
    public void setOnlyShowWhenExpanded(boolean z10) {
        this.onlyShowWhenExpanded = z10;
        updateVisibility();
    }

    public void setTextAppearance(int i10) {
        m.m(this.subheaderLabel, i10);
        ColorStateList colorStateList = this.textColor;
        if (colorStateList != null) {
            this.subheaderLabel.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.textColor = colorStateList;
        if (colorStateList != null) {
            this.subheaderLabel.setTextColor(colorStateList);
        }
    }

    public boolean showsIcon() {
        return false;
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
    }

    public void setIcon(Drawable drawable) {
    }

    public void setTitle(CharSequence charSequence) {
    }

    public void setShortcut(boolean z10, char c10) {
    }
}
