package com.lpu;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
@Controller
public class MyController {
	
	@Autowired 
	EntityManagerFactory emf;
	
	
	@RequestMapping("/register")
	public ModelAndView getRis(@ModelAttribute Student1 s) {
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(s);
		et.commit();
		
		em.close();
		
		ModelAndView mv = new ModelAndView();
		mv.addObject("id", s.getId());
		mv.addObject("name", s.getName());
		mv.addObject("phone", s.getPhone());
		mv.setViewName("display.jsp");
		return mv;
	}
	
	@RequestMapping("/fetch")
	public ModelAndView fetchById(@RequestParam("id") int id) {
		
		EntityManager em = emf.createEntityManager();
		
		Student1 s = em.find(Student1.class, id);
				
				
		ModelAndView mv = new ModelAndView();
		
		if(s != null) {
			mv.addObject("id", s.getId());
			mv.addObject("name", s.getName());
			mv.addObject("phone", s.getPhone());
			mv.setViewName("display.jsp");
		} else {
			mv.addObject("id", "Record Not Fount");
			mv.setViewName("display.jsp");
		}
		return mv;
	}
}
