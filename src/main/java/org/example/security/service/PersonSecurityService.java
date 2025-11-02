package org.example.security.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.PersonMapper;
import org.example.repository.PersonRepository;
import org.example.security.model.dto.PersonLoginDto;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_PERSON_USER_NAME_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Service
public class PersonSecurityService implements UserDetailsService {
	private final PersonRepository personRepository;
	private final PersonMapper personMapper;

	@Override
	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
		var personDto = personRepository.findByUserNameIgnoreCase(userName)
											  .map(personMapper::mapEntityToDto)
											  .orElseThrow(() -> new UsernameNotFoundException(
									   String.format(NOT_FOUND_PERSON_USER_NAME_MESSAGE, userName)));
		return new PersonLoginDto(personDto);
	}
}
