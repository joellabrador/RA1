

/*
La Fòrmula d'Euler

Diu la llegenda que Euler de petit va poder sumar molt fàcilment tots els números del 0 al 100 perquè va donar-se compte que 0+100 = 100, 1+99 = 100, 2+98 = 100, etc. D’aquí neix la fórmula d’Euler

nota: Euler té 32109382190381290 fórmules diferents i totes es diuen fórmula d'Euler

Entrada
La primera línia indica els casos de prova a considerar. Cada cas de prova compta amb un nombre N
, que sempre ha de ser parell, i després N
 nombres enters.

Sortida
Per a cada cas, en una línia, digues la suma dels nombres oposats per grandària. És a dir, la suma del més petit amb el més gran, la suma del segon més petit amb el segón més gran, la suma del tercer més petit amb el tercer més gran, etc, fins que els hagis dit tots. Hauràs de dir sempre N/2
 nombres
 */

/*
Agafo el nombre de casos i l'itero en un for, dins del for agafo el tamany del vector que haure de crear i el declaro amb aquest tamany i itero per omplir les seves posicions, despres
declaro un iterator a 0 y un boolea a false i itero amb un while el vector, el while te com a condicio de sortida que equals sigui true o que iterator sigui igual que size,
dins del while comprovo que iterator sigui diferent de size -1 ja que a size -1 si no fes aquesta comprovacio intentaria comprovar la posicio del vector a size -1 i a size
i em donaria l'error out of bounds perque estaria intentant comprovar una posicio del vector que no existeix, si l'iterador no es size -1 comprovo si la posicio marcada per la iterador i la
seguent sont iguals, si ho son poso equals a true i surto del bucle perque la condicio d'entrada al bucle deixa de cumplirse, despres del while trec SI per pantalla si equals es true
i trec NO si es false
 */
fun main() {
    //inicializo el scanner
    val scan: Scanner = Scanner(System.`in`)
    var
    var nombresOrdenats : Array<Int> = Array<Int> (size) {0}
    var nombre = scan.n
}