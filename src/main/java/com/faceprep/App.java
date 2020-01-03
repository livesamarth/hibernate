package com.faceprep;
import java.util.Date;
import org.hibernate.Session;
import com.faceprep.util.HibernateUtil;
import com.faceprep.game.Game;
public class App {
	public static void main(String[] args) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		Game game = new Game();
		game.setGameId(100);
		game.setGamename("Super Mario Bros");
		game.setCreatedBy("Nintendo");
		game.setBoughtDate(new Date());
		session.save(game);
		session.getTransaction().commit();
	}
}