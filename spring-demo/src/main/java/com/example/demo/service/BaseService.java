/**
 * 通用CRUDサービス基本クラス
 * JPA Repositoryの増刪改査操作をラップ
 */
package com.example.demo.service;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public abstract class BaseService<T, ID> {

    protected final JpaRepository<T, ID> repository;

    public BaseService(JpaRepository<T, ID> repository) {
        this.repository = repository;
    }

    /**
     * 全件取得
     */
        public List<T> findAll() {
        return repository.findAll();
    }

    /**
     * ID検索
     */
        public Optional<T> findById(ID id) {
        return repository.findById(id);
    }

    /**
     * 保存
     */
        public T save(T entity) {
        return repository.save(entity);
    }

    /**
     * 更新
     */
        public T update(ID id, T entity) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("记录不存在，ID: " + id);
        }
        return repository.save(entity);
    }

    /**
     * 削除
     */
        public void deleteById(ID id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("记录不存在，ID: " + id);
        }
        repository.deleteById(id);
    }
}
