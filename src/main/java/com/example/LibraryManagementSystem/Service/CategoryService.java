package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Dto.Request.CategoryRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.CategoryResponseDTO;
import com.example.LibraryManagementSystem.Entity.Book;
import com.example.LibraryManagementSystem.Entity.Category;
import com.example.LibraryManagementSystem.Exception.ResourceAlreadyExistsException;
import com.example.LibraryManagementSystem.Exception.ResourceNotFoundException;
import com.example.LibraryManagementSystem.Repository.CategoryRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    @Transactional
    public CategoryResponseDTO createCategory(CategoryRequestDTO req) {

        if (categoryRepository.existsByName(req.getName())) {
            throw new ResourceAlreadyExistsException(
                    "Category already exists"
            );
        }

        Category category = new Category();

        category.setName(req.getName());
        category.setDescription(req.getDescription());

        Category savedCategory = categoryRepository.save(category);

        return mapToResponseDTO(savedCategory);
    }

    @Transactional
    public CategoryResponseDTO updateCategory(
            CategoryRequestDTO req,
            Long id
    ) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id " + id
                        )
                );

        if (categoryRepository.existsByNameAndIdNot(
                req.getName(), id
        )) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category already exists"
            );
        }

        category.setName(req.getName());
        category.setDescription(req.getDescription());

        return mapToResponseDTO(category);
    }

    @Transactional
    public List<CategoryResponseDTO> getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CategoryResponseDTO getCategoryById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id " + id
                        )
                );

        return mapToResponseDTO(category);
    }

    @Transactional
    public void deleteCategoryById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id " + id
                        )
                );

        if (category.getBooks() != null &&
                !category.getBooks().isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete category because books are associated with it"
            );
        }

        categoryRepository.delete(category);
    }

    private CategoryResponseDTO mapToResponseDTO(Category category) {

        CategoryResponseDTO response = new CategoryResponseDTO();

        response.setId(category.getId());
        response.setName(category.getName());
        response.setDescription(category.getDescription());

        response.setBookIds(
                category.getBooks()
                        .stream()
                        .map(Book::getId)
                        .collect(Collectors.toSet())
        );

        return response;
    }
}

