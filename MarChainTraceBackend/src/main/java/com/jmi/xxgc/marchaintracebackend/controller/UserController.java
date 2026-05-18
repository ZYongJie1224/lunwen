package com.jmi.xxgc.marchaintracebackend.controller;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.jmi.xxgc.marchaintracebackend.model.CommonUserInfo;
import com.jmi.xxgc.marchaintracebackend.model.Result;
import com.jmi.xxgc.marchaintracebackend.model.User;
import com.jmi.xxgc.marchaintracebackend.model.UserInfo;
import com.jmi.xxgc.marchaintracebackend.utils.WeBASEUtils;
import com.sun.org.apache.xpath.internal.operations.Bool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RestController

@RequestMapping("/MarChainTrace/api/user")
public class UserController {

    @Autowired
    WeBASEUtils weBASEUtils;

    //TODO Login 1、登录 param:address,account(暂代密码),role 用户类型？ 2、生成jwt?(迭代添加) 3、return bool

    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public Result login(@RequestBody User user) {
        //TODO 数据校验
        List funcParam = new ArrayList();
        funcParam.add(user.address);
        funcParam.add(user.password);
        System.out.println("funcParam:" + funcParam);
        String funcName = "login";
        String resultStr = weBASEUtils.funcPost(user.address, funcName, funcParam);
        boolean _result = (boolean) JSONUtil.parseArray(resultStr).get(0);
        if (_result) {
            JSONObject token = new JSONObject();
            token.put("token", user.address);
            return Result.success(token, "登录成功");
        }
        return Result.fail("", "登录失败");
    }

    //TODO getUserInfo
    @RequestMapping(value = "/getUserInfo", method = RequestMethod.GET)
    public Result getUserInfo(@RequestHeader("authorization") String authorization) {
        //TODO 交互WeBASE获取用户信息+角色权限
        //TODO 判空
        List funcParam = new ArrayList();
        funcParam.add(authorization);
        String funcName = "getUserInfo";
        String resultStr = weBASEUtils.funcPost(authorization, funcName, funcParam);
        System.out.println("resultStr:" + resultStr);

        if (true) {
            String name = (String) JSONUtil.parseArray(resultStr).get(0);
            String info = (String) JSONUtil.parseArray(resultStr).get(1);
            CommonUserInfo commonUserInfo = new CommonUserInfo();
            commonUserInfo.setUserName(name);
            commonUserInfo.setInfo(info);
            UserInfo userInfo = new UserInfo();
            userInfo.setUser(commonUserInfo);
            userInfo.setPermissions(new String[]{"*:*:*"});
            userInfo.setRoles(new String[]{"货物公司"});
            return Result.success(userInfo, "");
        }
        return Result.fail(new UserInfo(), "获取用户信息失败");
        //authorization 为用户地址

    }


}