package com.example.sportbookingkmp

import com.example.sportbookingkmp.data.FakeHomeDashboardRepository
import com.example.sportbookingkmp.domain.GetHomeDashboardUseCase
import com.example.sportbookingkmp.presentation.home.HomeViewModel
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class ComposeAppCommonTest {

    @Test
    fun homeDashboardUseCase_returnsSampleData() {
        val dashboard = GetHomeDashboardUseCase(FakeHomeDashboardRepository()).invoke()

        assertEquals("SportBooking Hub", dashboard.title)
        assertEquals(4, dashboard.metrics.size)
        assertEquals(3, dashboard.upcomingBookings.size)
        assertEquals(3, dashboard.featuredCourts.size)
    }

    @Test
    fun homeViewModel_startsWithLoadedDashboard() {
        val viewModel = HomeViewModel(GetHomeDashboardUseCase(FakeHomeDashboardRepository()))

        assertEquals(false, viewModel.uiState.isLoading)
        assertNotNull(viewModel.uiState.dashboard)
        assertEquals("Quản lý đặt sân, doanh thu và tình trạng hoạt động trong một màn hình", viewModel.uiState.dashboard?.subtitle)
    }
}