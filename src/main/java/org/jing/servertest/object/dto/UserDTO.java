package org.jing.servertest.object.dto;

import java.sql.Date;
import lombok.Data;

@Data
public class UserDTO {

	//
	private Long id;

	//
	private String name;

	//
	private Long roleId;

	//
	private Integer sex;

	//
	private Date birthDate;

}