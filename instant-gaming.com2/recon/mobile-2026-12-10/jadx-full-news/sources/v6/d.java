package v6;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import b7.t;
import c7.k;
import java.io.IOException;
import p6.j;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences.Editor f17732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17733b;

    public d(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f17733b = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f17732a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f17732a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // p6.j
    public void a(com.google.crypto.tink.proto.a aVar) throws IOException {
        if (!this.f17732a.putString(this.f17733b, k.b(aVar.f())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // p6.j
    public void b(t tVar) throws IOException {
        if (!this.f17732a.putString(this.f17733b, k.b(tVar.f())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
