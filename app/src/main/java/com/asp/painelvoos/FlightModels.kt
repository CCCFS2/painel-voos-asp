package com.asp.painelvoos

enum class AirportCode(val label: String, val source: String) {
    SJP("SJP - Rio Preto", "SIV Socicam / ASP"),
    CGH("CGH - Congonhas", "Aena Brasil"),
    GRU("GRU - Guarulhos", "GRU Airport"),
    ASP("Rede ASP", "Aeroportos Paulistas")
}

enum class BoardMode(val title: String, val colPlace: String) {
    DEPARTURES("PARTIDAS", "DESTINO"),
    ARRIVALS("CHEGADAS", "ORIGEM")
}

data class FlightItem(
    val flightNo: String,
    val airline: String,
    val airport: AirportCode,
    val mode: BoardMode,
    val place: String,
    val time: String,
    val gate: String,
    val status: String
)

object FlightRepository {
    fun sampleFlights(): List<FlightItem> = listOf(
        FlightItem("3475", "LATAM", AirportCode.SJP, BoardMode.DEPARTURES, "SAO PAULO - CONGONHAS", "08:55", "1", "CONFIRMADO"),
        FlightItem("4571", "LATAM", AirportCode.SJP, BoardMode.DEPARTURES, "BRASILIA", "10:25", "-", "PREVISTO"),
        FlightItem("4111", "AZUL", AirportCode.SJP, BoardMode.DEPARTURES, "SAO PAULO - CAMPINAS", "10:40", "2", "DESPACHO ABERTO"),
        FlightItem("1369", "GOL", AirportCode.SJP, BoardMode.DEPARTURES, "SAO PAULO - CONGONHAS", "12:15", "-", "PREVISTO"),
        FlightItem("4140", "AZUL", AirportCode.SJP, BoardMode.DEPARTURES, "SAO PAULO - CAMPINAS", "16:00", "-", "PREVISTO"),
        FlightItem("3474", "LATAM", AirportCode.SJP, BoardMode.ARRIVALS, "SAO PAULO - CONGONHAS", "08:10", "1", "POUSOU"),
        FlightItem("3476", "LATAM", AirportCode.CGH, BoardMode.DEPARTURES, "SAO JOSE DO RIO PRETO", "07:20", "04", "EMBARQUE"),
        FlightItem("3475", "LATAM", AirportCode.CGH, BoardMode.ARRIVALS, "SAO JOSE DO RIO PRETO", "09:50", "03", "NO HORARIO"),
        FlightItem("1810", "GOL", AirportCode.GRU, BoardMode.DEPARTURES, "RIO DE JANEIRO - GALEAO", "11:15", "214", "PREVISTO")
    )
}
