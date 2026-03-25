package org.birdper.whatnext.domain.model

sealed interface DataError {
//    data object Unauthorized : DomainError

    data object NoNetwork : DataError

    // Лимиты API (402, 429)
    data object TooManyRequests : DataError

    // Проблемы на нашей стороне (401, 5xx) - юзер ничего не может сделать
    data object ServerUnavailable : DataError

    data object Unknown : DataError
}