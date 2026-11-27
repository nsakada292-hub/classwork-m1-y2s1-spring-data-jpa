package kh.edu.istad.restfulapi.service;

import kh.edu.istad.restfulapi.dto.CategoryCreateRequest;
import kh.edu.istad.restfulapi.dto.CategoryResponse;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> getAll();

    CategoryResponse getById(Integer id);

    CategoryResponse create(CategoryCreateRequest categoryCreateRequest);

    void deleteById(Integer id);

}