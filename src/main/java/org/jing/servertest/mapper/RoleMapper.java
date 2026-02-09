package org.jing.servertest.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.jing.servertest.object.po.RolePO;
import org.jing.servertest.object.po.UserPO;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleMapper {

	Integer insertRole(RolePO rolePO);

	Integer batchInsertRole(List<RolePO> list);

	Integer deleteRoleById(Integer id);

	Integer deleteRole(RolePO rolePO);


	Integer updateRoleById(RolePO rolePO);

	RolePO getRoleById(Integer id);

	List<RolePO> listRole(RolePO rolePO);

	List<RolePO> listRoleByLimit(@Param("start") Integer start, @Param("end") Integer end);

	Integer updateUserById(UserPO userPO);


}