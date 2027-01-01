package me.xiaochen.wxhook;

/**
 * Feature catalog aligned with the well-known WeChat enhancement feature set
 * (menu grouping and switch naming), implemented independently for WeChat 8.0.82.
 *
 * Each entry is a switch key plus a Chinese label shown in MainActivity.
 * "implemented" marks features whose hook is actually wired in Features.java.
 */
public final class FeatureCatalog {

    public static final class Item {
        public final String key;
        public final String label;
        public final boolean implemented;

        public Item(String key, String label, boolean implemented) {
            this.key = key;
            this.label = label;
            this.implemented = implemented;
        }
    }

    public static final class Group {
        public final String title;
        public final Item[] items;

        public Group(String title, Item[] items) {
            this.title = title;
            this.items = items;
        }
    }

    private static Item f(String key, String label) {
        return new Item(key, label, false);
    }

    public static final Group[] GROUPS = new Group[]{
            new Group("消息增强", new Item[]{
                    f("anti_revoke", "防撤回消息"),
                    f("disable_nudging", "防拍一拍 / 禁止拍一拍"),
                    f("tail_mode_enable", "消息小尾巴"),
                    f("show_time_detailed", "显示详细时间"),
                    f("show_time_centered", "消息时间居中"),
                    f("chat_always_show_time", "聊天始终显示时间"),
                    f("selective_copy_enable", "选择性复制文本"),
                    f("send_raw_image", "发送原图"),
                    f("repeat_msg_send", "重复发送 / 复读"),
                    f("reply_sign_enable", "回复带签名"),
                    f("show_comment_deleted_tag", "显示评论已删除标记"),
                    f("search_chat_history_enable", "聊天记录搜索增强")
            }),
            new Group("语音与翻译", new Item[]{
                    f("voice_duration_change_enable", "修改语音时长"),
                    f("voice_manager", "语音转发与管理"),
                    f("play_voice_enable", "语音播放增强"),
                    f("auto_transcribe_mode_enable", "语音自动转文字"),
                    f("auto_translate_mode_enable", "消息自动翻译"),
                    f("auto_tts_enable", "文字转语音播报"),
                    f("tts_send_mode_enable", "语音发送模式")
            }),
            new Group("朋友圈", new Item[]{
                    f("enable_moment_filter", "朋友圈内容过滤"),
                    f("enable_moment_link_filter", "朋友圈链接过滤"),
                    f("enable_moment_link_title_filter", "朋友圈链接标题过滤"),
                    f("enable_moment_gamescores_filter", "游戏成绩分享过滤"),
                    f("enable_block_snsad", "屏蔽朋友圈广告"),
                    f("moment_original_image", "朋友圈原图"),
                    f("moment_wifi_autoplay", "Wi-Fi 下自动播放"),
                    f("moment_data_autoplay", "移动数据下自动播放"),
                    f("show_moment_deleted_tag", "显示朋友圈已删除标记")
            }),
            new Group("群聊与联系人", new Item[]{
                    f("room_manangement_enable", "群管理增强"),
                    f("chatroom_container", "群聊分组容器"),
                    f("chatroom_custom_at_enable", "群自定义 @ 提醒"),
                    f("exit_room_notice_enable", "退群提示"),
                    f("show_chatroom_mod_label", "显示群管理标签"),
                    f("detect_zombie_type", "僵尸粉检测"),
                    f("auto_label_zombies", "自动标记僵尸粉"),
                    f("autoreply_master_enable", "自动回复总开关"),
                    f("nonfriend_reply_enable", "非好友自动回复"),
                    f("nickname_change_notif_enable", "昵称修改提醒"),
                    f("show_realname_label_enable", "显示实名标签")
            }),
            new Group("红包与统计", new Item[]{
                    f("grab_red_packet_master_enable", "自动抢红包总开关"),
                    f("click_red_packet_enable", "自动点开红包"),
                    f("red_packet_comp", "红包信息增强"),
                    f("money_stat_amount_acc", "收发金额统计")
            }),
            new Group("界面与主题", new Item[]{
                    f("themes_enable", "主题切换"),
                    f("random_chatting_bg", "随机聊天背景"),
                    f("force_tablet_mode_enable", "强制平板模式"),
                    f("actionbar_items", "顶部栏快捷按钮"),
                    f("moments_shortcut", "朋友圈快捷入口"),
                    f("mute_shortcut", "免打扰快捷入口"),
                    f("remark_contact_shortcut", "备注联系人快捷"),
                    f("prevent_update_enable", "屏蔽升级提示"),
                    f("disable_wechat_ads_enable", "屏蔽微信广告"),
                    f("fast_switch_enable", "快速切换账号")
            }),
            new Group("收藏与导出", new Item[]{
                    f("export_chat_msg", "导出聊天记录"),
                    f("export_chat_transcodevoice", "导出转码语音"),
                    f("export_emoji_as_gif", "导出表情为 GIF"),
                    f("send_search_image", "搜图发送"),
                    f("sight_forward_large_video_enable", "转发大视频")
            }),
            new Group("自动化与扩展", new Item[]{
                    f("chatrobot", "聊天机器人"),
                    f("use_turingrobot", "图灵机器人"),
                    f("song_robot_enable", "点歌机器人"),
                    f("openaiAPI", "OpenAI 接口"),
                    f("webwx_auto_confirm", "网页登录自动确认"),
                    f("mod_cmd_enable", "指令模式"),
                    f("enable_bombprevention", "防炸群保护")
            })
    };

    public static int count() {
        int n = 0;
        for (Group g : GROUPS) n += g.items.length;
        return n;
    }

    private FeatureCatalog() {
    }
}
