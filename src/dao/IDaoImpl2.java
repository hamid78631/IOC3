package dao;

public class IDaoImpl2 implements IDao {
    @Override
    public double getData() {
        System.out.println("Version capteur :");
         double t = 8;
        return t;
    }
}
