package org.jing.servertest.object.po;

import java.io.Serializable;
import java.sql.Date;
import lombok.Data;

@Data
public class UserPO implements Serializable {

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