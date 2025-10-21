package com.example.domain.resourse

/**
 * This class is used to indicate the download status of an external resource.
 */
sealed class Resource<out T> {
    /**
     * The object is used to indicate the loading process.
     */
    data object Loading : Resource<Nothing>()

    /**
     * The class is used when the resource is loaded successfully.
     * @param data - Returned data, ready for use
     */
    data class Success<out T>(val data: T) : Resource<T>()

    /**
     * The class used when throwing an error during loading.
     * @param exception - the returned exception
     */
    data class Error<out T>(val exception: Exception) : Resource<T>()
}