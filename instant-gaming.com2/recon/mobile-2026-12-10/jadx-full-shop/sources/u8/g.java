package u8;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
