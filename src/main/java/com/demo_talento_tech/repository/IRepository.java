package com.demo_talento_tech.repository;

import java.util.List;

public interface IRepository<T, K> {

  T get(K id) throws Exception;

  List<T> getAll() throws Exception;

  T create(T entity) throws Exception;

  T update(K id, T entity) throws Exception;

  void delete(K id) throws Exception;

}
