package services;

import com.google.firebase.FirebaseApp;
import com.google.firebase.provider.FirebaseInitProvider;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class FirebaseProvider extends FirebaseInitProvider {
    @Override // com.google.firebase.provider.FirebaseInitProvider, android.content.ContentProvider
    public boolean onCreate() {
        if (getContext() == null) {
            return false;
        }
        FirebaseApp.initializeApp(getContext());
        return false;
    }
}
