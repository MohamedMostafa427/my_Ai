package u8;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    /* JADX INFO: Access modifiers changed from: private */
    public static final d c(Matcher matcher, int i10, CharSequence charSequence) {
        if (matcher.find(i10)) {
            return new e(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r8.f d(MatchResult matchResult, int i10) {
        return r8.g.k(matchResult.start(i10), matchResult.end(i10));
    }
}
