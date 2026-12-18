package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.view.menu.p;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class NavigationBarPresenter implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NavigationBarMenuView f10049a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10050c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10051e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10052a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ParcelableSparseArray f10053c;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
            parcel.writeInt(this.f10052a);
            parcel.writeParcelable(this.f10053c, 0);
        }

        SavedState(Parcel parcel) {
            this.f10052a = parcel.readInt();
            this.f10053c = (ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
        }
    }

    public void a(int i10) {
        this.f10051e = i10;
    }

    public void b(NavigationBarMenuView navigationBarMenuView) {
        this.f10049a = navigationBarMenuView;
    }

    public void c(boolean z10) {
        this.f10050c = z10;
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
        return this.f10051e;
    }

    @Override // androidx.appcompat.view.menu.k
    public void initForMenu(Context context, androidx.appcompat.view.menu.e eVar) {
        this.f10049a.initialize(eVar);
    }

    @Override // androidx.appcompat.view.menu.k
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f10049a.tryRestoreSelectedItemId(savedState.f10052a);
            this.f10049a.restoreBadgeDrawables(com.google.android.material.badge.b.c(this.f10049a.getContext(), savedState.f10053c));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.f10052a = this.f10049a.getSelectedItemId();
        savedState.f10053c = com.google.android.material.badge.b.d(this.f10049a.getBadgeDrawables());
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean onSubMenuSelected(p pVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void updateMenuView(boolean z10) {
        if (this.f10050c) {
            return;
        }
        if (z10) {
            this.f10049a.buildMenuView();
        } else {
            this.f10049a.updateMenuView();
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z10) {
    }
}
