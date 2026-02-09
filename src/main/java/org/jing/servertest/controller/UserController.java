package org.jing.servertest.controller;

import com.alibaba.fastjson.JSONObject;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.jing.servertest.object.dto.UserDTO;
import org.jing.servertest.object.vo.UserVO;
import org.jing.servertest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description
 * @Author xujing
 * @Data 2026/2/5 20:48
 */
@RestController
@RequestMapping("/test")
@Slf4j
public class UserController {

	@Autowired
	UserService userService;


	@PostMapping(value = "/add-user")
	public UserVO addUser(@RequestBody UserDTO vo) {
		log.info(">>>>>>>>>>>>>>>>>>>>>>>>>>>addUser()");
		log.info(JSONObject.toJSONString(vo));
		return UserVO.mockUser();
	}


	@GetMapping("all-users")
	public List<UserVO> allUser() {
		return userService.listUser(null);
	}

	@GetMapping(value = "/get-user-param")
	public UserVO getUserParam(@RequestParam("name") String name) {
		return UserVO.mockUser();

	}

	@GetMapping(value = "/get-user-url/{name}")
	public UserVO getUserUrl(@PathVariable String name) {
		return UserVO.mockUser();
	}

}
