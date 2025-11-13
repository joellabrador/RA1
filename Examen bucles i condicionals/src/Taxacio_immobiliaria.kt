import java.util.*

/*
Taxació Immobiliaria

El mercat immobiliari a la ciutat de Barcelona s'ha tornat boig, i per això, la nostra amiga Mika Soplon propietària de la coneguda agència immobiliària líder del moment, ens demana ajuda per fer les taxacions dels immobles que té en cartera. Com que els preus són molt canviants, per a cada nova taxació cal introduïr els preus actualitzats. El que no canvia és la seva manera de taxar els pisos. A continuació es detalla aquesta manera de taxar-los:

Hi ha un preu de partida depenent de si és obra nova o bé és un habitatge usat.
Per cada habitació que tingui l’habitatge, s’afegiran un preu fix per habitació.
Si té la cuina o el bany reformats, el pis es revaloritza segons el preu de la reforma, però si els té tots dos s’incrementa 3 vegades el preu de la reforma. Aquestes reformes només són possibles en els habitatges usats.
Si té ascensor la valoració s’incrementa també segons el preu de l'ascensor, però aquest increment mai s’aplica si és un baix (planta 0) i s’incrementa només la meitat si és un primer o un segon pis.
Si l'habitatge cal pintar-lo, es decrementa el preu en un percentatge de pintura i si està moblat s’incrementa el preu en un altre percentatge de mobles.
Entrada
La primera línia conté diferents valors separats per un espai indicant:

Preu base d'habitatge nou (enter)
Preu base d'habitatge de segona mà (enter)
Preu per habitació (enter)
Preu de reforma (enter)
Preu de l'ascensor (enter)
Percentatge de pintura (decimal)
Percentatge de mobles (decimal)
A partir de la segona línia hi han els diferents immobles amb els següents valors separats per un espai:

N o S indicant si l'habitatge és nou o de segona mà respectivament (caràcter)
Nombre d'habitacions (enter)
Si té la cuina reformada o no (S / N) (caràcter)
Si té el bany reformat o no (S / N) (caràcter)
Si té ascensor o no en té (S / N) (caràcter)
Altura del pis (enter)
Cal pintar? (S / N) (caràcter)
Està moblat? (S / N) (caràcter)
Sortida
Per cada cas cal indicar quina és la taxació de l'immoble.
 */

/*
Agafo els preu de cada cosa, despres declaro les variables que haure d'agafar a cada iteracio i itero mentres m'entrin inputs. A cada iteracio
comprovo cada input que m'arriba i li asigno el valor corresponent a cada variable i inicialitzo preuTotal a 0.
Despres d'agafar les variables comprovo si el pis es nou, si es nou sumo al preuTotal el preuBaseHabitatgeNou, si es de segona ma li sumo el
preuBaseHabitatgeSegonaMa i comprovo si te la cuina o el bany reformats, si te els dos li sumo a preuTotal el preuReforma multiplicat per 3
si no comprovo si te una de les dues coses reformada i sumo al preuTotal el preuReforma.

Tant si es nou com si es de segona ma despres comprovo si el pis esta mes alt que la planta baixa, si ho esta comprovo si esta mes baix que la tercera
planta si ho esta li sumo al preuTotal la meitat del preuAscensor, si no li sumo a preuTotal el preuAscensor. Despres comprovo si cal pintar el pis,
si cal pintar multiplico el preu total per 1 - percentatgePintura/100 i si esta moblat multiplico el preuTotal per 1 + percentatgeMobles/100.
Despres trec preuTotal per pantalla si he hagut de multiplicarlo per un nombre decimal i si no trec preuTotal pasat a int per pantalla amb un punt
i dos zeros despres perque es la millor idea que he tingut per poder imitar la limitació de decimals dins del print ja que no sabia escriure-la tot i que
se que existeix.
 */
fun main() {
    val scan : Scanner = Scanner(System.`in`).useLocale(Locale.UK)
    var preuBaseHabitatgeNou: Int = scan.nextInt()
    var preuBaseHabitatgeSegonaMa: Int = scan.nextInt()
    var preuPerHabitacio: Int = scan.nextInt()
    var preuReforma:Int = scan.nextInt()
    var preuAscensor:Int = scan.nextInt()
    var percentatgePintura: Float = scan.nextFloat()
    var percentatgeMobles: Float = scan.nextFloat()

    var nou : Boolean
    var nombreHabitacions: Int
    var cuinaReformada: Boolean
    var banyReformat: Boolean
    var ascensor : Boolean
    var alturaPis : Int
    var calPintar : Boolean
    var moblat : Boolean

    var preuTotal: Float

    while(scan.hasNext()){
        nou = scan.next() == "N"
        nombreHabitacions = scan.nextInt()
        cuinaReformada = scan.next() == "S"
        banyReformat = scan.next() == "S"
        ascensor = scan.next() == "S"
        alturaPis = scan.nextInt()
        calPintar = scan.next() == "S"
        moblat = scan.next() == "S"
        preuTotal = 0.0F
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
        if (calPintar || moblat){
            println(preuTotal)
        }
        else println("${preuTotal.toInt()}.00")
    }
}