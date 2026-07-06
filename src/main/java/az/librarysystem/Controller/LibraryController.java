package az.librarysystem.Controller;
import az.librarysystem.Dto.LibraryRequestDto;
import az.librarysystem.Dto.LibraryResponseDto;
import az.librarysystem.Entity.LibraryEntity;
import az.librarysystem.Service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/library")
@RequiredArgsConstructor

public class LibraryController {
    private final LibraryService libraryService;

    @PostMapping
    public ResponseEntity<LibraryResponseDto> addBook(@RequestBody LibraryRequestDto libraryRequestDto){
        LibraryResponseDto responseDto = libraryService.addBook(libraryRequestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<LibraryResponseDto>>getBooks(){
        List<LibraryResponseDto> books = libraryService.getBooks();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LibraryResponseDto>updateBook(
            @PathVariable Long id,
            @RequestBody LibraryRequestDto libraryRequestDto){
        LibraryResponseDto libraryResponseDto = libraryService.updateBook(id, libraryRequestDto);
        return new ResponseEntity<>(libraryResponseDto , HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        libraryService.deleteBook(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }


}
