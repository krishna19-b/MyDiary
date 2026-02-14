package com.spring.myDiary.controllers;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.spring.myDiary.business.EntriesBusinessInterface;
import com.spring.myDiary.business.UserBusinessInterface;
import com.spring.myDiary.entities.Entries;
import com.spring.myDiary.entities.User;

@Controller
public class HomeController {

	@Autowired
	UserBusinessInterface  userBusinessInterface;
	
    @RequestMapping("/login")
    public ModelAndView homepage() {

        ModelAndView model = new ModelAndView("loginpage");
        return model;
    }
    @RequestMapping("/register")
    	public ModelAndView registrationpage() {
    		ModelAndView model=new ModelAndView("registrationpage");
    		return model;
    	}
    @RequestMapping(value="/saveuser",method=RequestMethod.POST)
    ModelAndView saveuser(@ModelAttribute User user) {
    	ModelAndView model=new ModelAndView("loginpage");
    	model.addObject("error", "Registration Successfull");
    	userBusinessInterface.save(user);
    	return model;
    	
    }
    @Autowired
    EntriesBusinessInterface entriesBusinessInterface;
    
    @RequestMapping(value="/getuser", method=RequestMethod.POST)
    public ModelAndView getuser(@ModelAttribute("user") User user, HttpSession session) {
        ModelAndView model = new ModelAndView("loginpage");
        if(user.getUsername() == null || user.getUsername().trim().isEmpty() ||
           user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            model.addObject("error", "Please enter username and password");
            return model; 
        }

        User dbUser = userBusinessInterface.findByUser(user.getUsername());
        List<Entries> entrieslist = null;

        if (dbUser != null && dbUser.getPassword().equals(user.getPassword())) {
            session.setAttribute("user", dbUser);
            model.setViewName("diary");
            model.addObject("user", dbUser);
            try {
                entrieslist = entriesBusinessInterface.getByUserId(dbUser.getId());
            } catch(Exception e) {
                e.printStackTrace();
            }
            model.addObject("entrieslist", entrieslist);
        } else {
            model.setViewName("loginpage");
            model.addObject("error", "Invalid username or password");
        }

        return model;
    }

    @RequestMapping("/addentry")
    public ModelAndView dairyEntry(HttpSession session) {
        User user = (User) session.getAttribute("user");
        	 
        ModelAndView model = new ModelAndView("entryform");
        if(user==null)
        	model.setViewName("loginpage'");
        model.addObject("user", user); 
        return model;
    }
      @RequestMapping(value="/saveentry", method=RequestMethod.POST)
      public ModelAndView saveEntry(@ModelAttribute("entries") Entries entries,HttpSession session) {
    	  ModelAndView model=new ModelAndView("diary");
    	  User user=(User) session.getAttribute("user");
    	  if(user==null)
    		  model.setViewName("loginpage");
    	  entries.setUserid(user.getId());
    	  entriesBusinessInterface.save(entries);
    	  List<Entries> entrieslist=null;
    	  try {
          	entrieslist = entriesBusinessInterface.getByUserId(user.getId());
          }
          catch(Exception e) {
          	e.printStackTrace();
          }
          model.addObject("entrieslist", entrieslist);
    	  return model;
      }
    @RequestMapping("/view")
    public ModelAndView getView(@RequestParam("id") int id,HttpSession session) {
    	ModelAndView model=new ModelAndView("userview");
    	Entries entries1= entriesBusinessInterface.findById(id);
    	User user1=(User) session.getAttribute("user");
    	if(user1==null)
    		model.setViewName("logeinpage");
    	model.addObject("entries",entries1);
    	return model;
    }
    
    @RequestMapping("/diarydetails")
    public ModelAndView diarydetails(HttpSession session) {
    	ModelAndView model=new ModelAndView("diary");
    	User user1=(User) session.getAttribute("user");
  	  if(user1==null)
  		  model.setViewName("loginpage");
  	  List<Entries> entrieslist=null;
  	  try {
        	entrieslist = entriesBusinessInterface.getByUserId(user1.getId());
        }
        catch(Exception e) {
        	e.printStackTrace();
        }
        model.addObject("entrieslist", entrieslist);
  	  return model;
    }
    @RequestMapping("/updateuser")
    public ModelAndView updateuser(@RequestParam("id") int id,HttpSession session) {
    	ModelAndView model=new ModelAndView("updatediary");
    	User user1=(User) session.getAttribute("user");
    	if(user1==null)
    		model.setViewName("loginpage");
    	Entries entries=entriesBusinessInterface.findById(id);
    	model.addObject("entries",entries);
    	return model;
    }
    @RequestMapping(value="/updatediary", method=RequestMethod.POST)
    public ModelAndView updarediary(@ModelAttribute("entries") Entries entries ,HttpSession session) {
    	ModelAndView model=new ModelAndView("diary");
    	User user1=(User) session.getAttribute("user");
    	
    	if(user1==null)
    		model.setViewName("loginpage");
    	else {
    		entries.setUserid(user1.getId());
    	entriesBusinessInterface.update(entries);
    
    	}
         
    	List<Entries> entrieslist=null;
    	  try {
          	entrieslist = entriesBusinessInterface.getByUserId(user1.getId());
          }
          catch(Exception e) {
          	e.printStackTrace();
          }
          model.addObject("entrieslist", entrieslist);
    	  return model;
    }
    @RequestMapping("/deletediary")
    public ModelAndView deletediary(@RequestParam("id") int id,HttpSession session)
    {
    	ModelAndView model=new ModelAndView("diary");
    	User user1=(User) session.getAttribute("user");
    	Entries entries=entriesBusinessInterface.findById(id);
    	if(user1==null)
    		model.setViewName("loginpage");
    	else {
    		entriesBusinessInterface.delete(entries);
    		
    	}
    	List<Entries> entrieslist=null;
  	  try {
        	entrieslist = entriesBusinessInterface.getByUserId(user1.getId());
        }
        catch(Exception e) {
        	e.printStackTrace();
        }
        model.addObject("entrieslist", entrieslist);
  	  return model;
    }
    @RequestMapping("/signout")
    	public ModelAndView signout(HttpSession session) {
    		ModelAndView model=new ModelAndView("loginpage");
    		session.invalidate();
    		return model;
    	}	
    }
