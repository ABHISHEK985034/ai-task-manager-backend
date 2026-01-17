package com.example.taskmanager.ai;

import org.springframework.stereotype.Service;

@Service
public class TaskPriorityAI {

	public String predictPriority(String title, String description) 
	{

	    String text = (title + " " + description).toLowerCase();

	    if (text.contains("urgent")|| text.contains("asap")|| text.contains("important")|| text.contains("deadline"))
	    {
	   		return "HIGH";
	   	}
	    
	    else if(text.contains("two")|| text.contains("three")|| text.contains("afterwards"))
	    {
	    	return "MEDIUM";
	    }
	    else
	    {
	    	return "LOW";
	    }
	}

}
