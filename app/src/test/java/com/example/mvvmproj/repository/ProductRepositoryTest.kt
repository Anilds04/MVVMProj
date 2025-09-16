package com.example.mvvmproj.repository

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.mvvmproj.api.ProductsAPI
import com.example.mvvmproj.models.ProductListItem
import com.example.mvvmproj.utils.NetworkResult

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain

import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.MockitoAnnotations
import retrofit2.Response
import kotlin.math.truncate

class ProductRepositoryTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    val testDispatcher = StandardTestDispatcher()

    @Mock
    lateinit var productsAPI: ProductsAPI

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
    }

    @Test
    fun testGetProducts_EmptyList() = runTest {
        Mockito.`when`(productsAPI.getProducts()).thenReturn(Response.success(emptyList()))
        val sut = ProductRepository(productsAPI)

        testDispatcher.scheduler.advanceUntilIdle()

        val result = sut.getProducts()

        Assert.assertEquals(true, result is NetworkResult.Success)
        Assert.assertEquals(0, result.data?.size)

    }

    @Test
    fun testGetProducts_expectedProductList() = runTest {

        val products = listOf(
            ProductListItem("", "", 1, "", 0.0, "first"),
            ProductListItem("", "", 1, "", 0.0, "second")
        )

        Mockito.`when`(productsAPI.getProducts()).thenReturn(Response.success(products))
        val sut = ProductRepository(productsAPI)

        testDispatcher.scheduler.advanceUntilIdle()

        val result = sut.getProducts()

        Assert.assertEquals(true, result is NetworkResult.Success)
        Assert.assertEquals(2, result.data?.size)
        Assert.assertEquals("first",products[0].title )

    }


    @After
    fun tearDown() {

    }

}