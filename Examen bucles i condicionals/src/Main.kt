import java.util.*

/*
Codi de Barres

Passejant per qualsevol botiga, pots veure infinitat de productes. Tots ells tenen associat un codi de barres que ajuda a identificar-los (UPC: Codi de Producte Universal) , que estalvia temps i errors. Un UPC és un número de 12 dígits que codifica la informació del producte com el fabricant, tipus de producte, pes i altres dades. L'últim dígit en aquest número és el dígit de control. Aquest dígit addicional ajuda a verificar que un codi no tingui un sol dígit malament, o números transposats (ex. 34 -> 43). La nostra tasca serà calcular el dígit de control que falta per a una llista d’UPCs. L’algorisme de generació del dígit de control és:

Sumar tots els dígits de les posicons senars (dígits de posicions 1, 3, 5, 7, 9 i 11)
Multiplicar por 3.
Sumar tots els dígits de les posicions parell (dígits de posicions 2, 4, 6, 8 i 10).
Sumar els resultats dels passos 3 i 2
Determinar quin número entre 0 i 9 s’ha de sumar al resultat de l’etapa 4 per tal que el número resultat sigui múltiple de 10
Entrada
La primera línia correspondrà al número de casos a gestionar, i serà un enter positiu < 1000 La resta de línies consistiran en una sèrie d’11 dígits cadascuna, separades per un espai. Correspondran als 11 primers dígits un UPC.

Sortida
Per cada cas de prova caldrà escriure el UPC complet, incorporant el dígit de control, separat per un espai.
 */

/*
Agafo el nombre de casos que m'arribaran, declaro les variables sumaParell on guardare les operacions que fare amb les posicions parells del codi
que m'arribara, sumaSenar on guardare les operacions que fare amb les posicions senars del codi que m'arribara, nombre que sera la variable que fare
servir per guardar els nombres que m'arriben, sumaTotal on guardare la suma de sumaParell i sumaSenar i ultimDigitUPC on guardare l'ultim digit del
codi un cop el calculi.

Itero en un for el nombre de casos, poso sumaParell i sumaSenar a 0 i itero 11 vegades en un for perque m'arribaran 11 nombres del codi,
a cada iteracio agafo el nombre que m'arriba i aprofito l'iterador del for per saber si esta a una posicio parell o senar ja que m'arriben els
nombres en ordre, si esta en una posicio parell el sumo a sumaParell, si esta en una posicio senar el sumo a sumaSenar, despres trec el nombre per pantalla
amb un espai. Al acabar d'iterar aquest for multiplico sumaSenar per 3 i calculo sumaTotal sumant sumaParell amb sumaSenar. Finalment calculo l'ultim
digit del codi, per calcularlo calculo 10 menys el modul de suma total per saber que hauria de sumar a sumaTotal perque fos multiple de 10, si sumaTotal
ja fos multiple de 10, aquest calcul em donaria 10, per evitar aquest problema li faig el modul a la operacio, d'aquesta manera si sumaTotal ja fos
multiple de 10 el modul convertiria el 10 en un 0 i l'ultim digit seria correcte. Despres de calcular l'ultim digit el trec per pantalla.
 */
fun main() {
    val scan: Scanner = Scanner(System.`in`)
    var nombreCasos: Int = scan.nextInt()
    var sumaParell: Int
    var sumaSenar: Int
    var nombre: Int
    var sumaTotal: Int
    var ultimDigitUPC: Int
    for (i in 1..nombreCasos) {
        sumaParell = 0
        sumaSenar = 0
        for (j in 1..11) {
            nombre = scan.nextInt()
            if (j % 2 == 0) sumaParell += nombre
            else sumaSenar += nombre
            print("$nombre ")
        }
        sumaSenar = sumaSenar * 3
        sumaTotal = sumaParell + sumaSenar
        ultimDigitUPC = (10 - sumaTotal % 10) % 10
        println(ultimDigitUPC)
    }
}