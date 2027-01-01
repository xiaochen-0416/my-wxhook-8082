package me.xiaochen.wxhook.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

import me.xiaochen.wxhook.BuildConfig;
import me.xiaochen.wxhook.FeatureCatalog;
import me.xiaochen.wxhook.Prefs;
import me.xiaochen.wxhook.R;

/** Module settings page: feature groups and switches aligned with the X module menu. */
public final class MainActivity extends Activity {

    private final Map<String, CheckBox> boxes = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout root = findViewById(R.id.root);
        Map<String, String> saved = Prefs.parse(Prefs.load(this));

        addHeader(root);

        int implemented = 0;
        for (FeatureCatalog.Group group : FeatureCatalog.GROUPS) {
            addGroupTitle(root, group.title);
            for (FeatureCatalog.Item item : group.items) {
                if (item.implemented) implemented++;
                boolean checked = "true".equals(saved.get(item.key));
                CheckBox cb = new CheckBox(this);
                cb.setText(item.label + (item.implemented ? "  [已接入]" : "  [待接入]"));
                cb.setChecked(checked);
                cb.setTextSize(15f);
                cb.setPadding(8, 4, 8, 4);
                cb.setEnabled(true);
                cb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        saveAll();
                    }
                });
                boxes.put(item.key, cb);
                root.addView(cb);
            }
        }

        addFooter(root, implemented, FeatureCatalog.count());
    }

    private void saveAll() {
        Map<String, Boolean> states = new HashMap<>();
        for (Map.Entry<String, CheckBox> e : boxes.entrySet()) {
            states.put(e.getKey(), e.getValue().isChecked());
        }
        Prefs.save(this, Prefs.build(states));
    }

    private void addHeader(LinearLayout root) {
        TextView title = new TextView(this);
        title.setText("我的微信 Hook · 功能菜单");
        title.setTextSize(20f);
        title.setTextColor(Color.rgb(24, 90, 180));
        title.setPadding(0, 0, 0, 8);
        root.addView(title);

        TextView info = new TextView(this);
        info.setText(
                "版本：" + BuildConfig.VERSION_NAME + " (" + BuildConfig.VERSION_CODE + ")\n"
                        + "包名：" + BuildConfig.APPLICATION_ID + "\n"
                        + "目标：微信 8.0.82 (3240)\n\n"
                        + "激活步骤：\n"
                        + "1. LSPosed → 模块 → 勾选本模块\n"
                        + "2. 点进作用域 → 勾选 微信 (com.tencent.mm)\n"
                        + "3. 强制停止微信并重新打开\n"
                        + "4. LSPosed → 日志 筛选 [MYWXHOOK] 确认入口生效\n\n"
                        + "功能分类与开关名按 X 模块的习惯对齐；\n"
                        + "「待接入」项可提前勾选保存，等对应 hook 写入后自动生效。\n"
                        + "实现全部独立编写，不含任何第三方模块代码。\n"
        );
        info.setTextSize(13f);
        info.setTextColor(Color.rgb(60, 60, 60));
        info.setPadding(0, 0, 0, 8);
        root.addView(info);
    }

    private void addGroupTitle(LinearLayout root, String name) {
        TextView tv = new TextView(this);
        tv.setText("── " + name + " ──");
        tv.setTextSize(15f);
        tv.setTextColor(Color.rgb(24, 90, 180));
        tv.setGravity(Gravity.START);
        tv.setPadding(0, 16, 0, 4);
        root.addView(tv);
    }

    private void addFooter(LinearLayout root, int implemented, int total) {
        TextView tv = new TextView(this);
        tv.setText("\n已接入功能：" + implemented + " / " + total
                + "\n独立工程，不含微X / X 模块 / wcx 任何代码。");
        tv.setTextSize(12f);
        tv.setTextColor(Color.rgb(110, 110, 110));
        tv.setPadding(0, 20, 0, 8);
        root.addView(tv);
    }
}
