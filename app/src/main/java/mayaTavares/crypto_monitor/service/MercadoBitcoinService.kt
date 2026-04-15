package mayaTavares.crypto_monitor.service

import mayaTavares.crypto_monitor.model.TickerResponse

interface MercadoBitcoinService {
    @GET("api/BTC/ticker/")
    suspend fun getTicker(): Response<TickerResponse>
}