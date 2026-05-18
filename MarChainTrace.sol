// SPDX-License-Identifier: MIT
pragma experimental ABIEncoderV2;
import "./AccessControl.sol";
import "./LibString.sol";
pragma solidity 0.6.10;

contract MarChainTrace is AccessControl {
 // 账户结构体
    struct Cargo_Owner {
        string account;     // 账号
        string name;        // 公司名称
        string info;        // 公司简介
        bool isActive;      // 是否激活
        uint[] ownerCargos;       // 所属货物
    }
    
    struct Ship_Operator {
        string account;     // 账号
        string name;        // 公司名称
        string info;        // 公司简介
        uint[] ownedShips;  // 旗下船舶ID数组
        uint[] waitforcarrier; //TODO待修改 待运输货物
        bool isActive;      // 是否激活
    }
    
    // 船舶结构体
    struct Ship {
        uint id;            // 船舶ID
        address owner;      //船舶所有人地址
        string ShipName;
        uint status;        // 0=停港, 1=正常运行, 2=空闲
        uint cargoList;   // 当前运输的货物ID数组
        bool isActive;      // 是否激活
    }
    
    // 货物结构体
    struct Cargo {
        address owner;      // 货主地址
        uint id;            // 货物ID
        string name;        // 货物名称
        uint256 weight;     // 货物重量
        bool isDangerous;   // 是否危险品
        // uint[] shipHistory; // 运输过的船舶ID历史
        address carrierShipOp; //承运船司
        uint currentShip;   // 当前所在船舶ID (0表示不在运输中)
        bool isActive;      // 是否激活
    }
    
    // 映射表
    mapping(address => Cargo_Owner) private cargoOwners;
    mapping(address => Ship_Operator) private shipOperators;
    mapping(uint => Ship) private ships;         // 船舶ID => 船舶信息
    mapping(uint => Cargo) private cargos;       // 货物ID => 货物信息
    
    // 计数器
    uint private shipCounter = 0;
    uint private cargoCounter = 0;
 // 事件
    event CargoOwnerRegistered(address ownerAddress, string name);
    event ShipOperatorRegistered(address operatorAddress, string name);
    event ShipRegistered(uint shipId, string operatorName);
    event CargoRegistered(uint cargoId, string cargoName);
    event CargoShipped(uint cargoId, uint shipId);
    event CargoUnloaded(uint cargoId, uint shipId);
    event OwnershipTransferred(uint cargoId, address previousOwner, address newOwner);




    // 添加货主
    function addCarGoOwner(address _address,string memory _account,string memory _name,string memory _info) public onlyOwner  returns (bool)  {
        require(!isExist(_address), "用户已有角色");
        addRole(_address,1);
        cargoOwners[_address] = Cargo_Owner({
            account: _account,
            name: _name,
            info:_info,
            isActive: true,
           ownerCargos: new uint[](0)
        });
        emit CargoOwnerRegistered(_address, _name);
        return true;
    }
    
        // 添加船司
        // string account;     // 账号
        // string name;        // 公司名称
        // string info;        // 公司简介
        // uint[] ownedShips;  // 旗下船舶ID数组
        // uint[] waitforcarrier; //TODO待修改 待运输货物
        // bool isActive;      // 是否激活
        
    function addShipOperator(address _address,string memory _account,string memory _name,string memory _info) public onlyOwner  returns (bool)  {
        require(!isExist(_address), "用户已有角色");
        // uint[] memory emptywaitforcarrier;
        // uint[] memory emptyownedShips;
        addRole(_address,2);
        shipOperators[_address] = Ship_Operator({
            account: _account,
            name: _name,
            info:_info,
            isActive: true,
           waitforcarrier:new uint[](0),
           ownedShips:new uint[](0)
        });
        emit CargoOwnerRegistered(_address, _name);
        return true;
    }    
    
    
    //登录
    function login(address _address,string memory _account)view public returns(bool){
        //暂时两种角色，找两次
        if(cargoOwners[_address].isActive && LibString.equals(cargoOwners[_address].account,_account)){
            return (true);
        }
        if(shipOperators[_address].isActive && LibString.equals(shipOperators[_address].account,_account)){
            return (true);
        }
        return(false);
    }
    
    //获取用户信息
    function getUserInfo(address _address)view public returns(string memory,string memory){
        if(cargoOwners[_address].isActive ){
            return (cargoOwners[_address].name,cargoOwners[_address].info);
        }
        if(shipOperators[_address].isActive){
            return (shipOperators[_address].name,shipOperators[_address].info);
        }   
    }
        //CAR_OWNER权限认证
     modifier  onlyCargoOwner() {
        require(queryRole(msg.sender) == 1,"暂无货主权限");
        _;
    }
        //SHIP_OPERATOR权限认证
    modifier onlyShipOperator(){
        require(queryRole(msg.sender) == 2,"暂无船运公司权限");
        _;
    }
    //用户类型查询
    function queryRole(address _address) view public returns(uint){
                //暂时两种角色，找两次
        if(cargoOwners[_address].isActive){
            return (1);
        }
        if(shipOperators[_address].isActive){
            return (2);
        }
        return(0);
    }        //暂时两种角色，找两次
    
        // address owner;      // 货主地址
        // uint id;            // 货物ID
        // string name;        // 货物名称
        // uint256 weight;     // 货物重量
        // bool isDangerous;   // 是否危险品
        // // uint[] shipHistory; // 运输过的船舶ID历史
        // address carrierShipOp; //承运船司
        // uint currentShip;   // 当前所在船舶ID (0表示不在运输中)
        // bool isActive;      // 是否激活    
    //注册货物
    function registerCargo(string memory _cargoName,uint _weight,address _carrierShipOp,bool _isDangerous)public onlyCargoOwner {
        require(shipOperators[_carrierShipOp].isActive,"承运船司地址有误");
        cargoCounter++;
        cargos[cargoCounter] = Cargo({
            owner:msg.sender,
            id:cargoCounter,
            name:_cargoName,
            weight:_weight,
            isDangerous:_isDangerous,
            carrierShipOp:_carrierShipOp,
            currentShip:0,
            isActive:true
        });
        cargoOwners[msg.sender].ownerCargos.push(cargoCounter);
        shipOperators[_carrierShipOp].waitforcarrier.push(cargoCounter);
        emit CargoRegistered(cargoCounter,_cargoName);
    }
    //注册船舶
    function registerShip(uint _shipId, string memory _shipName) public onlyShipOperator {
        shipCounter++;
        ships[_shipId] = Ship({
            id: _shipId,
            owner: msg.sender,
            ShipName: _shipName,
            status: 0,
            cargoList: 0,
            isActive: true
        });
        shipOperators[msg.sender].ownedShips.push(_shipId);
        emit ShipRegistered(_shipId,_shipName);
    }
    
    function loadCargo(uint cargoId, uint shipId) public onlyShipOperator {
        // 1. 验证货物
        require(cargos[cargoId].isActive, "货物不存在");
        require(cargos[cargoId].currentShip == 0, "货物已经被装载");
        require(
            cargos[cargoId].carrierShipOp == msg.sender, 
            "仅指定承运船司可装载"
        );
        
        // 2. 验证船舶
        require(ships[shipId].isActive, "船舶不存在");
        require(
            ships[shipId].owner == msg.sender, 
            "船舶所有人错误"
        );
        require(
            ships[shipId].status == 0, 
            "Ship is not available"
        );
        
        // 3. 更新货物状态
        cargos[cargoId].currentShip = shipId;
        
        // 4. 更新船舶状态
        ships[shipId].cargoList=cargoId;
        ships[shipId].status = 1;
        
        // 5. 从船司的待运输列表中移除该货物
        // _removeFromWaitingList(cargoId, msg.sender);
        
        emit CargoShipped(cargoId, shipId);
    }
    function unloadCargo(
        uint _shipId,
        uint _cargoId
    ) external onlyShipOperator {
        // 验证船舶归属
        Ship storage ship = ships[_shipId];
        require(ships[shipId].isActive, "船舶不存在");
        // 验证货物状态
        Cargo storage cargo = cargos[_cargoId];
        require(cargo.currentShip == _shipId, "货物不在此船上");

        // 记录卸载信息
        // cargo.unloadTimestamp = block.timestamp;
        // cargo.unloadLocation = _destination;
        cargos[_cargoId].currentShip = 0;
        //修改
        cargo.currentShip = 0; // 重置船舶关联
        ships[_shipId].status=0;
        ships[_shipId].cargoList=0;

}
    // function _removeFromWaitingList(uint cargoId, address shipOperator) private {
    //     uint[] storage waitingList = shipOperators[shipOperator].waitforcarrier;
    //     for (uint i = 0; i < waitingList.length; i++) {
    //         if (waitingList[i] == cargoId) {
    //             // 用数组最后一个元素替换并pop
    //             waitingList[i] = waitingList[waitingList.length - 1];
    //             waitingList.pop();
    //             break;
    //         }
    //     }
    // }
      
    
    function getAllCargosByaddress(address _address) public view returns (
        uint256[] memory cargoIds,
        string[] memory cargoNames,
        uint256[] memory weights,
        address[] memory carrierShipOps,
        string[] memory carrierShipNames,
        uint256[] memory statuses,
        address[] memory owners
    ) {
        require(cargoOwners[_address].isActive, "Invalid cargo owner address");

        uint256[] storage ownerCargos = cargoOwners[_address].ownerCargos;
        uint256 cargoCount = ownerCargos.length;

        // 初始化返回数组
        cargoIds = new uint256[](cargoCount);
        cargoNames = new string[](cargoCount);
        weights = new uint256[](cargoCount);
        carrierShipOps = new address[](cargoCount);
        carrierShipNames = new string[](cargoCount);
        statuses = new uint256[](cargoCount);
        owners = new address[](cargoCount);

        // 填充数据
        for (uint256 i = 0; i < cargoCount; i++) {
            uint256 cargoId = ownerCargos[i];
            Cargo storage cargo = cargos[cargoId];
            Ship storage ship = ships[cargo.currentShip];

            cargoIds[i] = cargo.id;
            cargoNames[i] = cargo.name;
            weights[i] = cargo.weight;
            carrierShipOps[i] = cargo.carrierShipOp;
            owners[i] = cargo.owner;
            
            // 处理船舶名称
            if (cargo.currentShip == 0) {
                carrierShipNames[i] = "运输流程中";
                statuses[i] = 0; // 0表示未装载
            } else {
                carrierShipNames[i] = ship.ShipName;
                statuses[i] = 1;//正在运输
            }
        }

        return (
            cargoIds,
            cargoNames,
            weights,
            carrierShipOps,
            carrierShipNames,
            statuses,
            owners
        );
    }
    function getAllCargosByOPaddress(address _address) public view  returns (
        uint256[] memory cargoIds,
        string[] memory cargoNames,
        uint256[] memory weights,
        address[] memory carrierShipOps,
        string[] memory carrierShipNames,
        uint256[] memory statuses,
        address[] memory owners
    ) {
        // require(shipOperators[_address].isActive, "Invalid cargo owner address");

        uint[] storage ownerCargos = shipOperators[_address].waitforcarrier;
        uint cargoCount = ownerCargos.length;

        // 初始化返回数组
        cargoIds = new uint256[](cargoCount);
        cargoNames = new string[](cargoCount);
        weights = new uint256[](cargoCount);
        carrierShipOps = new address[](cargoCount);
        carrierShipNames = new string[](cargoCount);
        statuses = new uint256[](cargoCount);
        owners = new address[](cargoCount);

        // 填充数据
        for (uint256 i = 0; i < cargoCount; i++) {
            uint256 cargoId = ownerCargos[i];
            Cargo storage cargo = cargos[cargoId];
            Ship storage ship = ships[cargo.currentShip];

            cargoIds[i] = cargo.id;
            cargoNames[i] = cargo.name;
            weights[i] = cargo.weight;
            carrierShipOps[i] = cargo.carrierShipOp;
            owners[i] = cargo.owner;
            
            // 处理船舶名称
            if (cargo.currentShip == 0) {
                carrierShipNames[i] = "未装载";
                statuses[i] = 0; // 0表示未装载
            } else {
                carrierShipNames[i] = ship.ShipName;
                statuses[i] = ship.status;
            }
        }

        return (
            cargoIds,
            cargoNames,
            weights,
            carrierShipOps,
            carrierShipNames,
            statuses,
            owners
        );
    }
function getOwnerShip(address _operatorAddress) view public  returns (
    uint[] memory shipIds,
    string[] memory shipNames,
    uint[] memory shipStatuses,
    string memory operatorName
) {
    require(shipOperators[_operatorAddress].isActive, "Invalid operator address");
    
    Ship_Operator storage operator = shipOperators[_operatorAddress];
    uint shipCount = operator.ownedShips.length;

    // 初始化返回数组
    shipIds = new uint[](shipCount);
    shipNames = new string[](shipCount);
    shipStatuses = new uint[](shipCount);
    operatorName = operator.name; // 船东公司名称

    // 填充船舶信息
    for (uint i = 0; i < shipCount; i++) {
        uint shipId = operator.ownedShips[i];
        Ship storage ship = ships[shipId];
        
        shipIds[i] = ship.id;
        shipNames[i] = ship.ShipName;
        shipStatuses[i] = ship.status;
    }

    return (shipIds, shipNames, shipStatuses, operatorName);
}

}