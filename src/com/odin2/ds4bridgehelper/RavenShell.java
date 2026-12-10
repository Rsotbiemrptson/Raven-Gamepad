package com.odin2.ds4bridgehelper;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.view.*;
import android.widget.*;

/** Shared Raven navigation; add future sections here rather than duplicating each screen. */
final class RavenShell {
    interface Navigate { void open(Class<?> target); }
    static void configureWindow(Activity activity, SettingsUi ui) {
        Window window = activity.getWindow();
        if (android.os.Build.VERSION.SDK_INT >= 30) window.setDecorFitsSystemWindows(false);
        window.setStatusBarColor(android.graphics.Color.TRANSPARENT);
        window.setNavigationBarColor(android.graphics.Color.TRANSPARENT);
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }
        int flags = View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION;
        if (!ui.dark) flags |= View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
        window.getDecorView().setSystemUiVisibility(flags);
    }

    static View wrap(Activity activity,SettingsUi ui,View page,int selected,Navigate navigate){
        boolean wide=activity.getResources().getConfiguration().orientation==Configuration.ORIENTATION_LANDSCAPE;
        LinearLayout root=new LinearLayout(activity);root.setOrientation(wide?0:1);root.setBackgroundColor(ui.background);
        LinearLayout nav=new LinearLayout(activity);nav.setOrientation(wide?1:0);nav.setGravity(wide?Gravity.TOP:Gravity.CENTER_VERTICAL);nav.setPadding(ui.dp(12),ui.dp(wide?16:10),ui.dp(12),ui.dp(12));nav.setBackgroundColor(ui.surface);nav.setTag("raven-navigation");nav.setContentDescription("App navigation");
        if(wide){
            LinearLayout brand=new LinearLayout(activity);brand.setGravity(Gravity.CENTER_VERTICAL);brand.addView(ui.logo(),new LinearLayout.LayoutParams(ui.dp(40),ui.dp(40)));
            TextView title=ui.text("Raven Gamepad",17);title.setTypeface(null,Typeface.BOLD);title.setPadding(ui.dp(6),0,0,0);brand.addView(title,new LinearLayout.LayoutParams(0,-2,1));nav.addView(brand,new LinearLayout.LayoutParams(-1,-2));ui.space(nav,24);
        }
        String[] names={"Apps","Appearance","Bridge controls","Controller mapping","Diagnostics"};
        Class<?>[] screens={PickerActivity.class,AppearanceActivity.class,BridgeActivity.class,MappingActivity.class,DiagnosticsActivity.class};
        for(int i=0;i<names.length;i++){
            final Class<?> target=screens[i];Button tab=ui.button(names[i],false);tab.setTag(target);tab.setContentDescription("Navigate: "+names[i]);tab.setPadding(ui.dp(6),ui.dp(8),ui.dp(6),ui.dp(8));tab.setTextSize(wide?14:13);tab.setOnClickListener(v->navigate.open(target));
            LinearLayout.LayoutParams params=wide?new LinearLayout.LayoutParams(-1,ui.dp(48)):new LinearLayout.LayoutParams(0,ui.dp(48),1);params.setMargins(wide?0:ui.dp(3),0,wide?0:ui.dp(3),wide?ui.dp(8):0);nav.addView(tab,params);
            if (target == PickerActivity.class && activity instanceof PickerActivity) {
                PickerActivity picker = (PickerActivity) activity;
                Button enabled = ui.button("Enabled", false);
                enabled.setTag("enabled-apps");
                enabled.setContentDescription("Navigate: Enabled");
                enabled.setPadding(ui.dp(6), ui.dp(8), ui.dp(6), ui.dp(8));
                enabled.setTextSize(wide ? 14 : 13);
                enabled.setOnClickListener(v -> picker.openApps(true));
                nav.addView(enabled, new LinearLayout.LayoutParams(params));
            }
        }
        if(wide){root.addView(nav,new LinearLayout.LayoutParams(ui.dp(148),-1));root.addView(page,new LinearLayout.LayoutParams(0,-1,1));}
        else{root.addView(page,new LinearLayout.LayoutParams(-1,0,1));root.addView(nav,new LinearLayout.LayoutParams(-1,ui.dp(70)));}
        root.setOnApplyWindowInsetsListener((view, insets) -> {
            int left, top, right, bottom, keyboard = 0;
            if (android.os.Build.VERSION.SDK_INT >= 30) {
                android.graphics.Insets bars = insets.getInsets(
                        WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                left = bars.left; top = bars.top; right = bars.right; bottom = bars.bottom;
                keyboard = insets.getInsets(WindowInsets.Type.ime()).bottom;
            } else {
                left = insets.getSystemWindowInsetLeft();
                top = insets.getSystemWindowInsetTop();
                right = insets.getSystemWindowInsetRight();
                bottom = insets.getSystemWindowInsetBottom();
            }
            if (wide) {
                nav.setPadding(ui.dp(12) + left, ui.dp(16) + top, ui.dp(12), ui.dp(12) + bottom);
                ViewGroup.LayoutParams navParams = nav.getLayoutParams();
                navParams.width = ui.dp(148) + left;
                nav.setLayoutParams(navParams);
                page.setPadding(0, top, right, Math.max(bottom, keyboard));
            } else {
                nav.setPadding(ui.dp(12) + left, ui.dp(10), ui.dp(12) + right, ui.dp(12) + bottom);
                ViewGroup.LayoutParams navParams = nav.getLayoutParams();
                navParams.height = ui.dp(70) + bottom;
                nav.setLayoutParams(navParams);
                page.setPadding(left, top, right, Math.max(0, keyboard - navParams.height));
            }
            return android.os.Build.VERSION.SDK_INT >= 30
                    ? WindowInsets.CONSUMED : insets.consumeSystemWindowInsets();
        });
        root.requestApplyInsets();
        select(root,ui,activity.getClass());return root;
    }
    static void select(View root,SettingsUi ui,Class<?> target){
        ViewGroup nav=(ViewGroup)root.findViewWithTag("raven-navigation");boolean settings=target!=PickerActivity.class;
        boolean enabledOnly = ui.activity instanceof PickerActivity
                && ((PickerActivity) ui.activity).isEnabledOnly();
        for (int i = 0; i < nav.getChildCount(); i++) {
            if (!(nav.getChildAt(i) instanceof Button)) continue;
            Button tab = (Button) nav.getChildAt(i);
            Object type = tab.getTag();
            boolean enabledTab = "enabled-apps".equals(type);
            boolean active = enabledTab ? !settings && enabledOnly
                    : type == target && (settings || !enabledOnly);
            tab.setVisibility(type == PickerActivity.class || (enabledTab ? !settings : settings)
                    ? View.VISIBLE : View.GONE);
            tab.setSelected(active);
            tab.setBackground(ui.shape(active ? ui.accent : ui.panel, 24));
            tab.setTextColor(active ? AppearanceColors.ink(ui.accent) : ui.foreground);
        }
    }
    private RavenShell(){}
}
