package me.xiaochen.wxhook.ui;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import me.xiaochen.wxhook.BuildConfig;
import me.xiaochen.wxhook.R;

/** Module settings / status page shown by LSPosed. */
public final class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView info = findViewById(R.id.info);
        info.setText(
                "自建微信 Hook 模块\n"
                        + "版本：" + BuildConfig.VERSION_NAME + " (" + BuildConfig.VERSION_CODE + ")\n"
                        + "包名：" + BuildConfig.APPLICATION_ID + "\n"
                        + "目标：微信 8.0.82 (3240)\n\n"
                        + "激活步骤：\n"
                        + "1. 在 LSPosed → 模块 中勾选本模块\n"
                        + "2. 作用域勾选 微信 (com.tencent.mm)\n"
                        + "3. 强制停止微信并重新打开\n"
                        + "4. 在 LSPosed → 日志 中筛选 [MYWXHOOK]，出现 "
                        + "handleLoadPackage 与 Application.onCreate 即入口已生效\n\n"
                        + "当前为骨架版：入口与功能注册位已就绪，具体功能将逐项加入。\n"
                        + "本项目为独立编写，不含任何第三方闭源模块代码。"
        );
    }
}
