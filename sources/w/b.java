package W;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    public final EditText f808a;

    /* JADX INFO: renamed from: b */
    public final T0.e f809b;

    public b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        T0.e eVar = new T0.e(7);
        super(inputConnection, false);
        this.f808a = editText;
        this.f809b = eVar;
        if (U.i.f747k != null) {
            U.i iVarA = U.i.a();
            if (iVarA.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            U.e eVar2 = iVarA.f751e;
            eVar2.getClass();
            Bundle bundle = editorInfo.extras;
            V.b bVar = (V.b) eVar2.f742c.f778a;
            int iA = bVar.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bVar.d).getInt(iA + bVar.f292a) : 0);
            Bundle bundle2 = editorInfo.extras;
            eVar2.f740a.getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.f808a.getEditableText();
        this.f809b.getClass();
        return T0.e.c(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.f808a.getEditableText();
        this.f809b.getClass();
        return T0.e.c(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
