package ccom.ganesh.dtodemo.service;

import ccom.ganesh.dtodemo.dto.request.UserCreateRequestDto;
import ccom.ganesh.dtodemo.dto.response.UserResponseDto;

public interface UserService {

	UserResponseDto createUser(UserCreateRequestDto dto);
}
