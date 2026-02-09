package org.jing.servertest.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.jing.servertest.object.po.RolePO;
import org.jing.servertest.object.po.UserPO;

@Mapper
public interface UserMapper {

	Integer insertUser(UserPO userPO);

	Integer batchInsertUser(List<UserPO> list);

	Integer deleteUserById(Integer id);

	Integer deleteUser(UserPO userPO);


	Integer updateUserById(UserPO userPO);

	UserPO getUserById(Integer id);

	List<UserPO> listUser(UserPO userPO);

	List<UserPO> listUserByLimit(@Param("start") Integer start, @Param("end") Integer end);


	Integer updateRoleById(RolePO rolePO);


}
