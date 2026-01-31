public class RoboTransportador implements Movimentavel {
    @Override 
    public void moverPara(double x, double y) {
        System.out.println("Transportador levando carga para " + x + ", " + y);
    }
}