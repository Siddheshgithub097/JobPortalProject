package com.accuresoftech.Jobportal.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accuresoftech.Jobportal.entity.UsersType;
import com.accuresoftech.Jobportal.repository.UsersTypeRepository;

@Service
public class UsersTypeService 
{

	    private final UsersTypeRepository usersTypeRepository;

	    // constructor based dI
	    public UsersTypeService(UsersTypeRepository usersTypeRepository) 
	    {
	        this.usersTypeRepository = usersTypeRepository;
	    }

	    public List<UsersType> getAll() 
	    {
	        return usersTypeRepository.findAll();
	    }
}
