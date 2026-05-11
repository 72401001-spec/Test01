package dtos;

import java.util.List;

public record ErrorDTO(String message, List<String> details) {
}