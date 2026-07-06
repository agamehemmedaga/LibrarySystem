package az.librarysystem.Impl;
import az.librarysystem.Dto.LibraryRequestDto;
import az.librarysystem.Dto.LibraryResponseDto;
import az.librarysystem.Entity.LibraryEntity;
import az.librarysystem.Repository.LibraryRepository;
import az.librarysystem.Service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class LibraryImpl implements LibraryService {
    private final LibraryRepository libraryRepository;

    @Override
    public LibraryResponseDto addBook(LibraryRequestDto libraryRequestDto){
        LibraryEntity entity = new LibraryEntity();
        entity.setName(libraryRequestDto.getName());
        entity.setAuthor(libraryRequestDto.getAuthor());
        entity.setLibraryEnum(libraryRequestDto.getLibraryEnum());

        LibraryEntity saved = libraryRepository.save(entity);

        return new LibraryResponseDto(saved.getName(),saved.getAuthor(),saved.getLibraryEnum());
    }


    @Override
    public List<LibraryResponseDto> getBooks() {
        return libraryRepository.findAll()
                .stream()
                .map(libraryEntity -> new LibraryResponseDto(libraryEntity.getName(),libraryEntity.getAuthor(),libraryEntity.getLibraryEnum()))
                .toList();
    }

    @Override
    public LibraryResponseDto updateBook(Long id , LibraryRequestDto libraryRequestDto){
        LibraryEntity libraryEntity = libraryRepository.findById(id)
                .orElseThrow( ()->new RuntimeException("Book not found , id:" +id));
                libraryEntity.setName(libraryRequestDto.getName());
                libraryEntity.setAuthor(libraryRequestDto.getAuthor());
                libraryEntity.setLibraryEnum(libraryRequestDto.getLibraryEnum());

                LibraryEntity updated = libraryRepository.save(libraryEntity);

                return new LibraryResponseDto(updated.getName(),updated.getAuthor(),updated.getLibraryEnum());

    }

    @Override
    public void deleteBook(Long id){
        if(!libraryRepository.existsById(id)){
            throw new RuntimeException("Book not found, id: " +id);
        }
        libraryRepository.deleteById(id);
    }
}

