/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;

import java.util.List;

/**
 *
 * @author Trần Minh Tuấn
 */
public interface Accessible<T> {

    void insertRec(T obj);

    void updateRec(T obj);

    void deleteRec(Object id);

    T getObjectById(Object id);

    List<T> listAll();
}
