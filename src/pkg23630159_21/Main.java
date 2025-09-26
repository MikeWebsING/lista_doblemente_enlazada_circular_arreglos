/*
 * Proyecto: Implementación de Lista Doblemente Enlazada Circular con Arreglos
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que demuestra la implementación de una Lista Doblemente Enlazada Circular utilizando un arreglo estático.
 */
package pkg23630159_21;

import java.util.Scanner;

public class Main {

    static Scanner num = new Scanner(System.in);
    static Scanner cad = new Scanner(System.in);
    static Herramienta[] herramientas = new Herramienta[4];
    static int Contador = 0;

    public static Herramienta Buscar(String N) {
        for (int i = 0; i < Contador; i++) {
            if (herramientas[i] != null && herramientas[i].getNombre().equals(N)) {
                return herramientas[i];
            }
        }
        return null;
    }

    public static void Insertar(Herramienta x) {
        if (Contador == 0) {
            herramientas[Contador] = x;
            herramientas[Contador].setIzquierda(x);
            herramientas[Contador].setDerecha(x);
            Contador++;
        } else {
            System.out.println("Referencia:");
            String N = cad.nextLine();
            Herramienta ER = Buscar(N);
            if (ER == null) {
                System.out.println("La referencia no existe");
            } else {
                System.out.println("[1] Insertar por la izquierda [2] Insertar por la derecha");
                int Opcion = num.nextInt();

                if (Opcion == 1) {
                    if (ER == herramientas[0]) {
                        if (Contador < herramientas.length) {
                            herramientas[Contador] = x;
                            Herramienta ultimo = herramientas[Contador - 1];
                            x.setIzquierda(ultimo);
                            x.setDerecha(herramientas[0]);
                            ultimo.setDerecha(x);
                            herramientas[0].setIzquierda(x);
                            Contador++;
                        } else {
                            System.out.println("Lista vacia");
                        }
                    } else {
                        if (Contador < herramientas.length) {
                            int Indice = BuscaIndice(ER);
                            for (int i = Contador; i > Indice; i--) {
                                herramientas[i] = herramientas[i - 1];
                            }
                            herramientas[Indice] = x;
                            Herramienta I = herramientas[Indice - 1];
                            Herramienta D = herramientas[Indice + 1];
                            x.setIzquierda(I);
                            x.setDerecha(D);
                            I.setDerecha(x);
                            D.setIzquierda(x);
                            Contador++;
                        } else {
                            System.out.println("Lista vacia");
                        }
                    }
                } else if (Opcion == 2) {
                    if (Contador < herramientas.length) {
                        herramientas[Contador] = x;
                        Herramienta ultimo = herramientas[Contador - 1];
                        x.setIzquierda(ultimo);
                        x.setDerecha(herramientas[0]);
                        ultimo.setDerecha(x);
                        herramientas[0].setIzquierda(x);
                        Contador++;
                    } else {
                        System.out.println("Lista vacia");
                    }
                }
            }
        }
    }

    public static void Eliminar() {
        if (Contador == 0) {
            System.out.println("Lista vacía, no se puede eliminar.");
        } else if (Contador == 1) {
            herramientas[0] = null;
            Contador = 0;
            System.out.println("Elemento eliminado, la lista está vacía ahora.");
        } else {
            System.out.println("Referencia a eliminar:");
            String N = cad.nextLine();
            Herramienta ER = Buscar(N);
            if (ER == null) {
                System.out.println("La referencia no existe.");
            } else {
                System.out.println("[1] Eliminar a la izquierda [2] Eliminar a la derecha");
                int opcion = num.nextInt();
                if (opcion == 1) {
                    EliminarPI(ER);
                } else if (opcion == 2) {
                    EliminarPD(ER);
                }
            }
        }
    }

    public static void EliminarPI(Herramienta ER) {
    int Indice = BuscaIndice(ER);
    int IndiceAE;
    if (Indice == 0) {
        IndiceAE = Contador - 1;
    } else {
        IndiceAE = Indice - 1;
    }
    Herramienta HE = herramientas[IndiceAE];

    if (HE != null) {
        HE.getIzquierda().setDerecha(HE.getDerecha());
        HE.getDerecha().setIzquierda(HE.getIzquierda());
        herramientas[IndiceAE] = null;
        Contador--;
        System.out.println("Elemento a la izquierda eliminado.");
    }
}

    public static void EliminarPD(Herramienta ER) {
    int Indice = BuscaIndice(ER);
    int IndiceAE;
    if (Indice == Contador - 1) {
        IndiceAE = 0;
    } else {
        IndiceAE = Indice + 1;
    }
    Herramienta HE = herramientas[IndiceAE];

    if (HE != null) {
        HE.getIzquierda().setDerecha(HE.getDerecha());
        HE.getDerecha().setIzquierda(HE.getIzquierda());
        herramientas[IndiceAE] = null;
        Contador--;
        System.out.println("Elemento a la derecha eliminado.");
    }
}

    public static void Recorrer() {
        if (Contador == 0) {
            System.out.println("Lista vacía");
        } else {
            System.out.println("Referencia:");
            String N = cad.nextLine();
            Herramienta referencia = Buscar(N);
            if (referencia == null) {
                System.out.println("La referencia no existe");
            } else {
                System.out.println("[1] Recorrer desde el inicio  [2] Recorrer desde el final");
                int Opcion = num.nextInt();
                System.out.println("codigo \tNombre \tExis. \tPrecio \tEspec ");
                Herramienta lugar = referencia;
                if (Opcion == 1) {
                    do {
                        Imprime(lugar);
                        lugar = lugar.getDerecha();
                    } while (lugar != referencia);
                } else if (Opcion == 2) {
                    do {
                        Imprime(lugar);
                        lugar = lugar.getIzquierda();
                    } while (lugar != referencia);
                } else {
                    System.out.println("Opción no válida.");
                }
            }
        }
    }

    private static void Imprime(Herramienta herramienta) {
        if (herramienta != null) {
            System.out.print(herramienta.getCodigo() + "\t");
            System.out.print(herramienta.getNombre() + "\t");
            System.out.print(herramienta.getExistencia() + "\t");
            System.out.print(herramienta.getPrecio() + "\t");
            System.out.println(herramienta.getEspecificacion() + "\t");
        }
    }

   public static int BuscaIndice(Herramienta herramienta) {
        for (int i = 0; i < Contador; i++) {
            if (herramientas[i] != null && herramientas[i].equals(herramienta)) {
                return i;
            }
        }
        return -1; 
    }

    public static void main(String[] args) {
        int op = 0;
        while (op != 4) {
            System.out.println(" **** M  E  N  U ****  ");
            System.out.println("1. Insertar");
            System.out.println("2. Eliminar");
            System.out.println("3. Recorrer");
            System.out.println("4. Terminar");
            op = num.nextInt();
            switch (op) {
                case 1:
                    System.out.println("Insertar");
                    Herramienta x = new Herramienta();
                    System.out.println("Codigo");
                    x.setCodigo(num.nextInt());
                    System.out.println("Nombre");
                    x.setNombre(cad.nextLine());
                    System.out.println("Cantidad");
                    x.setExistencia(num.nextInt());
                    System.out.println("Precio");
                    x.setPrecio(num.nextFloat());
                    System.out.println("Especificacion");
                    x.setEspecificacion(cad.nextLine());
                    Insertar(x);
                    break;
                case 2:
                    System.out.println("Eliminar");
                    Eliminar();
                    break;
                case 3:
                    System.out.println("Recorrer");
                    Recorrer();
                    break;
                case 4:
                    System.out.println("Terminar");
                    break;
            }
        }
    }
}
