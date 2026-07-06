package az.librarysystem.Service;
import az.librarysystem.Dto.LibraryRequestDto;
import az.librarysystem.Dto.LibraryResponseDto;

import java.util.List;

public interface LibraryService {
    LibraryResponseDto addBook(LibraryRequestDto libraryRequestDto);
    List<LibraryResponseDto> getBooks();
    LibraryResponseDto updateBook(Long id , LibraryRequestDto libraryRequestDto  );
    void deleteBook(Long id);
}