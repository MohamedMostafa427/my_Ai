package da;

import android.util.Log;
import ca.f;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13055a;

    public c(String str) {
        this.f13055a = str;
    }

    private int c(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            return iIntValue < 500 ? 2 : 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        return iIntValue < 1000 ? 5 : 6;
    }

    @Override // ca.f
    public void a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(c(level), this.f13055a, str);
        }
    }

    @Override // ca.f
    public void b(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            Log.println(c(level), this.f13055a, str + "\n" + Log.getStackTraceString(th));
        }
    }
}
