package com.smhrd.boot.controller;

import com.smhrd.boot.entity.Movie;
import com.smhrd.boot.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

// 응답 결과가 html(화면)인 메서드 작성
@Controller
@RequiredArgsConstructor //final 키워드를 가지고 있는 객체의 생성자를 어쩌구 하는 기능
public class ViewController {

    private final MovieService service;

    //movies.html 을 응답하는 메서드(첫페이지 -> [Get]localhost:8089)
    @GetMapping("/")
    public String moviesPage(Model model){
        List<Movie> list = service.getMovieList();
        model.addAttribute("movieList", list);
        //Thymeleaf : templates 경로를 resources/templates 설정해줌
        return "movies";
    }
}
