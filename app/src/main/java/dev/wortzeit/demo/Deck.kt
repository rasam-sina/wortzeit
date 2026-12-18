package dev.wortzeit.demo

data class Card(
    val id: String,
    val topic: String,
    val german: String,
    val english: String,
    val forms: String,
    val example: String,
    val translation: String,
    val verb: Boolean
)

private const val CAFE = "At the café"
private const val TOWN = "Around town"

// Keep IDs stable when editing the wording so saved progress stays with each card.
val deck: List<Card> = listOf(
    Card(
        "kaffee", CAFE, "der Kaffee", "coffee", "die Kaffees",
        "Der Kaffee duftet gut.", "The coffee smells great.", verb = false
    ),
    Card(
        "bestellen", CAFE, "bestellen", "to order", "bestellt · bestellte · hat bestellt",
        "Mia bestellt einen Tee.", "Mia orders a tea.", verb = true
    ),
    Card(
        "rechnung", CAFE, "die Rechnung", "bill", "die Rechnungen",
        "Die Rechnung, bitte!", "The bill, please!", verb = false
    ),
    Card(
        "bezahlen", CAFE, "bezahlen", "to pay", "bezahlt · bezahlte · hat bezahlt",
        "Kann ich mit Karte bezahlen?", "Can I pay by card?", verb = true
    ),
    Card(
        "tasse", CAFE, "die Tasse", "cup", "die Tassen",
        "Meine Tasse ist noch warm.", "My cup is still warm.", verb = false
    ),
    Card(
        "trinken", CAFE, "trinken", "to drink", "trinkt · trank · hat getrunken",
        "Was trinkst du heute?", "What are you drinking today?", verb = true
    ),
    Card(
        "kuchen", CAFE, "der Kuchen", "cake", "die Kuchen",
        "Der Kuchen ist noch im Ofen.", "The cake is still in the oven.", verb = false
    ),
    Card(
        "empfehlen", CAFE, "empfehlen", "to recommend", "empfiehlt · empfahl · hat empfohlen",
        "Was empfehlen Sie?", "What do you recommend?", verb = true
    ),
    Card(
        "tisch", CAFE, "der Tisch", "table", "die Tische",
        "Ist der Tisch am Fenster frei?", "Is the table by the window free?", verb = false
    ),
    Card(
        "reservieren", CAFE, "reservieren", "to reserve", "reserviert · reservierte · hat reserviert",
        "Ich habe für zwei reserviert.", "I reserved a table for two.", verb = true
    ),
    Card(
        "glas", CAFE, "das Glas", "glass", "die Gläser",
        "Ein Glas Wasser, bitte.", "A glass of water, please.", verb = false
    ),
    Card(
        "teilen", CAFE, "teilen", "to share", "teilt · teilte · hat geteilt",
        "Teilen wir uns ein Stück?", "Shall we share a slice?", verb = true
    ),
    Card(
        "bahnhof", TOWN, "der Bahnhof", "train station", "die Bahnhöfe",
        "Wie komme ich zum Bahnhof?", "How do I get to the train station?", verb = false
    ),
    Card(
        "abbiegen", TOWN, "abbiegen", "to turn", "biegt ab · bog ab · ist abgebogen",
        "Wir biegen hier links ab.", "We turn left here.", verb = true
    ),
    Card(
        "ampel", TOWN, "die Ampel", "traffic light", "die Ampeln",
        "Die Ampel wird grün.", "The traffic light turns green.", verb = false
    ),
    Card(
        "warten", TOWN, "warten", "to wait", "wartet · wartete · hat gewartet",
        "Ich warte vor der Bäckerei.", "I'm waiting outside the bakery.", verb = true
    ),
    Card(
        "bruecke", TOWN, "die Brücke", "bridge", "die Brücken",
        "Hinter der Brücke liegt der Markt.", "The market is just past the bridge.", verb = false
    ),
    Card(
        "ueberqueren", TOWN, "überqueren", "to cross", "überquert · überquerte · hat überquert",
        "Hier überqueren wir die Straße.", "We cross the street here.", verb = true
    ),
    Card(
        "park", TOWN, "der Park", "park", "die Parks",
        "Im Park blühen die Rosen.", "The roses are blooming in the park.", verb = false
    ),
    Card(
        "einsteigen", TOWN, "einsteigen", "to get on", "steigt ein · stieg ein · ist eingestiegen",
        "Bitte steigen Sie vorne ein.", "Please get on at the front.", verb = true
    ),
    Card(
        "haltestelle", TOWN, "die Haltestelle", "bus stop", "die Haltestellen",
        "Wo ist die nächste Haltestelle?", "Where is the next bus stop?", verb = false
    ),
    Card(
        "umsteigen", TOWN, "umsteigen", "to change trains", "steigt um · stieg um · ist umgestiegen",
        "In Köln müssen wir umsteigen.", "We have to change trains in Cologne.", verb = true
    ),
    Card(
        "museum", TOWN, "das Museum", "museum", "die Museen",
        "Das Museum öffnet um zehn.", "The museum opens at ten.", verb = false
    ),
    Card(
        "besuchen", TOWN, "besuchen", "to visit", "besucht · besuchte · hat besucht",
        "Wir besuchen heute das Schloss.", "We're visiting the castle today.", verb = true
    )
)
