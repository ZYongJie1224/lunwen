package com.jmi.xxgc.marchaintracebackend.controller;


import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.jmi.xxgc.marchaintracebackend.model.Menu;
import com.jmi.xxgc.marchaintracebackend.model.RedirectMenu;
import com.jmi.xxgc.marchaintracebackend.model.Result;
import com.jmi.xxgc.marchaintracebackend.utils.WeBASEUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
@RestController

@RequestMapping("/MarChainTrace/api/menu")
public class MenuController {

    @Autowired
    WeBASEUtils weBASEUtils;

    @RequestMapping(value = "/getRouters",method = RequestMethod.GET)
    public Result getRouters(@RequestHeader("authorization") String authorization) {
        //暂时写死路由
//        {
//            id: "01", // 路由id
//                    parentId: "0", // 顶层路由 parentId: 0
//                path: "/home", // 路由path
//                name: "home", // 路由name
//                component: "home/home", // 路由跳转的文件路径，默认在src/views内，这里就是src/views/home/home.vue
//                meta: {
//            title: "home", // 国际化key，无对应Key则直接展示
//                    hide: false, // 是否隐藏此路由-不显示但可访问
//                    disable: false, // 是否停用此路由-不显示且不可访问
//                    keepAlive: false, // 是否缓存组件
//                    affix: true, // 固定在Tabs栏上-开启后Tabs栏无关闭按钮
//                    link: "", // 是否外链
//                    iframe: false, // 是否内嵌外链窗口
//                    roles: ["admin", "common"], // 路由角色权限
//            svgIcon: "home", // svg菜单图标，优先级高于icon，取src/assets/svgs内的svg文件
//                    icon: "", // 普通icon菜单图标，默认取arco.design图标
//                    sort: 1, // 排序字段
//                    type: 2 // type 1目录 2菜单 3按钮
//        },
//            children: null // 存储子节点字段，默认为null
//        },

        String token = authorization;
        String funcName = "queryRole";
        List funcParam = new ArrayList();
        funcParam.add(token);
        String res = weBASEUtils.funcPost(token,funcName,funcParam);
        int role = (int)JSONUtil.parseArray(res).get(0);
        if (role == 1){
            //返回路由
            Menu[] routes = new Menu[2];
            Menu menu = new Menu();
            menu.setId("01");
            menu.setParentId("0");
            menu.setPath("/home");
            menu.setName("home");
            menu.setComponent("home/home");
            menu.setChildren(null);
            Menu.Meta meta = new Menu.Meta();
            meta.setTitle("home");
            meta.setAffix(true);
            meta.setRoles(new ArrayList<>());
            meta.setSvgIcon("home");
            meta.setIcon("icon-menu");
            meta.setSort(1);
            meta.setType(2);
            menu.setMeta(meta);
            routes[0] = menu;

            Menu menu1 = new Menu();
            menu1.setId("02");
            menu1.setParentId("0");
            menu1.setPath("/table");
            menu1.setName("table");
            menu1.setComponent("table/custom-table/custom-table");
            menu1.setChildren(null);
//            menu1.setRedirect("/table/common-table");
            Menu.Meta meta1 = new Menu.Meta();
            meta1.setTitle("货物管理");
            meta1.setAffix(true);
            meta1.setRoles(new ArrayList<>());
            meta1.setSvgIcon("home");
            meta1.setIcon("icon-menu");
            meta1.setSort(1);
            meta1.setType(2);
            menu1.setMeta(meta1);
            routes[1] = menu1;

//            Menu menu2 = new Menu();
//            menu2.setId("02");
//            menu2.setParentId("0201");
//            menu2.setPath("/table/custom-table");
//            menu2.setName("custom-table");
//            menu2.setComponent("table/custom-table/custom-table");
//            menu2.setChildren(null);
//            Menu.Meta meta2 = new Menu.Meta();
//            meta2.setTitle("custom-table");
//            meta2.setAffix(true);
//            meta2.setRoles(new ArrayList<>());
//            meta2.setSvgIcon("home");
//            meta2.setIcon("icon-menu");
//            meta2.setSort(2);
//            meta2.setType(2);
//            menu2.setMeta(meta2);
//            routes[2] = menu2;
            return Result.success(routes,"成功");
        }else if (role == 2){
            Menu[] routes = new Menu[3];
            Menu menu = new Menu();
            menu.setId("01");
            menu.setParentId("0");
            menu.setPath("/home");
            menu.setName("home");
            menu.setComponent("home/home");
            menu.setChildren(null);
            Menu.Meta meta = new Menu.Meta();
            meta.setTitle("home");
            meta.setAffix(true);
            meta.setRoles(new ArrayList<>());
            meta.setSvgIcon("home");
            meta.setIcon("icon-menu");
            meta.setSort(1);
            meta.setType(2);
            menu.setMeta(meta);
            routes[0] = menu;

            Menu menu1 = new Menu();
            menu1.setId("02");
            menu1.setParentId("0");
            menu1.setPath("/Ships");
            menu1.setName("table");
            menu1.setComponent("table/custom-table/custom-table-ship");
            menu1.setChildren(null);
//            menu1.setRedirect("/table/common-table");
            Menu.Meta meta1 = new Menu.Meta();
            meta1.setTitle("船舶管理");
            meta1.setAffix(true);
            meta1.setRoles(new ArrayList<>());
            meta1.setSvgIcon("home");
            meta1.setIcon("icon-menu");
            meta1.setSort(2);
            meta1.setType(2);
            menu1.setMeta(meta1);
            routes[1] = menu1;

            Menu menu2 = new Menu();
            menu2.setId("03");
            menu2.setParentId("0");
            menu2.setPath("/Ship_Cargo");
            menu2.setName("custom-table-shipop");
            menu2.setComponent("table/custom-table-shipop/custom-table-shipop");
            menu2.setChildren(null);
//            menu1.setRedirect("/table/common-table");
            Menu.Meta meta2 = new Menu.Meta();
            meta2.setTitle("待运输货物管理");
            meta2.setAffix(true);
            meta2.setRoles(new ArrayList<>());
            meta2.setSvgIcon("home");
            meta2.setIcon("icon-menu");
            meta2.setSort(3);
            meta2.setType(2);
            menu2.setMeta(meta2);
            routes[2] = menu2;
            return Result.success(routes,"登录成功");

        }
            return Result.fail(null,"登录失败");

    }
    @RequestMapping(value = "/getDict",method = RequestMethod.GET)
public Result getRouters() {
        return Result.success("","");
    }
}
