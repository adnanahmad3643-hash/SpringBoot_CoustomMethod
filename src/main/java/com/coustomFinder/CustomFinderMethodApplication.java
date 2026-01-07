package com.coustomFinder;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.coustomFinder.Model.User;
import com.coustomFinder.dao.MyRepositry;


@SpringBootApplication
public class CustomFinderMethodApplication {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static void insert(MyRepositry bean) throws IOException
	{
		for (int i = 0; i < 3; i++) {
			User user = new User();
			System.out.print("ENTER AGE ");
			int age = Integer.parseInt(br.readLine());
			System.out.print("ENTER NAME : ");
			String name = br.readLine();
			System.out.println("ENTER MOBILE NO : ");
			String mob = br.readLine();
			user.setAge(age);
			user.setMobileNo(mob);
			user.setName(name);
			bean.save(user);
		}
	}
	
	public static void main(String[] args) throws IOException {
		ApplicationContext run = SpringApplication.run(CustomFinderMethodApplication.class, args);
		
		MyRepositry bean = run.getBean(MyRepositry.class);
	
		
//		  insert(bean);
		  
//		  List<User> users = bean.findByName("ADNABN"); System.out.println(users);
//		  List<User> detail = bean.findByNameAndMobileNo("ABDUL", "1222");
//		...............FIND DETAIL  STRTING KEYWORD...............
//		System.out.println("ENTER SUFFIX ");
//		String prefix=br.readLine();
	
		/*
		 * List<User> prefix = bean.findByNameStartingWith("A"); prefix.forEach(new
		 * Consumer<User>() {
		 * 
		 * @Override public void accept(User t) {
		 * 
		 * System.out.println(t.getId() + " " + t.getName() + " " + t.getMobileNo()); }
		 * }); List<User> list = bean.findByAgeLessThan(20); list.forEach(t->{
		 * System.out.println(t.getId() +" "+t.getName()+" "+t.getMobileNo()); });
		 * System.out.println("===================="); List<User> last =
		 * bean.findByNameEndingWith("A"); last.forEach(new Consumer<User>() {
		 * 
		 * @Override public void accept(User t) {
		 * System.out.println(t.getId()+" "+t.getAge()+" "+t.getName()+" "+t.getMobileNo
		 * ()); } });
		 * 
		 * System.out.println("-----------------------------"); List<User> containing =
		 * bean.findByNameContaining("A"); containing.forEach(new Consumer<User>() {
		 * 
		 * @Override public void accept(User t) {
		 * 
		 * System.out.println(t.getId()+" "+t.getAge()+" "+t.getName()+" "+t.getMobileNo
		 * ()); } }); System.out.println("................................"); List<User>
		 * like = bean.findByNameLike("%h%"); Iterator<User> itr = like.iterator();
		 * while(itr.hasNext()) { System.out.println(itr.next()); }
		 */
	
		/* List<User> allUser = bean.getAllUser(); allUser.forEach(t->{
		 * System.out.println(t.getId()+" "+t.getAge()+" "+t.getName()+" "+t.getMobileNo
		 * ()); });
		 */
		
		List<User> byName = bean.getUserByName("adnan");
		byName.forEach(t -> {
			 System.out.println(t);
		});
}
}