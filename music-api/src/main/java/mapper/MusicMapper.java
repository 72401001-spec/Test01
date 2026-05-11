package mapper; // Ajuste se necessário

import br.com.cotemig.dtos.MusicDTO;
import br.com.cotemig.models.Music;
import org.springframework.stereotype.Component;

@Component
public class MusicMapper {

    // Método para criar uma nova música a partir do DTO
    public Music createMusic(MusicDTO dto) {
        return new Music(dto.title(), dto.artist(), dto.album(), dto.duration());
    }

    // Método para atualizar uma música existente com os dados do DTO
    public Music updateMusic(Music music, MusicDTO dto) {
        music.setTitle(dto.title());
        music.setArtist(dto.artist());
        music.setAlbum(dto.album());
        music.setDuration(dto.duration());
        return music;
    }
}