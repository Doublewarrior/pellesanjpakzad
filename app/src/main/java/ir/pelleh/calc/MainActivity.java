package ir.pelleh.calc;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
public class MainActivity extends Activity {
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    final WebView w = new WebView(this);
    w.getSettings().setJavaScriptEnabled(true);
    w.getSettings().setDomStorageEnabled(true);
    w.addJavascriptInterface(new Object() {
      @android.webkit.JavascriptInterface public void print(final String name) {
        runOnUiThread(() -> ((android.print.PrintManager) getSystemService(PRINT_SERVICE))
          .print(name, w.createPrintDocumentAdapter(name), null));
      }
    }, "Android");
    w.loadUrl("file:///android_asset/index.html");
    setContentView(w);
  }
}
