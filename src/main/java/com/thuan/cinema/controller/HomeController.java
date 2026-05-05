package com.thuan.cinema.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.thuan.cinema.service.CinemaService;
import com.thuan.cinema.service.MovieService;
import com.thuan.cinema.service.PromoService;
import com.thuan.cinema.service.SeatService;

import lombok.RequiredArgsConstructor;

/**
 * Home Controller - Xử lý trang chính và điều hướng UI
 */
@Controller
@RequiredArgsConstructor
public class HomeController {

    private final MovieService movieService;
    private final CinemaService cinemaService;
    private final SeatService seatService;
    private final PromoService promoService;

    // --- HOME ---
    @GetMapping("/")
    public String index(Model model) {
        return "index";
    }

    // --- MOVIES ---
    @GetMapping("/movies/now-showing")
    public String nowShowing(Model model) {
        return "movies/now-showing";
    }

    @GetMapping("/movies/coming-soon")
    public String comingSoon(Model model) {
        return "movies/coming-soon";
    }

    @GetMapping("/movies/early-screening")
    public String earlyScreening(Model model) {
        return "movies/early-screening";
    }

    @GetMapping("/movies/movie-detail")
    public String movieDetail(Model model) {
        return "movies/movie-detail";
    }

    // --- BOOKING ---
    @GetMapping("/booking")
    public String bookingPage(Model model) {
        return "booking/booking-page";
    }

    @GetMapping("/booking/seat-selection")
    public String seatSelection(Model model) {
        return "booking/seat-selection";
    }

    @GetMapping("/booking/confirm")
    public String bookingConfirm(Model model) {
        return "booking/booking-confirm";
    }

    // --- SCHEDULE ---
    @GetMapping("/schedule")
    public String schedule(Model model) {
        return "schedule/schedule";
    }

    // --- AUTH ---
    @GetMapping("/auth/login")
    public String login(Model model) {
        return "auth/login";
    }

    @GetMapping("/auth/register")
    public String register(Model model) {
        return "auth/register";
    }

    // --- USER ---
    @GetMapping("/user/my-tickets")
    public String myTickets(Model model) {
        return "user/my-tickets";
    }

    // --- ADMIN ---
    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        return "admin/dashboard";
    }

    @GetMapping("/admin/counter-booking")
    public String adminCounterBooking(Model model) {
        return "admin/counter-booking";
    }

    @GetMapping("/admin/movies")
    public String adminMovies(Model model) {
        return "admin/movie-management";
    }

    @GetMapping("/admin/screenings")
    public String adminScreenings(Model model) {
        return "admin/screening-management";
    }

    @GetMapping("/admin/categories")
    public String adminCategories(Model model) {
        return "admin/category-management";
    }

    @GetMapping("/admin/tickets")
    public String adminTickets(Model model) {
        return "admin/ticket-management";
    }

    @GetMapping("/admin/users")
    public String adminUsers(Model model) {
        return "admin/user-management";
    }

    @GetMapping("/admin/promos")
    public String adminPromos(Model model) {
        return "admin/promo-management";
    }
}

