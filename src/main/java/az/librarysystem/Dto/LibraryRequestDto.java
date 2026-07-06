package az.librarysystem.Dto;
import az.librarysystem.Enum.LibraryEnum;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor


public class LibraryRequestDto {

    private String name;
    private String author;
    private LibraryEnum libraryEnum;
}

