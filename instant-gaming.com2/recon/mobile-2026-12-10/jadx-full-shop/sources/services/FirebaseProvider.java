package services;

import com.google.firebase.FirebaseApp;
import com.google.firebase.provider.FirebaseInitProvider;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
