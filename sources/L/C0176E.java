package l;

import L.C0011l;
import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import f.AbstractC0112a;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: l.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0176E implements InterfaceC0215Z {
    public static final int[] d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2951c;

    public C0176E(AbsSeekBar absSeekBar) {
        this.f2949a = 0;
        this.f2950b = absSeekBar;
    }

    @Override // l.InterfaceC0215Z
    public void a(int i) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i);
    }

    @Override // l.InterfaceC0215Z
    public void b(int i, float f2) {
    }

    @Override // l.InterfaceC0215Z
    public void c(int i) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i);
    }

    public KeyListener d(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C.j) ((A0.c) this.f2951c).f21b).getClass();
        if (keyListener instanceof W.e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new W.e(keyListener);
    }

    public void e(AttributeSet attributeSet, int i) {
        switch (this.f2949a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f2950b;
                C0011l c0011lS = C0011l.s(absSeekBar.getContext(), attributeSet, d, i);
                Drawable drawableI = c0011lS.i(0);
                if (drawableI != null) {
                    if (drawableI instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableI;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawableH = h(animationDrawable.getFrame(i2), true);
                            drawableH.setLevel(10000);
                            animationDrawable2.addFrame(drawableH, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableI = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableI);
                }
                Drawable drawableI2 = c0011lS.i(1);
                if (drawableI2 != null) {
                    absSeekBar.setProgressDrawable(h(drawableI2, false));
                }
                c0011lS.u();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f2950b).getContext().obtainStyledAttributes(attributeSet, AbstractC0112a.i, i, 0);
                try {
                    boolean z2 = true;
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z2 = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    g(z2);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public W.b f(InputConnection inputConnection, EditorInfo editorInfo) {
        A0.c cVar = (A0.c) this.f2951c;
        if (inputConnection == null) {
            cVar.getClass();
            inputConnection = null;
        } else {
            C.j jVar = (C.j) cVar.f21b;
            jVar.getClass();
            if (!(inputConnection instanceof W.b)) {
                inputConnection = new W.b((EditText) jVar.f48b, inputConnection, editorInfo);
            }
        }
        return (W.b) inputConnection;
    }

    public void g(boolean z2) {
        W.i iVar = (W.i) ((C.j) ((A0.c) this.f2951c).f21b).f49c;
        if (iVar.f823c != z2) {
            if (iVar.f822b != null) {
                U.i iVarA = U.i.a();
                W.h hVar = iVar.f822b;
                iVarA.getClass();
                Z0.i.i(hVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = iVarA.f748a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    iVarA.f749b.remove(hVar);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            iVar.f823c = z2;
            if (z2) {
                W.i.a(iVar.f821a, U.i.a().b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable h(Drawable drawable, boolean z2) {
        if (drawable instanceof E.d) {
            ((E.e) ((E.d) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = h(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                    layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                    layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                    layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                    layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                    layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                    layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                    layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                    layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                    layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f2951c) == null) {
                    this.f2951c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z2 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    public C0176E(EditText editText) {
        this.f2949a = 1;
        this.f2950b = editText;
        this.f2951c = new A0.c(editText);
    }

    public C0176E(C0219b0 c0219b0) {
        this.f2949a = 2;
        this.f2951c = c0219b0;
        this.f2949a = 2;
        this.f2950b = c0219b0;
    }
}
