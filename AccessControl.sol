pragma solidity 0.6.10;
import "./Ownable.sol";
contract AccessControl is Ownable {
        enum Role {
            NULL,
            CAR_OWNER,   // 货主 1
            SHIP_OPERATOR, // 船运公司 2
            PORT_AUTHORITY, // 港口管理方 3
            CUSTOMS      // 海关 4
            //AUDITOR        // 审计员
        }

            //地址对应角色
    mapping(address => uint)  _roles ;
    
    //账号密码
    mapping(string => string)  _accounts ;
    
     address[]  allCarGoOwner ;
    
    //账号密码
    address[]  allShipOperator ;

    

    
    

        //PORT_AUTHORITY权限认证
    modifier onlyPORT_AUTHORITY(){
        require(_roles[msg.sender] == 3,"暂无港口权限");
        _;
    }
        //CUSTOMS权限认证
    modifier onlyCUSTOMS(){
        require(_roles[msg.sender] == 4,"暂无海关权限");
        _;
    }
    
    
    //添加角色（目前只有合约管理方可操作，后续可改）
    function addRole(address _address,uint _role) internal  onlyOwner returns(bool){
        require(!isExist(_address),"已有角色，请勿重复添加");
        require((_role < 3),"该角色未定义");
        _roles[_address] = _role;
        return true;
    }
    



    //删除角色
    function delRole(address _address) internal onlyOwner {
        require(isExist(_address),"地址角色不存在");
        _roles[_address]= 0;
    }
    

    
    function isExist(address _address)  internal returns(bool){
        if(_roles[_address] == 0 ){
            return false;
        }else {
            return true;
        }
    }
    
    //TODO 注册账号？
    
    //TODO 登录？
    
    
}