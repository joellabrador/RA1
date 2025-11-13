import java.util.*

fun main() {
    val scan : Scanner = Scanner(System.`in`).useLocale(Locale.UK)
    var preuBaseHabitatgeNou: Int = scan.nextInt()
    var preuBaseHabitatgeSegonaMa: Int = scan.nextInt()
    var preuPerHabitacio: Int = scan.nextInt()
    var preuReforma:Int = scan.nextInt()
    var preuAscensor:Int = scan.nextInt()
    var percentatgePintura: Double = scan.nextDouble()
    var percentatgeMobles: Double = scan.nextDouble()

    var nou : Boolean
    var nombreHabitacions: Int
    var cuinaReformada: Boolean
    var banyReformat: Boolean
    var ascensor : Boolean
    var alturaPis : Int
    var calPintar : Boolean
    var moblat : Boolean

    var preuTotal: Double

    while(scan.hasNext()){
        nou = scan.next() == "N"
        nombreHabitacions = scan.nextInt()
        cuinaReformada = scan.next() == "S"
        banyReformat = scan.next() == "S"
        ascensor = scan.next() == "S"
        alturaPis = scan.nextInt()
        calPintar = scan.next() == "S"
        moblat = scan.next() == "S"
        preuTotal = 0.00
        if (nou) preuTotal += preuBaseHabitatgeNou
        else {
            preuTotal += preuBaseHabitatgeSegonaMa
            if (cuinaReformada && banyReformat) preuTotal = preuTotal + preuReforma * 3
            else if (cuinaReformada || banyReformat) preuTotal += preuReforma
        }
        preuTotal = preuTotal + (preuPerHabitacio * nombreHabitacions)
        if (alturaPis > 0){
            if (alturaPis < 3 && ascensor) preuTotal += preuAscensor/2
            else preuTotal += preuAscensor
        }
        if (calPintar) preuTotal *= (1 - (percentatgePintura/100))
        if (moblat) preuTotal *= (1 + (percentatgeMobles/100))
        println(preuTotal)
    }
}