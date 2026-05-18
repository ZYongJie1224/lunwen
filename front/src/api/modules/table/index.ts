import axios from "@/api";

// 获取列表数据
export const getCommonTableListAPI = () => {
  return axios({
    url: "/mock/common-table/list",
    method: "get"
  });
};

// 获取列表数据
export const getcargoList = () => {
  return axios({
    url: "/trace/cargoList",
    method: "get"
  });
};

export const registerCargo = (data: any) => {
  return axios({
    url: "/trace/registerCargo",
    method: "post",
    data
  });
};
export const registerShip = (data: any) => {
  return axios({
    url: "/trace/registerShip",
    method: "post",
    data
  });
};
export const getOwnerShip = () => {
  return axios({
    url: "/trace/getOwnerShip",
    method: "post"
  });
};
export const getWaitForCarries = () => {
  return axios({
    url: "/trace/getWaitForCarries",
    method: "get"
  });
};
export const loadCargo = (data: any) => {
  return axios({
    url: "/trace/loadCargo",
    method: "post",
    data
  });
};
export const unLoadCargo = (data: any) => {
  return axios({
    url: "/trace/unLoadCargo",
    method: "post",
    data
  });
};
export const getAllCustomByAddress = () => {
  return axios({
    url: "/trace/getCustom",
    method: "get"
  });
};
export const customSign = (data: any) => {
  return axios({
    url: "/trace/customSign",
    method: "post",
    data
  });
};
