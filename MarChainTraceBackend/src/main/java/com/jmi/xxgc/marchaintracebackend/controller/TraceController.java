package com.jmi.xxgc.marchaintracebackend.controller;


import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONString;
import cn.hutool.json.JSONUtil;
import com.jmi.xxgc.marchaintracebackend.model.*;
import com.jmi.xxgc.marchaintracebackend.utils.WeBASEUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RestController

@RequestMapping("/MarChainTrace/api/trace")
public class TraceController {
    @Autowired
    WeBASEUtils weBASEUtils;

    @RequestMapping(value = "/cargoList",method = RequestMethod.GET)
    public Result getCargoList(@RequestHeader("authorization") String authorization) {
        //TODO 数据校验
        String funcName = "getAllCargosByaddress";
        List funcParam = new ArrayList();
        funcParam.add(authorization);
        String resstr = weBASEUtils.funcPost(authorization,funcName,funcParam);
        JSONArray resArray =JSONUtil.parseArray(resstr);
        JSONArray ids = resArray.getJSONArray(0);        // uint[] ids
        JSONArray names = resArray.getJSONArray(1);      // string[] names
        JSONArray weights = resArray.getJSONArray(2);    // uint256[] weights
        JSONArray carriers = resArray.getJSONArray(3);   // address[] carriers
        JSONArray shipNames = resArray.getJSONArray(4);  // string[] shipNames
        JSONArray statuses = resArray.getJSONArray(5);   // uint[] statuses
        JSONArray owners = resArray.getJSONArray(6);     // address[] owners
        List<CargoList> result = new ArrayList<>();
        for (int i = 0; i < ids.size(); i++) {
            CargoList list = new CargoList();
            list.setId(ids.getLong(i));
            list.setCargoname(names.getStr(i));
            list.setWeight(weights.getLong(i));
            list.setCarriesshipop(carriers.getStr(i));
            list.setCarriesship(shipNames.getStr(i));
            list.setStatus(statuses.getInt(i));
            list.setOwner(owners.getStr(i));
            result.add(list);
        }
        return Result.success(result,"请求成功");
    }
    @RequestMapping(value = "/registerCargo",method = RequestMethod.POST)
    public Result registerCargo(@RequestHeader("authorization") String authorization, @RequestBody RegisterCargoVO registerCargoVO) {
        String funcName = "registerCargo";
        ArrayList funcParam = new ArrayList();
        funcParam.add(registerCargoVO.getName());
        funcParam.add(registerCargoVO.getWeight());
        funcParam.add(registerCargoVO.getAddress());
        funcParam.add(registerCargoVO.isStatus());

        String resStr = weBASEUtils.funcPost(authorization, funcName, funcParam);
        JSONObject res = JSONUtil.parseObj(resStr);
        if (res.getStr("message").equals("Success")) {
            return Result.success(null,"Success");
        }
        return Result.fail(null,"Fail");
    }
    @RequestMapping(value = "/getOwnerShip",method = RequestMethod.POST)
    public Result getOwnerShip(@RequestHeader("authorization") String authorization) {
        String funcName = "getOwnerShip";
        List<Object> funcParam = new ArrayList<>();
        funcParam.add(authorization); // 传递船东地址或其他必要参数


            // 调用智能合约方法
            String resstr = weBASEUtils.funcPost(authorization, funcName, funcParam);
            JSONArray resArray = JSONUtil.parseArray(resstr);

            // 解析返回数据
            JSONArray shipIds = resArray.getJSONArray(0);       // uint[] 船舶ID数组
            JSONArray shipNames = resArray.getJSONArray(1);     // string[] 船舶名称数组
            JSONArray shipStatuses = resArray.getJSONArray(2);  // uint[] 船舶状态数组
            String shipOperatorName = resArray.getStr(3);       // string 船东公司名称

            List<Ship> result = new ArrayList<>();

            for (int i = 0; i < shipIds.size(); i++) {
                Ship list = new Ship();
                list.setShipId(shipIds.getLong(i));
                list.setShipName(shipNames.getStr(i));
                list.setStatus(shipStatuses.getInt(i));
                list.setOperatorName(shipOperatorName);
                result.add(list);
            }

            return Result.success(result, "请求成功");

        }

