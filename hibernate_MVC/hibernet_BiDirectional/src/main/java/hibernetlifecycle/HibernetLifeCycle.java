package hibernetlifecycle;

import com.lpu.manytomany.Students;
//import com.sun.tools.classfile.StackMap_attribute.stack_map_frame;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class HibernetLifeCycle {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		////////Transient/////////////
		Students s = new Students();
		s.setId(110);
		s.setName("rahul");
		
		///////////////////
		et.begin();
		em.persist(s);
		s.setName("ryvbj,");
		/////////Persistent///////////
		em.close();
		s.setName("aaaaaaaaaaa");
		em.detach(s);///detatch state
		em.merge(s);////persistent
		em.remove(s); ///remove
		et.commit();
	}
}
