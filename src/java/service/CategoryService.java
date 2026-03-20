/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import entity.Categories;
import java.util.List;
import repository.CategoryRepository;

/**
 *
 * @author Trần Minh Tuấn
 */
public class CategoryService {
    private CategoryRepository repo = new CategoryRepository();

    public void createCategory(Categories c) {
        repo.insertRec(c);
    }

    public void updateCategory(Categories c) {
        repo.updateRec(c);
    }

    public void deleteCategory(int id) {
        repo.deleteRec(id);
    }

    public Categories getCategoryById(int id) {
        return repo.getObjectById(id);
    }

    public List<Categories> getAllCategories() {
        return repo.listAll();
    }
}
