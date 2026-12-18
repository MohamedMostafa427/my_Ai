package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.view.menu.p;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class NavigationBarPresenter implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NavigationBarMenuView f10063a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10064c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10065e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10066a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ParcelableSparseArray f10067c;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f10066a);
            parcel.writeParcelable(this.f10067c, 0);
        }

        SavedState(Parcel parcel) {
            this.f10066a = parcel.readInt();
            this.f10067c = (ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
        }
    }

    public void a(int i10) {
        this.f10065e = i10;
    }

    public void b(NavigationBarMenuView navigationBarMenuView) {
        this.f10063a = navigationBarMenuView;
    }

    public void c(boolean z10) {
        this.f10064c = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean collapseItemActionView(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean expandItemActionView(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public int getId() {
        return this.f10065e;
    }

    @Override // androidx.appcompat.view.menu.k
    public void initForMenu(Context context, androidx.appcompat.view.menu.e eVar) {
        this.f10063a.initialize(eVar);
    }

    @Override // androidx.appcompat.view.menu.k
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f10063a.tryRestoreSelectedItemId(savedState.f10066a);
            this.f10063a.restoreBadgeDrawables(com.google.android.material.badge.b.c(this.f10063a.getContext(), savedState.f10067c));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.f10066a = this.f10063a.getSelectedItemId();
        savedState.f10067c = com.google.android.material.badge.b.d(this.f10063a.getBadgeDrawables());
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean onSubMenuSelected(p pVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void updateMenuView(boolean z10) {
        if (this.f10064c) {
            return;
        }
        if (z10) {
            this.f10063a.buildMenuView();
        } else {
            this.f10063a.updateMenuView();
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z10) {
    }
}
