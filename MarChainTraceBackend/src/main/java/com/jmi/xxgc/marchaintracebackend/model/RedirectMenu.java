package com.jmi.xxgc.marchaintracebackend.model;

import lombok.Data;

import java.util.List;

@Data
public class RedirectMenu {

    private String id;          // 路由ID

    private String parentId;    // 父级ID（顶层为0）
    private String path;        // 路由路径
    private String name;        // 路由名称
    private String component;   // 组件路径（如 "home/home"）

    private Meta meta;          // 元数据（JSON转对象）

    private List<Menu> children; // 子菜单（非数据库字段）
    private String redirect;

    @Data
    public static class Meta {
        private String title;    // 标题/国际化Key
        private Boolean hide;    // 是否隐藏
        private Boolean disable; // 是否停用
        private Boolean keepAlive; // 是否缓存
        private Boolean affix;   // 是否固定在Tabs
        private String link;     // 外链地址
        private Boolean iframe;  // 是否内嵌
        private List<String> roles; // 权限角色
        private String svgIcon;  // SVG图标名
        private String icon;     // 普通图标名
        private Integer sort;    // 排序
        private Integer type;    // 类型（1目录 2菜单 3按钮）
    }
}
