package org.jing.servertest.service;

import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.jing.servertest.enums.ResultEnum;
import org.jing.servertest.exception.GeneralException;
import org.jing.servertest.mapper.RoleMapper;
import org.jing.servertest.object.dto.RoleDTO;
import org.jing.servertest.object.po.RolePO;
import org.jing.servertest.object.vo.RoleVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RoleService {

	@Autowired
	RoleMapper roleMapper;

	public Integer insertRole(RoleDTO roleDTO) {
		Integer insertResult = 0;
		RolePO rolePO = new RolePO();
		insertResult = roleMapper.insertRole(rolePO);
		if (insertResult == 0) {
			log.error("insert role failed");
			throw new GeneralException(ResultEnum.OPERATION_FAILED);
		}
		return insertResult;
	}

	public List<RoleVO> listRole(RoleDTO roleDTO) {
		List<RoleVO> resultList = new ArrayList<>();
		RolePO rolePO = new RolePO();
		List<RolePO> rolePOList = new ArrayList<>();
		rolePOList = roleMapper.listRole(rolePO);
		return resultList;
	}

	public List<RoleVO> listRoleByLimit(Integer start, Integer end) {
		List<RoleVO> resultList = new ArrayList<>();
		List<RolePO> rolePOList = new ArrayList<>();
		rolePOList = roleMapper.listRoleByLimit(start, end);
		return resultList;
	}

	public Integer updateRole(RoleDTO roleDTO) {
		Integer updateResult = 0;
		RolePO rolePO = new RolePO();

		if (updateResult == 0) {
			log.error("update role failed");
			throw new GeneralException(ResultEnum.OPERATION_FAILED);
		}
		return updateResult;
	}

	public Integer deleteRole(RoleDTO roleDTO) {
		Integer deleteResult = 0;
		RolePO rolePO = new RolePO();
		deleteResult = roleMapper.deleteRole(rolePO);
		if (deleteResult == 0) {
			log.error(" delete role failed");
			throw new GeneralException(ResultEnum.OPERATION_FAILED);
		}
		return deleteResult;
	}
}