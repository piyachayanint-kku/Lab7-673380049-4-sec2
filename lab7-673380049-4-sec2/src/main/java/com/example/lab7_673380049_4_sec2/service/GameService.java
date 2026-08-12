package com.example.lab7_673380049_4_sec2.service;

import com.example.lab7_673380049_4_sec2.model.Game;
import com.example.lab7_673380049_4_sec2.repository.GameRepository;
import com.example.lab7_673380049_4_sec2.strategy.DiscountContext;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final DiscountContext discountContext;

    // Constructor Injection (DIP)
    public GameService(GameRepository gameRepository, DiscountContext discountContext) {
        this.gameRepository = gameRepository;
        this.discountContext = discountContext;
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public Game getGameById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found: " + id));
    }

    public Game saveGame(Game game) {
        return gameRepository.save(game);
    }

    public void deleteGame(Long id) {
        gameRepository.deleteById(id);
    }

    // ใช้คำนวณราคาสุทธิผ่าน Strategy Pattern
    public double getFinalPrice(Game game) {
        return discountContext.calculateFinalPrice(game.getDiscountType(), game.getPrice());
    }
}