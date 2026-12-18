package h1;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f13530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13531b = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13532c = 0;

    /* JADX INFO: renamed from: h1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class C0174a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EditText f13533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f13534b;

        C0174a(EditText editText, boolean z10) {
            this.f13533a = editText;
            g gVar = new g(editText, z10);
            this.f13534b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(h1.b.getInstance());
        }

        @Override // h1.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // h1.a.b
        boolean b() {
            return this.f13534b.b();
        }

        @Override // h1.a.b
        InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f13533a, inputConnection, editorInfo);
        }

        @Override // h1.a.b
        void d(boolean z10) {
            this.f13534b.d(z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract boolean b();

        abstract InputConnection c(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void d(boolean z10);
    }

    public a(EditText editText, boolean z10) {
        p0.g.h(editText, "editText cannot be null");
        this.f13530a = new C0174a(editText, z10);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f13530a.a(keyListener);
    }

    public boolean b() {
        return this.f13530a.b();
    }

    public InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f13530a.c(inputConnection, editorInfo);
    }

    public void d(boolean z10) {
        this.f13530a.d(z10);
    }
}
