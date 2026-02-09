package org.jing.servertest.object.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.sql.Date;
import lombok.Data;
import org.jing.servertest.object.po.UserPO;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserVO {

	private Long id;
	private String name;
	private Long roleId;

	private String address;
	@JsonInclude(JsonInclude.Include.NON_DEFAULT)
	private Integer sex;
	private Date birthDate;

	public static UserVO mockUser() {
		UserVO vo = new UserVO();
		vo.setId(100L);
		vo.setName("xuxu");
		vo.setRoleId(200L);
		vo.setSex(0);
		vo.setAddress("");
		vo.setBirthDate(new Date(new java.util.Date().getTime()));
		return vo;
	}

	public static UserVO fromUserPO(UserPO po) {
		UserVO vo = new UserVO();
		vo.setId(po.getId());
		vo.setName(po.getName());
		vo.setRoleId(po.getRoleId());
		vo.setSex(po.getSex());
		vo.setAddress("");
		vo.setBirthDate(po.getBirthDate());
		return vo;
	}



}