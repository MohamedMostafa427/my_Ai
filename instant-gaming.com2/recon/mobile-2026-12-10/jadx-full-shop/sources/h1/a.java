package h1;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f13547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13548b = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13549c = 0;

    /* JADX INFO: renamed from: h1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class C0175a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EditText f13550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f13551b;

        C0175a(EditText editText, boolean z10) {
            this.f13550a = editText;
            g gVar = new g(editText, z10);
            this.f13551b = gVar;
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
            return this.f13551b.b();
        }

        @Override // h1.a.b
        InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f13550a, inputConnection, editorInfo);
        }

        @Override // h1.a.b
        void d(boolean z10) {
            this.f13551b.d(z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f13547a = new C0175a(editText, z10);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f13547a.a(keyListener);
    }

    public boolean b() {
        return this.f13547a.b();
    }

    public InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f13547a.c(inputConnection, editorInfo);
    }

    public void d(boolean z10) {
        this.f13547a.d(z10);
    }
}
