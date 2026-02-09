package org.jing.servertest.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.jing.servertest.enums.ResultEnum;
import org.jing.servertest.exception.GeneralException;
import org.jing.servertest.mapper.RoleMapper;
import org.jing.servertest.mapper.UserMapper;
import org.jing.servertest.object.dto.UserDTO;
import org.jing.servertest.object.po.RolePO;
import org.jing.servertest.object.po.UserPO;
import org.jing.servertest.object.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Slf4j
@Service
public class UserService {

	@Autowired
	private UserMapper userMapper;

	@Autowired
	private RoleMapper roleMapper;

	public Integer insertUser(UserDTO userDTO) {
		Integer insertResult = 0;
		UserPO userPO = new UserPO();
		insertResult = userMapper.insertUser(userPO);
		if (insertResult == 0) {
			log.error("insert user failed");
			throw new GeneralException(ResultEnum.OPERATION_FAILED);
		}
		return insertResult;
	}

	public List<UserVO> listUser(UserDTO userDTO) {
		List<UserVO> resultList = new ArrayList<>();
		UserPO userPO = new UserPO();
		List<UserPO> userPOList = new ArrayList<>();
		userPOList = userMapper.listUser(userPO);
		resultList = userPOList.stream().map(u->UserVO.fromUserPO(u)).collect(Collectors.toList());
		return resultList;
	}

	public List<UserVO> listUserByLimit(Integer start, Integer end) {
		List<UserVO> resultList = new ArrayList<>();
		List<UserPO> userPOList = new ArrayList<>();
		userPOList = userMapper.listUserByLimit(start, end);
		return resultList;
	}

	public Integer updateUser(UserDTO userDTO) {
		Integer updateResult = 0;
		UserPO userPO = new UserPO();
		updateResult = userMapper.updateUserById(userPO);
		if (updateResult == 0) {
			log.error("update user failed");
			throw new GeneralException(ResultEnum.OPERATION_FAILED);
		}
		return updateResult;
	}

	public Integer deleteUser(UserDTO userDTO) {
		Integer deleteResult = 0;
		UserPO userPO = new UserPO();
		deleteResult = userMapper.deleteUser(userPO);
		if (deleteResult == 0) {
			log.error(" delete user failed");
			throw new GeneralException(ResultEnum.OPERATION_FAILED);
		}
		return deleteResult;
	}


	public UserVO testUser() {
		return UserVO.mockUser();

	}


	public void testCache() {
		UserPO user = userMapper.getUserById(2);
		log.info(user.getName());  //aaaa
		user.setName("xuxu");
		UserPO user2 = userMapper.getUserById(2);
		log.info(user2.getName());  //aaaa
	}


	public void testUpdateUser() {
		RolePO role = roleMapper.getRoleById(2);
		role.setName("delete");
		roleMapper.updateRoleById(role);
	}
}
