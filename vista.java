
import java.util.Scanner;

public class vista {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        metodosTaller mt = new metodosTaller();
        System.out.println("menu\n 1. Punto1\n 2. Punto2\n 3. Punto3\n 4. Punto4\n 5. Punto5\n 6.Punto6");
        int opc=sc.nextInt();
        switch (opc) {
            case 1:
                mt.BusquedaNomPunto1(mt.CrearMtrzPunto1());
                break;
            case 2:
                mt.sumaYmuestraPunto2(mt.CrearMtrzPunto2());
                break;
            case 3:
                mt.MostrarLibroMasCaro(mt.CrearMtrzPunto3());
                break;
            case 4:
                mt.OrdenarMostrarMtrz4(mt.CrearMtrzPunto4());
                break;
            case 5:
                mt.CrearMtrz5();
                break;
            case 6:
                mt.MostrarMtrzs6(mt.CrearMtrz6(),mt.MtrzFiltrada(mt.CrearMtrz6()));
                break;
            default:
                break;
        }
    }
}
