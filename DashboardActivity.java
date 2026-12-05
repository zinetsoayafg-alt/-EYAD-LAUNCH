package git.artdeell.mojo;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

/** EYAD Launcher home screen. The Java runtime remains the upstream MojoLauncher engine. */
public class DashboardActivity extends Activity {
    private static final String BEDROCK_PACKAGE = "com.mojang.minecraftpe";
    private static final int BG = Color.rgb(7, 15, 27);
    private static final int PANEL = Color.rgb(16, 31, 49);
    private static final int CYAN = Color.rgb(54, 203, 235);
    private static final int WHITE = Color.rgb(239, 247, 255);
    private static final int MUTED = Color.rgb(159, 181, 199);

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        Window w = getWindow();
        w.setStatusBarColor(BG);
        w.setNavigationBarColor(BG);
        w.getDecorView().setSystemUiVisibility(0);
        setContentView(buildHome());
    }

    private View buildHome() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(28), dp(20), dp(28));
        scroll.addView(page);

        TextView eyebrow = text("EYAD GAMING PLATFORM", 11, CYAN, true);
        eyebrow.setLetterSpacing(.16f);
        page.addView(eyebrow);
        TextView title = text("EYAD LAUNCHER", 29, WHITE, true);
        title.setPadding(0, dp(7), 0, dp(3));
        page.addView(title);
        TextView subtitle = text("كل ألعاب ماينكرافت في مكان واحد", 14, MUTED, false);
        page.addView(subtitle);

        LinearLayout status = panel();
        status.setOrientation(LinearLayout.VERTICAL);
        status.setPadding(dp(16), dp(14), dp(16), dp(14));
        LinearLayout.LayoutParams statusLp = new LinearLayout.LayoutParams(-1, -2);
        statusLp.topMargin = dp(24);
        page.addView(status, statusLp);
        status.addView(text("JAVA EDITION ENGINE", 11, CYAN, true));
        status.addView(text("محرك Mojo مدمج داخل هذا التطبيق", 15, WHITE, true), marginTop(6));
        status.addView(text("إصدارات Java وإدارة الحسابات والمودات تُدار من محرك Java المرفق.", 12, MUTED, false), marginTop(5));

        page.addView(sectionTitle("ابدأ اللعب"), marginTop(25));
        Button java = actionButton("تشغيل Minecraft Java", "الإصدارات • الحسابات • Forge / Fabric", true);
        page.addView(java, marginTop(10));
        java.setOnClickListener(v -> openJava());

        Button bedrock = actionButton(bedrockInstalled() ? "فتح Minecraft Bedrock" : "Minecraft Bedrock — المتجر الرسمي",
                bedrockInstalled() ? "تشغيل النسخة المثبتة على جهازك" : "تنزيل أو تحديث النسخة من Google Play", false);
        page.addView(bedrock, marginTop(10));
        bedrock.setOnClickListener(v -> openBedrock());

        page.addView(sectionTitle("أدوات اللعبة"), marginTop(25));
        Button mods = actionButton("إدارة المودات والحزم", "استخدم مدير الإصدارات والمودات في قسم Java", false);
        page.addView(mods, marginTop(10));
        mods.setOnClickListener(v -> openJava());

        Button skins = actionButton("إدارة السكنات", "فتح صفحة ملف Minecraft الرسمية", false);
        page.addView(skins, marginTop(10));
        skins.setOnClickListener(v -> openUrl("https://www.minecraft.net/msaprofile/mygames/editskin"));

        page.addView(sectionTitle("معلومات مهمة"), marginTop(25));
        LinearLayout info = panel();
        info.setOrientation(LinearLayout.VERTICAL);
        info.setPadding(dp(16), dp(14), dp(16), dp(14));
        page.addView(info, marginTop(10));
        info.addView(text("• الحساب المحلي Offline متاح للعب الفردي والسيرفرات التي تسمح به فقط.", 12, MUTED, false));
        info.addView(text("• السيرفرات التي تشترط Microsoft تحتاج حساباً موثقاً.", 12, MUTED, false), marginTop(8));
        info.addView(text("• Bedrock يتم تثبيتها من المتجر الرسمي؛ هذا التطبيق لا يوزّع ملفات اللعبة.", 12, MUTED, false), marginTop(8));

        TextView footer = text("EYAD LAUNCHER  •  JAVA ENGINE POWERED BY MOJO", 10, MUTED, true);
        footer.setGravity(Gravity.CENTER);
        page.addView(footer, marginTop(26));
        return scroll;
    }

    private void openJava() {
        try { startActivity(new Intent(this, LauncherActivity.class)); }
        catch (Exception e) { Toast.makeText(this, "تعذر فتح محرك Java", Toast.LENGTH_LONG).show(); }
    }

    private boolean bedrockInstalled() {
        try { getPackageManager().getPackageInfo(BEDROCK_PACKAGE, 0); return true; }
        catch (PackageManager.NameNotFoundException e) { return false; }
    }

    private void openBedrock() {
        if (bedrockInstalled()) {
            Intent launch = getPackageManager().getLaunchIntentForPackage(BEDROCK_PACKAGE);
            if (launch != null) { startActivity(launch); return; }
        }
        openUrl("https://play.google.com/store/apps/details?id=" + BEDROCK_PACKAGE);
    }

    private void openUrl(String url) {
        try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); }
        catch (Exception e) { Toast.makeText(this, "تعذر فتح الرابط", Toast.LENGTH_LONG).show(); }
    }

    private LinearLayout panel() {
        LinearLayout box = new LinearLayout(this);
        box.setBackground(round(PANEL, 18, 0, 0));
        return box;
    }

    private Button actionButton(String heading, String detail, boolean primary) {
        Button b = new Button(this);
        b.setAllCaps(false);
        b.setText(heading + "\n" + detail);
        b.setTextSize(14);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setGravity(Gravity.CENTER_VERTICAL | Gravity.START);
        b.setTextColor(primary ? Color.rgb(5, 20, 30) : WHITE);
        b.setPadding(dp(17), dp(10), dp(17), dp(10));
        b.setMinHeight(dp(70));
        b.setBackground(round(primary ? CYAN : PANEL, 16, primary ? 0 : Color.rgb(35, 62, 83), primary ? 0 : dp(1)));
        return b;
    }

    private TextView sectionTitle(String s) {
        TextView t = text(s, 17, WHITE, true);
        return t;
    }

    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private GradientDrawable round(int color, int radius, int stroke, int strokeWidth) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius));
        if (strokeWidth > 0) d.setStroke(strokeWidth, stroke); return d;
    }

    private LinearLayout.LayoutParams marginTop(int value) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2); p.topMargin = dp(value); return p;
    }
    private int dp(int value) { return (int)(value * getResources().getDisplayMetrics().density + .5f); }
}