    @RequestMapping(value = "/registerShip",method = RequestMethod.POST)
    public Result registerShip(@RequestHeader("authorization") String authorization, @RequestBody RegisterShipVO registerShipVO) {
        String funcName = "registerShip";
        ArrayList funcParam = new ArrayList();
        funcParam.add(registerShipVO.getShipId());
        funcParam.add(registerShipVO.getShipName());

        String resStr = weBASEUtils.funcPost(authorization, funcName, funcParam);
        JSONObject res = JSONUtil.parseObj(resStr);
        if (res.getStr("message").equals("Success")) {
            return Result.success(null,"Success");
        }
        return Result.fail(null,"Fail");
    }
    @RequestMapping(value = "/getWaitForCarries",method = RequestMethod.GET)
    public Result getWaitForCarries(@RequestHeader("authorization") String authorization) {
        //TODO 数据校验
        String funcName = "getAllCargosByOPaddress";
        List funcParam = new ArrayList();
        funcParam.add(authorization);
        String resstr = weBASEUtils.funcPost(authorization,funcName,funcParam);
        JSONArray resArray =JSONUtil.parseArray(resstr);
        JSONArray ids = resArray.getJSONArray(0);        // uint[] ids
        JSONArray names = resArray.getJSONArray(1);      // string[] names
        JSONArray weights = resArray.getJSONArray(2);    // uint256[] weights
        JSONArray carriers = resArray.getJSONArray(3);   // address[] carriers
        JSONArray shipNames = resArray.getJSONArray(4);  // string[] shipNames
        JSONArray statuses = resArray.getJSONArray(5);   // uint[] statuses
        JSONArray owners = resArray.getJSONArray(6);     // address[] owners
        List<CargoList> result = new ArrayList<>();
        for (int i = 0; i < ids.size(); i++) {
            CargoList list = new CargoList();
            list.setId(ids.getLong(i));
            list.setCargoname(names.getStr(i));
            list.setWeight(weights.getLong(i));
            list.setCarriesshipop(carriers.getStr(i));
            list.setCarriesship(shipNames.getStr(i));
            list.setStatus(statuses.getInt(i));
            list.setOwner(owners.getStr(i));
            result.add(list);
        }
        return Result.success(result,"请求成功");
    }

    @RequestMapping(value = "loadCargo",method = RequestMethod.POST)
    public Result loadCargo(@RequestHeader("authorization") String authorization,@RequestBody LoadCargoVO loadCargoVO) {
        String funcName = "loadCargo";
        List funcParam = new ArrayList();
        funcParam.add(loadCargoVO.getCargoId());
        funcParam.add(loadCargoVO.getShipId());

        String resStr = weBASEUtils.funcPost(authorization, funcName, funcParam);
        JSONObject res = JSONUtil.parseObj(resStr);
        if (res.getStr("message").equals("Success")) {
            return Result.success(null,"Success");
        }
        return Result.fail(null,"Fail");
    }
    @RequestMapping(value = "unLoadCargo",method = RequestMethod.POST)
    public Result unloadCargo(@RequestHeader("authorization") String authorization,@RequestBody LoadCargoVO loadCargoVO) {
        String funcName = "unloadCargo";
        List funcParam = new ArrayList();
        funcParam.add(loadCargoVO.getCargoId());
        funcParam.add(loadCargoVO.getShipId());

        String resStr = weBASEUtils.funcPost(authorization, funcName, funcParam);
        System.out.println(authorization);
        JSONObject res = JSONUtil.parseObj(resStr);
        if (res.getStr("message").equals("Success")) {
            return Result.success(null,"Success");
        }
        return Result.fail(null,"Fail");
    }
    }



