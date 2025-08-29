
import java.util.Scanner;

public class metodosTaller {
    static Scanner sc = new Scanner(System.in);
    static int index=1;
    static public objMtrz[][] CrearMtrzPunto1() {
        objMtrz[][] m = new objMtrz[2][2];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                objMtrz o = new objMtrz();
                System.out.println("Ingrese el nombre del producto: "+index);
                o.setNombre(sc.next());
                System.out.println("Ingrese el precio del producto: "+index);
                o.setPrecio(sc.nextDouble());
                System.out.println("Ingrese la cantidad del producto: "+index);
                o.setCantidad(sc.nextInt());
                m[i][j]=o;
                index++;
            }
        }
        return m;    
    }
    static public void BusquedaNomPunto1(objMtrz[][]m){
        System.out.println("Ingrese el nombre del producto a buscar: ");
        String nom=sc.next();
        boolean band=false;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (m[i][j].Nombre.equalsIgnoreCase(nom)) {
                    System.out.println("El producto fue encontrado en: ["+i+"]["+j+"]");
                    System.out.println("Detalles prod:\n"
                                        +"Nombre Producto: " + m[i][j].getNombre()
                                        +"\nPrecio: "+ m[i][j].getPrecio()
                                        +"\nCantidad: "+m[i][j].getCantidad());
                    band=true;
                }
            }
        }
        if (!band) {
            System.out.println("El producto no fue encontrado.");
        }
    }
    static public objMtrz[][] CrearMtrzPunto2(){
        objMtrz [][]m =new objMtrz[2][2];   
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                objMtrz o = new objMtrz();
                System.out.println("ingrese el nombre del producto: "+index);
                o.setNombre(sc.next());
                System.out.println("Ingrese la cantidad del producto: "+index);
                o.setCantidad(sc.nextInt());
                m[i][j]=o;
                index++;
            }
        }
        return m;
    }
    static public void sumaYmuestraPunto2(objMtrz[][]m){
        int acum=0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                acum += m[i][j].getCantidad();
            }
        }
        System.out.println("El acumulado del las cantidades es: "+acum);
    }
    static public objMtrz[][] CrearMtrzPunto3(){
        objMtrz[][] m =new objMtrz[2][2]; 
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                objMtrz o = new objMtrz();
                System.out.println("Ingrese el nombre del libro: "+index);
                o.setNombre(sc.next());
                System.out.println("Ingrese el autor del libro: "+index);
                o.setAutor(sc.next());
                System.out.println("Ingrese el precio del libro: "+ index);
                o.setPrecio(sc.nextDouble());
                m[i][j]=o;
                index++;
            }
        }
        return m;
    }
    static public void MostrarLibroMasCaro(objMtrz[][]m){
        objMtrz Mayor= m[0][0];
        int x=0,y=0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (m[i][j].getPrecio()>Mayor.getPrecio()) {
                    Mayor = m[i][j];
                    x=i;
                    y=j;
                }
            }
        }
        System.out.println("El libro mas caro es: ");
        System.out.println(Mayor.getNombre()+"\n"+Mayor.getAutor()+"\n"+Mayor.getPrecio());
        System.out.println("fue encontrado en: ["+x+"]["+y+"]");
    }
    static public objMtrz[][] CrearMtrzPunto4(){
        objMtrz[][] m = new objMtrz[2][2];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                objMtrz o =new objMtrz();
                System.out.println("Ingrese la fila del asiento: "+index);
                o.setFila(sc.nextInt());
                System.out.println("Ingrese el precio del asiento: "+index);
                o.setPrecio(sc.nextDouble());
                m[i][j]=o;
                index++;
            }
        }
        return m;
    }
    static public void OrdenarMostrarMtrz4(objMtrz[][]m){
        for (int i = 0; i < m.length; i++) {
            for (int k = 0; k < m[i].length - 1; k++) {
                for (int j = 0; j < m[i].length - 1 - k; j++) {
                    if (m[i][j].getPrecio() > m[i][j + 1].getPrecio()) {
                        objMtrz temp = m[i][j];
                        m[i][j] = m[i][j + 1];
                        m[i][j + 1] = temp;
                    }
                }
            }
        }
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                 System.out.print("[" + m[i][j].getFila() + "," +
                             " $" + m[i][j].getPrecio() + "] ");
            }
            System.out.println();
        }
    }
    static public objMtrz[][] CrearMtrz5(){
        System.out.println("B=====D");
        objMtrz[][]m=new objMtrz[2][2];
        objMtrz[][]n=new objMtrz[2][2];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                objMtrz o = new objMtrz();
                System.out.println("Matriz nro 1");
                System.out.println("Ingrese el nombre del producto: "+index);
                o.setNombre(sc.next());
                System.out.println("Ingrese el precio del producto: "+index);
                o.setPrecio(sc.nextDouble());
                System.out.println("Ingrese el stock del producto: "+index);
                o.setCantidad(sc.nextInt());
                m[i][j]=o;
                index++;
            }
        }
        for (int i = 0; i < n.length; i++) {
            for (int j = 0; j < n[i].length; j++) {
                objMtrz o = new objMtrz();
                System.out.println("Matriz nro 2.");
                System.out.println("Ingrese el nombre del producto: "+index);
                o.setNombre(sc.next());
                System.out.println("Ingrese el precio del producto: "+index);
                o.setPrecio(sc.nextDouble());
                System.out.println("Ingrese el stock del producto: "+index);
                o.setCantidad(sc.nextInt());
                n[i][j]=o;
                index++;
            }
        }
        objMtrz[][] R = new objMtrz[2][2];
        int acum=0;
        for (int i = 0; i < n.length; i++) {
            for (int j = 0; j < n[i].length; j++) {
                if (m[i][j].getNombre()==n[i][j].getNombre() && m[i][j].getPrecio()==n[i][j].getPrecio()) {
                    acum = m[i][j].getCantidad() + n [i][j].getCantidad();
                    R[i][j].setCantidad(acum);
                }
                for (int p = 0; p <= R.length; p++) {
                    for (int o = 0; o < R[i].length; o++) {
                        if (R[p][o].getNombre() != null) {
                            R[p][o].setAutor(n[i][j].getAutor());
                            R[p][o].setNombre(n[i][j].getNombre());
                            R[p][o].setPrecio((double)n[i][j].getPrecio());
                        }
                    }
                }
            }
        } 
        return R;
    }
    static public objMtrz[][] CrearMtrz6(){
        objMtrz [][]m=new objMtrz[2][2];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                objMtrz o = new objMtrz();
                System.out.println("Ingrese el nombre del producto: "+index);
                o.setNombre(sc.next());
                System.out.println("Ingrese el precio del producto: "+index);
                o.setPrecio(sc.nextDouble());
                System.out.println("Esta disponible el producto?: "+index);
                System.out.println("true-false");
                o.setDispo(sc.nextBoolean());
                m[i][j]=o;
                index++;
            }
        }
        return m;
    }
    static public  objMtrz[][] MtrzFiltrada(objMtrz[][]m){
        objMtrz[][]n = new objMtrz[m.length][m.length];
        for (int i = 0; i < n.length; i++) {
            for (int j = 0; j < n[i].length; j++) {
                if (m[i][j].Dispo==true) {
                    n[i][j]=m[i][j];
                }
            }
        }
        return n;
    }
    static public void MostrarMtrzs6(objMtrz[][]m,objMtrz[][]n){
        objMtrz o= new objMtrz();
        System.out.println("Matriz sin filtrar:");
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.println(m[i][j].getNombre()+" ");
                System.out.println(m[i][j].getPrecio()+" ");
                System.out.println(m[i][j].isDispo()+" ");
            }
            System.out.println();
        }
        for (int k = 0; k < n.length; k++) {
            for (int l = 0; l < n[k].length; l++) {
                System.out.println(n[k][l].getNombre()+" ");
                System.out.println(n[k][l].getPrecio()+" ");
                System.out.println(n[k][l].isDispo()+" ");
            }
            System.out.println();
        }
    }
}
