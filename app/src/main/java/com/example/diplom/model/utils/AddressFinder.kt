package com.example.diplom.model.utils

import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.search.Response
import com.yandex.mapkit.search.SearchFactory
import com.yandex.mapkit.search.SearchManagerType
import com.yandex.mapkit.search.SearchOptions
import com.yandex.mapkit.search.Session
import com.yandex.mapkit.search.ToponymObjectMetadata

object AddressFinder {

    fun findAddressByCoordinates(
        latitude: Double,
        longitude: Double,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        val searchManager = SearchFactory.getInstance().createSearchManager(SearchManagerType.ONLINE)
        val point = Point(latitude, longitude)
        val searchErrorResponse = "$latitude : $longitude"

        searchManager.submit(
            point,
            16,  // Zoom level (optional)
            SearchOptions(),
            object : Session.SearchListener {
                override fun onSearchResponse(response: Response) {
                    val address = response.collection.children
                        .firstOrNull()
                        ?.obj
                        ?.metadataContainer
                        ?.getItem(ToponymObjectMetadata::class.java)
                        ?.address
                        ?.formattedAddress

                    if (address != null) {
                        onSuccess(address)
                    } else {
                        onError(searchErrorResponse)
                    }
                }

                override fun onSearchError(p0: com.yandex.runtime.Error) {
                    onError(searchErrorResponse)
                }
            }
        )
    }
}