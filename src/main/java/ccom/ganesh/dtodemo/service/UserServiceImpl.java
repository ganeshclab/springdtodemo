package ccom.ganesh.dtodemo.service;

import org.springframework.stereotype.Service;

import ccom.ganesh.dtodemo.dto.request.UserCreateRequestDto;
import ccom.ganesh.dtodemo.dto.response.UserResponseDto;
import ccom.ganesh.dtodemo.entity.User;
import ccom.ganesh.dtodemo.repository.UserRepository;
@Service
public class UserServiceImpl implements UserService{
	
	private final UserRepository userRepository; 

	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public UserResponseDto createUser(UserCreateRequestDto dto) {
		
		//DTO->Entity
		User user=new User();
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setPassword(dto.getPassword());
		
	User savedUser=userRepository.save(user);
	
	//Entity->Response Dto
	
	UserResponseDto respone=new UserResponseDto();
	respone.setId(savedUser.getId());
	respone.setName(savedUser.getName());
	respone.setEmail(savedUser.getEmail());
		
		return respone;
	}

}
