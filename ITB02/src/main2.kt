import java.util.*

/*
Murcielago

Murcielago es una de les poques paraules que tenen totes les vocals. saps alguna més?

Entrada
L'entrada es una sola paraula, escrita només en lletres minúscules de l'alfabet anglés. Sense accents.

Sortida
El programa escriurà “TOTES” si durant la frase han aparegut totes les vocals, i “FALTEN” si falta alguna vocal.
 */

fun main() {
    val scan: Scanner = Scanner(System.`in`)
    //nombre de casos
    var nbrCases: Int = scan.nextInt()
    scan.nextLine()
    for (i in 1..nbrCases) {
        //la primera paraula
        var firstWord: String = scan.nextLine()
        //la segona paraula
        var secondWord: String = scan.nextLine()
        var equalPositions: Int
        var differentPositions: Int
        var lengthFirstWord: Int = firstWord.length
        var lengthSecondWord: Int = secondWord.length
        //variable booleana que sera true si first es mes gran que second y false en cas contrari
        var first: Boolean
        //variable booleana que sera true si es pot saber sense iterar les dos paraules el que s'ha de treure per pantalla perque la paraula mes gran es mes del doble + 1 de gran que la petita
        //de manera que no cal comparar perque les posicions que quedaran per comparar > les posicions que es poden comparar
        var travieso: Boolean = false
        if (lengthFirstWord < lengthSecondWord) {
            first = false
        } else first = true
        if (first) {
            if (lengthSecondWord * 2 + 1 <= lengthFirstWord) travieso = true
        } else if (lengthFirstWord * 2 + 1 <= lengthSecondWord) travieso = true
        var length: Int
        if (first) {
            length = lengthFirstWord
            differentPositions = lengthFirstWord - lengthSecondWord
        } else {
            length = lengthSecondWord
            differentPositions = lengthSecondWord - lengthFirstWord
        }
        equalPositions = 0
        if (!travieso) {
            for (j in 0 until length) {
                if (firstWord[j] == secondWord[j]) ++equalPositions
                else ++differentPositions
            }
        }
        if (equalPositions >= differentPositions) println("GRACIES WEBCASTELLER")
        else println("WEBCASTELLER ESTA TRAVIESO HOY")
    }
}