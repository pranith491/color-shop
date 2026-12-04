package com.bickynani.colorshop.config;

import com.bickynani.colorshop.model.ColorProduct;
import com.bickynani.colorshop.repository.ColorProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedColors(ColorProductRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                    new ColorProduct("BN-01", "Sunlit Yellow", "Warm & cheerful", "#F6C945", 2000, "A bright, welcoming yellow for feature walls and happy spaces.", "/assets/yellow-room.svg"),
                    new ColorProduct("BN-02", "Terracotta Glow", "Earthy & cozy", "#C96B4B", 3500, "A rich earthy shade that adds warmth to living spaces.", "/assets/terracotta-room.svg"),
                    new ColorProduct("BN-03", "Ocean Mist", "Calm & fresh", "#77B9C8", 5000, "A refreshing blue inspired by quiet coastal mornings.", "/assets/blue-room.svg"),
                    new ColorProduct("BN-04", "Sage Garden", "Soft & natural", "#91A987", 6500, "A balanced green shade for a peaceful, natural look.", "/assets/green-room.svg"),
                    new ColorProduct("BN-05", "Royal Plum", "Bold & elegant", "#79518D", 8000, "A deep statement shade for stylish accent walls.", "/assets/plum-room.svg"),
                    new ColorProduct("BN-06", "Golden Horizon", "Premium finish", "#D9A441", 10000, "A premium golden tone for a refined, standout finish.", "/assets/gold-room.svg")
                ));
            }
        };
    }
}
