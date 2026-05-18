package com.jmi.xxgc.marchaintracebackend.model;

import lombok.Data;

import java.util.List;

@Data
public class RouteMeta {
    /** 路由标题 */
    private String title;

    /** 是否隐藏 */
    private Boolean hide;

    /** 是否禁用 */
    private Boolean disable;

    /** 是否缓存（keep-alive） */
    private Boolean keepAlive;

    /** 是否固定（affix，如首页） */
    private Boolean affix;

    /** 外部链接地址 */
    private String link;

    /** 是否为 iframe 嵌入 */
    private Boolean iframe;

    /** 允许访问的角色（RBAC 控制） */
    private String[] roles;

    /** 菜单图标 */
    private String icon;

    /** 排序 */
    private Integer sort;

    /** 类型（1:菜单 2:按钮 3:API） */
    private Integer type;
}
