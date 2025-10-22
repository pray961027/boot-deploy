package com.smhrd.boot.service;

import com.smhrd.boot.entity.Movie;
import com.smhrd.boot.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// 2번
// Controller에서 받은 파라미터를 가공한 후에 repository로 넘기는 역할
@Service
public class MovieService {

    // 5번
    // 영화 추가
    public Movie addMovie(Movie movie){
        // 수정
        // 최종 파라미터(movie)를 repository로 넘기기
        Movie result = repo.save(movie); //save(레파지토리로 다루는 클래스 형태의 객체)
        return result;
    }

    // 4번
    //final(상수) 선언 -> 무조건 초기값이 있어야하며, 값이 바뀌지 않도록 선언
    //@Autowired:필드주입방식(초기화x)
    //생성자 주입 방식 : 1. 직접 생성자를 정의 / 2. lombok 활용
    private final MovieRepository repo;
    // 1. 직접 생성자를 정의
    public MovieService(MovieRepository repo){
        this.repo = repo;
    }

    public List<Movie> getMovieList() {
        List<Movie> list = repo.findAll();
        return list;
    }

    public Movie getMovie(Long movieId) {
        // select * from t_movie where movie_id = 2
        Optional<Movie> result = repo.findById(movieId);
        // => null일 경우 정상적으로 처리하기 쉬운 상태
        Movie movie = result.get(); //Optional 안에서 실제 Movie 객체 꺼내오기
        return movie;
    }
}
