package services;

import br.com.cotemig.dtos.MusicDTO;
import br.com.cotemig.mapper.MusicMapper;
import br.com.cotemig.models.Music;
import br.com.cotemig.repositories.MusicRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MusicService {

    private final MusicRepository musicRepository;
    private final MusicMapper musicMapper;

    public MusicService(MusicRepository musicRepository, MusicMapper musicMapper) {
        this.musicRepository = musicRepository;
        this.musicMapper = musicMapper;
    }

    // Retorna a lista de todas as músicas
    public List<Music> findAll() {
        return musicRepository.findAll();
    }

    // Retorna uma música pelo id
    public Optional<Music> findById(Long id) {
        return musicRepository.findById(id);
    }

    // Incluir uma música
    public Music create(MusicDTO dto) {
        Music music = musicMapper.createMusic(dto);
        return musicRepository.save(music);
    }

    // Atualizar uma música
    public Optional<Music> update(Long id, MusicDTO dto) {
        return musicRepository.findById(id).map(existingMusic -> {
            Music updatedMusic = musicMapper.updateMusic(existingMusic, dto);
            return musicRepository.save(updatedMusic);
        });
    }

    // Deletar uma música pelo id
    public boolean delete(Long id) {
        if (musicRepository.existsById(id)) {
            musicRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
