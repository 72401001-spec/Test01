package services; // Ajuste se necessário

import br.com.cotemig.models.Music;
import br.com.cotemig.repositories.MusicRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SeedService {

    private final MusicRepository musicRepository;

    public SeedService(MusicRepository musicRepository) {
        this.musicRepository = musicRepository;
    }

    public void doSeed() {
        // Se a tabela estiver vazia, insere 5 músicas
        if (musicRepository.count() == 0) {
            musicRepository.saveAll(List.of(
                    new Music("Wake Me Up", "Avicii", "True", 247),
                    new Music("Espresso", "Sabrina Carpenter", "Short n' Sweet", 175),
                    new Music("Numb", "Linkin Park", "Meteora", 185),
                    new Music("Smells Like Teen Spirit", "Nirvana", "Nevermind", 301),
                    new Music("Everlong", "Foo Fighters", "The Colour and the Shape", 250)
            ));
            System.out.println("Carga inicial (Seed): 5 músicas inseridas no banco!");
        }
    }
}