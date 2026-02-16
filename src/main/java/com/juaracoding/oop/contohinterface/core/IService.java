package com.juaracoding.oop.contohinterface.core;


public interface IService<T> {

     public void insert(T t);//001-010
     public void update(Long id, T t);//011-020
     public void delete(Long id);//021-030
     public void findById(Long id);//031-040
     public void findAll();//041-050
}
